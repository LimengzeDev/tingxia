package com.uc.crashsdk.a;

import android.util.Log;
import com.uc.crashsdk.JNIBridge;

public final class a {
   public static void a(String var0) {
      if (com.uc.crashsdk.g.M()) {
         Log.d("crashsdk", var0);
      }
   }

   public static void a(String var0, String var1) {
      if (com.uc.crashsdk.g.M()) {
         Log.i(var0, var1);
      }
   }

   public static void a(String var0, String var1, Throwable var2) {
      if (com.uc.crashsdk.g.M()) {
         if (var2 == null) {
            Log.e(var0, var1);
            return;
         }

         Log.e(var0, var1, var2);
      }
   }

   public static void b(String var0) {
      if (com.uc.crashsdk.g.M()) {
         Log.w("crashsdk", var0);
      }
   }

   public static void b(String var0, String var1) {
      if (com.uc.crashsdk.b.d) {
         JNIBridge.nativeLog(4, var0, var1);
      } else {
         Log.i(var0, var1);
      }
   }

   public static void c(String var0, String var1) {
      if (com.uc.crashsdk.b.d) {
         JNIBridge.nativeLog(5, var0, var1);
      } else {
         Log.w(var0, var1);
      }
   }

   public static void d(String var0, String var1) {
      if (com.uc.crashsdk.b.d) {
         JNIBridge.nativeLog(6, var0, var1);
      } else {
         Log.e(var0, var1);
      }
   }
}
