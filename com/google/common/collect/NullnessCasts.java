package com.google.common.collect;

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
   static <T> T unsafeNull() {
      return null;
   }
}
