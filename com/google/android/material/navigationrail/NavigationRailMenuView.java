package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout.LayoutParams;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;

public class NavigationRailMenuView extends NavigationBarMenuView {
   private int itemMinimumHeight = -1;
   private final LayoutParams layoutParams;

   public NavigationRailMenuView(Context var1) {
      super(var1);
      LayoutParams var2 = new LayoutParams(-1, -2);
      this.layoutParams = var2;
      var2.gravity = 49;
      this.setLayoutParams(var2);
      this.setItemActiveIndicatorResizeable(true);
   }

   private int makeSharedHeightSpec(int var1, int var2, int var3) {
      var3 = var2 / Math.max(1, var3);
      var2 = this.itemMinimumHeight;
      if (var2 != -1) {
         var1 = var2;
      } else {
         var1 = MeasureSpec.getSize(var1);
      }

      return MeasureSpec.makeMeasureSpec(Math.min(var1, var3), 0);
   }

   private int measureChildHeight(View var1, int var2, int var3) {
      if (var1.getVisibility() != 8) {
         var1.measure(var2, var3);
         return var1.getMeasuredHeight();
      } else {
         return 0;
      }
   }

   private int measureSharedChildHeights(int var1, int var2, int var3, View var4) {
      this.makeSharedHeightSpec(var1, var2, var3);
      int var5 = 0;
      if (var4 == null) {
         var2 = this.makeSharedHeightSpec(var1, var2, var3);
      } else {
         var2 = MeasureSpec.makeMeasureSpec(var4.getMeasuredHeight(), 0);
      }

      int var7 = this.getChildCount();
      var3 = 0;

      while (var5 < var7) {
         View var8 = this.getChildAt(var5);
         int var6 = var3;
         if (var8 != var4) {
            var6 = var3 + this.measureChildHeight(var8, var1, var2);
         }

         var5++;
         var3 = var6;
      }

      return var3;
   }

   private int measureShiftingChildHeights(int var1, int var2, int var3) {
      View var5 = this.getChildAt(this.getSelectedItemPosition());
      int var4;
      if (var5 != null) {
         var4 = this.measureChildHeight(var5, var1, this.makeSharedHeightSpec(var1, var2, var3));
         var2 -= var4;
         var3--;
      } else {
         var4 = 0;
      }

      return var4 + this.measureSharedChildHeights(var1, var2, var3, var5);
   }

   @Override
   protected NavigationBarItemView createNavigationBarItemView(Context var1) {
      return new NavigationRailItemView(var1);
   }

   public int getItemMinimumHeight() {
      return this.itemMinimumHeight;
   }

   int getMenuGravity() {
      return this.layoutParams.gravity;
   }

   boolean isTopGravity() {
      boolean var1;
      if ((this.layoutParams.gravity & 112) == 48) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      int var7 = this.getChildCount();
      var3 = 0;
      var5 = 0;

      while (var3 < var7) {
         View var8 = this.getChildAt(var3);
         int var6 = var5;
         if (var8.getVisibility() != 8) {
            var6 = var8.getMeasuredHeight() + var5;
            var8.layout(0, var5, var4 - var2, var6);
         }

         var3++;
         var5 = var6;
      }
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = MeasureSpec.getSize(var2);
      int var4 = this.getMenu().getVisibleItems().size();
      if (var4 > 1 && this.isShifting(this.getLabelVisibilityMode(), var4)) {
         var3 = this.measureShiftingChildHeights(var1, var3, var4);
      } else {
         var3 = this.measureSharedChildHeights(var1, var3, var4, null);
      }

      this.setMeasuredDimension(View.resolveSizeAndState(MeasureSpec.getSize(var1), var1, 0), View.resolveSizeAndState(var3, var2, 0));
   }

   public void setItemMinimumHeight(int var1) {
      if (this.itemMinimumHeight != var1) {
         this.itemMinimumHeight = var1;
         this.requestLayout();
      }
   }

   void setMenuGravity(int var1) {
      if (this.layoutParams.gravity != var1) {
         this.layoutParams.gravity = var1;
         this.setLayoutParams(this.layoutParams);
      }
   }
}
