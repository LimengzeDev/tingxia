package com.umeng.commonsdk.debug;

import android.util.Log;
import com.umeng.commonsdk.utils.UMUtils;

public class UMRTLog {
   private static final String RTLOG_ENABLE = "1";
   private static final String RTLOG_PROP = "debug.umeng.rtlog";
   public static final String RTLOG_TAG = "MobclickRT";

   private UMRTLog() {
   }

   public static void d(String var0, String var1) {
      if (shouldOutput()) {
         Log.d(var0, warpperMsg(var1, false));
      }
   }

   public static void e(String var0, String var1) {
      if (shouldOutput()) {
         Log.e(var0, warpperMsg(var1, false));
      }
   }

   public static void i(String var0, String var1) {
      if (shouldOutput()) {
         Log.i(var0, warpperMsg(var1, false));
      }
   }

   public static void sd(String var0, String var1) {
      if (shouldOutput()) {
         Log.d(var0, warpperMsg(var1, true));
      }
   }

   public static void se(String var0, String var1) {
      if (shouldOutput()) {
         Log.e(var0, warpperMsg(var1, true));
      }
   }

   private static boolean shouldOutput() {
      return "1".equals(UMUtils.getSystemProperty("debug.umeng.rtlog", "0"));
   }

   public static void si(String var0, String var1) {
      if (shouldOutput()) {
         Log.i(var0, warpperMsg(var1, true));
      }
   }

   public static void sv(String var0, String var1) {
      if (shouldOutput()) {
         Log.v(var0, warpperMsg(var1, true));
      }
   }

   public static void sw(String var0, String var1) {
      if (shouldOutput()) {
         Log.w(var0, warpperMsg(var1, true));
      }
   }

   public static void v(String var0, String var1) {
      if (shouldOutput()) {
         Log.v(var0, warpperMsg(var1, false));
      }
   }

   public static void w(String var0, String var1) {
      if (shouldOutput()) {
         Log.w(var0, warpperMsg(var1, false));
      }
   }

   private static String warpperMsg(String var0, boolean var1) {
      if (!var1) {
         return var0;
      } else {
         StringBuffer var3 = null;

         try {
            Throwable var4 = new Throwable();
            StackTraceElement[] var9 = var4.getStackTrace();
            if (var9.length >= 3) {
               String var6 = var9[2].getFileName();
               String var5 = var9[2].getMethodName();
               int var2 = var9[2].getLineNumber();
               var3 = new StringBuffer();
               var3.append("<");
               var3.append(var6);
               var3.append(":");
               var3.append(var5);
               var3.append(":");
               var3.append(var2);
               var3.append("> ");
               var3.append(var0);
            }
         } finally {
            return var0;
         }

         return var3.toString();
      }
   }
}
