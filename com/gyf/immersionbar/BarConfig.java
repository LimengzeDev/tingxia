package com.gyf.immersionbar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;

class BarConfig {
   private final int mActionBarHeight;
   private final boolean mHasNavigationBar;
   private final boolean mInPortrait;
   private final int mNavigationBarHeight;
   private final int mNavigationBarWidth;
   private final float mSmallestWidthDp;
   private final int mStatusBarHeight;

   BarConfig(Activity var1) {
      int var2 = var1.getResources().getConfiguration().orientation;
      boolean var4 = false;
      boolean var3;
      if (var2 == 1) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.mInPortrait = var3;
      this.mSmallestWidthDp = this.getSmallestWidthDp(var1);
      this.mStatusBarHeight = getInternalDimensionSize(var1, "status_bar_height");
      this.mActionBarHeight = this.getActionBarHeight(var1);
      var2 = this.getNavigationBarHeight(var1);
      this.mNavigationBarHeight = var2;
      this.mNavigationBarWidth = this.getNavigationBarWidth(var1);
      var3 = var4;
      if (var2 > 0) {
         var3 = true;
      }

      this.mHasNavigationBar = var3;
   }

   private int getActionBarHeight(Activity var1) {
      int var4 = VERSION.SDK_INT;
      int var2 = 0;
      int var3 = 0;
      if (var4 >= 14) {
         View var5 = var1.getWindow().findViewById(R.id.action_bar_container);
         if (var5 != null) {
            var3 = var5.getMeasuredHeight();
         }

         var2 = var3;
         if (var3 == 0) {
            TypedValue var6 = new TypedValue();
            var1.getTheme().resolveAttribute(16843499, var6, true);
            var2 = TypedValue.complexToDimensionPixelSize(var6.data, var1.getResources().getDisplayMetrics());
         }
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static int getInternalDimensionSize(Context var0, String var1) {
      int var5;
      try {
         var5 = Resources.getSystem().getIdentifier(var1, "dimen", "android");
      } catch (NotFoundException var8) {
         boolean var10001 = false;
         return 0;
      }

      if (var5 > 0) {
         int var4;
         try {
            var4 = var0.getResources().getDimensionPixelSize(var5);
            var5 = Resources.getSystem().getDimensionPixelSize(var5);
         } catch (NotFoundException var7) {
            boolean var13 = false;
            return 0;
         }

         if (var5 >= var4) {
            try {
               if (VERSION.SDK_INT < 29 || var1.equals("status_bar_height")) {
                  return var5;
               }
            } catch (NotFoundException var9) {
               boolean var14 = false;
               return 0;
            }
         }

         float var2;
         float var3;
         try {
            var3 = var0.getResources().getDisplayMetrics().density;
            var2 = Resources.getSystem().getDisplayMetrics().density;
         } catch (NotFoundException var6) {
            boolean var15 = false;
            return 0;
         }

         var2 = (float)var4 * var2 / var3;
         if (var2 >= 0.0F) {
            var2 += 0.5F;
         } else {
            var2 -= 0.5F;
         }

         return (int)var2;
      } else {
         return 0;
      }
   }

   private int getNavigationBarHeight(Context var1) {
      return VERSION.SDK_INT >= 14 && this.hasNavBar((Activity)var1) ? getNavigationBarHeightInternal(var1) : 0;
   }

   static int getNavigationBarHeightInternal(Context var0) {
      String var1;
      if (var0.getResources().getConfiguration().orientation == 1) {
         var1 = "navigation_bar_height";
      } else {
         var1 = "navigation_bar_height_landscape";
      }

      return getInternalDimensionSize(var0, var1);
   }

   private int getNavigationBarWidth(Context var1) {
      return VERSION.SDK_INT >= 14 && this.hasNavBar((Activity)var1) ? getInternalDimensionSize(var1, "navigation_bar_width") : 0;
   }

   static int getNavigationBarWidthInternal(Context var0) {
      return getInternalDimensionSize(var0, "navigation_bar_width");
   }

   private float getSmallestWidthDp(Activity var1) {
      DisplayMetrics var2 = new DisplayMetrics();
      if (VERSION.SDK_INT >= 16) {
         var1.getWindowManager().getDefaultDisplay().getRealMetrics(var2);
      } else {
         var1.getWindowManager().getDefaultDisplay().getMetrics(var2);
      }

      return Math.min((float)var2.widthPixels / var2.density, (float)var2.heightPixels / var2.density);
   }

   private boolean hasNavBar(Activity var1) {
      int var2 = VERSION.SDK_INT;
      boolean var5 = false;
      if (var2 >= 17) {
         GestureUtils.GestureBean var6 = GestureUtils.getGestureBean(var1);
         if (!var6.checkNavigation && var6.isGesture) {
            return false;
         }
      }

      Display var7 = var1.getWindowManager().getDefaultDisplay();
      DisplayMetrics var9 = new DisplayMetrics();
      if (VERSION.SDK_INT >= 17) {
         var7.getRealMetrics(var9);
      }

      int var4 = var9.heightPixels;
      int var3 = var9.widthPixels;
      var9 = new DisplayMetrics();
      var7.getMetrics(var9);
      var2 = var9.heightPixels;
      if (var3 - var9.widthPixels > 0 || var4 - var2 > 0) {
         var5 = true;
      }

      return var5;
   }

   int getActionBarHeight() {
      return this.mActionBarHeight;
   }

   int getNavigationBarHeight() {
      return this.mNavigationBarHeight;
   }

   int getNavigationBarWidth() {
      return this.mNavigationBarWidth;
   }

   int getStatusBarHeight() {
      return this.mStatusBarHeight;
   }

   boolean hasNavigationBar() {
      return this.mHasNavigationBar;
   }

   boolean isNavigationAtBottom() {
      boolean var1;
      if (!(this.mSmallestWidthDp >= 600.0F) && !this.mInPortrait) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
