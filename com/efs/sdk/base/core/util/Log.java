package com.efs.sdk.base.core.util;

import com.efs.sdk.base.core.controller.ControllerCenter;

public class Log {
   public static void d(String var0) {
      d("efs.base", var0, null);
   }

   public static void d(String var0, String var1) {
      d(var0, var1, null);
   }

   public static void d(String var0, String var1, Throwable var2) {
      if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
         if (var2 == null) {
            android.util.Log.d(var0, var1);
            return;
         }

         android.util.Log.d(var0, var1, var2);
      }
   }

   public static void d(String var0, Throwable var1) {
      d("efs.base", var0, var1);
   }

   public static void e(String var0) {
      e("efs.base", var0, null);
   }

   public static void e(String var0, String var1) {
      e(var0, var1, null);
   }

   public static void e(String var0, String var1, Throwable var2) {
      if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
         if (var2 == null) {
            android.util.Log.e(var0, var1);
            return;
         }

         android.util.Log.e(var0, var1, var2);
      }
   }

   public static void e(String var0, Throwable var1) {
      e("efs.base", var0, var1);
   }

   public static void i(String var0) {
      i("efs.base", var0, null);
   }

   public static void i(String var0, String var1) {
      i(var0, var1, null);
   }

   public static void i(String var0, String var1, Throwable var2) {
      if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
         if (var2 == null) {
            android.util.Log.i(var0, var1);
            return;
         }

         android.util.Log.i(var0, var1, var2);
      }
   }

   public static void i(String var0, Throwable var1) {
      i("efs.base", var0, var1);
   }

   public static void v(String var0) {
      v("efs.base", var0, null);
   }

   public static void v(String var0, String var1) {
      v(var0, var1, null);
   }

   public static void v(String var0, String var1, Throwable var2) {
      if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
         if (var2 == null) {
            android.util.Log.v(var0, var1);
            return;
         }

         android.util.Log.v(var0, var1, var2);
      }
   }

   public static void v(String var0, Throwable var1) {
      v("efs.base", var0, var1);
   }

   public static void w(String var0) {
      w("efs.base", var0, null);
   }

   public static void w(String var0, String var1) {
      w(var0, var1, null);
   }

   public static void w(String var0, String var1, Throwable var2) {
      if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
         if (var2 == null) {
            android.util.Log.w(var0, var1);
            return;
         }

         android.util.Log.w(var0, var1, var2);
      }
   }

   public static void w(String var0, Throwable var1) {
      w("efs.base", var0, var1);
   }
}
