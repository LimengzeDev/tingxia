package com.google.common.util.concurrent;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class ExecutionError extends Error {
   private static final long serialVersionUID = 0L;

   protected ExecutionError() {
   }

   public ExecutionError(@CheckForNull Error var1) {
      super(var1);
   }

   protected ExecutionError(@CheckForNull String var1) {
      super(var1);
   }

   public ExecutionError(@CheckForNull String var1, @CheckForNull Error var2) {
      super(var1, var2);
   }
}
