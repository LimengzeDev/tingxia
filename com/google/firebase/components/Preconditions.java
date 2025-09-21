package com.google.firebase.components;

import java.util.Objects;

public final class Preconditions {
   public static void checkArgument(boolean var0, String var1) {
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

   public static void checkState(boolean var0, String var1) {
      if (!var0) {
         throw new IllegalStateException(var1);
      }
   }
}
