package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

final class PlaylistTimeline extends AbstractConcatenatedTimeline {
   private final HashMap<Object, Integer> childIndexByUid;
   private final int[] firstPeriodInChildIndices;
   private final int[] firstWindowInChildIndices;
   private final int periodCount;
   private final Timeline[] timelines;
   private final Object[] uids;
   private final int windowCount;

   public PlaylistTimeline(Collection<? extends MediaSourceInfoHolder> var1, ShuffleOrder var2) {
      int var5 = 0;
      super(false, var2);
      int var3 = var1.size();
      this.firstPeriodInChildIndices = new int[var3];
      this.firstWindowInChildIndices = new int[var3];
      this.timelines = new Timeline[var3];
      this.uids = new Object[var3];
      this.childIndexByUid = new HashMap<>();
      Iterator var7 = var1.iterator();
      int var4 = 0;

      for (int var8 = 0; var7.hasNext(); var8++) {
         MediaSourceInfoHolder var6 = (MediaSourceInfoHolder)var7.next();
         this.timelines[var8] = var6.getTimeline();
         this.firstWindowInChildIndices[var8] = var5;
         this.firstPeriodInChildIndices[var8] = var4;
         var5 += this.timelines[var8].getWindowCount();
         var4 += this.timelines[var8].getPeriodCount();
         this.uids[var8] = var6.getUid();
         this.childIndexByUid.put(this.uids[var8], var8);
      }

      this.windowCount = var5;
      this.periodCount = var4;
   }

   @Override
   protected int getChildIndexByChildUid(Object var1) {
      var1 = this.childIndexByUid.get(var1);
      int var2;
      if (var1 == null) {
         var2 = -1;
      } else {
         var2 = var1;
      }

      return var2;
   }

   @Override
   protected int getChildIndexByPeriodIndex(int var1) {
      return Util.binarySearchFloor(this.firstPeriodInChildIndices, var1 + 1, false, false);
   }

   @Override
   protected int getChildIndexByWindowIndex(int var1) {
      return Util.binarySearchFloor(this.firstWindowInChildIndices, var1 + 1, false, false);
   }

   List<Timeline> getChildTimelines() {
      return Arrays.asList(this.timelines);
   }

   @Override
   protected Object getChildUidByChildIndex(int var1) {
      return this.uids[var1];
   }

   @Override
   protected int getFirstPeriodIndexByChildIndex(int var1) {
      return this.firstPeriodInChildIndices[var1];
   }

   @Override
   protected int getFirstWindowIndexByChildIndex(int var1) {
      return this.firstWindowInChildIndices[var1];
   }

   @Override
   public int getPeriodCount() {
      return this.periodCount;
   }

   @Override
   protected Timeline getTimelineByChildIndex(int var1) {
      return this.timelines[var1];
   }

   @Override
   public int getWindowCount() {
      return this.windowCount;
   }
}
