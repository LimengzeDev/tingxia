package com.airbnb.lottie;

import java.util.Arrays;

public final class LottieResult<V> {
   private final Throwable exception;
   private final V value;

   public LottieResult(V var1) {
      this.value = (V)var1;
      this.exception = null;
   }

   public LottieResult(Throwable var1) {
      this.exception = var1;
      this.value = null;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LottieResult)) {
         return false;
      } else {
         var1 = var1;
         if (this.getValue() != null && this.getValue().equals(var1.getValue())) {
            return true;
         } else {
            return this.getException() != null && var1.getException() != null ? this.getException().toString().equals(this.getException().toString()) : false;
         }
      }
   }

   public Throwable getException() {
      return this.exception;
   }

   public V getValue() {
      return this.value;
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(new Object[]{this.getValue(), this.getException()});
   }
}
