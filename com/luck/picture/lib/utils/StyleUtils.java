package com.luck.picture.lib.utils;

import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StyleUtils {
   private static final int INVALID = 0;

   public static boolean checkArrayValidity(int[] var0) {
      boolean var1;
      if (var0 != null && var0.length > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean checkSizeValidity(int var0) {
      boolean var1;
      if (var0 > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean checkStyleValidity(int var0) {
      boolean var1;
      if (var0 != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean checkTextFormatValidity(String var0) {
      return Pattern.compile("\\([^)]*\\)").matcher(var0).find();
   }

   public static boolean checkTextTwoFormatValidity(String var0) {
      Matcher var3 = Pattern.compile("%[^%]*\\d").matcher(var0);
      boolean var2 = false;
      int var1 = 0;

      while (var3.find()) {
         var1++;
      }

      if (var1 >= 2) {
         var2 = true;
      }

      return var2;
   }

   public static boolean checkTextValidity(String var0) {
      return TextUtils.isEmpty(var0) ^ true;
   }

   public static ColorFilter getColorFilter(Context var0, int var1) {
      return BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(var0, var1), BlendModeCompat.SRC_ATOP);
   }
}
