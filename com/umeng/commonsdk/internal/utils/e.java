package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class e {
   private static final String a = "info";
   private static final String b = "ua";

   public static String a(Context var0) {
      SharedPreferences var1 = var0.getApplicationContext().getSharedPreferences("info", 0);
      String var2 = null;
      if (var1 != null) {
         var2 = var1.getString("ua", null);
      }

      return var2;
   }

   public static void a(Context var0, String var1) {
      SharedPreferences var2 = var0.getApplicationContext().getSharedPreferences("info", 0);
      if (var2 != null) {
         var2.edit().putString("ua", var1).commit();
      }
   }
}
