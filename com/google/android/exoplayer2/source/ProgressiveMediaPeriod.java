package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.Loader$Loadable;
import com.google.android.exoplayer2.upstream.Loader$ReleaseCallback;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.upstream.DataSpec.Builder;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.upstream.Loader.LoadErrorAction;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

final class ProgressiveMediaPeriod
   implements MediaPeriod,
   ExtractorOutput,
   Loader$Callback<ProgressiveMediaPeriod.ExtractingLoadable>,
   Loader$ReleaseCallback,
   SampleQueue.UpstreamFormatChangedListener {
   private static final long DEFAULT_LAST_SAMPLE_DURATION_US = 10000L;
   private static final Format ICY_FORMAT = new Format.Builder().setId("icy").setSampleMimeType("application/x-icy").build();
   private static final Map<String, String> ICY_METADATA_HEADERS = createIcyMetadataHeaders();
   private final Allocator allocator;
   private MediaPeriod.Callback callback;
   private final long continueLoadingCheckIntervalBytes;
   private final String customCacheKey;
   private final DataSource dataSource;
   private int dataType;
   private final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
   private final DrmSessionManager drmSessionManager;
   private long durationUs;
   private int enabledTrackCount;
   private int extractedSamplesCountAtStartOfLoad;
   private final Handler handler;
   private boolean haveAudioVideoTracks;
   private IcyHeaders icyHeaders;
   private boolean isLive;
   private long lastSeekPositionUs;
   private long length;
   private final ProgressiveMediaPeriod.Listener listener;
   private final ConditionVariable loadCondition;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private final Loader loader;
   private boolean loadingFinished;
   private final Runnable maybeFinishPrepareRunnable;
   private final MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcher;
   private boolean notifyDiscontinuity;
   private final Runnable onContinueLoadingRequestedRunnable;
   private boolean pendingDeferredRetry;
   private long pendingResetPositionUs;
   private boolean prepared;
   private final ProgressiveMediaExtractor progressiveMediaExtractor;
   private boolean released;
   private ProgressiveMediaPeriod.TrackId[] sampleQueueTrackIds;
   private SampleQueue[] sampleQueues;
   private boolean sampleQueuesBuilt;
   private SeekMap seekMap;
   private boolean seenFirstTrackSelection;
   private ProgressiveMediaPeriod.TrackState trackState;
   private final Uri uri;

   public ProgressiveMediaPeriod(
      Uri var1,
      DataSource var2,
      ProgressiveMediaExtractor var3,
      DrmSessionManager var4,
      DrmSessionEventListener.EventDispatcher var5,
      LoadErrorHandlingPolicy var6,
      MediaSourceEventListener.EventDispatcher var7,
      ProgressiveMediaPeriod.Listener var8,
      Allocator var9,
      String var10,
      int var11
   ) {
      this.uri = var1;
      this.dataSource = var2;
      this.drmSessionManager = var4;
      this.drmEventDispatcher = var5;
      this.loadErrorHandlingPolicy = var6;
      this.mediaSourceEventDispatcher = var7;
      this.listener = var8;
      this.allocator = var9;
      this.customCacheKey = var10;
      this.continueLoadingCheckIntervalBytes = (long)var11;
      this.loader = new Loader("ProgressiveMediaPeriod");
      this.progressiveMediaExtractor = var3;
      this.loadCondition = new ConditionVariable();
      this.maybeFinishPrepareRunnable = new ProgressiveMediaPeriod$$ExternalSyntheticLambda1(this);
      this.onContinueLoadingRequestedRunnable = new ProgressiveMediaPeriod$$ExternalSyntheticLambda0(this);
      this.handler = Util.createHandlerForCurrentLooper();
      this.sampleQueueTrackIds = new ProgressiveMediaPeriod.TrackId[0];
      this.sampleQueues = new SampleQueue[0];
      this.pendingResetPositionUs = -9223372036854775807L;
      this.length = -1L;
      this.durationUs = -9223372036854775807L;
      this.dataType = 1;
   }

   @EnsuresNonNull({"trackState", "seekMap"})
   private void assertPrepared() {
      Assertions.checkState(this.prepared);
      Assertions.checkNotNull(this.trackState);
      Assertions.checkNotNull(this.seekMap);
   }

   private boolean configureRetry(ProgressiveMediaPeriod.ExtractingLoadable var1, int var2) {
      if (this.length == -1L) {
         SeekMap var5 = this.seekMap;
         if (var5 == null || var5.getDurationUs() == -9223372036854775807L) {
            boolean var4 = this.prepared;
            var2 = 0;
            if (var4 && !this.suppressRead()) {
               this.pendingDeferredRetry = true;
               return false;
            }

            this.notifyDiscontinuity = this.prepared;
            this.lastSeekPositionUs = 0L;
            this.extractedSamplesCountAtStartOfLoad = 0;
            SampleQueue[] var7 = this.sampleQueues;

            for (int var3 = var7.length; var2 < var3; var2++) {
               var7[var2].reset();
            }

            var1.setLoadPosition(0L, 0L);
            return true;
         }
      }

      this.extractedSamplesCountAtStartOfLoad = var2;
      return true;
   }

   private void copyLengthFromLoader(ProgressiveMediaPeriod.ExtractingLoadable var1) {
      if (this.length == -1L) {
         this.length = var1.length;
      }
   }

   private static Map<String, String> createIcyMetadataHeaders() {
      HashMap var0 = new HashMap();
      var0.put("Icy-MetaData", "1");
      return Collections.unmodifiableMap(var0);
   }

   private int getExtractedSamplesCount() {
      SampleQueue[] var4 = this.sampleQueues;
      int var3 = var4.length;
      int var1 = 0;

      int var2;
      for (var2 = 0; var1 < var3; var1++) {
         var2 += var4[var1].getWriteIndex();
      }

      return var2;
   }

   private long getLargestQueuedTimestampUs() {
      SampleQueue[] var5 = this.sampleQueues;
      int var2 = var5.length;
      long var3 = Long.MIN_VALUE;

      for (int var1 = 0; var1 < var2; var1++) {
         var3 = Math.max(var3, var5[var1].getLargestQueuedTimestampUs());
      }

      return var3;
   }

   private boolean isPendingReset() {
      boolean var1;
      if (this.pendingResetPositionUs != -9223372036854775807L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void maybeFinishPrepare() {
      if (!this.released && !this.prepared && this.sampleQueuesBuilt && this.seekMap != null) {
         SampleQueue[] var5 = this.sampleQueues;
         int var2 = var5.length;

         for (int var1 = 0; var1 < var2; var1++) {
            if (var5[var1].getUpstreamFormat() == null) {
               return;
            }
         }

         this.loadCondition.close();
         var2 = this.sampleQueues.length;
         TrackGroup[] var9 = new TrackGroup[var2];
         boolean[] var8 = new boolean[var2];

         for (int var11 = 0; var11 < var2; var11++) {
            Format var7 = (Format)Assertions.checkNotNull(this.sampleQueues[var11].getUpstreamFormat());
            String var13 = var7.sampleMimeType;
            boolean var4 = MimeTypes.isAudio(var13);
            boolean var3;
            if (!var4 && !MimeTypes.isVideo(var13)) {
               var3 = false;
            } else {
               var3 = true;
            }

            var8[var11] = var3;
            this.haveAudioVideoTracks |= var3;
            IcyHeaders var10 = this.icyHeaders;
            Format var6 = var7;
            if (var10 != null) {
               label78: {
                  if (!var4) {
                     var14 = var7;
                     if (!this.sampleQueueTrackIds[var11].isIcyTrack) {
                        break label78;
                     }
                  }

                  Metadata var15 = var7.metadata;
                  Metadata var16;
                  if (var15 == null) {
                     var16 = new Metadata(var10);
                  } else {
                     var16 = var15.copyWithAppendedEntries(var10);
                  }

                  var14 = var7.buildUpon().setMetadata(var16).build();
               }

               var6 = var14;
               if (var4) {
                  var6 = var14;
                  if (var14.averageBitrate == -1) {
                     var6 = var14;
                     if (var14.peakBitrate == -1) {
                        var6 = var14;
                        if (var10.bitrate != -1) {
                           var6 = var14.buildUpon().setAverageBitrate(var10.bitrate).build();
                        }
                     }
                  }
               }
            }

            Format var17 = var6.copyWithCryptoType(this.drmSessionManager.getCryptoType(var6));
            var9[var11] = new TrackGroup(Integer.toString(var11), var17);
         }

         this.trackState = new ProgressiveMediaPeriod.TrackState(new TrackGroupArray(var9), var8);
         this.prepared = true;
         ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onPrepared(this);
      }
   }

   private void maybeNotifyDownstreamFormat(int var1) {
      this.assertPrepared();
      boolean[] var3 = this.trackState.trackNotifiedDownstreamFormats;
      if (!var3[var1]) {
         Format var2 = this.trackState.tracks.get(var1).getFormat(0);
         this.mediaSourceEventDispatcher.downstreamFormatChanged(MimeTypes.getTrackType(var2.sampleMimeType), var2, 0, null, this.lastSeekPositionUs);
         var3[var1] = true;
      }
   }

   private void maybeStartDeferredRetry(int var1) {
      this.assertPrepared();
      boolean[] var3 = this.trackState.trackIsAudioVideoFlags;
      if (this.pendingDeferredRetry && var3[var1]) {
         SampleQueue var5 = this.sampleQueues[var1];
         var1 = 0;
         if (!var5.isReady(false)) {
            this.pendingResetPositionUs = 0L;
            this.pendingDeferredRetry = false;
            this.notifyDiscontinuity = true;
            this.lastSeekPositionUs = 0L;
            this.extractedSamplesCountAtStartOfLoad = 0;
            SampleQueue[] var6 = this.sampleQueues;

            for (int var2 = var6.length; var1 < var2; var1++) {
               var6[var1].reset();
            }

            ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onContinueLoadingRequested(this);
         }
      }
   }

   private TrackOutput prepareTrackOutput(ProgressiveMediaPeriod.TrackId var1) {
      int var3 = this.sampleQueues.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var1.equals(this.sampleQueueTrackIds[var2])) {
            return this.sampleQueues[var2];
         }
      }

      SampleQueue var4 = SampleQueue.createWithDrm(this.allocator, this.drmSessionManager, this.drmEventDispatcher);
      var4.setUpstreamFormatChangeListener(this);
      ProgressiveMediaPeriod.TrackId[] var5 = this.sampleQueueTrackIds;
      int var7 = var3 + 1;
      var5 = Arrays.copyOf(var5, var7);
      var5[var3] = var1;
      this.sampleQueueTrackIds = (ProgressiveMediaPeriod.TrackId[])Util.castNonNullTypeArray(var5);
      SampleQueue[] var6 = Arrays.copyOf(this.sampleQueues, var7);
      var6[var3] = var4;
      this.sampleQueues = (SampleQueue[])Util.castNonNullTypeArray(var6);
      return var4;
   }

   private boolean seekInsideBufferUs(boolean[] var1, long var2) {
      int var5 = this.sampleQueues.length;

      for (int var4 = 0; var4 < var5; var4++) {
         if (!this.sampleQueues[var4].seekTo(var2, false) && (var1[var4] || !this.haveAudioVideoTracks)) {
            return false;
         }
      }

      return true;
   }

   private void setSeekMap(SeekMap var1) {
      Object var6;
      if (this.icyHeaders == null) {
         var6 = var1;
      } else {
         var6 = new SeekMap.Unseekable(-9223372036854775807L);
      }

      this.seekMap = (SeekMap)var6;
      this.durationUs = var1.getDurationUs();
      long var4 = this.length;
      byte var2 = 1;
      boolean var3;
      if (var4 == -1L && var1.getDurationUs() == -9223372036854775807L) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isLive = var3;
      if (var3) {
         var2 = 7;
      }

      this.dataType = var2;
      this.listener.onSourceInfoRefreshed(this.durationUs, var1.isSeekable(), this.isLive);
      if (!this.prepared) {
         this.maybeFinishPrepare();
      }
   }

   private void startLoading() {
      ProgressiveMediaPeriod.ExtractingLoadable var5 = new ProgressiveMediaPeriod.ExtractingLoadable(
         this, this.uri, this.dataSource, this.progressiveMediaExtractor, this, this.loadCondition
      );
      if (this.prepared) {
         Assertions.checkState(this.isPendingReset());
         long var3 = this.durationUs;
         if (var3 != -9223372036854775807L && this.pendingResetPositionUs > var3) {
            this.loadingFinished = true;
            this.pendingResetPositionUs = -9223372036854775807L;
            return;
         }

         var5.setLoadPosition(
            ((SeekMap)Assertions.checkNotNull(this.seekMap)).getSeekPoints(this.pendingResetPositionUs).first.position, this.pendingResetPositionUs
         );
         SampleQueue[] var6 = this.sampleQueues;
         int var2 = var6.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var6[var1].setStartTimeUs(this.pendingResetPositionUs);
         }

         this.pendingResetPositionUs = -9223372036854775807L;
      }

      this.extractedSamplesCountAtStartOfLoad = this.getExtractedSamplesCount();
      long var7 = this.loader.startLoading(var5, this, this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(this.dataType));
      DataSpec var8 = var5.dataSpec;
      this.mediaSourceEventDispatcher.loadStarted(new LoadEventInfo(var5.loadTaskId, var8, var7), 1, -1, null, 0, null, var5.seekTimeUs, this.durationUs);
   }

   private boolean suppressRead() {
      boolean var1;
      if (!this.notifyDiscontinuity && !this.isPendingReset()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public boolean continueLoading(long var1) {
      if (!this.loadingFinished && !this.loader.hasFatalError() && !this.pendingDeferredRetry && (!this.prepared || this.enabledTrackCount != 0)) {
         boolean var3 = this.loadCondition.open();
         if (!this.loader.isLoading()) {
            this.startLoading();
            var3 = true;
         }

         return var3;
      } else {
         return false;
      }
   }

   @Override
   public void discardBuffer(long var1, boolean var3) {
      this.assertPrepared();
      if (!this.isPendingReset()) {
         boolean[] var6 = this.trackState.trackEnabledStates;
         int var5 = this.sampleQueues.length;

         for (int var4 = 0; var4 < var5; var4++) {
            this.sampleQueues[var4].discardTo(var1, var3, var6[var4]);
         }
      }
   }

   @Override
   public void endTracks() {
      this.sampleQueuesBuilt = true;
      this.handler.post(this.maybeFinishPrepareRunnable);
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      this.assertPrepared();
      if (!this.seekMap.isSeekable()) {
         return 0L;
      } else {
         SeekMap.SeekPoints var4 = this.seekMap.getSeekPoints(var1);
         return var3.resolveSeekPositionUs(var1, var4.first.timeUs, var4.second.timeUs);
      }
   }

   @Override
   public long getBufferedPositionUs() {
      this.assertPrepared();
      boolean[] var7 = this.trackState.trackIsAudioVideoFlags;
      if (this.loadingFinished) {
         return Long.MIN_VALUE;
      } else if (this.isPendingReset()) {
         return this.pendingResetPositionUs;
      } else {
         long var5;
         if (this.haveAudioVideoTracks) {
            int var2 = this.sampleQueues.length;
            int var1 = 0;
            long var3 = Long.MAX_VALUE;

            while (true) {
               var5 = var3;
               if (var1 >= var2) {
                  break;
               }

               var5 = var3;
               if (var7[var1]) {
                  var5 = var3;
                  if (!this.sampleQueues[var1].isLastSampleQueued()) {
                     var5 = Math.min(var3, this.sampleQueues[var1].getLargestQueuedTimestampUs());
                  }
               }

               var1++;
               var3 = var5;
            }
         } else {
            var5 = Long.MAX_VALUE;
         }

         long var8 = var5;
         if (var5 == Long.MAX_VALUE) {
            var8 = this.getLargestQueuedTimestampUs();
         }

         var5 = var8;
         if (var8 == Long.MIN_VALUE) {
            var5 = this.lastSeekPositionUs;
         }

         return var5;
      }
   }

   @Override
   public long getNextLoadPositionUs() {
      long var1;
      if (this.enabledTrackCount == 0) {
         var1 = Long.MIN_VALUE;
      } else {
         var1 = this.getBufferedPositionUs();
      }

      return var1;
   }

   @Override
   public TrackGroupArray getTrackGroups() {
      this.assertPrepared();
      return this.trackState.tracks;
   }

   TrackOutput icyTrack() {
      return this.prepareTrackOutput(new ProgressiveMediaPeriod.TrackId(0, true));
   }

   @Override
   public boolean isLoading() {
      boolean var1;
      if (this.loader.isLoading() && this.loadCondition.isOpen()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean isReady(int var1) {
      boolean var2;
      if (!this.suppressRead() && this.sampleQueues[var1].isReady(this.loadingFinished)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   void maybeThrowError() throws IOException {
      this.loader.maybeThrowError(this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(this.dataType));
   }

   void maybeThrowError(int var1) throws IOException {
      this.sampleQueues[var1].maybeThrowError();
      this.maybeThrowError();
   }

   @Override
   public void maybeThrowPrepareError() throws IOException {
      this.maybeThrowError();
      if (this.loadingFinished && !this.prepared) {
         throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
      }
   }

   public void onLoadCanceled(ProgressiveMediaPeriod.ExtractingLoadable var1, long var2, long var4, boolean var6) {
      StatsDataSource var9 = var1.dataSource;
      LoadEventInfo var11 = new LoadEventInfo(
         var1.loadTaskId, var1.dataSpec, var9.getLastOpenedUri(), var9.getLastResponseHeaders(), var2, var4, var9.getBytesRead()
      );
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.mediaSourceEventDispatcher.loadCanceled(var11, 1, -1, null, 0, null, var1.seekTimeUs, this.durationUs);
      if (!var6) {
         this.copyLengthFromLoader(var1);
         SampleQueue[] var10 = this.sampleQueues;
         int var8 = var10.length;

         for (int var7 = 0; var7 < var8; var7++) {
            var10[var7].reset();
         }

         if (this.enabledTrackCount > 0) {
            ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onContinueLoadingRequested(this);
         }
      }
   }

   public void onLoadCompleted(ProgressiveMediaPeriod.ExtractingLoadable var1, long var2, long var4) {
      if (this.durationUs == -9223372036854775807L) {
         SeekMap var9 = this.seekMap;
         if (var9 != null) {
            boolean var8 = var9.isSeekable();
            long var6 = this.getLargestQueuedTimestampUs();
            if (var6 == Long.MIN_VALUE) {
               var6 = 0L;
            } else {
               var6 += 10000L;
            }

            this.durationUs = var6;
            this.listener.onSourceInfoRefreshed(var6, var8, this.isLive);
         }
      }

      StatsDataSource var11 = var1.dataSource;
      LoadEventInfo var12 = new LoadEventInfo(
         var1.loadTaskId, var1.dataSpec, var11.getLastOpenedUri(), var11.getLastResponseHeaders(), var2, var4, var11.getBytesRead()
      );
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.mediaSourceEventDispatcher.loadCompleted(var12, 1, -1, null, 0, null, var1.seekTimeUs, this.durationUs);
      this.copyLengthFromLoader(var1);
      this.loadingFinished = true;
      ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onContinueLoadingRequested(this);
   }

   public LoadErrorAction onLoadError(ProgressiveMediaPeriod.ExtractingLoadable var1, long var2, long var4, IOException var6, int var7) {
      this.copyLengthFromLoader(var1);
      StatsDataSource var9 = var1.dataSource;
      LoadEventInfo var10 = new LoadEventInfo(
         var1.loadTaskId, var1.dataSpec, var9.getLastOpenedUri(), var9.getLastResponseHeaders(), var2, var4, var9.getBytesRead()
      );
      MediaLoadData var14 = new MediaLoadData(1, -1, null, 0, null, Util.usToMs(var1.seekTimeUs), Util.usToMs(this.durationUs));
      var2 = this.loadErrorHandlingPolicy.getRetryDelayMsFor(new LoadErrorInfo(var10, var14, var6, var7));
      LoadErrorAction var15;
      if (var2 == -9223372036854775807L) {
         var15 = Loader.DONT_RETRY_FATAL;
      } else {
         var7 = this.getExtractedSamplesCount();
         boolean var8;
         if (var7 > this.extractedSamplesCountAtStartOfLoad) {
            var8 = true;
         } else {
            var8 = false;
         }

         if (this.configureRetry(var1, var7)) {
            var15 = Loader.createRetryAction(var8, var2);
         } else {
            var15 = Loader.DONT_RETRY;
         }
      }

      boolean var13 = var15.isRetry() ^ true;
      this.mediaSourceEventDispatcher.loadError(var10, 1, -1, null, 0, null, var1.seekTimeUs, this.durationUs, var6, var13);
      if (var13) {
         this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      }

      return var15;
   }

   @Override
   public void onLoaderReleased() {
      SampleQueue[] var3 = this.sampleQueues;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].release();
      }

      this.progressiveMediaExtractor.release();
   }

   @Override
   public void onUpstreamFormatChanged(Format var1) {
      this.handler.post(this.maybeFinishPrepareRunnable);
   }

   @Override
   public void prepare(MediaPeriod.Callback var1, long var2) {
      this.callback = var1;
      this.loadCondition.open();
      this.startLoading();
   }

   int readData(int var1, FormatHolder var2, DecoderInputBuffer var3, int var4) {
      if (this.suppressRead()) {
         return -3;
      } else {
         this.maybeNotifyDownstreamFormat(var1);
         var4 = this.sampleQueues[var1].read(var2, var3, var4, this.loadingFinished);
         if (var4 == -3) {
            this.maybeStartDeferredRetry(var1);
         }

         return var4;
      }
   }

   @Override
   public long readDiscontinuity() {
      if (!this.notifyDiscontinuity || !this.loadingFinished && this.getExtractedSamplesCount() <= this.extractedSamplesCountAtStartOfLoad) {
         return -9223372036854775807L;
      } else {
         this.notifyDiscontinuity = false;
         return this.lastSeekPositionUs;
      }
   }

   @Override
   public void reevaluateBuffer(long var1) {
   }

   public void release() {
      if (this.prepared) {
         SampleQueue[] var3 = this.sampleQueues;
         int var2 = var3.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var3[var1].preRelease();
         }
      }

      this.loader.release(this);
      this.handler.removeCallbacksAndMessages(null);
      this.callback = null;
      this.released = true;
   }

   @Override
   public void seekMap(SeekMap var1) {
      this.handler.post(new ProgressiveMediaPeriod$$ExternalSyntheticLambda2(this, var1));
   }

   @Override
   public long seekToUs(long var1) {
      this.assertPrepared();
      boolean[] var6 = this.trackState.trackIsAudioVideoFlags;
      if (!this.seekMap.isSeekable()) {
         var1 = 0L;
      }

      int var3 = 0;
      byte var4 = 0;
      this.notifyDiscontinuity = false;
      this.lastSeekPositionUs = var1;
      if (this.isPendingReset()) {
         this.pendingResetPositionUs = var1;
         return var1;
      } else if (this.dataType != 7 && this.seekInsideBufferUs(var6, var1)) {
         return var1;
      } else {
         this.pendingDeferredRetry = false;
         this.pendingResetPositionUs = var1;
         this.loadingFinished = false;
         if (this.loader.isLoading()) {
            SampleQueue[] var9 = this.sampleQueues;
            int var5 = var9.length;

            for (int var7 = var4; var7 < var5; var7++) {
               var9[var7].discardToEnd();
            }

            this.loader.cancelLoading();
         } else {
            this.loader.clearFatalError();
            SampleQueue[] var10 = this.sampleQueues;

            for (int var8 = var10.length; var3 < var8; var3++) {
               var10[var3].reset();
            }
         }

         return var1;
      }
   }

   @Override
   public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
      this.assertPrepared();
      TrackGroupArray var18 = this.trackState.tracks;
      boolean[] var17 = this.trackState.trackEnabledStates;
      int var8 = this.enabledTrackCount;
      byte var10 = 0;
      byte var12 = 0;
      byte var11 = 0;

      for (int var7 = 0; var7 < var1.length; var7++) {
         if (var3[var7] != null && (var1[var7] == null || !var2[var7])) {
            int var9 = ((ProgressiveMediaPeriod.SampleStreamImpl)var3[var7]).track;
            Assertions.checkState(var17[var9]);
            this.enabledTrackCount--;
            var17[var9] = false;
            var3[var7] = null;
         }
      }

      boolean var24;
      if (this.seenFirstTrackSelection ? var8 != 0 : var5 == 0L) {
         var24 = 0;
      } else {
         var24 = 1;
      }

      var8 = 0;
      boolean var32 = (boolean)var24;

      while (var8 < var1.length) {
         var24 = var32;
         if (var3[var8] == null) {
            var24 = var32;
            if (var1[var8] != null) {
               ExoTrackSelection var21 = var1[var8];
               boolean var16;
               if (var21.length() == 1) {
                  var16 = true;
               } else {
                  var16 = false;
               }

               Assertions.checkState(var16);
               if (var21.getIndexInTrackGroup(0) == 0) {
                  var16 = true;
               } else {
                  var16 = false;
               }

               Assertions.checkState(var16);
               int var13 = var18.indexOf(var21.getTrackGroup());
               Assertions.checkState(var17[var13] ^ true);
               this.enabledTrackCount++;
               var17[var13] = true;
               var3[var8] = new ProgressiveMediaPeriod.SampleStreamImpl(this, var13);
               var4[var8] = true;
               var24 = var32;
               if (!var32) {
                  SampleQueue var22 = this.sampleQueues[var13];
                  if (!var22.seekTo(var5, true) && var22.getReadIndex() != 0) {
                     var24 = (boolean)1;
                  } else {
                     var24 = (boolean)0;
                  }
               }
            }
         }

         var8++;
         var32 = var24;
      }

      long var14;
      if (this.enabledTrackCount == 0) {
         this.pendingDeferredRetry = false;
         this.notifyDiscontinuity = false;
         if (this.loader.isLoading()) {
            SampleQueue[] var19 = this.sampleQueues;
            var8 = var19.length;

            for (int var26 = var11; var26 < var8; var26++) {
               var19[var26].discardToEnd();
            }

            this.loader.cancelLoading();
            var14 = var5;
         } else {
            SampleQueue[] var20 = this.sampleQueues;
            var8 = var20.length;
            var24 = var10;

            while (true) {
               var14 = var5;
               if (var24 >= var8) {
                  break;
               }

               var20[var24].reset();
               var24++;
            }
         }
      } else {
         var14 = var5;
         if (var32) {
            var5 = this.seekToUs(var5);
            var24 = var12;

            while (true) {
               var14 = var5;
               if (var24 >= var3.length) {
                  break;
               }

               if (var3[var24] != null) {
                  var4[var24] = true;
               }

               var24++;
            }
         }
      }

      this.seenFirstTrackSelection = true;
      return var14;
   }

   int skipData(int var1, long var2) {
      if (this.suppressRead()) {
         return 0;
      } else {
         this.maybeNotifyDownstreamFormat(var1);
         SampleQueue var5 = this.sampleQueues[var1];
         int var4 = var5.getSkipCount(var2, this.loadingFinished);
         var5.skip(var4);
         if (var4 == 0) {
            this.maybeStartDeferredRetry(var1);
         }

         return var4;
      }
   }

   @Override
   public TrackOutput track(int var1, int var2) {
      return this.prepareTrackOutput(new ProgressiveMediaPeriod.TrackId(var1, false));
   }

   final class ExtractingLoadable implements Loader$Loadable, IcyDataSource.Listener {
      private final StatsDataSource dataSource;
      private DataSpec dataSpec;
      private final ExtractorOutput extractorOutput;
      private TrackOutput icyTrackOutput;
      private long length;
      private volatile boolean loadCanceled;
      private final ConditionVariable loadCondition;
      private final long loadTaskId;
      private boolean pendingExtractorSeek;
      private final PositionHolder positionHolder;
      private final ProgressiveMediaExtractor progressiveMediaExtractor;
      private long seekTimeUs;
      private boolean seenIcyMetadata;
      final ProgressiveMediaPeriod this$0;
      private final Uri uri;

      public ExtractingLoadable(
         ProgressiveMediaPeriod var1, Uri var2, DataSource var3, ProgressiveMediaExtractor var4, ExtractorOutput var5, ConditionVariable var6
      ) {
         this.this$0 = var1;
         this.uri = var2;
         this.dataSource = new StatsDataSource(var3);
         this.progressiveMediaExtractor = var4;
         this.extractorOutput = var5;
         this.loadCondition = var6;
         this.positionHolder = new PositionHolder();
         this.pendingExtractorSeek = true;
         this.length = -1L;
         this.loadTaskId = LoadEventInfo.getNewId();
         this.dataSpec = this.buildDataSpec(0L);
      }

      private DataSpec buildDataSpec(long var1) {
         return new Builder()
            .setUri(this.uri)
            .setPosition(var1)
            .setKey(this.this$0.customCacheKey)
            .setFlags(6)
            .setHttpRequestHeaders(ProgressiveMediaPeriod.ICY_METADATA_HEADERS)
            .build();
      }

      private void setLoadPosition(long var1, long var3) {
         this.positionHolder.position = var1;
         this.seekTimeUs = var3;
         this.pendingExtractorSeek = true;
         this.seenIcyMetadata = false;
      }

      @Override
      public void cancelLoad() {
         this.loadCanceled = true;
      }

      @Override
      public void load() throws IOException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: bipush 0
         // 001: istore 1
         // 002: iload 1
         // 003: ifne 249
         // 006: aload 0
         // 007: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.loadCanceled Z
         // 00a: ifne 249
         // 00d: iload 1
         // 00e: istore 2
         // 00f: aload 0
         // 010: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.positionHolder Lcom/google/android/exoplayer2/extractor/PositionHolder;
         // 013: getfield com/google/android/exoplayer2/extractor/PositionHolder.position J
         // 016: lstore 4
         // 018: iload 1
         // 019: istore 2
         // 01a: aload 0
         // 01b: lload 4
         // 01d: invokespecial com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.buildDataSpec (J)Lcom/google/android/exoplayer2/upstream/DataSpec;
         // 020: astore 11
         // 022: iload 1
         // 023: istore 2
         // 024: aload 0
         // 025: aload 11
         // 027: putfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.dataSpec Lcom/google/android/exoplayer2/upstream/DataSpec;
         // 02a: iload 1
         // 02b: istore 2
         // 02c: aload 0
         // 02d: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.dataSource Lcom/google/android/exoplayer2/upstream/StatsDataSource;
         // 030: aload 11
         // 032: invokevirtual com/google/android/exoplayer2/upstream/StatsDataSource.open (Lcom/google/android/exoplayer2/upstream/DataSpec;)J
         // 035: lstore 6
         // 037: iload 1
         // 038: istore 2
         // 039: aload 0
         // 03a: lload 6
         // 03c: putfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.length J
         // 03f: lload 6
         // 041: ldc2_w -1
         // 044: lcmp
         // 045: ifeq 053
         // 048: iload 1
         // 049: istore 2
         // 04a: aload 0
         // 04b: lload 6
         // 04d: lload 4
         // 04f: ladd
         // 050: putfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.length J
         // 053: iload 1
         // 054: istore 2
         // 055: aload 0
         // 056: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.this$0 Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;
         // 059: aload 0
         // 05a: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.dataSource Lcom/google/android/exoplayer2/upstream/StatsDataSource;
         // 05d: invokevirtual com/google/android/exoplayer2/upstream/StatsDataSource.getResponseHeaders ()Ljava/util/Map;
         // 060: invokestatic com/google/android/exoplayer2/metadata/icy/IcyHeaders.parse (Ljava/util/Map;)Lcom/google/android/exoplayer2/metadata/icy/IcyHeaders;
         // 063: invokestatic com/google/android/exoplayer2/source/ProgressiveMediaPeriod.access$702 (Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;Lcom/google/android/exoplayer2/metadata/icy/IcyHeaders;)Lcom/google/android/exoplayer2/metadata/icy/IcyHeaders;
         // 066: pop
         // 067: iload 1
         // 068: istore 2
         // 069: aload 0
         // 06a: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.dataSource Lcom/google/android/exoplayer2/upstream/StatsDataSource;
         // 06d: astore 12
         // 06f: aload 12
         // 071: astore 11
         // 073: iload 1
         // 074: istore 2
         // 075: aload 0
         // 076: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.this$0 Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;
         // 079: invokestatic com/google/android/exoplayer2/source/ProgressiveMediaPeriod.access$700 (Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;)Lcom/google/android/exoplayer2/metadata/icy/IcyHeaders;
         // 07c: ifnull 0cf
         // 07f: aload 12
         // 081: astore 11
         // 083: iload 1
         // 084: istore 2
         // 085: aload 0
         // 086: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.this$0 Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;
         // 089: invokestatic com/google/android/exoplayer2/source/ProgressiveMediaPeriod.access$700 (Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;)Lcom/google/android/exoplayer2/metadata/icy/IcyHeaders;
         // 08c: getfield com/google/android/exoplayer2/metadata/icy/IcyHeaders.metadataInterval I
         // 08f: bipush -1
         // 090: if_icmpeq 0cf
         // 093: iload 1
         // 094: istore 2
         // 095: new com/google/android/exoplayer2/source/IcyDataSource
         // 098: astore 11
         // 09a: iload 1
         // 09b: istore 2
         // 09c: aload 11
         // 09e: aload 0
         // 09f: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.dataSource Lcom/google/android/exoplayer2/upstream/StatsDataSource;
         // 0a2: aload 0
         // 0a3: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.this$0 Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;
         // 0a6: invokestatic com/google/android/exoplayer2/source/ProgressiveMediaPeriod.access$700 (Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;)Lcom/google/android/exoplayer2/metadata/icy/IcyHeaders;
         // 0a9: getfield com/google/android/exoplayer2/metadata/icy/IcyHeaders.metadataInterval I
         // 0ac: aload 0
         // 0ad: invokespecial com/google/android/exoplayer2/source/IcyDataSource.<init> (Lcom/google/android/exoplayer2/upstream/DataSource;ILcom/google/android/exoplayer2/source/IcyDataSource$Listener;)V
         // 0b0: iload 1
         // 0b1: istore 2
         // 0b2: aload 0
         // 0b3: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.this$0 Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;
         // 0b6: invokevirtual com/google/android/exoplayer2/source/ProgressiveMediaPeriod.icyTrack ()Lcom/google/android/exoplayer2/extractor/TrackOutput;
         // 0b9: astore 12
         // 0bb: iload 1
         // 0bc: istore 2
         // 0bd: aload 0
         // 0be: aload 12
         // 0c0: putfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.icyTrackOutput Lcom/google/android/exoplayer2/extractor/TrackOutput;
         // 0c3: iload 1
         // 0c4: istore 2
         // 0c5: aload 12
         // 0c7: invokestatic com/google/android/exoplayer2/source/ProgressiveMediaPeriod.access$800 ()Lcom/google/android/exoplayer2/Format;
         // 0ca: invokeinterface com/google/android/exoplayer2/extractor/TrackOutput.format (Lcom/google/android/exoplayer2/Format;)V 2
         // 0cf: iload 1
         // 0d0: istore 2
         // 0d1: aload 0
         // 0d2: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.progressiveMediaExtractor Lcom/google/android/exoplayer2/source/ProgressiveMediaExtractor;
         // 0d5: astore 13
         // 0d7: iload 1
         // 0d8: istore 2
         // 0d9: aload 0
         // 0da: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.uri Landroid/net/Uri;
         // 0dd: astore 15
         // 0df: iload 1
         // 0e0: istore 2
         // 0e1: aload 0
         // 0e2: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.dataSource Lcom/google/android/exoplayer2/upstream/StatsDataSource;
         // 0e5: invokevirtual com/google/android/exoplayer2/upstream/StatsDataSource.getResponseHeaders ()Ljava/util/Map;
         // 0e8: astore 12
         // 0ea: iload 1
         // 0eb: istore 2
         // 0ec: aload 0
         // 0ed: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.length J
         // 0f0: lstore 8
         // 0f2: iload 1
         // 0f3: istore 2
         // 0f4: aload 0
         // 0f5: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.extractorOutput Lcom/google/android/exoplayer2/extractor/ExtractorOutput;
         // 0f8: astore 14
         // 0fa: lload 4
         // 0fc: lstore 6
         // 0fe: iload 1
         // 0ff: istore 2
         // 100: aload 13
         // 102: aload 11
         // 104: aload 15
         // 106: aload 12
         // 108: lload 4
         // 10a: lload 8
         // 10c: aload 14
         // 10e: invokeinterface com/google/android/exoplayer2/source/ProgressiveMediaExtractor.init (Lcom/google/android/exoplayer2/upstream/DataReader;Landroid/net/Uri;Ljava/util/Map;JJLcom/google/android/exoplayer2/extractor/ExtractorOutput;)V 9
         // 113: iload 1
         // 114: istore 2
         // 115: aload 0
         // 116: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.this$0 Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;
         // 119: invokestatic com/google/android/exoplayer2/source/ProgressiveMediaPeriod.access$700 (Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;)Lcom/google/android/exoplayer2/metadata/icy/IcyHeaders;
         // 11c: ifnull 12a
         // 11f: iload 1
         // 120: istore 2
         // 121: aload 0
         // 122: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.progressiveMediaExtractor Lcom/google/android/exoplayer2/source/ProgressiveMediaExtractor;
         // 125: invokeinterface com/google/android/exoplayer2/source/ProgressiveMediaExtractor.disableSeekingOnMp3Streams ()V 1
         // 12a: iload 1
         // 12b: istore 3
         // 12c: lload 6
         // 12e: lstore 4
         // 130: iload 1
         // 131: istore 2
         // 132: aload 0
         // 133: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.pendingExtractorSeek Z
         // 136: ifeq 157
         // 139: iload 1
         // 13a: istore 2
         // 13b: aload 0
         // 13c: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.progressiveMediaExtractor Lcom/google/android/exoplayer2/source/ProgressiveMediaExtractor;
         // 13f: lload 6
         // 141: aload 0
         // 142: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.seekTimeUs J
         // 145: invokeinterface com/google/android/exoplayer2/source/ProgressiveMediaExtractor.seek (JJ)V 5
         // 14a: iload 1
         // 14b: istore 2
         // 14c: aload 0
         // 14d: bipush 0
         // 14e: putfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.pendingExtractorSeek Z
         // 151: lload 6
         // 153: lstore 4
         // 155: iload 1
         // 156: istore 3
         // 157: iload 3
         // 158: istore 1
         // 159: iload 1
         // 15a: ifne 1de
         // 15d: iload 1
         // 15e: istore 2
         // 15f: aload 0
         // 160: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.loadCanceled Z
         // 163: istore 10
         // 165: iload 10
         // 167: ifne 1de
         // 16a: iload 1
         // 16b: istore 2
         // 16c: aload 0
         // 16d: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.loadCondition Lcom/google/android/exoplayer2/util/ConditionVariable;
         // 170: invokevirtual com/google/android/exoplayer2/util/ConditionVariable.block ()V
         // 173: iload 1
         // 174: istore 2
         // 175: aload 0
         // 176: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.progressiveMediaExtractor Lcom/google/android/exoplayer2/source/ProgressiveMediaExtractor;
         // 179: aload 0
         // 17a: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.positionHolder Lcom/google/android/exoplayer2/extractor/PositionHolder;
         // 17d: invokeinterface com/google/android/exoplayer2/source/ProgressiveMediaExtractor.read (Lcom/google/android/exoplayer2/extractor/PositionHolder;)I 2
         // 182: istore 3
         // 183: iload 3
         // 184: istore 2
         // 185: aload 0
         // 186: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.progressiveMediaExtractor Lcom/google/android/exoplayer2/source/ProgressiveMediaExtractor;
         // 189: invokeinterface com/google/android/exoplayer2/source/ProgressiveMediaExtractor.getCurrentInputPosition ()J 1
         // 18e: lstore 6
         // 190: iload 3
         // 191: istore 1
         // 192: iload 3
         // 193: istore 2
         // 194: lload 6
         // 196: aload 0
         // 197: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.this$0 Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;
         // 19a: invokestatic com/google/android/exoplayer2/source/ProgressiveMediaPeriod.access$900 (Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;)J
         // 19d: lload 4
         // 19f: ladd
         // 1a0: lcmp
         // 1a1: ifle 159
         // 1a4: iload 3
         // 1a5: istore 2
         // 1a6: aload 0
         // 1a7: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.loadCondition Lcom/google/android/exoplayer2/util/ConditionVariable;
         // 1aa: invokevirtual com/google/android/exoplayer2/util/ConditionVariable.close ()Z
         // 1ad: pop
         // 1ae: iload 3
         // 1af: istore 2
         // 1b0: aload 0
         // 1b1: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.this$0 Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;
         // 1b4: invokestatic com/google/android/exoplayer2/source/ProgressiveMediaPeriod.access$1100 (Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;)Landroid/os/Handler;
         // 1b7: aload 0
         // 1b8: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.this$0 Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;
         // 1bb: invokestatic com/google/android/exoplayer2/source/ProgressiveMediaPeriod.access$1000 (Lcom/google/android/exoplayer2/source/ProgressiveMediaPeriod;)Ljava/lang/Runnable;
         // 1be: invokevirtual android/os/Handler.post (Ljava/lang/Runnable;)Z
         // 1c1: pop
         // 1c2: lload 6
         // 1c4: lstore 4
         // 1c6: goto 157
         // 1c9: astore 11
         // 1cb: iload 1
         // 1cc: istore 2
         // 1cd: new java/io/InterruptedIOException
         // 1d0: astore 11
         // 1d2: iload 1
         // 1d3: istore 2
         // 1d4: aload 11
         // 1d6: invokespecial java/io/InterruptedIOException.<init> ()V
         // 1d9: iload 1
         // 1da: istore 2
         // 1db: aload 11
         // 1dd: athrow
         // 1de: iload 1
         // 1df: bipush 1
         // 1e0: if_icmpne 1e8
         // 1e3: bipush 0
         // 1e4: istore 2
         // 1e5: goto 20c
         // 1e8: iload 1
         // 1e9: istore 2
         // 1ea: aload 0
         // 1eb: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.progressiveMediaExtractor Lcom/google/android/exoplayer2/source/ProgressiveMediaExtractor;
         // 1ee: invokeinterface com/google/android/exoplayer2/source/ProgressiveMediaExtractor.getCurrentInputPosition ()J 1
         // 1f3: ldc2_w -1
         // 1f6: lcmp
         // 1f7: ifeq 20c
         // 1fa: aload 0
         // 1fb: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.positionHolder Lcom/google/android/exoplayer2/extractor/PositionHolder;
         // 1fe: aload 0
         // 1ff: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.progressiveMediaExtractor Lcom/google/android/exoplayer2/source/ProgressiveMediaExtractor;
         // 202: invokeinterface com/google/android/exoplayer2/source/ProgressiveMediaExtractor.getCurrentInputPosition ()J 1
         // 207: putfield com/google/android/exoplayer2/extractor/PositionHolder.position J
         // 20a: iload 1
         // 20b: istore 2
         // 20c: aload 0
         // 20d: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.dataSource Lcom/google/android/exoplayer2/upstream/StatsDataSource;
         // 210: invokestatic com/google/android/exoplayer2/upstream/DataSourceUtil.closeQuietly (Lcom/google/android/exoplayer2/upstream/DataSource;)V
         // 213: iload 2
         // 214: istore 1
         // 215: goto 002
         // 218: astore 11
         // 21a: iload 2
         // 21b: bipush 1
         // 21c: if_icmpeq 23f
         // 21f: aload 0
         // 220: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.progressiveMediaExtractor Lcom/google/android/exoplayer2/source/ProgressiveMediaExtractor;
         // 223: invokeinterface com/google/android/exoplayer2/source/ProgressiveMediaExtractor.getCurrentInputPosition ()J 1
         // 228: ldc2_w -1
         // 22b: lcmp
         // 22c: ifeq 23f
         // 22f: aload 0
         // 230: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.positionHolder Lcom/google/android/exoplayer2/extractor/PositionHolder;
         // 233: aload 0
         // 234: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.progressiveMediaExtractor Lcom/google/android/exoplayer2/source/ProgressiveMediaExtractor;
         // 237: invokeinterface com/google/android/exoplayer2/source/ProgressiveMediaExtractor.getCurrentInputPosition ()J 1
         // 23c: putfield com/google/android/exoplayer2/extractor/PositionHolder.position J
         // 23f: aload 0
         // 240: getfield com/google/android/exoplayer2/source/ProgressiveMediaPeriod$ExtractingLoadable.dataSource Lcom/google/android/exoplayer2/upstream/StatsDataSource;
         // 243: invokestatic com/google/android/exoplayer2/upstream/DataSourceUtil.closeQuietly (Lcom/google/android/exoplayer2/upstream/DataSource;)V
         // 246: aload 11
         // 248: athrow
         // 249: return
      }

      @Override
      public void onIcyMetadata(ParsableByteArray var1) {
         long var3;
         if (!this.seenIcyMetadata) {
            var3 = this.seekTimeUs;
         } else {
            var3 = Math.max(this.this$0.getLargestQueuedTimestampUs(), this.seekTimeUs);
         }

         int var2 = var1.bytesLeft();
         TrackOutput var5 = (TrackOutput)Assertions.checkNotNull(this.icyTrackOutput);
         var5.sampleData(var1, var2);
         var5.sampleMetadata(var3, 1, var2, 0, null);
         this.seenIcyMetadata = true;
      }
   }

   interface Listener {
      void onSourceInfoRefreshed(long var1, boolean var3, boolean var4);
   }

   private final class SampleStreamImpl implements SampleStream {
      final ProgressiveMediaPeriod this$0;
      private final int track;

      public SampleStreamImpl(ProgressiveMediaPeriod var1, int var2) {
         this.this$0 = var1;
         this.track = var2;
      }

      @Override
      public boolean isReady() {
         return this.this$0.isReady(this.track);
      }

      @Override
      public void maybeThrowError() throws IOException {
         this.this$0.maybeThrowError(this.track);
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

   private static final class TrackId {
      public final int id;
      public final boolean isIcyTrack;

      public TrackId(int var1, boolean var2) {
         this.id = var1;
         this.isIcyTrack = var2;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.id != var1.id || this.isIcyTrack != var1.isIcyTrack) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.id * 31 + this.isIcyTrack;
      }
   }

   private static final class TrackState {
      public final boolean[] trackEnabledStates;
      public final boolean[] trackIsAudioVideoFlags;
      public final boolean[] trackNotifiedDownstreamFormats;
      public final TrackGroupArray tracks;

      public TrackState(TrackGroupArray var1, boolean[] var2) {
         this.tracks = var1;
         this.trackIsAudioVideoFlags = var2;
         this.trackEnabledStates = new boolean[var1.length];
         this.trackNotifiedDownstreamFormats = new boolean[var1.length];
      }
   }
}
