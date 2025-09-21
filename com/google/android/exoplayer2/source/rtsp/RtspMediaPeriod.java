package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.Loader.LoadErrorAction;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;

final class RtspMediaPeriod implements MediaPeriod {
   private static final int PORT_BINDING_MAX_RETRY_COUNT = 3;
   private final Allocator allocator;
   private MediaPeriod.Callback callback;
   private final Handler handler;
   private final RtspMediaPeriod.InternalListener internalListener;
   private boolean isUsingRtpTcp;
   private final RtspMediaPeriod.Listener listener;
   private boolean loadingFinished;
   private boolean notifyDiscontinuity;
   private long pendingSeekPositionUs;
   private long pendingSeekPositionUsForTcpRetry;
   private RtspMediaSource.RtspPlaybackException playbackException;
   private int portBindingRetryCount;
   private IOException preparationError;
   private boolean prepared;
   private boolean released;
   private long requestedSeekPositionUs;
   private final RtpDataChannel.Factory rtpDataChannelFactory;
   private final RtspClient rtspClient;
   private final List<RtspMediaPeriod.RtspLoaderWrapper> rtspLoaderWrappers;
   private final List<RtspMediaPeriod.RtpLoadInfo> selectedLoadInfos;
   private ImmutableList<TrackGroup> trackGroups;
   private boolean trackSelected;

   public RtspMediaPeriod(Allocator var1, RtpDataChannel.Factory var2, Uri var3, RtspMediaPeriod.Listener var4, String var5, SocketFactory var6, boolean var7) {
      this.allocator = var1;
      this.rtpDataChannelFactory = var2;
      this.listener = var4;
      this.handler = Util.createHandlerForCurrentLooper();
      RtspMediaPeriod.InternalListener var8 = new RtspMediaPeriod.InternalListener(this);
      this.internalListener = var8;
      this.rtspClient = new RtspClient(var8, var8, var5, var3, var6, var7);
      this.rtspLoaderWrappers = new ArrayList<>();
      this.selectedLoadInfos = new ArrayList<>();
      this.pendingSeekPositionUs = -9223372036854775807L;
      this.requestedSeekPositionUs = -9223372036854775807L;
      this.pendingSeekPositionUsForTcpRetry = -9223372036854775807L;
   }

   private static ImmutableList<TrackGroup> buildTrackGroups(ImmutableList<RtspMediaPeriod.RtspLoaderWrapper> var0) {
      Builder var2 = new Builder();

      for (int var1 = 0; var1 < var0.size(); var1++) {
         SampleQueue var3 = ((RtspMediaPeriod.RtspLoaderWrapper)var0.get(var1)).sampleQueue;
         var2.add(new TrackGroup(Integer.toString(var1), (Format)Assertions.checkNotNull(var3.getUpstreamFormat())));
      }

      return var2.build();
   }

   private RtpDataLoadable getLoadableByTrackUri(Uri var1) {
      for (int var2 = 0; var2 < this.rtspLoaderWrappers.size(); var2++) {
         if (!this.rtspLoaderWrappers.get(var2).canceled) {
            RtspMediaPeriod.RtpLoadInfo var3 = this.rtspLoaderWrappers.get(var2).loadInfo;
            if (var3.getTrackUri().equals(var1)) {
               return var3.loadable;
            }
         }
      }

      return null;
   }

   private boolean isSeekPending() {
      boolean var1;
      if (this.pendingSeekPositionUs != -9223372036854775807L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void maybeFinishPrepare() {
      if (!this.released && !this.prepared) {
         for (int var1 = 0; var1 < this.rtspLoaderWrappers.size(); var1++) {
            if (this.rtspLoaderWrappers.get(var1).sampleQueue.getUpstreamFormat() == null) {
               return;
            }
         }

         this.prepared = true;
         this.trackGroups = buildTrackGroups(ImmutableList.copyOf(this.rtspLoaderWrappers));
         ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onPrepared(this);
      }
   }

   private void maybeSetupTracks() {
      boolean var2 = true;

      for (int var1 = 0; var1 < this.selectedLoadInfos.size(); var1++) {
         var2 &= this.selectedLoadInfos.get(var1).isTransportReady();
      }

      if (var2 && this.trackSelected) {
         this.rtspClient.setupSelectedTracks(this.selectedLoadInfos);
      }
   }

   private void retryWithRtpTcp() {
      this.rtspClient.retryWithRtpTcp();
      RtpDataChannel.Factory var7 = this.rtpDataChannelFactory.createFallbackDataChannelFactory();
      if (var7 == null) {
         this.playbackException = new RtspMediaSource.RtspPlaybackException("No fallback data channel factory for TCP retry");
      } else {
         ArrayList var4 = new ArrayList(this.rtspLoaderWrappers.size());
         ArrayList var3 = new ArrayList(this.selectedLoadInfos.size());
         byte var2 = 0;

         for (int var1 = 0; var1 < this.rtspLoaderWrappers.size(); var1++) {
            RtspMediaPeriod.RtspLoaderWrapper var6 = this.rtspLoaderWrappers.get(var1);
            if (!var6.canceled) {
               RtspMediaPeriod.RtspLoaderWrapper var5 = new RtspMediaPeriod.RtspLoaderWrapper(this, var6.loadInfo.mediaTrack, var1, var7);
               var4.add(var5);
               var5.startLoading();
               if (this.selectedLoadInfos.contains(var6.loadInfo)) {
                  var3.add(var5.loadInfo);
               }
            } else {
               var4.add(var6);
            }
         }

         ImmutableList var9 = ImmutableList.copyOf(this.rtspLoaderWrappers);
         this.rtspLoaderWrappers.clear();
         this.rtspLoaderWrappers.addAll(var4);
         this.selectedLoadInfos.clear();
         this.selectedLoadInfos.addAll(var3);

         for (int var8 = var2; var8 < var9.size(); var8++) {
            ((RtspMediaPeriod.RtspLoaderWrapper)var9.get(var8)).cancelLoad();
         }
      }
   }

   private boolean seekInsideBufferUs(long var1) {
      for (int var3 = 0; var3 < this.rtspLoaderWrappers.size(); var3++) {
         if (!this.rtspLoaderWrappers.get(var3).sampleQueue.seekTo(var1, false)) {
            return false;
         }
      }

      return true;
   }

   private boolean suppressRead() {
      return this.notifyDiscontinuity;
   }

   private void updateLoadingFinished() {
      this.loadingFinished = true;

      for (int var1 = 0; var1 < this.rtspLoaderWrappers.size(); var1++) {
         this.loadingFinished = this.loadingFinished & this.rtspLoaderWrappers.get(var1).canceled;
      }
   }

   @Override
   public boolean continueLoading(long var1) {
      return this.isLoading();
   }

   @Override
   public void discardBuffer(long var1, boolean var3) {
      if (!this.isSeekPending()) {
         for (int var4 = 0; var4 < this.rtspLoaderWrappers.size(); var4++) {
            RtspMediaPeriod.RtspLoaderWrapper var5 = this.rtspLoaderWrappers.get(var4);
            if (!var5.canceled) {
               var5.sampleQueue.discardTo(var1, var3, true);
            }
         }
      }
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      return var1;
   }

   @Override
   public long getBufferedPositionUs() {
      if (!this.loadingFinished && !this.rtspLoaderWrappers.isEmpty()) {
         long var3 = this.requestedSeekPositionUs;
         if (var3 != -9223372036854775807L) {
            return var3;
         } else {
            var3 = Long.MAX_VALUE;
            boolean var2 = true;
            int var1 = 0;

            while (var1 < this.rtspLoaderWrappers.size()) {
               RtspMediaPeriod.RtspLoaderWrapper var7 = this.rtspLoaderWrappers.get(var1);
               long var5 = var3;
               if (!var7.canceled) {
                  var5 = Math.min(var3, var7.getBufferedPositionUs());
                  var2 = false;
               }

               var1++;
               var3 = var5;
            }

            return !var2 && var3 != Long.MIN_VALUE ? var3 : 0L;
         }
      } else {
         return Long.MIN_VALUE;
      }
   }

   @Override
   public long getNextLoadPositionUs() {
      return this.getBufferedPositionUs();
   }

   public ImmutableList<StreamKey> getStreamKeys(List<ExoTrackSelection> var1) {
      return ImmutableList.of();
   }

   @Override
   public TrackGroupArray getTrackGroups() {
      Assertions.checkState(this.prepared);
      return new TrackGroupArray((TrackGroup[])((ImmutableList)Assertions.checkNotNull(this.trackGroups)).toArray(new TrackGroup[0]));
   }

   @Override
   public boolean isLoading() {
      return this.loadingFinished ^ true;
   }

   boolean isReady(int var1) {
      boolean var2;
      if (!this.suppressRead() && this.rtspLoaderWrappers.get(var1).isSampleQueueReady()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public void maybeThrowPrepareError() throws IOException {
      IOException var1 = this.preparationError;
      if (var1 != null) {
         throw var1;
      }
   }

   @Override
   public void prepare(MediaPeriod.Callback var1, long var2) {
      this.callback = var1;

      try {
         this.rtspClient.start();
      } catch (IOException var4) {
         this.preparationError = var4;
         Util.closeQuietly(this.rtspClient);
      }
   }

   int readData(int var1, FormatHolder var2, DecoderInputBuffer var3, int var4) {
      return this.suppressRead() ? -3 : this.rtspLoaderWrappers.get(var1).read(var2, var3, var4);
   }

   @Override
   public long readDiscontinuity() {
      if (this.notifyDiscontinuity) {
         this.notifyDiscontinuity = false;
         return 0L;
      } else {
         return -9223372036854775807L;
      }
   }

   @Override
   public void reevaluateBuffer(long var1) {
   }

   public void release() {
      for (int var1 = 0; var1 < this.rtspLoaderWrappers.size(); var1++) {
         this.rtspLoaderWrappers.get(var1).release();
      }

      Util.closeQuietly(this.rtspClient);
      this.released = true;
   }

   @Override
   public long seekToUs(long var1) {
      if (this.getBufferedPositionUs() == 0L && !this.isUsingRtpTcp) {
         this.pendingSeekPositionUsForTcpRetry = var1;
         return var1;
      } else {
         int var3 = 0;
         this.discardBuffer(var1, false);
         this.requestedSeekPositionUs = var1;
         if (this.isSeekPending()) {
            var3 = this.rtspClient.getState();
            if (var3 != 1) {
               if (var3 == 2) {
                  this.pendingSeekPositionUs = var1;
                  this.rtspClient.seekToUs(var1);
                  return var1;
               } else {
                  throw new IllegalStateException();
               }
            } else {
               return var1;
            }
         } else if (this.seekInsideBufferUs(var1)) {
            return var1;
         } else {
            this.pendingSeekPositionUs = var1;
            this.rtspClient.seekToUs(var1);

            while (var3 < this.rtspLoaderWrappers.size()) {
               this.rtspLoaderWrappers.get(var3).seekTo(var1);
               var3++;
            }

            return var1;
         }
      }
   }

   @Override
   public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
      byte var9 = 0;

      for (int var7 = 0; var7 < var1.length; var7++) {
         if (var3[var7] != null && (var1[var7] == null || !var2[var7])) {
            var3[var7] = null;
         }
      }

      this.selectedLoadInfos.clear();
      int var13 = 0;

      while (true) {
         int var8 = var9;
         if (var13 >= var1.length) {
            for (; var8 < this.rtspLoaderWrappers.size(); var8++) {
               RtspMediaPeriod.RtspLoaderWrapper var10 = this.rtspLoaderWrappers.get(var8);
               if (!this.selectedLoadInfos.contains(var10.loadInfo)) {
                  var10.cancelLoad();
               }
            }

            this.trackSelected = true;
            this.maybeSetupTracks();
            return var5;
         }

         ExoTrackSelection var11 = var1[var13];
         if (var11 != null) {
            TrackGroup var12 = var11.getTrackGroup();
            var8 = ((ImmutableList)Assertions.checkNotNull(this.trackGroups)).indexOf(var12);
            this.selectedLoadInfos.add(((RtspMediaPeriod.RtspLoaderWrapper)Assertions.checkNotNull(this.rtspLoaderWrappers.get(var8))).loadInfo);
            if (this.trackGroups.contains(var12) && var3[var13] == null) {
               var3[var13] = new RtspMediaPeriod.SampleStreamImpl(this, var8);
               var4[var13] = true;
            }
         }

         var13++;
      }
   }

   int skipData(int var1, long var2) {
      return this.suppressRead() ? -3 : this.rtspLoaderWrappers.get(var1).skipData(var2);
   }

   private final class InternalListener
      implements ExtractorOutput,
      Loader$Callback<RtpDataLoadable>,
      SampleQueue.UpstreamFormatChangedListener,
      RtspClient.SessionInfoListener,
      RtspClient.PlaybackEventListener {
      final RtspMediaPeriod this$0;

      private InternalListener(RtspMediaPeriod var1) {
         this.this$0 = var1;
      }

      @Override
      public void endTracks() {
         this.this$0.handler.post(new RtspMediaPeriod$InternalListener$$ExternalSyntheticLambda0(this.this$0));
      }

      public void onLoadCanceled(RtpDataLoadable var1, long var2, long var4, boolean var6) {
      }

      public void onLoadCompleted(RtpDataLoadable var1, long var2, long var4) {
         if (this.this$0.getBufferedPositionUs() == 0L) {
            if (!this.this$0.isUsingRtpTcp) {
               this.this$0.retryWithRtpTcp();
               this.this$0.isUsingRtpTcp = true;
            }
         } else {
            for (int var6 = 0; var6 < this.this$0.rtspLoaderWrappers.size(); var6++) {
               RtspMediaPeriod.RtspLoaderWrapper var7 = this.this$0.rtspLoaderWrappers.get(var6);
               if (var7.loadInfo.loadable == var1) {
                  var7.cancelLoad();
                  break;
               }
            }
         }
      }

      public LoadErrorAction onLoadError(RtpDataLoadable var1, long var2, long var4, IOException var6, int var7) {
         if (!this.this$0.prepared) {
            this.this$0.preparationError = var6;
         } else if (var6.getCause() instanceof BindException) {
            if (this.this$0.portBindingRetryCount++ < 3) {
               return Loader.RETRY;
            }
         } else {
            this.this$0.playbackException = new RtspMediaSource.RtspPlaybackException(var1.rtspMediaTrack.uri.toString(), var6);
         }

         return Loader.DONT_RETRY;
      }

      @Override
      public void onPlaybackError(RtspMediaSource.RtspPlaybackException var1) {
         this.this$0.playbackException = var1;
      }

      @Override
      public void onPlaybackStarted(long var1, ImmutableList<RtspTrackTiming> var3) {
         ArrayList var7 = new ArrayList(var3.size());
         byte var6 = 0;

         for (int var4 = 0; var4 < var3.size(); var4++) {
            var7.add((String)Assertions.checkNotNull(((RtspTrackTiming)var3.get(var4)).uri.getPath()));
         }

         int var5 = 0;

         while (true) {
            int var11 = var6;
            if (var5 >= this.this$0.selectedLoadInfos.size()) {
               for (; var11 < var3.size(); var11++) {
                  RtspTrackTiming var8 = (RtspTrackTiming)var3.get(var11);
                  RtpDataLoadable var12 = this.this$0.getLoadableByTrackUri(var8.uri);
                  if (var12 != null) {
                     var12.setTimestamp(var8.rtpTimestamp);
                     var12.setSequenceNumber(var8.sequenceNumber);
                     if (this.this$0.isSeekPending() && this.this$0.pendingSeekPositionUs == this.this$0.requestedSeekPositionUs) {
                        var12.seekToUs(var1, var8.rtpTimestamp);
                     }
                  }
               }

               if (this.this$0.isSeekPending()) {
                  if (this.this$0.pendingSeekPositionUs == this.this$0.requestedSeekPositionUs) {
                     this.this$0.pendingSeekPositionUs = -9223372036854775807L;
                     this.this$0.requestedSeekPositionUs = -9223372036854775807L;
                  } else {
                     this.this$0.pendingSeekPositionUs = -9223372036854775807L;
                     RtspMediaPeriod var9 = this.this$0;
                     var9.seekToUs(var9.requestedSeekPositionUs);
                  }
               } else if (this.this$0.pendingSeekPositionUsForTcpRetry != -9223372036854775807L) {
                  RtspMediaPeriod var10 = this.this$0;
                  var10.seekToUs(var10.pendingSeekPositionUsForTcpRetry);
                  this.this$0.pendingSeekPositionUsForTcpRetry = -9223372036854775807L;
               }

               return;
            }

            if (!var7.contains(this.this$0.selectedLoadInfos.get(var5).getTrackUri().getPath())) {
               this.this$0.listener.onSeekingUnsupported();
               if (this.this$0.isSeekPending()) {
                  this.this$0.notifyDiscontinuity = true;
                  this.this$0.pendingSeekPositionUs = -9223372036854775807L;
                  this.this$0.requestedSeekPositionUs = -9223372036854775807L;
                  this.this$0.pendingSeekPositionUsForTcpRetry = -9223372036854775807L;
               }
            }

            var5++;
         }
      }

      @Override
      public void onRtspSetupCompleted() {
         this.this$0.rtspClient.startPlayback(0L);
      }

      @Override
      public void onSessionTimelineRequestFailed(String var1, Throwable var2) {
         RtspMediaPeriod var3 = this.this$0;
         IOException var4;
         if (var2 == null) {
            var4 = new IOException(var1);
         } else {
            var4 = new IOException(var1, var2);
         }

         var3.preparationError = var4;
      }

      @Override
      public void onSessionTimelineUpdated(RtspSessionTiming var1, ImmutableList<RtspMediaTrack> var2) {
         for (int var3 = 0; var3 < var2.size(); var3++) {
            RtspMediaTrack var5 = (RtspMediaTrack)var2.get(var3);
            RtspMediaPeriod var4 = this.this$0;
            RtspMediaPeriod.RtspLoaderWrapper var6 = var4.new RtspLoaderWrapper(var4, var5, var3, var4.rtpDataChannelFactory);
            this.this$0.rtspLoaderWrappers.add(var6);
            var6.startLoading();
         }

         this.this$0.listener.onSourceInfoRefreshed(var1);
      }

      @Override
      public void onUpstreamFormatChanged(Format var1) {
         this.this$0.handler.post(new RtspMediaPeriod$InternalListener$$ExternalSyntheticLambda1(this.this$0));
      }

      @Override
      public void seekMap(SeekMap var1) {
      }

      @Override
      public TrackOutput track(int var1, int var2) {
         return ((RtspMediaPeriod.RtspLoaderWrapper)Assertions.checkNotNull(this.this$0.rtspLoaderWrappers.get(var1))).sampleQueue;
      }
   }

   interface Listener {
      void onSeekingUnsupported();

      void onSourceInfoRefreshed(RtspSessionTiming var1);
   }

   final class RtpLoadInfo {
      private final RtpDataLoadable loadable;
      public final RtspMediaTrack mediaTrack;
      final RtspMediaPeriod this$0;
      private String transport;

      public RtpLoadInfo(RtspMediaPeriod var1, RtspMediaTrack var2, int var3, RtpDataChannel.Factory var4) {
         this.this$0 = var1;
         this.mediaTrack = var2;
         this.loadable = new RtpDataLoadable(var3, var2, new RtspMediaPeriod$RtpLoadInfo$$ExternalSyntheticLambda0(this), var1.internalListener, var4);
      }

      public Uri getTrackUri() {
         return this.loadable.rtspMediaTrack.uri;
      }

      public String getTransport() {
         Assertions.checkStateNotNull(this.transport);
         return this.transport;
      }

      public boolean isTransportReady() {
         boolean var1;
         if (this.transport != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   private final class RtspLoaderWrapper {
      private boolean canceled;
      public final RtspMediaPeriod.RtpLoadInfo loadInfo;
      private final Loader loader;
      private boolean released;
      private final SampleQueue sampleQueue;
      final RtspMediaPeriod this$0;

      public RtspLoaderWrapper(RtspMediaPeriod var1, RtspMediaTrack var2, int var3, RtpDataChannel.Factory var4) {
         this.this$0 = var1;
         this.loadInfo = var1.new RtpLoadInfo(var1, var2, var3, var4);
         StringBuilder var5 = new StringBuilder(55);
         var5.append("ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper ");
         var5.append(var3);
         this.loader = new Loader(var5.toString());
         SampleQueue var6 = SampleQueue.createWithoutDrm(var1.allocator);
         this.sampleQueue = var6;
         var6.setUpstreamFormatChangeListener(var1.internalListener);
      }

      public void cancelLoad() {
         if (!this.canceled) {
            this.loadInfo.loadable.cancelLoad();
            this.canceled = true;
            this.this$0.updateLoadingFinished();
         }
      }

      public long getBufferedPositionUs() {
         return this.sampleQueue.getLargestQueuedTimestampUs();
      }

      public boolean isSampleQueueReady() {
         return this.sampleQueue.isReady(this.canceled);
      }

      public int read(FormatHolder var1, DecoderInputBuffer var2, int var3) {
         return this.sampleQueue.read(var1, var2, var3, this.canceled);
      }

      public void release() {
         if (!this.released) {
            this.loader.release();
            this.sampleQueue.release();
            this.released = true;
         }
      }

      public void seekTo(long var1) {
         if (!this.canceled) {
            this.loadInfo.loadable.resetForSeek();
            this.sampleQueue.reset();
            this.sampleQueue.setStartTimeUs(var1);
         }
      }

      public int skipData(long var1) {
         int var3 = this.sampleQueue.getSkipCount(var1, this.canceled);
         this.sampleQueue.skip(var3);
         return var3;
      }

      public void startLoading() {
         this.loader.startLoading(this.loadInfo.loadable, this.this$0.internalListener, 0);
      }
   }

   private final class SampleStreamImpl implements SampleStream {
      final RtspMediaPeriod this$0;
      private final int track;

      public SampleStreamImpl(RtspMediaPeriod var1, int var2) {
         this.this$0 = var1;
         this.track = var2;
      }

      @Override
      public boolean isReady() {
         return this.this$0.isReady(this.track);
      }

      @Override
      public void maybeThrowError() throws RtspMediaSource.RtspPlaybackException {
         if (this.this$0.playbackException != null) {
            throw this.this$0.playbackException;
         }
      }

      @Override
      public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
         return this.this$0.readData(this.track, var1, var2, var3);
      }

      @Override
      public int skipData(long var1) {
         return this.this$0.skipData(this.track, var1);
      }
   }
}
