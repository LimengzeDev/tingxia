package org.litepal.util;

import android.util.Log;

public final class LitePalLog {
   public static final int DEBUG = 2;
   public static final int ERROR = 5;
   public static int level;

   public static void d(String var0, String var1) {
      if (level <= 2) {
         Log.d(var0, var1);
      }
   }

   public static void e(String var0, Exception var1) {
      if (level <= 5) {
         Log.e(var0, var1.getMessage(), var1);
      }
   }
}
