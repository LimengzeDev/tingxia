package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

public final class Log {
   public static final int LOG_LEVEL_ALL = 0;
   public static final int LOG_LEVEL_ERROR = 3;
   public static final int LOG_LEVEL_INFO = 1;
   public static final int LOG_LEVEL_OFF = Integer.MAX_VALUE;
   public static final int LOG_LEVEL_WARNING = 2;
   private static int logLevel;
   private static boolean logStackTraces;

   private Log() {
   }

   @Pure
   private static String appendThrowableString(String var0, Throwable var1) {
      String var2 = getThrowableString(var1);
      String var4 = var0;
      if (!TextUtils.isEmpty(var2)) {
         var0 = String.valueOf(var0);
         var2 = var2.replace("\n", "\n  ");
         StringBuilder var5 = new StringBuilder(String.valueOf(var0).length() + 4 + String.valueOf(var2).length());
         var5.append(var0);
         var5.append("\n  ");
         var5.append(var2);
         var5.append('\n');
         var4 = var5.toString();
      }

      return var4;
   }

   @Pure
   public static void d(String var0, String var1) {
      if (logLevel == 0) {
         android.util.Log.d(var0, var1);
      }
   }

   @Pure
   public static void d(String var0, String var1, Throwable var2) {
      d(var0, appendThrowableString(var1, var2));
   }

   @Pure
   public static void e(String var0, String var1) {
      if (logLevel <= 3) {
         android.util.Log.e(var0, var1);
      }
   }

   @Pure
   public static void e(String var0, String var1, Throwable var2) {
      e(var0, appendThrowableString(var1, var2));
   }

   @Pure
   public static int getLogLevel() {
      return logLevel;
   }

   @Pure
   public static String getThrowableString(Throwable var0) {
      if (var0 == null) {
         return null;
      } else if (isCausedByUnknownHostException(var0)) {
         return "UnknownHostException (no network)";
      } else {
         return !logStackTraces ? var0.getMessage() : android.util.Log.getStackTraceString(var0).trim().replace("\t", "    ");
      }
   }

   @Pure
   public static void i(String var0, String var1) {
      if (logLevel <= 1) {
         android.util.Log.i(var0, var1);
      }
   }

   @Pure
   public static void i(String var0, String var1, Throwable var2) {
      i(var0, appendThrowableString(var1, var2));
   }

   @Pure
   private static boolean isCausedByUnknownHostException(Throwable var0) {
      while (var0 != null) {
         if (var0 instanceof UnknownHostException) {
            return true;
         }

         var0 = var0.getCause();
      }

      return false;
   }

   public static void setLogLevel(int var0) {
      logLevel = var0;
   }

   public static void setLogStackTraces(boolean var0) {
      logStackTraces = var0;
   }

   @Pure
   public static void w(String var0, String var1) {
      if (logLevel <= 2) {
         android.util.Log.w(var0, var1);
      }
   }

   @Pure
   public static void w(String var0, String var1, Throwable var2) {
      w(var0, appendThrowableString(var1, var2));
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface LogLevel {
   }
}
