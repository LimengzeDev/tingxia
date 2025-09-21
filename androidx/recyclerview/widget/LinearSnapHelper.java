package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;

public class LinearSnapHelper extends SnapHelper {
   private static final float INVALID_DISTANCE = 1.0F;
   private OrientationHelper mHorizontalHelper;
   private OrientationHelper mVerticalHelper;

   private float computeDistancePerChild(RecyclerView.LayoutManager var1, OrientationHelper var2) {
      int var9 = var1.getChildCount();
      if (var9 == 0) {
         return 1.0F;
      } else {
         int var6 = 0;
         View var10 = null;
         View var12 = null;
         int var3 = Integer.MAX_VALUE;
         int var5 = Integer.MIN_VALUE;

         while (var6 < var9) {
            View var11 = var1.getChildAt(var6);
            int var8 = var1.getPosition(var11);
            int var7;
            View var13;
            if (var8 == -1) {
               var13 = var10;
               var7 = var5;
            } else {
               int var4 = var3;
               if (var8 < var3) {
                  var10 = var11;
                  var4 = var8;
               }

               var13 = var10;
               var3 = var4;
               var7 = var5;
               if (var8 > var5) {
                  var7 = var8;
                  var3 = var4;
                  var12 = var11;
                  var13 = var10;
               }
            }

            var6++;
            var10 = var13;
            var5 = var7;
         }

         if (var10 != null && var12 != null) {
            int var14 = Math.min(var2.getDecoratedStart(var10), var2.getDecoratedStart(var12));
            var14 = Math.max(var2.getDecoratedEnd(var10), var2.getDecoratedEnd(var12)) - var14;
            return var14 == 0 ? 1.0F : (float)var14 * 1.0F / (float)(var5 - var3 + 1);
         } else {
            return 1.0F;
         }
      }
   }

   private int distanceToCenter(View var1, OrientationHelper var2) {
      return var2.getDecoratedStart(var1) + var2.getDecoratedMeasurement(var1) / 2 - (var2.getStartAfterPadding() + var2.getTotalSpace() / 2);
   }

   private int estimateNextPositionDiffForFling(RecyclerView.LayoutManager var1, OrientationHelper var2, int var3, int var4) {
      int[] var6 = this.calculateScrollDistance(var3, var4);
      float var5 = this.computeDistancePerChild(var1, var2);
      if (var5 <= 0.0F) {
         return 0;
      } else {
         if (Math.abs(var6[0]) > Math.abs(var6[1])) {
            var3 = var6[0];
         } else {
            var3 = var6[1];
         }

         return Math.round((float)var3 / var5);
      }
   }

   private View findCenterView(RecyclerView.LayoutManager var1, OrientationHelper var2) {
      int var9 = var1.getChildCount();
      View var10 = null;
      if (var9 == 0) {
         return null;
      } else {
         int var8 = var2.getStartAfterPadding();
         int var7 = var2.getTotalSpace() / 2;
         int var5 = Integer.MAX_VALUE;
         int var3 = 0;

         while (var3 < var9) {
            View var11 = var1.getChildAt(var3);
            int var6 = Math.abs(var2.getDecoratedStart(var11) + var2.getDecoratedMeasurement(var11) / 2 - (var8 + var7));
            int var4 = var5;
            if (var6 < var5) {
               var10 = var11;
               var4 = var6;
            }

            var3++;
            var5 = var4;
         }

         return var10;
      }
   }

   private OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager var1) {
      OrientationHelper var2 = this.mHorizontalHelper;
      if (var2 == null || var2.mLayoutManager != var1) {
         this.mHorizontalHelper = OrientationHelper.createHorizontalHelper(var1);
      }

      return this.mHorizontalHelper;
   }

   private OrientationHelper getVerticalHelper(RecyclerView.LayoutManager var1) {
      OrientationHelper var2 = this.mVerticalHelper;
      if (var2 == null || var2.mLayoutManager != var1) {
         this.mVerticalHelper = OrientationHelper.createVerticalHelper(var1);
      }

      return this.mVerticalHelper;
   }

   @Override
   public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager var1, View var2) {
      int[] var3 = new int[2];
      if (var1.canScrollHorizontally()) {
         var3[0] = this.distanceToCenter(var2, this.getHorizontalHelper(var1));
      } else {
         var3[0] = 0;
      }

      if (var1.canScrollVertically()) {
         var3[1] = this.distanceToCenter(var2, this.getVerticalHelper(var1));
      } else {
         var3[1] = 0;
      }

      return var3;
   }

   @Override
   public View findSnapView(RecyclerView.LayoutManager var1) {
      if (var1.canScrollVertically()) {
         return this.findCenterView(var1, this.getVerticalHelper(var1));
      } else {
         return var1.canScrollHorizontally() ? this.findCenterView(var1, this.getHorizontalHelper(var1)) : null;
      }
   }

   @Override
   public int findTargetSnapPosition(RecyclerView.LayoutManager var1, int var2, int var3) {
      if (!(var1 instanceof RecyclerView.SmoothScroller.ScrollVectorProvider)) {
         return -1;
      } else {
         int var7 = var1.getItemCount();
         if (var7 == 0) {
            return -1;
         } else {
            View var10 = this.findSnapView(var1);
            if (var10 == null) {
               return -1;
            } else {
               int var8 = var1.getPosition(var10);
               if (var8 == -1) {
                  return -1;
               } else {
                  RecyclerView.SmoothScroller.ScrollVectorProvider var15 = (RecyclerView.SmoothScroller.ScrollVectorProvider)var1;
                  int var4 = var7 - 1;
                  PointF var16 = var15.computeScrollVectorForPosition(var4);
                  if (var16 == null) {
                     return -1;
                  } else {
                     boolean var9 = var1.canScrollHorizontally();
                     byte var5 = 0;
                     if (var9) {
                        int var6 = this.estimateNextPositionDiffForFling(var1, this.getHorizontalHelper(var1), var2, 0);
                        var2 = var6;
                        if (var16.x < 0.0F) {
                           var2 = -var6;
                        }
                     } else {
                        var2 = 0;
                     }

                     if (var1.canScrollVertically()) {
                        int var14 = this.estimateNextPositionDiffForFling(var1, this.getVerticalHelper(var1), 0, var3);
                        var3 = var14;
                        if (var16.y < 0.0F) {
                           var3 = -var14;
                        }
                     } else {
                        var3 = 0;
                     }

                     if (var1.canScrollVertically()) {
                        var2 = var3;
                     }

                     if (var2 == 0) {
                        return -1;
                     } else {
                        var2 = var8 + var2;
                        if (var2 < 0) {
                           var2 = var5;
                        }

                        if (var2 >= var7) {
                           var2 = var4;
                        }

                        return var2;
                     }
                  }
               }
            }
         }
      }
   }
}
