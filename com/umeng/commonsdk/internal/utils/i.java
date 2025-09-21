package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

public class i {
   private static final String a = "um_pri";
   private static final String b = "um_common_strength";
   private static final String c = "um_common_battery";

   public static String a(Context var0) {
      Object var2 = null;
      String var1 = (String)var2;
      if (var0 != null) {
         SharedPreferences var3 = var0.getApplicationContext().getSharedPreferences("um_pri", 0);
         var1 = (String)var2;
         if (var3 != null) {
            var1 = var3.getString("um_common_battery", null);
         }
      }

      return var1;
   }

   public static void a(Context var0, String var1) {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         SharedPreferences var2 = var0.getApplicationContext().getSharedPreferences("um_pri", 0);
         if (var2 != null) {
            var2.edit().putString("um_common_battery", var1).commit();
         }
      }
   }
}
