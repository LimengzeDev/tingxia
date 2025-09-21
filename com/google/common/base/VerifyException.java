package com.google.common.base;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class VerifyException extends RuntimeException {
   public VerifyException() {
   }

   public VerifyException(@CheckForNull String var1) {
      super(var1);
   }

   public VerifyException(@CheckForNull String var1, @CheckForNull Throwable var2) {
      super(var1, var2);
   }

   public VerifyException(@CheckForNull Throwable var1) {
      super(var1);
   }
}
