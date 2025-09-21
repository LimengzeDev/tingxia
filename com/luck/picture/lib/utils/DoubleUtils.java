package com.luck.picture.lib.utils;

import android.os.SystemClock;

public class DoubleUtils {
   private static final long TIME = 600L;
   private static long lastClickTime;

   public static boolean isFastDoubleClick() {
      long var0 = SystemClock.elapsedRealtime();
      if (var0 - lastClickTime < 600L) {
         return true;
      } else {
         lastClickTime = var0;
         return false;
      }
   }
}
