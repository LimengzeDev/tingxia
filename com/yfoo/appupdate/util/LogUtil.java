package com.yfoo.appupdate.util;

import android.util.Log;

public class LogUtil {
   private static final boolean isDeBug = true;

   public static void D(String var0, String var1) {
      Log.d(var0, var1);
   }

   public static void E(String var0, String var1) {
      Log.e(var0, var1);
   }

   public static void i(Object var0, String var1) {
      Log.i(var0.toString(), var1);
   }

   private boolean isDeBug() {
      return true;
   }

   public static void isNullObj(String var0, Object var1) {
      if (var1 == null) {
         var1 = "空";
      } else {
         var1 = "不是空";
      }

      Log.d(var0, var1);
   }
}
