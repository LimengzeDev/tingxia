package com.one.security.util;

import android.util.Log;

public class Logger {
   private static String TAG;

   public static void d(String var0) {
      Log.d(TAG, var0);
   }

   public static void e(String var0) {
      Log.e(TAG, var0);
   }
}
