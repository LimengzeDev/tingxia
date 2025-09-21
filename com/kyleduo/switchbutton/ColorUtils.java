package com.kyleduo.switchbutton;

import android.content.res.ColorStateList;

public class ColorUtils {
   private static final int CHECKED_ATTR = 16842912;
   private static final int ENABLE_ATTR = 16842910;
   private static final int PRESSED_ATTR = 16842919;

   static ColorStateList generateBackColorWithTintColor(int var0) {
      int[] var2 = new int[]{-16842910, 16842912};
      int[] var4 = new int[]{-16842910};
      int[] var3 = new int[]{16842912, 16842919};
      int var1 = var0 + 805306368;
      return new ColorStateList(
         new int[][]{var2, var4, var3, {-16842912, 16842919}, {16842912}, {-16842912}},
         new int[]{var0 + 520093696, 268435456, var1, 536870912, var1, 536870912}
      );
   }

   static ColorStateList generateThumbColorWithTintColor(int var0) {
      int[] var3 = new int[]{-16842910, 16842912};
      int[] var4 = new int[]{16842919, -16842912};
      int[] var6 = new int[]{16842919, 16842912};
      int[] var5 = new int[]{16842912};
      int[] var2 = new int[]{-16842912};
      int var1 = var0 + 1728053248;
      return new ColorStateList(
         new int[][]{var3, {-16842910}, var4, var6, var5, var2}, new int[]{var0 + 1442840576, -4539718, var1, var1, var0 | 0xFF000000, -1118482}
      );
   }
}
