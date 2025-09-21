package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout.LayoutParams;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;

public class BottomNavigationMenuView extends NavigationBarMenuView {
   private final int activeItemMaxWidth;
   private final int activeItemMinWidth;
   private final int inactiveItemMaxWidth;
   private final int inactiveItemMinWidth;
   private boolean itemHorizontalTranslationEnabled;
   private int[] tempChildWidths;

   public BottomNavigationMenuView(Context var1) {
      super(var1);
      LayoutParams var2 = new LayoutParams(-2, -2);
      var2.gravity = 17;
      this.setLayoutParams(var2);
      Resources var3 = this.getResources();
      this.inactiveItemMaxWidth = var3.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_max_width);
      this.inactiveItemMinWidth = var3.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_min_width);
      this.activeItemMaxWidth = var3.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_max_width);
      this.activeItemMinWidth = var3.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_min_width);
      this.tempChildWidths = new int[5];
   }

   @Override
   protected NavigationBarItemView createNavigationBarItemView(Context var1) {
      return new BottomNavigationItemView(var1);
   }

   public boolean isItemHorizontalTranslationEnabled() {
      return this.itemHorizontalTranslationEnabled;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      int var6 = this.getChildCount();
      int var7 = var5 - var3;
      var3 = 0;

      for (int var11 = 0; var3 < var6; var3++) {
         View var9 = this.getChildAt(var3);
         if (var9.getVisibility() != 8) {
            if (ViewCompat.getLayoutDirection(this) == 1) {
               int var8 = var4 - var2 - var11;
               var9.layout(var8 - var9.getMeasuredWidth(), 0, var8, var7);
            } else {
               var9.layout(var11, 0, var9.getMeasuredWidth() + var11, var7);
            }

            var11 += var9.getMeasuredWidth();
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      MenuBuilder var10 = this.getMenu();
      int var6 = MeasureSpec.getSize(var1);
      int var4 = var10.getVisibleItems().size();
      int var7 = this.getChildCount();
      int var9 = MeasureSpec.getSize(var2);
      int var8 = MeasureSpec.makeMeasureSpec(var9, 1073741824);
      if (this.isShifting(this.getLabelVisibilityMode(), var4) && this.isItemHorizontalTranslationEnabled()) {
         View var29 = this.getChildAt(this.getSelectedItemPosition());
         int var17 = this.activeItemMinWidth;
         var1 = var17;
         if (var29.getVisibility() != 8) {
            var29.measure(MeasureSpec.makeMeasureSpec(this.activeItemMaxWidth, Integer.MIN_VALUE), var8);
            var1 = Math.max(var17, var29.getMeasuredWidth());
         }

         byte var18;
         if (var29.getVisibility() != 8) {
            var18 = 1;
         } else {
            var18 = 0;
         }

         var18 = var4 - var18;
         int var26 = Math.min(var6 - this.inactiveItemMinWidth * var18, Math.min(var1, this.activeItemMaxWidth));
         var4 = var6 - var26;
         if (var18 == 0) {
            var1 = 1;
         } else {
            var1 = var18;
         }

         var6 = Math.min(var4 / var1, this.inactiveItemMaxWidth);
         var18 = var4 - var18 * var6;
         var1 = 0;

         while (var1 < var7) {
            if (this.getChildAt(var1).getVisibility() != 8) {
               int[] var30 = this.tempChildWidths;
               if (var1 == this.getSelectedItemPosition()) {
                  var4 = var26;
               } else {
                  var4 = var6;
               }

               var30[var1] = var4;
               var4 = var18;
               if (var18 > 0) {
                  int[] var31 = this.tempChildWidths;
                  var31[var1]++;
                  var4 = var18 - 1;
               }
            } else {
               this.tempChildWidths[var1] = 0;
               var4 = var18;
            }

            var1++;
            var18 = var4;
         }
      } else {
         if (var4 == 0) {
            var1 = 1;
         } else {
            var1 = var4;
         }

         int var5 = Math.min(var6 / var1, this.activeItemMaxWidth);
         int var3 = var6 - var4 * var5;
         var4 = 0;

         while (var4 < var7) {
            if (this.getChildAt(var4).getVisibility() != 8) {
               int[] var28 = this.tempChildWidths;
               var28[var4] = var5;
               var1 = var3;
               if (var3 > 0) {
                  var28[var4]++;
                  var1 = var3 - 1;
               }
            } else {
               this.tempChildWidths[var4] = 0;
               var1 = var3;
            }

            var4++;
            var3 = var1;
         }
      }

      var1 = 0;

      int var21;
      for (var21 = 0; var1 < var7; var1++) {
         View var32 = this.getChildAt(var1);
         if (var32.getVisibility() != 8) {
            var32.measure(MeasureSpec.makeMeasureSpec(this.tempChildWidths[var1], 1073741824), var8);
            var32.getLayoutParams().width = var32.getMeasuredWidth();
            var21 += var32.getMeasuredWidth();
         }
      }

      this.setMeasuredDimension(View.resolveSizeAndState(var21, MeasureSpec.makeMeasureSpec(var21, 1073741824), 0), View.resolveSizeAndState(var9, var2, 0));
   }

   public void setItemHorizontalTranslationEnabled(boolean var1) {
      this.itemHorizontalTranslationEnabled = var1;
   }
}
