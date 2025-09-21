package org.litepal.exceptions;

public class DataSupportException extends RuntimeException {
   private static final long serialVersionUID = 1L;

   public DataSupportException(String var1) {
      super(var1);
   }

   public DataSupportException(String var1, Throwable var2) {
      super(var1, var2);
   }
}
