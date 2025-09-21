package com.google.common.util.concurrent;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class NullnessCasts {
   private NullnessCasts() {
   }

   @ParametricNullness
   static <T> T uncheckedCastNullableTToT(@CheckForNull T var0) {
      return (T)var0;
   }

   @ParametricNullness
   static <T> T uncheckedNull() {
      return null;
   }
}
