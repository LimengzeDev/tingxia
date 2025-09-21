package com.luck.picture.lib.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.graphics.Point;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.luck.picture.lib.immersive.RomUtils;

public class DensityUtil {
   public static int dip2px(Context var0, float var1) {
      return (int)(var1 * var0.getApplicationContext().getResources().getDisplayMetrics().density + 0.5F);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static int getInternalDimensionSize(Context var0, String var1) {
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
            boolean var12 = false;
            return 0;
         }

         if (var5 >= var4) {
            return var5;
         } else {
            float var2;
            float var3;
            try {
               var3 = var0.getResources().getDisplayMetrics().density;
               var2 = Resources.getSystem().getDisplayMetrics().density;
            } catch (NotFoundException var6) {
               boolean var13 = false;
               return 0;
            }

            var2 = (float)var4 * var2 / var3;
            if (var2 >= 0.0F) {
               var2 += 0.5F;
            } else {
               var2 -= 0.5F;
            }

            return (int)var2;
         }
      } else {
         return 0;
      }
   }

   public static int getNavigationBarHeight(Context var0) {
      int var2 = var0.getResources().getConfiguration().orientation;
      boolean var1 = true;
      if (var2 != 1) {
         var1 = false;
      }

      if (isNavBarVisible(var0)) {
         String var3;
         if (var1) {
            var3 = "navigation_bar_height";
         } else {
            var3 = "navigation_bar_height_landscape";
         }

         return getInternalDimensionSize(var0, var3);
      } else {
         return 0;
      }
   }

   public static int getNavigationBarWidth(Context var0) {
      return VERSION.SDK_INT >= 14 && isNavBarVisible(var0) ? getInternalDimensionSize(var0, "navigation_bar_width") : 0;
   }

   public static int getRealScreenHeight(Context var0) {
      WindowManager var1 = (WindowManager)var0.getApplicationContext().getSystemService("window");
      Point var2 = new Point();
      var1.getDefaultDisplay().getRealSize(var2);
      return var2.y;
   }

   public static int getRealScreenWidth(Context var0) {
      WindowManager var1 = (WindowManager)var0.getApplicationContext().getSystemService("window");
      Point var2 = new Point();
      var1.getDefaultDisplay().getRealSize(var2);
      return var2.x;
   }

   private static String getResNameById(Context var0, int var1) {
      try {
         return var0.getResources().getResourceEntryName(var1);
      } catch (Exception var2) {
         return "";
      }
   }

   public static int getScreenHeight(Context var0) {
      return getRealScreenHeight(var0) - getStatusNavigationBarHeight(var0);
   }

   private static float getSmallestWidthDp(Activity var0) {
      DisplayMetrics var1 = new DisplayMetrics();
      if (VERSION.SDK_INT >= 16) {
         var0.getWindowManager().getDefaultDisplay().getRealMetrics(var1);
      } else {
         var0.getWindowManager().getDefaultDisplay().getMetrics(var1);
      }

      return Math.min((float)var1.widthPixels / var1.density, (float)var1.heightPixels / var1.density);
   }

   public static int getStatusBarHeight(Context var0) {
      int var1 = Resources.getSystem().getIdentifier("status_bar_height", "dimen", "android");
      if (var1 > 0) {
         var1 = var0.getResources().getDimensionPixelSize(var1);
      } else {
         var1 = 0;
      }

      int var2 = var1;
      if (var1 == 0) {
         var2 = dip2px(var0, 26.0F);
      }

      return var2;
   }

   private static int getStatusNavigationBarHeight(Context var0) {
      return isNavBarVisible(var0) ? getStatusBarHeight(var0) + getNavigationBarHeight(var0) : getStatusBarHeight(var0);
   }

   public static boolean isNavBarVisible(Context var0) {
      boolean var4 = var0 instanceof Activity;
      boolean var7 = false;
      boolean var6 = false;
      if (!var4) {
         return false;
      } else {
         Activity var8 = (Activity)var0;
         ViewGroup var11 = (ViewGroup)var8.getWindow().getDecorView();
         int var2 = var11.getChildCount();
         int var1 = 0;

         while (true) {
            if (var1 >= var2) {
               var4 = false;
               break;
            }

            View var9 = var11.getChildAt(var1);
            int var3 = var9.getId();
            if (var3 != -1 && "navigationBarBackground".equals(getResNameById(var8, var3)) && var9.getVisibility() == 0) {
               var4 = true;
               break;
            }

            var1++;
         }

         boolean var5 = var4;
         if (var4) {
            label41:
            if (RomUtils.isSamsung() && VERSION.SDK_INT >= 17 && VERSION.SDK_INT < 29) {
               try {
                  var1 = Global.getInt(var8.getContentResolver(), "navigationbar_hide_bar_enabled");
               } catch (Exception var10) {
                  break label41;
               }

               var4 = var6;
               if (var1 == 0) {
                  var4 = true;
               }

               return var4;
            }

            var4 = var7;
            if ((var11.getSystemUiVisibility() & 2) == 0) {
               var4 = true;
            }

            var5 = var4;
         }

         return var5;
      }
   }

   public static boolean isNavigationAtBottom(Activity var0) {
      int var1 = var0.getResources().getConfiguration().orientation;
      boolean var2 = false;
      boolean var3;
      if (var1 == 1) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (getSmallestWidthDp(var0) >= 600.0F || var3) {
         var2 = true;
      }

      return var2;
   }
}
