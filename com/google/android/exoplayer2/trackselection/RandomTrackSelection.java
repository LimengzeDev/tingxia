package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import java.util.List;
import java.util.Random;

public final class RandomTrackSelection extends BaseTrackSelection {
   private final Random random;
   private int selectedIndex;

   public RandomTrackSelection(TrackGroup var1, int[] var2, int var3, Random var4) {
      super(var1, var2, var3);
      this.random = var4;
      this.selectedIndex = var4.nextInt(this.length);
   }

   public int getSelectedIndex() {
      return this.selectedIndex;
   }

   public Object getSelectionData() {
      return null;
   }

   public int getSelectionReason() {
      return 3;
   }

   public void updateSelectedTrack(long var1, long var3, long var5, List<? extends MediaChunk> var7, MediaChunkIterator[] var8) {
      var1 = SystemClock.elapsedRealtime();
      byte var12 = 0;
      int var9 = 0;
      int var10 = 0;

      while (var9 < this.length) {
         int var11 = var10;
         if (!this.isBlacklisted(var9, var1)) {
            var11 = var10 + 1;
         }

         var9++;
         var10 = var11;
      }

      this.selectedIndex = this.random.nextInt(var10);
      if (var10 != this.length) {
         var10 = 0;
         var9 = var12;

         while (var9 < this.length) {
            int var16 = var10;
            if (!this.isBlacklisted(var9, var1)) {
               if (this.selectedIndex == var10) {
                  this.selectedIndex = var9;
                  return;
               }

               var16 = var10 + 1;
            }

            var9++;
            var10 = var16;
         }
      }
   }

   public static final class Factory implements com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory {
      private final Random random;

      public Factory() {
         this.random = new Random();
      }

      public Factory(int var1) {
         this.random = new Random((long)var1);
      }

      public ExoTrackSelection[] createTrackSelections(ExoTrackSelection$Definition[] var1, BandwidthMeter var2, MediaPeriodId var3, Timeline var4) {
         return TrackSelectionUtil.createTrackSelectionsForDefinitions(var1, new RandomTrackSelection$Factory$$ExternalSyntheticLambda0(this));
      }
   }
}
