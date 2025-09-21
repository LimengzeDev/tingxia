package com.scwang.smart.refresh.layout.util;

import android.content.res.Resources;
import android.graphics.PointF;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.kernel.R;

public class SmartUtil implements Interpolator {
   public static int INTERPOLATOR_DECELERATE;
   public static int INTERPOLATOR_VISCOUS_FLUID;
   private static final float VISCOUS_FLUID_NORMALIZE;
   private static final float VISCOUS_FLUID_OFFSET;
   private static final float VISCOUS_FLUID_SCALE = 8.0F;
   private static float density;
   private int type;

   static {
      density = Resources.getSystem().getDisplayMetrics().density;
      float var0 = 1.0F / viscousFluid(1.0F);
      VISCOUS_FLUID_NORMALIZE = var0;
      VISCOUS_FLUID_OFFSET = 1.0F - var0 * viscousFluid(1.0F);
   }

   public SmartUtil(int var1) {
      this.type = var1;
   }

   public static boolean canLoadMore(View var0, PointF var1, boolean var2) {
      boolean var5 = true;
      if (var0.canScrollVertically(1) && var0.getVisibility() == 0) {
         return false;
      } else {
         if (var0 instanceof ViewGroup && var1 != null && !isScrollableView(var0)) {
            ViewGroup var8 = (ViewGroup)var0;
            int var3 = var8.getChildCount();

            for (PointF var7 = new PointF(); var3 > 0; var3--) {
               View var6 = var8.getChildAt(var3 - 1);
               if (isTransformedTouchPointInView(var8, var6, var1.x, var1.y, var7)) {
                  Object var9 = var6.getTag(R.id.srl_tag);
                  if (!"fixed".equals(var9) && !"fixed-top".equals(var9)) {
                     var1.offset(var7.x, var7.y);
                     var2 = canLoadMore(var6, var1, var2);
                     var1.offset(-var7.x, -var7.y);
                     return var2;
                  }

                  return false;
               }
            }
         }

         boolean var4 = var5;
         if (!var2) {
            if (var0.canScrollVertically(-1)) {
               var4 = var5;
            } else {
               var4 = false;
            }
         }

         return var4;
      }
   }

   public static boolean canRefresh(View var0, PointF var1) {
      if (var0.canScrollVertically(-1) && var0.getVisibility() == 0) {
         return false;
      } else {
         if (var0 instanceof ViewGroup && var1 != null) {
            ViewGroup var5 = (ViewGroup)var0;
            int var2 = var5.getChildCount();

            for (PointF var6 = new PointF(); var2 > 0; var2--) {
               View var4 = var5.getChildAt(var2 - 1);
               if (isTransformedTouchPointInView(var5, var4, var1.x, var1.y, var6)) {
                  Object var7 = var4.getTag(R.id.srl_tag);
                  if (!"fixed".equals(var7) && !"fixed-bottom".equals(var7)) {
                     var1.offset(var6.x, var6.y);
                     boolean var3 = canRefresh(var4, var1);
                     var1.offset(-var6.x, -var6.y);
                     return var3;
                  }

                  return false;
               }
            }
         }

         return true;
      }
   }

   public static int dp2px(float var0) {
      return (int)(var0 * density + 0.5F);
   }

   public static void fling(View var0, int var1) {
      if (var0 instanceof ScrollView) {
         ((ScrollView)var0).fling(var1);
      } else if (var0 instanceof AbsListView) {
         if (VERSION.SDK_INT >= 21) {
            ((AbsListView)var0).fling(var1);
         }
      } else if (var0 instanceof WebView) {
         ((WebView)var0).flingScroll(0, var1);
      } else if (var0 instanceof NestedScrollView) {
         ((NestedScrollView)var0).fling(var1);
      } else if (var0 instanceof RecyclerView) {
         ((RecyclerView)var0).fling(0, var1);
      }
   }

   public static boolean isContentView(View var0) {
      boolean var2 = var0 instanceof RefreshComponent;
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         if (isScrollableView(var0) || var0 instanceof ViewPager || var0 instanceof NestedScrollingParent) {
            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isScrollableView(View var0) {
      boolean var2 = var0 instanceof RefreshComponent;
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         if (var0 instanceof AbsListView
            || var0 instanceof ScrollView
            || var0 instanceof ScrollingView
            || var0 instanceof WebView
            || var0 instanceof NestedScrollingChild) {
            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isTransformedTouchPointInView(View var0, View var1, float var2, float var3, PointF var4) {
      if (var1.getVisibility() != 0) {
         return false;
      } else {
         float[] var6 = new float[]{var2, var3};
         var6[0] += (float)(var0.getScrollX() - var1.getLeft());
         var6[1] += (float)(var0.getScrollY() - var1.getTop());
         boolean var5;
         if (var6[0] >= 0.0F && var6[1] >= 0.0F && var6[0] < (float)var1.getWidth() && var6[1] < (float)var1.getHeight()) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5 && var4 != null) {
            var4.set(var6[0] - var2, var6[1] - var3);
         }

         return var5;
      }
   }

   public static int measureViewHeight(View var0) {
      LayoutParams var4 = var0.getLayoutParams();
      LayoutParams var3 = var4;
      if (var4 == null) {
         var3 = new LayoutParams(-1, -2);
      }

      int var2 = ViewGroup.getChildMeasureSpec(0, 0, var3.width);
      int var1;
      if (var3.height > 0) {
         var1 = MeasureSpec.makeMeasureSpec(var3.height, 1073741824);
      } else {
         var1 = MeasureSpec.makeMeasureSpec(0, 0);
      }

      var0.measure(var2, var1);
      return var0.getMeasuredHeight();
   }

   public static float px2dp(int var0) {
      return (float)var0 / density;
   }

   public static void scrollListBy(AbsListView var0, int var1) {
      if (VERSION.SDK_INT >= 19) {
         var0.scrollListBy(var1);
      } else if (var0 instanceof ListView) {
         int var2 = var0.getFirstVisiblePosition();
         if (var2 == -1) {
            return;
         }

         View var4 = var0.getChildAt(0);
         if (var4 == null) {
            return;
         }

         int var3 = var4.getTop();
         ((ListView)var0).setSelectionFromTop(var2, var3 - var1);
      } else {
         var0.smoothScrollBy(var1, 0);
      }
   }

   private static float viscousFluid(float var0) {
      var0 *= 8.0F;
      if (var0 < 1.0F) {
         var0 -= 1.0F - (float)Math.exp((double)(-var0));
      } else {
         var0 = (1.0F - (float)Math.exp((double)(1.0F - var0))) * 0.63212055F + 0.36787945F;
      }

      return var0;
   }

   public float getInterpolation(float var1) {
      if (this.type == INTERPOLATOR_DECELERATE) {
         var1 = 1.0F - var1;
         return 1.0F - var1 * var1;
      } else {
         float var2 = VISCOUS_FLUID_NORMALIZE * viscousFluid(var1);
         var1 = var2;
         if (var2 > 0.0F) {
            var1 = var2 + VISCOUS_FLUID_OFFSET;
         }

         return var1;
      }
   }
}
