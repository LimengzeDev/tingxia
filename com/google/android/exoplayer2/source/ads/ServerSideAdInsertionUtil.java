package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaPeriodId;
import com.google.android.exoplayer2.util.Util;

public final class ServerSideAdInsertionUtil {
   private ServerSideAdInsertionUtil() {
   }

   public static AdPlaybackState addAdGroupToAdPlaybackState(AdPlaybackState var0, long var1, long var3, long... var5) {
      var1 = getMediaPeriodPositionUsForContent(var1, -1, var0);
      int var6 = var0.removedAdGroupCount;

      while (var6 < var0.adGroupCount && var0.getAdGroup(var6).timeUs != Long.MIN_VALUE && var0.getAdGroup(var6).timeUs <= var1) {
         var6++;
      }

      var0 = var0.withNewAdGroup(var6, var1)
         .withIsServerSideInserted(var6, true)
         .withAdCount(var6, var5.length)
         .withAdDurationsUs(var6, var5)
         .withContentResumeOffsetUs(var6, var3);

      for (int var7 = 0; var7 < var5.length && var5[var7] == 0L; var7++) {
         var0 = var0.withSkippedAd(var6, var7);
      }

      return correctFollowingAdGroupTimes(var0, var6, Util.sum(var5), var3);
   }

   private static AdPlaybackState correctFollowingAdGroupTimes(AdPlaybackState var0, int var1, long var2, long var4) {
      var2 = -var2;

      while (true) {
         int var6 = var1 + 1;
         if (var6 >= var0.adGroupCount) {
            return var0;
         }

         long var7 = var0.getAdGroup(var6).timeUs;
         var1 = var6;
         if (var7 != Long.MIN_VALUE) {
            var0 = var0.withAdGroupTimeUs(var6, var7 + var2 + var4);
            var1 = var6;
         }
      }
   }

   public static int getAdCountInGroup(AdPlaybackState var0, int var1) {
      AdPlaybackState.AdGroup var2 = var0.getAdGroup(var1);
      if (var2.count == -1) {
         var1 = 0;
      } else {
         var1 = var2.count;
      }

      return var1;
   }

   public static long getMediaPeriodPositionUs(long var0, MediaPeriodId var2, AdPlaybackState var3) {
      if (var2.isAd()) {
         var0 = getMediaPeriodPositionUsForAd(var0, var2.adGroupIndex, var2.adIndexInAdGroup, var3);
      } else {
         var0 = getMediaPeriodPositionUsForContent(var0, var2.nextAdGroupIndex, var3);
      }

      return var0;
   }

   public static long getMediaPeriodPositionUsForAd(long var0, int var2, int var3, AdPlaybackState var4) {
      AdPlaybackState.AdGroup var10 = var4.getAdGroup(var2);
      var0 -= var10.timeUs;
      int var5 = var4.removedAdGroupCount;

      while (true) {
         byte var6 = 0;
         byte var7 = 0;
         if (var5 >= var2) {
            long var8 = var0;
            if (var3 < getAdCountInGroup(var4, var2)) {
               var2 = var6;

               while (true) {
                  var8 = var0;
                  if (var2 >= var3) {
                     break;
                  }

                  var0 -= var10.durationsUs[var2];
                  var2++;
               }
            }

            return var8;
         }

         AdPlaybackState.AdGroup var11 = var4.getAdGroup(var5);

         for (int var14 = var7; var14 < getAdCountInGroup(var4, var5); var14++) {
            var0 -= var11.durationsUs[var14];
         }

         var0 += var11.contentResumeOffsetUs;
         var5++;
      }
   }

   public static long getMediaPeriodPositionUsForContent(long var0, int var2, AdPlaybackState var3) {
      int var4 = var2;
      if (var2 == -1) {
         var4 = var3.adGroupCount;
      }

      var2 = var3.removedAdGroupCount;

      long var6;
      for (var6 = 0L; var2 < var4; var2++) {
         AdPlaybackState.AdGroup var14 = var3.getAdGroup(var2);
         if (var14.timeUs == Long.MIN_VALUE || var14.timeUs > var0 - var6) {
            break;
         }

         for (int var5 = 0; var5 < getAdCountInGroup(var3, var2); var5++) {
            var6 += var14.durationsUs[var5];
         }

         var6 -= var14.contentResumeOffsetUs;
         long var8 = var14.timeUs;
         long var12 = var14.contentResumeOffsetUs;
         long var10 = var0 - var6;
         if (var8 + var12 > var10) {
            return Math.max(var14.timeUs, var10);
         }
      }

      return var0 - var6;
   }

   public static long getStreamPositionUs(long var0, MediaPeriodId var2, AdPlaybackState var3) {
      if (var2.isAd()) {
         var0 = getStreamPositionUsForAd(var0, var2.adGroupIndex, var2.adIndexInAdGroup, var3);
      } else {
         var0 = getStreamPositionUsForContent(var0, var2.nextAdGroupIndex, var3);
      }

      return var0;
   }

   public static long getStreamPositionUs(Player var0, AdPlaybackState var1) {
      Timeline var4 = var0.getCurrentTimeline();
      if (var4.isEmpty()) {
         return -9223372036854775807L;
      } else {
         Timeline.Period var5 = var4.getPeriod(var0.getCurrentPeriodIndex(), new Timeline.Period());
         if (!Util.areEqual(var5.getAdsId(), var1.adsId)) {
            return -9223372036854775807L;
         } else if (var0.isPlayingAd()) {
            int var2 = var0.getCurrentAdGroupIndex();
            int var3 = var0.getCurrentAdIndexInAdGroup();
            return getStreamPositionUsForAd(Util.msToUs(var0.getCurrentPosition()), var2, var3, var1);
         } else {
            return getStreamPositionUsForContent(Util.msToUs(var0.getCurrentPosition()) - var5.getPositionInWindowUs(), -1, var1);
         }
      }
   }

   public static long getStreamPositionUsForAd(long var0, int var2, int var3, AdPlaybackState var4) {
      AdPlaybackState.AdGroup var11 = var4.getAdGroup(var2);
      var0 += var11.timeUs;
      int var5 = var4.removedAdGroupCount;

      while (true) {
         byte var6 = 0;
         byte var7 = 0;
         if (var5 >= var2) {
            long var8 = var0;
            if (var3 < getAdCountInGroup(var4, var2)) {
               var2 = var6;

               while (true) {
                  var8 = var0;
                  if (var2 >= var3) {
                     break;
                  }

                  var0 += var11.durationsUs[var2];
                  var2++;
               }
            }

            return var8;
         }

         AdPlaybackState.AdGroup var10 = var4.getAdGroup(var5);

         for (int var14 = var7; var14 < getAdCountInGroup(var4, var5); var14++) {
            var0 += var10.durationsUs[var14];
         }

         var0 -= var10.contentResumeOffsetUs;
         var5++;
      }
   }

   public static long getStreamPositionUsForContent(long var0, int var2, AdPlaybackState var3) {
      int var4 = var2;
      if (var2 == -1) {
         var4 = var3.adGroupCount;
      }

      var2 = var3.removedAdGroupCount;
      long var6 = 0L;

      while (true) {
         long var8 = var6;
         if (var2 >= var4) {
            break;
         }

         AdPlaybackState.AdGroup var12 = var3.getAdGroup(var2);
         if (var12.timeUs == Long.MIN_VALUE || var12.timeUs > var0) {
            break;
         }

         long var10 = var12.timeUs;
         int var5 = 0;

         for (var6 = var6; var5 < getAdCountInGroup(var3, var2); var5++) {
            var6 += var12.durationsUs[var5];
         }

         var6 -= var12.contentResumeOffsetUs;
         if (var12.timeUs + var12.contentResumeOffsetUs > var0) {
            return Math.max(var10 + var8, var0 + var6);
         }

         var2++;
      }

      return var0 + var6;
   }
}
