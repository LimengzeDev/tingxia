package com.google.android.gms.common.internal;

import android.os.Looper;
import android.util.Log;
import javax.annotation.Nullable;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

public final class Asserts {
   private Asserts() {
      throw new AssertionError("Uninstantiable");
   }

   public static void checkMainThread(String var0) {
      if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
         String var2 = String.valueOf(Thread.currentThread());
         String var3 = String.valueOf(Looper.getMainLooper().getThread());
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 57 + String.valueOf(var3).length());
         var1.append("checkMainThread: current thread ");
         var1.append(var2);
         var1.append(" IS NOT the main thread ");
         var1.append(var3);
         var1.append("!");
         Log.e("Asserts", var1.toString());
         throw new IllegalStateException(var0);
      }
   }

   public static void checkNotMainThread(String var0) {
      if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
         String var3 = String.valueOf(Thread.currentThread());
         String var1 = String.valueOf(Looper.getMainLooper().getThread());
         StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 56 + String.valueOf(var1).length());
         var2.append("checkNotMainThread: current thread ");
         var2.append(var3);
         var2.append(" IS the main thread ");
         var2.append(var1);
         var2.append("!");
         Log.e("Asserts", var2.toString());
         throw new IllegalStateException(var0);
      }
   }

   @EnsuresNonNull({"#1"})
   public static void checkNotNull(@Nullable Object var0) {
      if (var0 == null) {
         throw new IllegalArgumentException("null reference");
      }
   }

   @EnsuresNonNull({"#1"})
   public static void checkNotNull(@Nullable Object var0, Object var1) {
      if (var0 == null) {
         throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   public static void checkNull(Object var0) {
      if (var0 != null) {
         throw new IllegalArgumentException("non-null reference");
      }
   }

   public static void checkState(boolean var0) {
      if (!var0) {
         throw new IllegalStateException();
      }
   }

   public static void checkState(boolean var0, Object var1) {
      if (!var0) {
         throw new IllegalStateException(String.valueOf(var1));
      }
   }
}
