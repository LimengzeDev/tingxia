package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.ClippingMediaPeriod;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;

final class MediaPeriodHolder {
   private static final String TAG = "MediaPeriodHolder";
   public boolean allRenderersInCorrectState;
   public boolean hasEnabledTracks;
   public MediaPeriodInfo info;
   private final boolean[] mayRetainStreamFlags;
   public final MediaPeriod mediaPeriod;
   private final MediaSourceList mediaSourceList;
   private MediaPeriodHolder next;
   public boolean prepared;
   private final RendererCapabilities[] rendererCapabilities;
   private long rendererPositionOffsetUs;
   public final SampleStream[] sampleStreams;
   private TrackGroupArray trackGroups;
   private final TrackSelector trackSelector;
   private TrackSelectorResult trackSelectorResult;
   public final Object uid;

   public MediaPeriodHolder(
      RendererCapabilities[] var1, long var2, TrackSelector var4, Allocator var5, MediaSourceList var6, MediaPeriodInfo var7, TrackSelectorResult var8
   ) {
      this.rendererCapabilities = var1;
      this.rendererPositionOffsetUs = var2;
      this.trackSelector = var4;
      this.mediaSourceList = var6;
      this.uid = var7.id.periodUid;
      this.info = var7;
      this.trackGroups = TrackGroupArray.EMPTY;
      this.trackSelectorResult = var8;
      this.sampleStreams = new SampleStream[var1.length];
      this.mayRetainStreamFlags = new boolean[var1.length];
      this.mediaPeriod = createMediaPeriod(var7.id, var6, var5, var7.startPositionUs, var7.endPositionUs);
   }

   private void associateNoSampleRenderersWithEmptySampleStream(SampleStream[] var1) {
      int var2 = 0;

      while (true) {
         RendererCapabilities[] var3 = this.rendererCapabilities;
         if (var2 >= var3.length) {
            return;
         }

         if (var3[var2].getTrackType() == -2 && this.trackSelectorResult.isRendererEnabled(var2)) {
            var1[var2] = new EmptySampleStream();
         }

         var2++;
      }
   }

   private static MediaPeriod createMediaPeriod(MediaSource.MediaPeriodId var0, MediaSourceList var1, Allocator var2, long var3, long var5) {
      MediaPeriod var8 = var1.createPeriod(var0, var2, var3);
      Object var7 = var8;
      if (var5 != -9223372036854775807L) {
         var7 = new ClippingMediaPeriod(var8, true, 0L, var5);
      }

      return (MediaPeriod)var7;
   }

   private void disableTrackSelectionsInResult() {
      if (this.isLoadingMediaPeriod()) {
         for (int var1 = 0; var1 < this.trackSelectorResult.length; var1++) {
            boolean var2 = this.trackSelectorResult.isRendererEnabled(var1);
            ExoTrackSelection var3 = this.trackSelectorResult.selections[var1];
            if (var2 && var3 != null) {
               var3.disable();
            }
         }
      }
   }

   private void disassociateNoSampleRenderersWithEmptySampleStream(SampleStream[] var1) {
      int var2 = 0;

      while (true) {
         RendererCapabilities[] var3 = this.rendererCapabilities;
         if (var2 >= var3.length) {
            return;
         }

         if (var3[var2].getTrackType() == -2) {
            var1[var2] = null;
         }

         var2++;
      }
   }

   private void enableTrackSelectionsInResult() {
      if (this.isLoadingMediaPeriod()) {
         for (int var1 = 0; var1 < this.trackSelectorResult.length; var1++) {
            boolean var2 = this.trackSelectorResult.isRendererEnabled(var1);
            ExoTrackSelection var3 = this.trackSelectorResult.selections[var1];
            if (var2 && var3 != null) {
               var3.enable();
            }
         }
      }
   }

   private boolean isLoadingMediaPeriod() {
      boolean var1;
      if (this.next == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static void releaseMediaPeriod(MediaSourceList var0, MediaPeriod var1) {
      try {
         if (var1 instanceof ClippingMediaPeriod) {
            var0.releasePeriod(((ClippingMediaPeriod)var1).mediaPeriod);
         } else {
            var0.releasePeriod(var1);
         }
      } catch (RuntimeException var2) {
         Log.e("MediaPeriodHolder", "Period release failed.", var2);
      }
   }

   public long applyTrackSelection(TrackSelectorResult var1, long var2, boolean var4) {
      return this.applyTrackSelection(var1, var2, var4, new boolean[this.rendererCapabilities.length]);
   }

   public long applyTrackSelection(TrackSelectorResult var1, long var2, boolean var4, boolean[] var5) {
      int var6 = 0;

      while (true) {
         int var7 = var1.length;
         boolean var8 = true;
         if (var6 >= var7) {
            this.disassociateNoSampleRenderersWithEmptySampleStream(this.sampleStreams);
            this.disableTrackSelectionsInResult();
            this.trackSelectorResult = var1;
            this.enableTrackSelectionsInResult();
            var2 = this.mediaPeriod.selectTracks(var1.selections, this.mayRetainStreamFlags, this.sampleStreams, var5, var2);
            this.associateNoSampleRenderersWithEmptySampleStream(this.sampleStreams);
            this.hasEnabledTracks = false;
            var6 = 0;

            while (true) {
               SampleStream[] var12 = this.sampleStreams;
               if (var6 >= var12.length) {
                  return var2;
               }

               if (var12[var6] != null) {
                  Assertions.checkState(var1.isRendererEnabled(var6));
                  if (this.rendererCapabilities[var6].getTrackType() != -2) {
                     this.hasEnabledTracks = true;
                  }
               } else {
                  if (var1.selections[var6] == null) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  Assertions.checkState(var4);
               }

               var6++;
            }
         }

         boolean[] var9 = this.mayRetainStreamFlags;
         if (var4 || !var1.isEquivalent(this.trackSelectorResult, var6)) {
            var8 = false;
         }

         var9[var6] = var8;
         var6++;
      }
   }

   public void continueLoading(long var1) {
      Assertions.checkState(this.isLoadingMediaPeriod());
      var1 = this.toPeriodTime(var1);
      this.mediaPeriod.continueLoading(var1);
   }

   public long getBufferedPositionUs() {
      if (!this.prepared) {
         return this.info.startPositionUs;
      } else {
         long var1;
         if (this.hasEnabledTracks) {
            var1 = this.mediaPeriod.getBufferedPositionUs();
         } else {
            var1 = Long.MIN_VALUE;
         }

         long var3 = var1;
         if (var1 == Long.MIN_VALUE) {
            var3 = this.info.durationUs;
         }

         return var3;
      }
   }

   public MediaPeriodHolder getNext() {
      return this.next;
   }

   public long getNextLoadPositionUs() {
      long var1;
      if (!this.prepared) {
         var1 = 0L;
      } else {
         var1 = this.mediaPeriod.getNextLoadPositionUs();
      }

      return var1;
   }

   public long getRendererOffset() {
      return this.rendererPositionOffsetUs;
   }

   public long getStartPositionRendererTime() {
      return this.info.startPositionUs + this.rendererPositionOffsetUs;
   }

   public TrackGroupArray getTrackGroups() {
      return this.trackGroups;
   }

   public TrackSelectorResult getTrackSelectorResult() {
      return this.trackSelectorResult;
   }

   public void handlePrepared(float var1, Timeline var2) throws ExoPlaybackException {
      this.prepared = true;
      this.trackGroups = this.mediaPeriod.getTrackGroups();
      TrackSelectorResult var7 = this.selectTracks(var1, var2);
      long var5 = this.info.startPositionUs;
      long var3 = var5;
      if (this.info.durationUs != -9223372036854775807L) {
         var3 = var5;
         if (var5 >= this.info.durationUs) {
            var3 = Math.max(0L, this.info.durationUs - 1L);
         }
      }

      var3 = this.applyTrackSelection(var7, var3, false);
      this.rendererPositionOffsetUs = this.rendererPositionOffsetUs + (this.info.startPositionUs - var3);
      this.info = this.info.copyWithStartPositionUs(var3);
   }

   public boolean isFullyBuffered() {
      boolean var1;
      if (!this.prepared || this.hasEnabledTracks && this.mediaPeriod.getBufferedPositionUs() != Long.MIN_VALUE) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public void reevaluateBuffer(long var1) {
      Assertions.checkState(this.isLoadingMediaPeriod());
      if (this.prepared) {
         this.mediaPeriod.reevaluateBuffer(this.toPeriodTime(var1));
      }
   }

   public void release() {
      this.disableTrackSelectionsInResult();
      releaseMediaPeriod(this.mediaSourceList, this.mediaPeriod);
   }

   public TrackSelectorResult selectTracks(float var1, Timeline var2) throws ExoPlaybackException {
      TrackSelectorResult var5 = this.trackSelector.selectTracks(this.rendererCapabilities, this.getTrackGroups(), this.info.id, var2);

      for (ExoTrackSelection var6 : var5.selections) {
         if (var6 != null) {
            var6.onPlaybackSpeed(var1);
         }
      }

      return var5;
   }

   public void setNext(MediaPeriodHolder var1) {
      if (var1 != this.next) {
         this.disableTrackSelectionsInResult();
         this.next = var1;
         this.enableTrackSelectionsInResult();
      }
   }

   public void setRendererOffset(long var1) {
      this.rendererPositionOffsetUs = var1;
   }

   public long toPeriodTime(long var1) {
      return var1 - this.getRendererOffset();
   }

   public long toRendererTime(long var1) {
      return var1 + this.getRendererOffset();
   }

   public void updateClipping() {
      if (this.mediaPeriod instanceof ClippingMediaPeriod) {
         long var1;
         if (this.info.endPositionUs == -9223372036854775807L) {
            var1 = Long.MIN_VALUE;
         } else {
            var1 = this.info.endPositionUs;
         }

         ((ClippingMediaPeriod)this.mediaPeriod).updateClipping(0L, var1);
      }
   }
}
