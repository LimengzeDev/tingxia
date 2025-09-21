package com.google.common.util.concurrent;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class UncheckedTimeoutException extends RuntimeException {
   private static final long serialVersionUID = 0L;

   public UncheckedTimeoutException() {
   }

   public UncheckedTimeoutException(@CheckForNull String var1) {
      super(var1);
   }

   public UncheckedTimeoutException(@CheckForNull String var1, @CheckForNull Throwable var2) {
      super(var1, var2);
   }

   public UncheckedTimeoutException(@CheckForNull Throwable var1) {
      super(var1);
   }
}
