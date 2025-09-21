package com.google.android.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build.VERSION;
import android.util.Log;
import android.util.StateSet;
import androidx.core.graphics.ColorUtils;

public class RippleUtils {
   private static final int[] ENABLED_PRESSED_STATE_SET;
   private static final int[] FOCUSED_STATE_SET;
   private static final int[] HOVERED_FOCUSED_STATE_SET;
   private static final int[] HOVERED_STATE_SET;
   static final String LOG_TAG;
   private static final int[] PRESSED_STATE_SET;
   private static final int[] SELECTED_FOCUSED_STATE_SET;
   private static final int[] SELECTED_HOVERED_FOCUSED_STATE_SET;
   private static final int[] SELECTED_HOVERED_STATE_SET;
   private static final int[] SELECTED_PRESSED_STATE_SET;
   private static final int[] SELECTED_STATE_SET;
   static final String TRANSPARENT_DEFAULT_COLOR_WARNING = "Use a non-transparent color for the default color as it will be used to finish ripple animations.";
   public static final boolean USE_FRAMEWORK_RIPPLE;

   static {
      boolean var0;
      if (VERSION.SDK_INT >= 21) {
         var0 = true;
      } else {
         var0 = false;
      }

      USE_FRAMEWORK_RIPPLE = var0;
      PRESSED_STATE_SET = new int[]{16842919};
      HOVERED_FOCUSED_STATE_SET = new int[]{16843623, 16842908};
      FOCUSED_STATE_SET = new int[]{16842908};
      HOVERED_STATE_SET = new int[]{16843623};
      SELECTED_PRESSED_STATE_SET = new int[]{16842913, 16842919};
      SELECTED_HOVERED_FOCUSED_STATE_SET = new int[]{16842913, 16843623, 16842908};
      SELECTED_FOCUSED_STATE_SET = new int[]{16842913, 16842908};
      SELECTED_HOVERED_STATE_SET = new int[]{16842913, 16843623};
      SELECTED_STATE_SET = new int[]{16842913};
      ENABLED_PRESSED_STATE_SET = new int[]{16842910, 16842919};
      LOG_TAG = "RippleUtils";
   }

   private RippleUtils() {
   }

   public static ColorStateList convertToRippleDrawableColor(ColorStateList var0) {
      if (USE_FRAMEWORK_RIPPLE) {
         int[] var20 = SELECTED_STATE_SET;
         int var18 = getColorForState(var0, SELECTED_PRESSED_STATE_SET);
         int[] var21 = StateSet.NOTHING;
         int var19 = getColorForState(var0, PRESSED_STATE_SET);
         return new ColorStateList(new int[][]{var20, var21}, new int[]{var18, var19});
      } else {
         int[] var13 = SELECTED_PRESSED_STATE_SET;
         int var1 = getColorForState(var0, var13);
         int[] var9 = SELECTED_HOVERED_FOCUSED_STATE_SET;
         int var8 = getColorForState(var0, var9);
         int[] var10 = SELECTED_FOCUSED_STATE_SET;
         int var6 = getColorForState(var0, var10);
         int[] var14 = SELECTED_HOVERED_STATE_SET;
         int var3 = getColorForState(var0, var14);
         int[] var11 = SELECTED_STATE_SET;
         int[] var17 = PRESSED_STATE_SET;
         int var2 = getColorForState(var0, var17);
         int[] var15 = HOVERED_FOCUSED_STATE_SET;
         int var4 = getColorForState(var0, var15);
         int[] var16 = FOCUSED_STATE_SET;
         int var7 = getColorForState(var0, var16);
         int[] var12 = HOVERED_STATE_SET;
         int var5 = getColorForState(var0, var12);
         return new ColorStateList(
            new int[][]{var13, var9, var10, var14, var11, var17, var15, var16, var12, StateSet.NOTHING},
            new int[]{var1, var8, var6, var3, 0, var2, var4, var7, var5, 0}
         );
      }
   }

   private static int doubleAlpha(int var0) {
      return ColorUtils.setAlphaComponent(var0, Math.min(Color.alpha(var0) * 2, 255));
   }

   private static int getColorForState(ColorStateList var0, int[] var1) {
      int var2;
      if (var0 != null) {
         var2 = var0.getColorForState(var1, var0.getDefaultColor());
      } else {
         var2 = 0;
      }

      int var3 = var2;
      if (USE_FRAMEWORK_RIPPLE) {
         var3 = doubleAlpha(var2);
      }

      return var3;
   }

   public static ColorStateList sanitizeRippleDrawableColor(ColorStateList var0) {
      if (var0 != null) {
         if (VERSION.SDK_INT >= 22
            && VERSION.SDK_INT <= 27
            && Color.alpha(var0.getDefaultColor()) == 0
            && Color.alpha(var0.getColorForState(ENABLED_PRESSED_STATE_SET, 0)) != 0) {
            Log.w(LOG_TAG, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
         }

         return var0;
      } else {
         return ColorStateList.valueOf(0);
      }
   }

   public static boolean shouldDrawRippleCompat(int[] var0) {
      int var5 = var0.length;
      boolean var8 = false;
      int var4 = 0;
      boolean var2 = false;
      boolean var3 = false;

      while (var4 < var5) {
         int var6 = var0[var4];
         boolean var1;
         if (var6 == 16842910) {
            var1 = true;
         } else {
            label28: {
               if (var6 != 16842908 && var6 != 16842919) {
                  var1 = var2;
                  if (var6 != 16843623) {
                     break label28;
                  }
               }

               var3 = true;
               var1 = var2;
            }
         }

         var4++;
         var2 = var1;
      }

      boolean var7 = var8;
      if (var2) {
         var7 = var8;
         if (var3) {
            var7 = true;
         }
      }

      return var7;
   }
}
