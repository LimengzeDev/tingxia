package com.google.android.exoplayer2.util;

import android.os.Looper;
import android.text.TextUtils;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;

public final class Assertions {
   private Assertions() {
   }

   @Pure
   public static void checkArgument(boolean var0) {
      if (!var0) {
         throw new IllegalArgumentException();
      }
   }

   @Pure
   public static void checkArgument(boolean var0, Object var1) {
      if (!var0) {
         throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   @Pure
   public static int checkIndex(int var0, int var1, int var2) {
      if (var0 >= var1 && var0 < var2) {
         return var0;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Pure
   public static void checkMainThread() {
      if (Looper.myLooper() != Looper.getMainLooper()) {
         throw new IllegalStateException("Not in applications main thread");
      }
   }

   @EnsuresNonNull({"#1"})
   @Pure
   public static String checkNotEmpty(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         return var0;
      } else {
         throw new IllegalArgumentException();
      }
   }

   @EnsuresNonNull({"#1"})
   @Pure
   public static String checkNotEmpty(String var0, Object var1) {
      if (!TextUtils.isEmpty(var0)) {
         return var0;
      } else {
         throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   @EnsuresNonNull({"#1"})
   @Pure
   public static <T> T checkNotNull(T var0) {
      Objects.requireNonNull(var0);
      return (T)var0;
   }

   @EnsuresNonNull({"#1"})
   @Pure
   public static <T> T checkNotNull(T var0, Object var1) {
      if (var0 != null) {
         return (T)var0;
      } else {
         throw new NullPointerException(String.valueOf(var1));
      }
   }

   @Pure
   public static void checkState(boolean var0) {
      if (!var0) {
         throw new IllegalStateException();
      }
   }

   @Pure
   public static void checkState(boolean var0, Object var1) {
      if (!var0) {
         throw new IllegalStateException(String.valueOf(var1));
      }
   }

   @EnsuresNonNull({"#1"})
   @Pure
   public static <T> T checkStateNotNull(T var0) {
      if (var0 != null) {
         return (T)var0;
      } else {
         throw new IllegalStateException();
      }
   }

   @EnsuresNonNull({"#1"})
   @Pure
   public static <T> T checkStateNotNull(T var0, Object var1) {
      if (var0 != null) {
         return (T)var0;
      } else {
         throw new IllegalStateException(String.valueOf(var1));
      }
   }
}
