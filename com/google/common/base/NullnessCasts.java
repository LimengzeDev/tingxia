package com.google.common.base;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class NullnessCasts {
   private NullnessCasts() {
   }

   @ParametricNullness
   static <T> T uncheckedCastNullableTToT(@CheckForNull T var0) {
      return (T)var0;
   }
}
