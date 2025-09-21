package com.bullhead.equalizer;

import android.content.Context;
import android.content.SharedPreferences.Editor;

public class SettingUtils {
   public static boolean getBooleanSetting(Context var0, String var1, boolean var2) {
      return var0.getSharedPreferences("share", 0).getBoolean(var1, var2);
   }

   public static int getIntSetting(Context var0, String var1, int var2) {
      return var0.getSharedPreferences("share", 0).getInt(var1, var2);
   }

   public static String getStringSetting(Context var0, String var1, String var2) {
      return var0.getSharedPreferences("share", 0).getString(var1, var2);
   }

   public static void putBooleanSetting(Context var0, String var1, boolean var2) {
      Editor var3 = var0.getSharedPreferences("share", 0).edit();
      var3.putBoolean(var1, var2);
      var3.apply();
   }

   public static void putIntSetting(Context var0, String var1, int var2) {
      Editor var3 = var0.getSharedPreferences("share", 0).edit();
      var3.putInt(var1, var2);
      var3.apply();
   }

   public static void putStringSetting(Context var0, String var1, String var2) {
      Editor var3 = var0.getSharedPreferences("share", 0).edit();
      var3.putString(var1, var2);
      var3.apply();
   }
}
