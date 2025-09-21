package com.google.android.exoplayer2.video;

import java.util.Arrays;

final class FixedFrameRateEstimator {
   public static final int CONSECUTIVE_MATCHING_FRAME_DURATIONS_FOR_SYNC = 15;
   static final long MAX_MATCHING_FRAME_DIFFERENCE_NS = 1000000L;
   private FixedFrameRateEstimator.Matcher candidateMatcher;
   private boolean candidateMatcherActive;
   private FixedFrameRateEstimator.Matcher currentMatcher = new FixedFrameRateEstimator.Matcher();
   private int framesWithoutSyncCount;
   private long lastFramePresentationTimeNs;
   private boolean switchToCandidateMatcherWhenSynced;

   public FixedFrameRateEstimator() {
      this.candidateMatcher = new FixedFrameRateEstimator.Matcher();
      this.lastFramePresentationTimeNs = -9223372036854775807L;
   }

   public long getFrameDurationNs() {
      long var1;
      if (this.isSynced()) {
         var1 = this.currentMatcher.getFrameDurationNs();
      } else {
         var1 = -9223372036854775807L;
      }

      return var1;
   }

   public float getFrameRate() {
      float var1;
      if (this.isSynced()) {
         var1 = (float)(1.0E9 / (double)this.currentMatcher.getFrameDurationNs());
      } else {
         var1 = -1.0F;
      }

      return var1;
   }

   public int getFramesWithoutSyncCount() {
      return this.framesWithoutSyncCount;
   }

   public long getMatchingFrameDurationSumNs() {
      long var1;
      if (this.isSynced()) {
         var1 = this.currentMatcher.getMatchingFrameDurationSumNs();
      } else {
         var1 = -9223372036854775807L;
      }

      return var1;
   }

   public boolean isSynced() {
      return this.currentMatcher.isSynced();
   }

   public void onNextFrame(long var1) {
      this.currentMatcher.onNextFrame(var1);
      boolean var4 = this.currentMatcher.isSynced();
      int var3 = 0;
      if (var4 && !this.switchToCandidateMatcherWhenSynced) {
         this.candidateMatcherActive = false;
      } else if (this.lastFramePresentationTimeNs != -9223372036854775807L) {
         if (!this.candidateMatcherActive || this.candidateMatcher.isLastFrameOutlier()) {
            this.candidateMatcher.reset();
            this.candidateMatcher.onNextFrame(this.lastFramePresentationTimeNs);
         }

         this.candidateMatcherActive = true;
         this.candidateMatcher.onNextFrame(var1);
      }

      if (this.candidateMatcherActive && this.candidateMatcher.isSynced()) {
         FixedFrameRateEstimator.Matcher var5 = this.currentMatcher;
         this.currentMatcher = this.candidateMatcher;
         this.candidateMatcher = var5;
         this.candidateMatcherActive = false;
         this.switchToCandidateMatcherWhenSynced = false;
      }

      this.lastFramePresentationTimeNs = var1;
      if (!this.currentMatcher.isSynced()) {
         var3 = this.framesWithoutSyncCount + 1;
      }

      this.framesWithoutSyncCount = var3;
   }

   public void reset() {
      this.currentMatcher.reset();
      this.candidateMatcher.reset();
      this.candidateMatcherActive = false;
      this.lastFramePresentationTimeNs = -9223372036854775807L;
      this.framesWithoutSyncCount = 0;
   }

   private static final class Matcher {
      private long firstFrameDurationNs;
      private long firstFramePresentationTimeNs;
      private long frameCount;
      private long lastFramePresentationTimeNs;
      private long matchingFrameCount;
      private long matchingFrameDurationSumNs;
      private int recentFrameOutlierCount;
      private final boolean[] recentFrameOutlierFlags = new boolean[15];

      public Matcher() {
      }

      private static int getRecentFrameOutlierIndex(long var0) {
         return (int)(var0 % 15L);
      }

      public long getFrameDurationNs() {
         long var3 = this.matchingFrameCount;
         long var1 = 0L;
         if (var3 != 0L) {
            var1 = this.matchingFrameDurationSumNs / var3;
         }

         return var1;
      }

      public long getMatchingFrameDurationSumNs() {
         return this.matchingFrameDurationSumNs;
      }

      public boolean isLastFrameOutlier() {
         long var1 = this.frameCount;
         return var1 == 0L ? false : this.recentFrameOutlierFlags[getRecentFrameOutlierIndex(var1 - 1L)];
      }

      public boolean isSynced() {
         boolean var1;
         if (this.frameCount > 15L && this.recentFrameOutlierCount == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onNextFrame(long var1) {
         long var6 = this.frameCount;
         if (var6 == 0L) {
            this.firstFramePresentationTimeNs = var1;
         } else if (var6 == 1L) {
            long var4 = var1 - this.firstFramePresentationTimeNs;
            this.firstFrameDurationNs = var4;
            this.matchingFrameDurationSumNs = var4;
            this.matchingFrameCount = 1L;
         } else {
            long var9 = var1 - this.lastFramePresentationTimeNs;
            int var3 = getRecentFrameOutlierIndex(var6);
            if (Math.abs(var9 - this.firstFrameDurationNs) <= 1000000L) {
               this.matchingFrameCount++;
               this.matchingFrameDurationSumNs += var9;
               boolean[] var8 = this.recentFrameOutlierFlags;
               if (var8[var3]) {
                  var8[var3] = false;
                  this.recentFrameOutlierCount--;
               }
            } else {
               boolean[] var10 = this.recentFrameOutlierFlags;
               if (!var10[var3]) {
                  var10[var3] = true;
                  this.recentFrameOutlierCount++;
               }
            }
         }

         this.frameCount++;
         this.lastFramePresentationTimeNs = var1;
      }

      public void reset() {
         this.frameCount = 0L;
         this.matchingFrameCount = 0L;
         this.matchingFrameDurationSumNs = 0L;
         this.recentFrameOutlierCount = 0;
         Arrays.fill(this.recentFrameOutlierFlags, false);
      }
   }
}
