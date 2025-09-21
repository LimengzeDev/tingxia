package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.Loader$ReleaseCallback;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.upstream.Loader.LoadErrorAction;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader$Callback<Chunk>, Loader$ReleaseCallback {
   private static final String TAG = "ChunkSampleStream";
   private final SequenceableLoader.Callback<ChunkSampleStream<T>> callback;
   private BaseMediaChunk canceledMediaChunk;
   private final BaseMediaChunkOutput chunkOutput;
   private final T chunkSource;
   private final SampleQueue[] embeddedSampleQueues;
   private final Format[] embeddedTrackFormats;
   private final int[] embeddedTrackTypes;
   private final boolean[] embeddedTracksSelected;
   private long lastSeekPositionUs;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private final Loader loader;
   private Chunk loadingChunk;
   boolean loadingFinished;
   private final ArrayList<BaseMediaChunk> mediaChunks;
   private final MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcher;
   private final ChunkHolder nextChunkHolder;
   private int nextNotifyPrimaryFormatMediaChunkIndex;
   private long pendingResetPositionUs;
   private Format primaryDownstreamTrackFormat;
   private final SampleQueue primarySampleQueue;
   public final int primaryTrackType;
   private final List<BaseMediaChunk> readOnlyMediaChunks;
   private ChunkSampleStream.ReleaseCallback<T> releaseCallback;

   public ChunkSampleStream(
      int var1,
      int[] var2,
      Format[] var3,
      T var4,
      SequenceableLoader.Callback<ChunkSampleStream<T>> var5,
      Allocator var6,
      long var7,
      DrmSessionManager var9,
      DrmSessionEventListener.EventDispatcher var10,
      LoadErrorHandlingPolicy var11,
      MediaSourceEventListener.EventDispatcher var12
   ) {
      this.primaryTrackType = var1;
      int var13 = 0;
      int[] var16 = var2;
      if (var2 == null) {
         var16 = new int[0];
      }

      this.embeddedTrackTypes = var16;
      Format[] var18 = var3;
      if (var3 == null) {
         var18 = new Format[0];
      }

      this.embeddedTrackFormats = var18;
      this.chunkSource = (T)var4;
      this.callback = var5;
      this.mediaSourceEventDispatcher = var12;
      this.loadErrorHandlingPolicy = var11;
      this.loader = new Loader("ChunkSampleStream");
      this.nextChunkHolder = new ChunkHolder();
      ArrayList var19 = new ArrayList();
      this.mediaChunks = var19;
      this.readOnlyMediaChunks = Collections.unmodifiableList(var19);
      int var14 = var16.length;
      this.embeddedSampleQueues = new SampleQueue[var14];
      this.embeddedTracksSelected = new boolean[var14];
      int var15 = var14 + 1;
      int[] var21 = new int[var15];
      SampleQueue[] var20 = new SampleQueue[var15];
      SampleQueue var22 = SampleQueue.createWithDrm(var6, var9, var10);
      this.primarySampleQueue = var22;
      var21[0] = var1;
      var20[0] = var22;
      var1 = var13;

      while (var1 < var14) {
         SampleQueue var23 = SampleQueue.createWithoutDrm(var6);
         this.embeddedSampleQueues[var1] = var23;
         var13 = var1 + 1;
         var20[var13] = var23;
         var21[var13] = this.embeddedTrackTypes[var1];
         var1 = var13;
      }

      this.chunkOutput = new BaseMediaChunkOutput(var21, var20);
      this.pendingResetPositionUs = var7;
      this.lastSeekPositionUs = var7;
   }

   private void discardDownstreamMediaChunks(int var1) {
      var1 = Math.min(this.primarySampleIndexToMediaChunkIndex(var1, 0), this.nextNotifyPrimaryFormatMediaChunkIndex);
      if (var1 > 0) {
         Util.removeRange(this.mediaChunks, 0, var1);
         this.nextNotifyPrimaryFormatMediaChunkIndex -= var1;
      }
   }

   private void discardUpstream(int var1) {
      Assertions.checkState(this.loader.isLoading() ^ true);
      int var2 = this.mediaChunks.size();

      while (true) {
         if (var1 >= var2) {
            var1 = -1;
            break;
         }

         if (!this.haveReadFromMediaChunk(var1)) {
            break;
         }

         var1++;
      }

      if (var1 != -1) {
         long var3 = this.getLastMediaChunk().endTimeUs;
         BaseMediaChunk var5 = this.discardUpstreamMediaChunksFromIndex(var1);
         if (this.mediaChunks.isEmpty()) {
            this.pendingResetPositionUs = this.lastSeekPositionUs;
         }

         this.loadingFinished = false;
         this.mediaSourceEventDispatcher.upstreamDiscarded(this.primaryTrackType, var5.startTimeUs, var3);
      }
   }

   private BaseMediaChunk discardUpstreamMediaChunksFromIndex(int var1) {
      BaseMediaChunk var2 = this.mediaChunks.get(var1);
      ArrayList var3 = this.mediaChunks;
      Util.removeRange(var3, var1, var3.size());
      this.nextNotifyPrimaryFormatMediaChunkIndex = Math.max(this.nextNotifyPrimaryFormatMediaChunkIndex, this.mediaChunks.size());
      SampleQueue var5 = this.primarySampleQueue;
      var1 = 0;
      var5.discardUpstreamSamples(var2.getFirstSampleIndex(0));

      while (true) {
         SampleQueue[] var6 = this.embeddedSampleQueues;
         if (var1 >= var6.length) {
            return var2;
         }

         SampleQueue var7 = var6[var1];
         var7.discardUpstreamSamples(var2.getFirstSampleIndex(++var1));
      }
   }

   private BaseMediaChunk getLastMediaChunk() {
      ArrayList var1 = this.mediaChunks;
      return (BaseMediaChunk)var1.get(var1.size() - 1);
   }

   private boolean haveReadFromMediaChunk(int var1) {
      BaseMediaChunk var5 = this.mediaChunks.get(var1);
      if (this.primarySampleQueue.getReadIndex() > var5.getFirstSampleIndex(0)) {
         return true;
      } else {
         var1 = 0;

         int var2;
         int var3;
         do {
            SampleQueue[] var4 = this.embeddedSampleQueues;
            if (var1 >= var4.length) {
               return false;
            }

            var3 = var4[var1].getReadIndex();
            var2 = var1 + 1;
            var1 = var2;
         } while (var3 <= var5.getFirstSampleIndex(var2));

         return true;
      }
   }

   private boolean isMediaChunk(Chunk var1) {
      return var1 instanceof BaseMediaChunk;
   }

   private void maybeNotifyPrimaryTrackFormatChanged() {
      int var1 = this.primarySampleIndexToMediaChunkIndex(this.primarySampleQueue.getReadIndex(), this.nextNotifyPrimaryFormatMediaChunkIndex - 1);

      while (true) {
         int var2 = this.nextNotifyPrimaryFormatMediaChunkIndex;
         if (var2 > var1) {
            return;
         }

         this.nextNotifyPrimaryFormatMediaChunkIndex = var2 + 1;
         this.maybeNotifyPrimaryTrackFormatChanged(var2);
      }
   }

   private void maybeNotifyPrimaryTrackFormatChanged(int var1) {
      BaseMediaChunk var3 = this.mediaChunks.get(var1);
      Format var2 = var3.trackFormat;
      if (!var2.equals(this.primaryDownstreamTrackFormat)) {
         this.mediaSourceEventDispatcher
            .downstreamFormatChanged(this.primaryTrackType, var2, var3.trackSelectionReason, var3.trackSelectionData, var3.startTimeUs);
      }

      this.primaryDownstreamTrackFormat = var2;
   }

   private int primarySampleIndexToMediaChunkIndex(int var1, int var2) {
      while (true) {
         int var3 = var2 + 1;
         if (var3 < this.mediaChunks.size()) {
            var2 = var3;
            if (this.mediaChunks.get(var3).getFirstSampleIndex(0) <= var1) {
               continue;
            }

            return var3 - 1;
         }

         return this.mediaChunks.size() - 1;
      }
   }

   private void resetSampleQueues() {
      this.primarySampleQueue.reset();
      SampleQueue[] var3 = this.embeddedSampleQueues;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].reset();
      }
   }

   @Override
   public boolean continueLoading(long var1) {
      boolean var7 = this.loadingFinished;
      int var3 = 0;
      if (!var7 && !this.loader.isLoading() && !this.loader.hasFatalError()) {
         boolean var8 = this.isPendingReset();
         long var5;
         List var9;
         if (var8) {
            var9 = Collections.emptyList();
            var5 = this.pendingResetPositionUs;
         } else {
            var9 = this.readOnlyMediaChunks;
            var5 = this.getLastMediaChunk().endTimeUs;
         }

         this.chunkSource.getNextChunk(var1, var5, var9, this.nextChunkHolder);
         var7 = this.nextChunkHolder.endOfStream;
         Chunk var11 = this.nextChunkHolder.chunk;
         this.nextChunkHolder.clear();
         if (var7) {
            this.pendingResetPositionUs = -9223372036854775807L;
            this.loadingFinished = true;
            return true;
         } else if (var11 == null) {
            return false;
         } else {
            this.loadingChunk = var11;
            if (this.isMediaChunk(var11)) {
               BaseMediaChunk var10 = (BaseMediaChunk)var11;
               if (var8) {
                  var1 = var10.startTimeUs;
                  var5 = this.pendingResetPositionUs;
                  if (var1 != var5) {
                     this.primarySampleQueue.setStartTimeUs(var5);
                     SampleQueue[] var16 = this.embeddedSampleQueues;

                     for (int var4 = var16.length; var3 < var4; var3++) {
                        var16[var3].setStartTimeUs(this.pendingResetPositionUs);
                     }
                  }

                  this.pendingResetPositionUs = -9223372036854775807L;
               }

               var10.init(this.chunkOutput);
               this.mediaChunks.add(var10);
            } else if (var11 instanceof InitializationChunk) {
               ((InitializationChunk)var11).init(this.chunkOutput);
            }

            var1 = this.loader.startLoading(var11, this, this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(var11.type));
            this.mediaSourceEventDispatcher
               .loadStarted(
                  new LoadEventInfo(var11.loadTaskId, var11.dataSpec, var1),
                  var11.type,
                  this.primaryTrackType,
                  var11.trackFormat,
                  var11.trackSelectionReason,
                  var11.trackSelectionData,
                  var11.startTimeUs,
                  var11.endTimeUs
               );
            return true;
         }
      } else {
         return false;
      }
   }

   public void discardBuffer(long var1, boolean var3) {
      if (!this.isPendingReset()) {
         int var4 = this.primarySampleQueue.getFirstIndex();
         this.primarySampleQueue.discardTo(var1, var3, true);
         int var5 = this.primarySampleQueue.getFirstIndex();
         if (var5 > var4) {
            var1 = this.primarySampleQueue.getFirstTimestampUs();
            var4 = 0;

            while (true) {
               SampleQueue[] var6 = this.embeddedSampleQueues;
               if (var4 >= var6.length) {
                  break;
               }

               var6[var4].discardTo(var1, var3, this.embeddedTracksSelected[var4]);
               var4++;
            }
         }

         this.discardDownstreamMediaChunks(var5);
      }
   }

   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      return this.chunkSource.getAdjustedSeekPositionUs(var1, var3);
   }

   @Override
   public long getBufferedPositionUs() {
      if (this.loadingFinished) {
         return Long.MIN_VALUE;
      } else if (this.isPendingReset()) {
         return this.pendingResetPositionUs;
      } else {
         long var3 = this.lastSeekPositionUs;
         BaseMediaChunk var5 = this.getLastMediaChunk();
         if (!var5.isLoadCompleted()) {
            if (this.mediaChunks.size() > 1) {
               ArrayList var6 = this.mediaChunks;
               var5 = (BaseMediaChunk)var6.get(var6.size() - 2);
            } else {
               var5 = null;
            }
         }

         long var1 = var3;
         if (var5 != null) {
            var1 = Math.max(var3, var5.endTimeUs);
         }

         return Math.max(var1, this.primarySampleQueue.getLargestQueuedTimestampUs());
      }
   }

   public T getChunkSource() {
      return this.chunkSource;
   }

   @Override
   public long getNextLoadPositionUs() {
      if (this.isPendingReset()) {
         return this.pendingResetPositionUs;
      } else {
         long var1;
         if (this.loadingFinished) {
            var1 = Long.MIN_VALUE;
         } else {
            var1 = this.getLastMediaChunk().endTimeUs;
         }

         return var1;
      }
   }

   @Override
   public boolean isLoading() {
      return this.loader.isLoading();
   }

   boolean isPendingReset() {
      boolean var1;
      if (this.pendingResetPositionUs != -9223372036854775807L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isReady() {
      boolean var1;
      if (!this.isPendingReset() && this.primarySampleQueue.isReady(this.loadingFinished)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void maybeThrowError() throws IOException {
      this.loader.maybeThrowError();
      this.primarySampleQueue.maybeThrowError();
      if (!this.loader.isLoading()) {
         this.chunkSource.maybeThrowError();
      }
   }

   public void onLoadCanceled(Chunk var1, long var2, long var4, boolean var6) {
      this.loadingChunk = null;
      this.canceledMediaChunk = null;
      LoadEventInfo var7 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.mediaSourceEventDispatcher
         .loadCanceled(
            var7, var1.type, this.primaryTrackType, var1.trackFormat, var1.trackSelectionReason, var1.trackSelectionData, var1.startTimeUs, var1.endTimeUs
         );
      if (!var6) {
         if (this.isPendingReset()) {
            this.resetSampleQueues();
         } else if (this.isMediaChunk(var1)) {
            this.discardUpstreamMediaChunksFromIndex(this.mediaChunks.size() - 1);
            if (this.mediaChunks.isEmpty()) {
               this.pendingResetPositionUs = this.lastSeekPositionUs;
            }
         }

         this.callback.onContinueLoadingRequested(this);
      }
   }

   public void onLoadCompleted(Chunk var1, long var2, long var4) {
      this.loadingChunk = null;
      this.chunkSource.onChunkLoadCompleted(var1);
      LoadEventInfo var6 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.mediaSourceEventDispatcher
         .loadCompleted(
            var6, var1.type, this.primaryTrackType, var1.trackFormat, var1.trackSelectionReason, var1.trackSelectionData, var1.startTimeUs, var1.endTimeUs
         );
      this.callback.onContinueLoadingRequested(this);
   }

   public LoadErrorAction onLoadError(Chunk var1, long var2, long var4, IOException var6, int var7) {
      long var11 = var1.bytesLoaded();
      boolean var10 = this.isMediaChunk(var1);
      int var8 = this.mediaChunks.size() - 1;
      boolean var9;
      if (var11 != 0L && var10 && this.haveReadFromMediaChunk(var8)) {
         var9 = false;
      } else {
         var9 = true;
      }

      LoadErrorAction var13;
      LoadEventInfo var15;
      LoadErrorInfo var16;
      label40: {
         var15 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var11);
         var16 = new LoadErrorInfo(
            var15,
            new MediaLoadData(
               var1.type,
               this.primaryTrackType,
               var1.trackFormat,
               var1.trackSelectionReason,
               var1.trackSelectionData,
               Util.usToMs(var1.startTimeUs),
               Util.usToMs(var1.endTimeUs)
            ),
            var6,
            var7
         );
         if (this.chunkSource.onChunkLoadError(var1, var9, var16, this.loadErrorHandlingPolicy)) {
            if (var9) {
               LoadErrorAction var14 = Loader.DONT_RETRY;
               var13 = var14;
               if (var10) {
                  if (this.discardUpstreamMediaChunksFromIndex(var8) == var1) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  Assertions.checkState(var9);
                  var13 = var14;
                  if (this.mediaChunks.isEmpty()) {
                     this.pendingResetPositionUs = this.lastSeekPositionUs;
                     var13 = var14;
                  }
               }
               break label40;
            }

            Log.w("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
         }

         var13 = null;
      }

      LoadErrorAction var20 = var13;
      if (var13 == null) {
         var2 = this.loadErrorHandlingPolicy.getRetryDelayMsFor(var16);
         if (var2 != -9223372036854775807L) {
            var20 = Loader.createRetryAction(false, var2);
         } else {
            var20 = Loader.DONT_RETRY_FATAL;
         }
      }

      var9 = var20.isRetry() ^ true;
      this.mediaSourceEventDispatcher
         .loadError(
            var15,
            var1.type,
            this.primaryTrackType,
            var1.trackFormat,
            var1.trackSelectionReason,
            var1.trackSelectionData,
            var1.startTimeUs,
            var1.endTimeUs,
            var6,
            var9
         );
      if (var9) {
         this.loadingChunk = null;
         this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
         this.callback.onContinueLoadingRequested(this);
      }

      return var20;
   }

   @Override
   public void onLoaderReleased() {
      this.primarySampleQueue.release();
      SampleQueue[] var3 = this.embeddedSampleQueues;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].release();
      }

      this.chunkSource.release();
      ChunkSampleStream.ReleaseCallback var4 = this.releaseCallback;
      if (var4 != null) {
         var4.onSampleStreamReleased(this);
      }
   }

   @Override
   public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
      if (this.isPendingReset()) {
         return -3;
      } else {
         BaseMediaChunk var4 = this.canceledMediaChunk;
         if (var4 != null && var4.getFirstSampleIndex(0) <= this.primarySampleQueue.getReadIndex()) {
            return -3;
         } else {
            this.maybeNotifyPrimaryTrackFormatChanged();
            return this.primarySampleQueue.read(var1, var2, var3, this.loadingFinished);
         }
      }
   }

   @Override
   public void reevaluateBuffer(long var1) {
      if (!this.loader.hasFatalError() && !this.isPendingReset()) {
         if (this.loader.isLoading()) {
            Chunk var4 = (Chunk)Assertions.checkNotNull(this.loadingChunk);
            if (this.isMediaChunk(var4) && this.haveReadFromMediaChunk(this.mediaChunks.size() - 1)) {
               return;
            }

            if (this.chunkSource.shouldCancelLoad(var1, var4, this.readOnlyMediaChunks)) {
               this.loader.cancelLoading();
               if (this.isMediaChunk(var4)) {
                  this.canceledMediaChunk = (BaseMediaChunk)var4;
               }
            }

            return;
         }

         int var3 = this.chunkSource.getPreferredQueueSize(var1, this.readOnlyMediaChunks);
         if (var3 < this.mediaChunks.size()) {
            this.discardUpstream(var3);
         }
      }
   }

   public void release() {
      this.release(null);
   }

   public void release(ChunkSampleStream.ReleaseCallback<T> var1) {
      this.releaseCallback = var1;
      this.primarySampleQueue.preRelease();
      SampleQueue[] var4 = this.embeddedSampleQueues;
      int var3 = var4.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var4[var2].preRelease();
      }

      this.loader.release(this);
   }

   public void seekToUs(long var1) {
      this.lastSeekPositionUs = var1;
      if (this.isPendingReset()) {
         this.pendingResetPositionUs = var1;
      } else {
         Object var9 = null;
         int var5 = 0;
         int var4 = 0;
         int var3 = 0;

         BaseMediaChunk var8;
         while (true) {
            var8 = (BaseMediaChunk)var9;
            if (var3 >= this.mediaChunks.size()) {
               break;
            }

            var8 = this.mediaChunks.get(var3);
            long var18;
            int var6 = (var18 = var8.startTimeUs - var1) == 0L ? 0 : (var18 < 0L ? -1 : 1);
            if (var6 == 0 && var8.clippedStartTimeUs == -9223372036854775807L) {
               break;
            }

            if (var6 > 0) {
               var8 = (BaseMediaChunk)var9;
               break;
            }

            var3++;
         }

         boolean var7;
         if (var8 != null) {
            var7 = this.primarySampleQueue.seekTo(var8.getFirstSampleIndex(0));
         } else {
            SampleQueue var15 = this.primarySampleQueue;
            if (var1 < this.getNextLoadPositionUs()) {
               var7 = true;
            } else {
               var7 = false;
            }

            var7 = var15.seekTo(var1, var7);
         }

         if (var7) {
            this.nextNotifyPrimaryFormatMediaChunkIndex = this.primarySampleIndexToMediaChunkIndex(this.primarySampleQueue.getReadIndex(), 0);
            SampleQueue[] var16 = this.embeddedSampleQueues;
            var5 = var16.length;

            for (int var10 = var4; var10 < var5; var10++) {
               var16[var10].seekTo(var1, true);
            }
         } else {
            this.pendingResetPositionUs = var1;
            this.loadingFinished = false;
            this.mediaChunks.clear();
            this.nextNotifyPrimaryFormatMediaChunkIndex = 0;
            if (this.loader.isLoading()) {
               this.primarySampleQueue.discardToEnd();
               SampleQueue[] var17 = this.embeddedSampleQueues;
               var4 = var17.length;

               for (int var11 = var5; var11 < var4; var11++) {
                  var17[var11].discardToEnd();
               }

               this.loader.cancelLoading();
            } else {
               this.loader.clearFatalError();
               this.resetSampleQueues();
            }
         }
      }
   }

   public ChunkSampleStream<T>.EmbeddedSampleStream selectEmbeddedTrack(long var1, int var3) {
      for (int var4 = 0; var4 < this.embeddedSampleQueues.length; var4++) {
         if (this.embeddedTrackTypes[var4] == var3) {
            Assertions.checkState(this.embeddedTracksSelected[var4] ^ true);
            this.embeddedTracksSelected[var4] = true;
            this.embeddedSampleQueues[var4].seekTo(var1, true);
            return new ChunkSampleStream.EmbeddedSampleStream(this, this, (int)this.embeddedSampleQueues[var4], var4);
         }
      }

      throw new IllegalStateException();
   }

   @Override
   public int skipData(long var1) {
      if (this.isPendingReset()) {
         return 0;
      } else {
         int var4 = this.primarySampleQueue.getSkipCount(var1, this.loadingFinished);
         BaseMediaChunk var5 = this.canceledMediaChunk;
         int var3 = var4;
         if (var5 != null) {
            var3 = Math.min(var4, var5.getFirstSampleIndex(0) - this.primarySampleQueue.getReadIndex());
         }

         this.primarySampleQueue.skip(var3);
         this.maybeNotifyPrimaryTrackFormatChanged();
         return var3;
      }
   }

   public final class EmbeddedSampleStream implements SampleStream {
      private final int index;
      private boolean notifiedDownstreamFormat;
      public final ChunkSampleStream<T> parent;
      private final SampleQueue sampleQueue;
      final ChunkSampleStream this$0;

      public EmbeddedSampleStream(ChunkSampleStream<T> var1, SampleQueue var2, int var3, int var4) {
         this.this$0 = var1;
         this.parent = var2;
         this.sampleQueue = var3;
         this.index = var4;
      }

      private void maybeNotifyDownstreamFormat() {
         if (!this.notifiedDownstreamFormat) {
            this.this$0
               .mediaSourceEventDispatcher
               .downstreamFormatChanged(
                  this.this$0.embeddedTrackTypes[this.index], this.this$0.embeddedTrackFormats[this.index], 0, null, this.this$0.lastSeekPositionUs
               );
            this.notifiedDownstreamFormat = true;
         }
      }

      @Override
      public boolean isReady() {
         boolean var1;
         if (!this.this$0.isPendingReset() && this.sampleQueue.isReady(this.this$0.loadingFinished)) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public void maybeThrowError() {
      }

      @Override
      public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
         if (this.this$0.isPendingReset()) {
            return -3;
         } else if (this.this$0.canceledMediaChunk != null
            && this.this$0.canceledMediaChunk.getFirstSampleIndex(this.index + 1) <= this.sampleQueue.getReadIndex()) {
            return -3;
         } else {
            this.maybeNotifyDownstreamFormat();
            return this.sampleQueue.read(var1, var2, var3, this.this$0.loadingFinished);
         }
      }

      public void release() {
         Assertions.checkState(this.this$0.embeddedTracksSelected[this.index]);
         this.this$0.embeddedTracksSelected[this.index] = false;
      }

      @Override
      public int skipData(long var1) {
         if (this.this$0.isPendingReset()) {
            return 0;
         } else {
            int var4 = this.sampleQueue.getSkipCount(var1, this.this$0.loadingFinished);
            int var3 = var4;
            if (this.this$0.canceledMediaChunk != null) {
               var3 = Math.min(var4, this.this$0.canceledMediaChunk.getFirstSampleIndex(this.index + 1) - this.sampleQueue.getReadIndex());
            }

            this.sampleQueue.skip(var3);
            if (var3 > 0) {
               this.maybeNotifyDownstreamFormat();
            }

            return var3;
         }
      }
   }

   public interface ReleaseCallback<T extends ChunkSource> {
      void onSampleStreamReleased(ChunkSampleStream<T> var1);
   }
}
