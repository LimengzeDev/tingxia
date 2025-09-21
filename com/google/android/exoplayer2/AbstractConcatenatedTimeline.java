package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.util.Assertions;

public abstract class AbstractConcatenatedTimeline extends Timeline {
   private final int childCount;
   private final boolean isAtomic;
   private final ShuffleOrder shuffleOrder;

   public AbstractConcatenatedTimeline(boolean var1, ShuffleOrder var2) {
      this.isAtomic = var1;
      this.shuffleOrder = var2;
      this.childCount = var2.getLength();
   }

   public static Object getChildPeriodUidFromConcatenatedUid(Object var0) {
      return ((Pair)var0).second;
   }

   public static Object getChildTimelineUidFromConcatenatedUid(Object var0) {
      return ((Pair)var0).first;
   }

   public static Object getConcatenatedUid(Object var0, Object var1) {
      return Pair.create(var0, var1);
   }

   private int getNextChildIndex(int var1, boolean var2) {
      if (var2) {
         var1 = this.shuffleOrder.getNextIndex(var1);
      } else if (var1 < this.childCount - 1) {
         var1++;
      } else {
         var1 = -1;
      }

      return var1;
   }

   private int getPreviousChildIndex(int var1, boolean var2) {
      if (var2) {
         var1 = this.shuffleOrder.getPreviousIndex(var1);
      } else if (var1 > 0) {
         var1--;
      } else {
         var1 = -1;
      }

      return var1;
   }

   protected abstract int getChildIndexByChildUid(Object var1);

   protected abstract int getChildIndexByPeriodIndex(int var1);

   protected abstract int getChildIndexByWindowIndex(int var1);

   protected abstract Object getChildUidByChildIndex(int var1);

   protected abstract int getFirstPeriodIndexByChildIndex(int var1);

   @Override
   public int getFirstWindowIndex(boolean var1) {
      if (this.childCount == 0) {
         return -1;
      } else {
         boolean var4 = this.isAtomic;
         int var2 = 0;
         if (var4) {
            var1 = false;
         }

         if (var1) {
            var2 = this.shuffleOrder.getFirstIndex();
         }

         while (this.getTimelineByChildIndex(var2).isEmpty()) {
            int var3 = this.getNextChildIndex(var2, var1);
            var2 = var3;
            if (var3 == -1) {
               return -1;
            }
         }

         return this.getFirstWindowIndexByChildIndex(var2) + this.getTimelineByChildIndex(var2).getFirstWindowIndex(var1);
      }
   }

   protected abstract int getFirstWindowIndexByChildIndex(int var1);

   @Override
   public final int getIndexOfPeriod(Object var1) {
      boolean var5 = var1 instanceof Pair;
      int var2 = -1;
      if (!var5) {
         return -1;
      } else {
         Object var6 = getChildTimelineUidFromConcatenatedUid(var1);
         var1 = getChildPeriodUidFromConcatenatedUid(var1);
         int var4 = this.getChildIndexByChildUid(var6);
         if (var4 == -1) {
            return -1;
         } else {
            int var3 = this.getTimelineByChildIndex(var4).getIndexOfPeriod(var1);
            if (var3 != -1) {
               var2 = this.getFirstPeriodIndexByChildIndex(var4) + var3;
            }

            return var2;
         }
      }
   }

   @Override
   public int getLastWindowIndex(boolean var1) {
      int var2 = this.childCount;
      if (var2 == 0) {
         return -1;
      } else {
         if (this.isAtomic) {
            var1 = false;
         }

         if (var1) {
            var2 = this.shuffleOrder.getLastIndex();
         } else {
            var2--;
         }

         while (this.getTimelineByChildIndex(var2).isEmpty()) {
            int var3 = this.getPreviousChildIndex(var2, var1);
            var2 = var3;
            if (var3 == -1) {
               return -1;
            }
         }

         return this.getFirstWindowIndexByChildIndex(var2) + this.getTimelineByChildIndex(var2).getLastWindowIndex(var1);
      }
   }

   @Override
   public int getNextWindowIndex(int var1, int var2, boolean var3) {
      boolean var8 = this.isAtomic;
      byte var5 = 0;
      int var4 = var2;
      if (var8) {
         var4 = var2;
         if (var2 == 1) {
            var4 = 2;
         }

         var3 = false;
      }

      int var7 = this.getChildIndexByWindowIndex(var1);
      int var6 = this.getFirstWindowIndexByChildIndex(var7);
      Timeline var9 = this.getTimelineByChildIndex(var7);
      if (var4 == 2) {
         var2 = var5;
      } else {
         var2 = var4;
      }

      var1 = var9.getNextWindowIndex(var1 - var6, var2, var3);
      if (var1 != -1) {
         return var6 + var1;
      } else {
         var1 = this.getNextChildIndex(var7, var3);

         while (var1 != -1 && this.getTimelineByChildIndex(var1).isEmpty()) {
            var1 = this.getNextChildIndex(var1, var3);
         }

         if (var1 != -1) {
            return this.getFirstWindowIndexByChildIndex(var1) + this.getTimelineByChildIndex(var1).getFirstWindowIndex(var3);
         } else {
            return var4 == 2 ? this.getFirstWindowIndex(var3) : -1;
         }
      }
   }

   @Override
   public final Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
      int var6 = this.getChildIndexByPeriodIndex(var1);
      int var5 = this.getFirstWindowIndexByChildIndex(var6);
      int var4 = this.getFirstPeriodIndexByChildIndex(var6);
      this.getTimelineByChildIndex(var6).getPeriod(var1 - var4, var2, var3);
      var2.windowIndex += var5;
      if (var3) {
         var2.uid = getConcatenatedUid(this.getChildUidByChildIndex(var6), Assertions.checkNotNull(var2.uid));
      }

      return var2;
   }

   @Override
   public final Timeline.Period getPeriodByUid(Object var1, Timeline.Period var2) {
      Object var6 = getChildTimelineUidFromConcatenatedUid(var1);
      Object var5 = getChildPeriodUidFromConcatenatedUid(var1);
      int var3 = this.getChildIndexByChildUid(var6);
      int var4 = this.getFirstWindowIndexByChildIndex(var3);
      this.getTimelineByChildIndex(var3).getPeriodByUid(var5, var2);
      var2.windowIndex += var4;
      var2.uid = var1;
      return var2;
   }

   @Override
   public int getPreviousWindowIndex(int var1, int var2, boolean var3) {
      boolean var8 = this.isAtomic;
      byte var5 = 0;
      int var4 = var2;
      if (var8) {
         var4 = var2;
         if (var2 == 1) {
            var4 = 2;
         }

         var3 = false;
      }

      int var6 = this.getChildIndexByWindowIndex(var1);
      int var7 = this.getFirstWindowIndexByChildIndex(var6);
      Timeline var9 = this.getTimelineByChildIndex(var6);
      if (var4 == 2) {
         var2 = var5;
      } else {
         var2 = var4;
      }

      var1 = var9.getPreviousWindowIndex(var1 - var7, var2, var3);
      if (var1 != -1) {
         return var7 + var1;
      } else {
         var1 = this.getPreviousChildIndex(var6, var3);

         while (var1 != -1 && this.getTimelineByChildIndex(var1).isEmpty()) {
            var1 = this.getPreviousChildIndex(var1, var3);
         }

         if (var1 != -1) {
            return this.getFirstWindowIndexByChildIndex(var1) + this.getTimelineByChildIndex(var1).getLastWindowIndex(var3);
         } else {
            return var4 == 2 ? this.getLastWindowIndex(var3) : -1;
         }
      }
   }

   protected abstract Timeline getTimelineByChildIndex(int var1);

   @Override
   public final Object getUidOfPeriod(int var1) {
      int var2 = this.getChildIndexByPeriodIndex(var1);
      int var3 = this.getFirstPeriodIndexByChildIndex(var2);
      Object var4 = this.getTimelineByChildIndex(var2).getUidOfPeriod(var1 - var3);
      return getConcatenatedUid(this.getChildUidByChildIndex(var2), var4);
   }

   @Override
   public final Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
      int var5 = this.getChildIndexByWindowIndex(var1);
      int var6 = this.getFirstWindowIndexByChildIndex(var5);
      int var7 = this.getFirstPeriodIndexByChildIndex(var5);
      this.getTimelineByChildIndex(var5).getWindow(var1 - var6, var2, var3);
      Object var8 = this.getChildUidByChildIndex(var5);
      if (!Timeline.Window.SINGLE_WINDOW_UID.equals(var2.uid)) {
         var8 = getConcatenatedUid(var8, var2.uid);
      }

      var2.uid = var8;
      var2.firstPeriodIndex += var7;
      var2.lastPeriodIndex += var7;
      return var2;
   }
}
