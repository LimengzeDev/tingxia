package com.google.ar.core.exceptions;

public class FatalException extends RuntimeException {
   public FatalException() {
   }

   public FatalException(String var1) {
      super(var1);
   }

   public FatalException(String var1, Throwable var2) {
      super(var1, var2);
   }
}
