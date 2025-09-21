package com.just.agentweb;

import android.util.Log;

class LogUtils {
   private static final String PREFIX = "agentweb-";

   static void e(String var0, String var1) {
      if (isDebug()) {
         Log.e("agentweb-".concat(var0), var1);
      }
   }

   static void e(String var0, String var1, Throwable var2) {
      Log.e(var0, var1, var2);
   }

   static void i(String var0, String var1) {
      if (isDebug()) {
         Log.i("agentweb-".concat(var0), var1);
      }
   }

   static boolean isDebug() {
      return AgentWebConfig.DEBUG;
   }

   static void safeCheckCrash(String var0, String var1, Throwable var2) {
      if (!isDebug()) {
         Log.e("agentweb-".concat(var0), var1, var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("agentweb-".concat(var0));
         var3.append(" ");
         var3.append(var1);
         throw new RuntimeException(var3.toString(), var2);
      }
   }

   static void v(String var0, String var1) {
      if (isDebug()) {
         Log.v("agentweb-".concat(var0), var1);
      }
   }
}
