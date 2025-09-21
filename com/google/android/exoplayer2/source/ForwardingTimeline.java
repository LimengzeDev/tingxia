package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Timeline;

public abstract class ForwardingTimeline extends Timeline {
   protected final Timeline timeline;

   public ForwardingTimeline(Timeline var1) {
      this.timeline = var1;
   }

   @Override
   public int getFirstWindowIndex(boolean var1) {
      return this.timeline.getFirstWindowIndex(var1);
   }

   @Override
   public int getIndexOfPeriod(Object var1) {
      return this.timeline.getIndexOfPeriod(var1);
   }

   @Override
   public int getLastWindowIndex(boolean var1) {
      return this.timeline.getLastWindowIndex(var1);
   }

   @Override
   public int getNextWindowIndex(int var1, int var2, boolean var3) {
      return this.timeline.getNextWindowIndex(var1, var2, var3);
   }

   @Override
   public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
      return this.timeline.getPeriod(var1, var2, var3);
   }

   @Override
   public int getPeriodCount() {
      return this.timeline.getPeriodCount();
   }

   @Override
   public int getPreviousWindowIndex(int var1, int var2, boolean var3) {
      return this.timeline.getPreviousWindowIndex(var1, var2, var3);
   }

   @Override
   public Object getUidOfPeriod(int var1) {
      return this.timeline.getUidOfPeriod(var1);
   }

   @Override
   public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
      return this.timeline.getWindow(var1, var2, var3);
   }

   @Override
   public int getWindowCount() {
      return this.timeline.getWindowCount();
   }
}
