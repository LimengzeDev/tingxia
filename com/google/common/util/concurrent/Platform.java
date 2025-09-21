package com.google.common.util.concurrent;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class Platform {
   private Platform() {
   }

   static boolean isInstanceOfThrowableClass(@CheckForNull Throwable var0, Class<? extends Throwable> var1) {
      return var1.isInstance(var0);
   }
}
