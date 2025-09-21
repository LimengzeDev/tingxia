package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.util.Assertions;

public final class SinglePeriodAdTimeline extends ForwardingTimeline {
   private final AdPlaybackState adPlaybackState;

   public SinglePeriodAdTimeline(Timeline var1, AdPlaybackState var2) {
      super(var1);
      int var3 = var1.getPeriodCount();
      boolean var5 = false;
      boolean var4;
      if (var3 == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkState(var4);
      var4 = var5;
      if (var1.getWindowCount() == 1) {
         var4 = true;
      }

      Assertions.checkState(var4);
      this.adPlaybackState = var2;
   }

   @Override
   public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
      this.timeline.getPeriod(var1, var2, var3);
      long var4;
      if (var2.durationUs == -9223372036854775807L) {
         var4 = this.adPlaybackState.contentDurationUs;
      } else {
         var4 = var2.durationUs;
      }

      var2.set(var2.id, var2.uid, var2.windowIndex, var4, var2.getPositionInWindowUs(), this.adPlaybackState, var2.isPlaceholder);
      return var2;
   }
}
