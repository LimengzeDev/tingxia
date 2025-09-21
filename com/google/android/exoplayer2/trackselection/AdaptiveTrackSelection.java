package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.MultimapBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AdaptiveTrackSelection extends BaseTrackSelection {
   public static final float DEFAULT_BANDWIDTH_FRACTION = 0.7F;
   public static final float DEFAULT_BUFFERED_FRACTION_TO_LIVE_EDGE_FOR_QUALITY_INCREASE = 0.75F;
   public static final int DEFAULT_MAX_DURATION_FOR_QUALITY_DECREASE_MS = 25000;
   public static final int DEFAULT_MAX_HEIGHT_TO_DISCARD = 719;
   public static final int DEFAULT_MAX_WIDTH_TO_DISCARD = 1279;
   public static final int DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS = 10000;
   public static final int DEFAULT_MIN_DURATION_TO_RETAIN_AFTER_DISCARD_MS = 25000;
   private static final long MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS = 1000L;
   private static final String TAG = "AdaptiveTrackSelection";
   private final ImmutableList<AdaptiveTrackSelection.AdaptationCheckpoint> adaptationCheckpoints;
   private final float bandwidthFraction;
   private final BandwidthMeter bandwidthMeter;
   private final float bufferedFractionToLiveEdgeForQualityIncrease;
   private final Clock clock;
   private MediaChunk lastBufferEvaluationMediaChunk;
   private long lastBufferEvaluationMs;
   private final long maxDurationForQualityDecreaseUs;
   private final int maxHeightToDiscard;
   private final int maxWidthToDiscard;
   private final long minDurationForQualityIncreaseUs;
   private final long minDurationToRetainAfterDiscardUs;
   private float playbackSpeed;
   private int reason;
   private int selectedIndex;

   protected AdaptiveTrackSelection(
      TrackGroup var1,
      int[] var2,
      int var3,
      BandwidthMeter var4,
      long var5,
      long var7,
      long var9,
      int var11,
      int var12,
      float var13,
      float var14,
      List<AdaptiveTrackSelection.AdaptationCheckpoint> var15,
      Clock var16
   ) {
      super(var1, var2, var3);
      if (var9 < var5) {
         Log.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
         var9 = var5;
      }

      this.bandwidthMeter = var4;
      this.minDurationForQualityIncreaseUs = var5 * 1000L;
      this.maxDurationForQualityDecreaseUs = var7 * 1000L;
      this.minDurationToRetainAfterDiscardUs = var9 * 1000L;
      this.maxWidthToDiscard = var11;
      this.maxHeightToDiscard = var12;
      this.bandwidthFraction = var13;
      this.bufferedFractionToLiveEdgeForQualityIncrease = var14;
      this.adaptationCheckpoints = ImmutableList.copyOf(var15);
      this.clock = var16;
      this.playbackSpeed = 1.0F;
      this.reason = 0;
      this.lastBufferEvaluationMs = -9223372036854775807L;
   }

   public AdaptiveTrackSelection(TrackGroup var1, int[] var2, BandwidthMeter var3) {
      this(var1, var2, 0, var3, 10000L, 25000L, 25000L, 1279, 719, 0.7F, 0.75F, ImmutableList.of(), Clock.DEFAULT);
   }

   private static void addCheckpoint(List<ImmutableList.Builder<AdaptiveTrackSelection.AdaptationCheckpoint>> var0, long[] var1) {
      byte var4 = 0;
      long var5 = 0L;
      int var3 = 0;

      while (true) {
         int var2 = var4;
         if (var3 >= var1.length) {
            for (; var2 < var0.size(); var2++) {
               ImmutableList.Builder var7 = (ImmutableList.Builder)var0.get(var2);
               if (var7 != null) {
                  var7.add(new AdaptiveTrackSelection.AdaptationCheckpoint(var5, var1[var2]));
               }
            }

            return;
         }

         var5 += var1[var3];
         var3++;
      }
   }

   private int determineIdealSelectedIndex(long var1, long var3) {
      var3 = this.getAllocatedBandwidth(var3);
      int var5 = 0;

      int var6;
      for (var6 = 0; var5 < this.length; var5++) {
         if (var1 == Long.MIN_VALUE || !this.isBlacklisted(var5, var1)) {
            Format var7 = this.getFormat(var5);
            if (this.canSelectFormat(var7, var7.bitrate, var3)) {
               return var5;
            }

            var6 = var5;
         }
      }

      return var6;
   }

   private static ImmutableList<ImmutableList<AdaptiveTrackSelection.AdaptationCheckpoint>> getAdaptationCheckpoints(ExoTrackSelection$Definition[] var0) {
      ArrayList var7 = new ArrayList();
      byte var2 = 0;

      for (int var1 = 0; var1 < var0.length; var1++) {
         if (var0[var1] != null && var0[var1].tracks.length > 1) {
            ImmutableList.Builder var8 = ImmutableList.builder();
            var8.add(new AdaptiveTrackSelection.AdaptationCheckpoint(0L, 0L));
            var7.add(var8);
         } else {
            var7.add(null);
         }
      }

      long[][] var9 = getSortedTrackBitrates(var0);
      int[] var18 = new int[var9.length];
      long[] var10 = new long[var9.length];

      for (int var14 = 0; var14 < var9.length; var14++) {
         long var5;
         if (var9[var14].length == 0) {
            var5 = 0L;
         } else {
            var5 = var9[var14][0];
         }

         var10[var14] = var5;
      }

      addCheckpoint(var7, var10);
      ImmutableList var11 = getSwitchOrder(var9);

      for (int var15 = 0; var15 < var11.size(); var15++) {
         int var4 = (Integer)var11.get(var15);
         int var3 = var18[var4] + 1;
         var18[var4] = var3;
         var10[var4] = var9[var4][var3];
         addCheckpoint(var7, var10);
      }

      for (int var16 = 0; var16 < var0.length; var16++) {
         if (var7.get(var16) != null) {
            var10[var16] *= 2L;
         }
      }

      addCheckpoint(var7, var10);
      ImmutableList.Builder var19 = ImmutableList.builder();

      for (int var17 = var2; var17 < var7.size(); var17++) {
         ImmutableList.Builder var12 = (ImmutableList.Builder)var7.get(var17);
         ImmutableList var13;
         if (var12 == null) {
            var13 = ImmutableList.of();
         } else {
            var13 = var12.build();
         }

         var19.add(var13);
      }

      return var19.build();
   }

   private long getAllocatedBandwidth(long var1) {
      var1 = this.getTotalAllocatableBandwidth(var1);
      if (this.adaptationCheckpoints.isEmpty()) {
         return var1;
      } else {
         int var4 = 1;

         while (var4 < this.adaptationCheckpoints.size() - 1 && this.adaptationCheckpoints.get(var4).totalBandwidth < var1) {
            var4++;
         }

         AdaptiveTrackSelection.AdaptationCheckpoint var6 = this.adaptationCheckpoints.get(var4 - 1);
         AdaptiveTrackSelection.AdaptationCheckpoint var5 = this.adaptationCheckpoints.get(var4);
         float var3 = (float)(var1 - var6.totalBandwidth) / (float)(var5.totalBandwidth - var6.totalBandwidth);
         return var6.allocatedBandwidth + (long)(var3 * (float)(var5.allocatedBandwidth - var6.allocatedBandwidth));
      }
   }

   private long getLastChunkDurationUs(List<? extends MediaChunk> var1) {
      boolean var6 = var1.isEmpty();
      long var4 = -9223372036854775807L;
      if (var6) {
         return -9223372036854775807L;
      } else {
         MediaChunk var7 = Iterables.getLast(var1);
         long var2 = var4;
         if (var7.startTimeUs != -9223372036854775807L) {
            var2 = var4;
            if (var7.endTimeUs != -9223372036854775807L) {
               var2 = var7.endTimeUs - var7.startTimeUs;
            }
         }

         return var2;
      }
   }

   private long getNextChunkDurationUs(MediaChunkIterator[] var1, List<? extends MediaChunk> var2) {
      int var3 = this.selectedIndex;
      if (var3 < var1.length && var1[var3].next()) {
         MediaChunkIterator var6 = var1[this.selectedIndex];
         return var6.getChunkEndTimeUs() - var6.getChunkStartTimeUs();
      } else {
         for (MediaChunkIterator var5 : var1) {
            if (var5.next()) {
               return var5.getChunkEndTimeUs() - var5.getChunkStartTimeUs();
            }
         }

         return this.getLastChunkDurationUs(var2);
      }
   }

   private static long[][] getSortedTrackBitrates(ExoTrackSelection$Definition[] var0) {
      long[][] var3 = new long[var0.length][];

      for (int var1 = 0; var1 < var0.length; var1++) {
         ExoTrackSelection$Definition var4 = var0[var1];
         if (var4 == null) {
            var3[var1] = new long[0];
         } else {
            var3[var1] = new long[var4.tracks.length];

            for (int var2 = 0; var2 < var4.tracks.length; var2++) {
               var3[var1][var2] = (long)var4.group.getFormat(var4.tracks[var2]).bitrate;
            }

            Arrays.sort(var3[var1]);
         }
      }

      return var3;
   }

   private static ImmutableList<Integer> getSwitchOrder(long[][] var0) {
      ListMultimap var12 = MultimapBuilder.treeKeys().arrayListValues().build();

      for (int var7 = 0; var7 < var0.length; var7++) {
         if (var0[var7].length > 1) {
            int var9 = var0[var7].length;
            double[] var11 = new double[var9];
            int var8 = 0;

            while (true) {
               int var10 = var0[var7].length;
               double var1 = 0.0;
               if (var8 >= var10) {
                  var9--;
                  double var3 = var11[var9] - var11[0];
                  var8 = 0;

                  while (var8 < var9) {
                     double var5 = var11[var8];
                     var1 = var11[++var8];
                     if (var3 == 0.0) {
                        var1 = 1.0;
                     } else {
                        var1 = ((var5 + var1) * 0.5 - var11[0]) / var3;
                     }

                     var12.put(var1, var7);
                  }
                  break;
               }

               if (var0[var7][var8] != -1L) {
                  var1 = Math.log((double)var0[var7][var8]);
               }

               var11[var8] = var1;
               var8++;
            }
         }
      }

      return ImmutableList.copyOf(var12.values());
   }

   private long getTotalAllocatableBandwidth(long var1) {
      long var5 = (long)((float)this.bandwidthMeter.getBitrateEstimate() * this.bandwidthFraction);
      long var7 = this.bandwidthMeter.getTimeToFirstByteEstimateUs();
      if (var7 != -9223372036854775807L && var1 != -9223372036854775807L) {
         float var4 = (float)var1;
         float var3 = Math.max(var4 / this.playbackSpeed - (float)var7, 0.0F);
         return (long)((float)var5 * var3 / var4);
      } else {
         return (long)((float)var5 / this.playbackSpeed);
      }
   }

   private long minDurationForQualityIncreaseUs(long var1, long var3) {
      if (var1 == -9223372036854775807L) {
         return this.minDurationForQualityIncreaseUs;
      } else {
         long var5 = var1;
         if (var3 != -9223372036854775807L) {
            var5 = var1 - var3;
         }

         return Math.min((long)((float)var5 * this.bufferedFractionToLiveEdgeForQualityIncrease), this.minDurationForQualityIncreaseUs);
      }
   }

   protected boolean canSelectFormat(Format var1, int var2, long var3) {
      boolean var5;
      if ((long)var2 <= var3) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public void disable() {
      this.lastBufferEvaluationMediaChunk = null;
   }

   public void enable() {
      this.lastBufferEvaluationMs = -9223372036854775807L;
      this.lastBufferEvaluationMediaChunk = null;
   }

   public int evaluateQueueSize(long var1, List<? extends MediaChunk> var3) {
      long var9 = this.clock.elapsedRealtime();
      if (!this.shouldEvaluateQueueSize(var9, var3)) {
         return var3.size();
      } else {
         this.lastBufferEvaluationMs = var9;
         MediaChunk var13;
         if (var3.isEmpty()) {
            var13 = null;
         } else {
            var13 = Iterables.getLast(var3);
         }

         this.lastBufferEvaluationMediaChunk = var13;
         boolean var6 = var3.isEmpty();
         int var4 = 0;
         if (var6) {
            return 0;
         } else {
            int var5 = var3.size();
            long var7 = Util.getPlayoutDurationForMediaDuration(((MediaChunk)var3.get(var5 - 1)).startTimeUs - var1, this.playbackSpeed);
            long var11 = this.getMinDurationToRetainAfterDiscardUs();
            if (var7 < var11) {
               return var5;
            } else {
               for (Format var16 = this.getFormat(this.determineIdealSelectedIndex(var9, this.getLastChunkDurationUs(var3))); var4 < var5; var4++) {
                  MediaChunk var14 = (MediaChunk)var3.get(var4);
                  Format var15 = var14.trackFormat;
                  if (Util.getPlayoutDurationForMediaDuration(var14.startTimeUs - var1, this.playbackSpeed) >= var11
                     && var15.bitrate < var16.bitrate
                     && var15.height != -1
                     && var15.height <= this.maxHeightToDiscard
                     && var15.width != -1
                     && var15.width <= this.maxWidthToDiscard
                     && var15.height < var16.height) {
                     return var4;
                  }
               }

               return var5;
            }
         }
      }
   }

   protected long getMinDurationToRetainAfterDiscardUs() {
      return this.minDurationToRetainAfterDiscardUs;
   }

   public int getSelectedIndex() {
      return this.selectedIndex;
   }

   public Object getSelectionData() {
      return null;
   }

   public int getSelectionReason() {
      return this.reason;
   }

   public void onPlaybackSpeed(float var1) {
      this.playbackSpeed = var1;
   }

   protected boolean shouldEvaluateQueueSize(long var1, List<? extends MediaChunk> var3) {
      long var4 = this.lastBufferEvaluationMs;
      boolean var6;
      if (var4 == -9223372036854775807L
         || var1 - var4 >= 1000L
         || !var3.isEmpty() && !((MediaChunk)Iterables.getLast(var3)).equals(this.lastBufferEvaluationMediaChunk)) {
         var6 = true;
      } else {
         var6 = false;
      }

      return var6;
   }

   public void updateSelectedTrack(long var1, long var3, long var5, List<? extends MediaChunk> var7, MediaChunkIterator[] var8) {
      long var13 = this.clock.elapsedRealtime();
      var1 = this.getNextChunkDurationUs(var8, var7);
      int var10 = this.reason;
      if (var10 == 0) {
         this.reason = 1;
         this.selectedIndex = this.determineIdealSelectedIndex(var13, var1);
      } else {
         int var9 = this.selectedIndex;
         int var11;
         if (var7.isEmpty()) {
            var11 = -1;
         } else {
            var11 = this.indexOf(Iterables.getLast(var7).trackFormat);
         }

         if (var11 != -1) {
            var10 = Iterables.getLast(var7).trackSelectionReason;
            var9 = var11;
         }

         int var12 = this.determineIdealSelectedIndex(var13, var1);
         var11 = var12;
         label36:
         if (!this.isBlacklisted(var9, var13)) {
            Format var17 = this.getFormat(var9);
            Format var18 = this.getFormat(var12);
            var1 = this.minDurationForQualityIncreaseUs(var5, var1);
            if (var18.bitrate <= var17.bitrate || var3 >= var1) {
               var11 = var12;
               if (var18.bitrate >= var17.bitrate) {
                  break label36;
               }

               var11 = var12;
               if (var3 < this.maxDurationForQualityDecreaseUs) {
                  break label36;
               }
            }

            var11 = var9;
         }

         if (var11 != var9) {
            var10 = 3;
         }

         this.reason = var10;
         this.selectedIndex = var11;
      }
   }

   public static final class AdaptationCheckpoint {
      public final long allocatedBandwidth;
      public final long totalBandwidth;

      public AdaptationCheckpoint(long var1, long var3) {
         this.totalBandwidth = var1;
         this.allocatedBandwidth = var3;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof AdaptiveTrackSelection.AdaptationCheckpoint)) {
            return false;
         } else {
            var1 = var1;
            if (this.totalBandwidth != var1.totalBandwidth || this.allocatedBandwidth != var1.allocatedBandwidth) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         return (int)this.totalBandwidth * 31 + (int)this.allocatedBandwidth;
      }
   }

   public static class Factory implements com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory {
      private final float bandwidthFraction;
      private final float bufferedFractionToLiveEdgeForQualityIncrease;
      private final Clock clock;
      private final int maxDurationForQualityDecreaseMs;
      private final int maxHeightToDiscard;
      private final int maxWidthToDiscard;
      private final int minDurationForQualityIncreaseMs;
      private final int minDurationToRetainAfterDiscardMs;

      public Factory() {
         this(10000, 25000, 25000, 0.7F);
      }

      public Factory(int var1, int var2, int var3, float var4) {
         this(var1, var2, var3, 1279, 719, var4, 0.75F, Clock.DEFAULT);
      }

      public Factory(int var1, int var2, int var3, float var4, float var5, Clock var6) {
         this(var1, var2, var3, 1279, 719, var4, var5, var6);
      }

      public Factory(int var1, int var2, int var3, int var4, int var5, float var6) {
         this(var1, var2, var3, var4, var5, var6, 0.75F, Clock.DEFAULT);
      }

      public Factory(int var1, int var2, int var3, int var4, int var5, float var6, float var7, Clock var8) {
         this.minDurationForQualityIncreaseMs = var1;
         this.maxDurationForQualityDecreaseMs = var2;
         this.minDurationToRetainAfterDiscardMs = var3;
         this.maxWidthToDiscard = var4;
         this.maxHeightToDiscard = var5;
         this.bandwidthFraction = var6;
         this.bufferedFractionToLiveEdgeForQualityIncrease = var7;
         this.clock = var8;
      }

      protected AdaptiveTrackSelection createAdaptiveTrackSelection(
         TrackGroup var1, int[] var2, int var3, BandwidthMeter var4, ImmutableList<AdaptiveTrackSelection.AdaptationCheckpoint> var5
      ) {
         return new AdaptiveTrackSelection(
            var1,
            var2,
            var3,
            var4,
            (long)this.minDurationForQualityIncreaseMs,
            (long)this.maxDurationForQualityDecreaseMs,
            (long)this.minDurationToRetainAfterDiscardMs,
            this.maxWidthToDiscard,
            this.maxHeightToDiscard,
            this.bandwidthFraction,
            this.bufferedFractionToLiveEdgeForQualityIncrease,
            var5,
            this.clock
         );
      }

      public final ExoTrackSelection[] createTrackSelections(ExoTrackSelection$Definition[] var1, BandwidthMeter var2, MediaPeriodId var3, Timeline var4) {
         ImmutableList var9 = AdaptiveTrackSelection.getAdaptationCheckpoints(var1);
         ExoTrackSelection[] var6 = new ExoTrackSelection[var1.length];

         for (int var5 = 0; var5 < var1.length; var5++) {
            ExoTrackSelection$Definition var7 = var1[var5];
            if (var7 != null && var7.tracks.length != 0) {
               Object var8;
               if (var7.tracks.length == 1) {
                  var8 = new FixedTrackSelection(var7.group, var7.tracks[0], var7.type);
               } else {
                  var8 = this.createAdaptiveTrackSelection(
                     var7.group, var7.tracks, var7.type, var2, (ImmutableList<AdaptiveTrackSelection.AdaptationCheckpoint>)var9.get(var5)
                  );
               }

               var6[var5] = (ExoTrackSelection)var8;
            }
         }

         return var6;
      }
   }
}
