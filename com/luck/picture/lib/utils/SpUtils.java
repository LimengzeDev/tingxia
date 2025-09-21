package com.luck.picture.lib.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SpUtils {
   private static SharedPreferences pictureSpUtils;

   public static boolean getBoolean(Context var0, String var1, boolean var2) {
      return getSp(var0).getBoolean(var1, var2);
   }

   private static SharedPreferences getSp(Context var0) {
      if (pictureSpUtils == null) {
         pictureSpUtils = var0.getSharedPreferences("PictureSpUtils", 0);
      }

      return pictureSpUtils;
   }

   public static void putBoolean(Context var0, String var1, boolean var2) {
      getSp(var0).edit().putBoolean(var1, var2).apply();
   }

   public static void putString(Context var0, String var1, String var2) {
      getSp(var0).edit().putString(var1, var2).apply();
   }
}
