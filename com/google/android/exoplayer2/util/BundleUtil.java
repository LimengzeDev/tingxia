package com.google.android.exoplayer2.util;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class BundleUtil {
   private static final String TAG = "BundleUtil";
   private static Method getIBinderMethod;
   private static Method putIBinderMethod;

   private BundleUtil() {
   }

   public static IBinder getBinder(Bundle var0, String var1) {
      return Util.SDK_INT >= 18 ? var0.getBinder(var1) : getBinderByReflection(var0, var1);
   }

   private static IBinder getBinderByReflection(Bundle var0, String var1) {
      Method var3 = getIBinderMethod;
      Method var2 = var3;
      if (var3 == null) {
         try {
            var2 = Bundle.class.getMethod("getIBinder", String.class);
            getIBinderMethod = var2;
            var2.setAccessible(true);
         } catch (NoSuchMethodException var7) {
            Log.i("BundleUtil", "Failed to retrieve getIBinder method", var7);
            return null;
         }

         var2 = getIBinderMethod;
      }

      try {
         return (IBinder)var2.invoke(var0, var1);
      } catch (InvocationTargetException var4) {
         var8 = var4;
      } catch (IllegalAccessException var5) {
         var8 = var5;
      } catch (IllegalArgumentException var6) {
         var8 = var6;
      }

      Log.i("BundleUtil", "Failed to invoke getIBinder via reflection", (Throwable)var8);
      return null;
   }

   public static void putBinder(Bundle var0, String var1, IBinder var2) {
      if (Util.SDK_INT >= 18) {
         var0.putBinder(var1, var2);
      } else {
         putBinderByReflection(var0, var1, var2);
      }
   }

   private static void putBinderByReflection(Bundle var0, String var1, IBinder var2) {
      Method var4 = putIBinderMethod;
      Method var3 = var4;
      if (var4 == null) {
         try {
            var3 = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
            putIBinderMethod = var3;
            var3.setAccessible(true);
         } catch (NoSuchMethodException var5) {
            Log.i("BundleUtil", "Failed to retrieve putIBinder method", var5);
            return;
         }

         var3 = putIBinderMethod;
      }

      try {
         var3.invoke(var0, var1, var2);
         return;
      } catch (InvocationTargetException var6) {
         var9 = var6;
      } catch (IllegalAccessException var7) {
         var9 = var7;
      } catch (IllegalArgumentException var8) {
         var9 = var8;
      }

      Log.i("BundleUtil", "Failed to invoke putIBinder via reflection", (Throwable)var9);
   }
}
