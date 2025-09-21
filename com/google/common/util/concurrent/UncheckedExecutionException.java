package com.google.common.util.concurrent;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class UncheckedExecutionException extends RuntimeException {
   private static final long serialVersionUID = 0L;

   protected UncheckedExecutionException() {
   }

   protected UncheckedExecutionException(@CheckForNull String var1) {
      super(var1);
   }

   public UncheckedExecutionException(@CheckForNull String var1, @CheckForNull Throwable var2) {
      super(var1, var2);
   }

   public UncheckedExecutionException(@CheckForNull Throwable var1) {
      super(var1);
   }
}
