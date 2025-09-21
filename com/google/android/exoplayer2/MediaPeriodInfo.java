package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

final class MediaPeriodInfo {
   public final long durationUs;
   public final long endPositionUs;
   public final MediaSource.MediaPeriodId id;
   public final boolean isFinal;
   public final boolean isFollowedByTransitionToSameStream;
   public final boolean isLastInTimelinePeriod;
   public final boolean isLastInTimelineWindow;
   public final long requestedContentPositionUs;
   public final long startPositionUs;

   MediaPeriodInfo(MediaSource.MediaPeriodId var1, long var2, long var4, long var6, long var8, boolean var10, boolean var11, boolean var12, boolean var13) {
      boolean var15 = false;
      boolean var14;
      if (var13 && !var11) {
         var14 = false;
      } else {
         var14 = true;
      }

      Assertions.checkArgument(var14);
      if (var12 && !var11) {
         var14 = false;
      } else {
         var14 = true;
      }

      label27: {
         Assertions.checkArgument(var14);
         if (var10) {
            var14 = var15;
            if (var11) {
               break label27;
            }

            var14 = var15;
            if (var12) {
               break label27;
            }

            var14 = var15;
            if (var13) {
               break label27;
            }
         }

         var14 = true;
      }

      Assertions.checkArgument(var14);
      this.id = var1;
      this.startPositionUs = var2;
      this.requestedContentPositionUs = var4;
      this.endPositionUs = var6;
      this.durationUs = var8;
      this.isFollowedByTransitionToSameStream = var10;
      this.isLastInTimelinePeriod = var11;
      this.isLastInTimelineWindow = var12;
      this.isFinal = var13;
   }

   public MediaPeriodInfo copyWithRequestedContentPositionUs(long var1) {
      MediaPeriodInfo var3;
      if (var1 == this.requestedContentPositionUs) {
         var3 = this;
      } else {
         var3 = new MediaPeriodInfo(
            this.id,
            this.startPositionUs,
            var1,
            this.endPositionUs,
            this.durationUs,
            this.isFollowedByTransitionToSameStream,
            this.isLastInTimelinePeriod,
            this.isLastInTimelineWindow,
            this.isFinal
         );
      }

      return var3;
   }

   public MediaPeriodInfo copyWithStartPositionUs(long var1) {
      MediaPeriodInfo var3;
      if (var1 == this.startPositionUs) {
         var3 = this;
      } else {
         var3 = new MediaPeriodInfo(
            this.id,
            var1,
            this.requestedContentPositionUs,
            this.endPositionUs,
            this.durationUs,
            this.isFollowedByTransitionToSameStream,
            this.isLastInTimelinePeriod,
            this.isLastInTimelineWindow,
            this.isFinal
         );
      }

      return var3;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.startPositionUs != var1.startPositionUs
            || this.requestedContentPositionUs != var1.requestedContentPositionUs
            || this.endPositionUs != var1.endPositionUs
            || this.durationUs != var1.durationUs
            || this.isFollowedByTransitionToSameStream != var1.isFollowedByTransitionToSameStream
            || this.isLastInTimelinePeriod != var1.isLastInTimelinePeriod
            || this.isLastInTimelineWindow != var1.isLastInTimelineWindow
            || this.isFinal != var1.isFinal
            || !Util.areEqual(this.id, var1.id)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (
               (
                        (
                                 (
                                          (
                                                   (((527 + this.id.hashCode()) * 31 + (int)this.startPositionUs) * 31 + (int)this.requestedContentPositionUs)
                                                         * 31
                                                      + (int)this.endPositionUs
                                                )
                                                * 31
                                             + (int)this.durationUs
                                       )
                                       * 31
                                    + this.isFollowedByTransitionToSameStream
                              )
                              * 31
                           + this.isLastInTimelinePeriod
                     )
                     * 31
                  + this.isLastInTimelineWindow
            )
            * 31
         + this.isFinal;
   }
}
