package com.danikula.videocache;

import java.util.Objects;

public final class Preconditions {
   public static void checkAllNotNull(Object... var0) {
      int var2 = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         Objects.requireNonNull(var0[var1]);
      }
   }

   static void checkArgument(boolean var0) {
      if (!var0) {
         throw new IllegalArgumentException();
      }
   }

   static void checkArgument(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static <T> T checkNotNull(T var0) {
      Objects.requireNonNull(var0);
      return (T)var0;
   }

   public static <T> T checkNotNull(T var0, String var1) {
      Objects.requireNonNull(var0, var1);
      return (T)var0;
   }
}
