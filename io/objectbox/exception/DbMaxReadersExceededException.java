package io.objectbox.exception;

public class DbMaxReadersExceededException extends DbException {
   public DbMaxReadersExceededException(String var1) {
      super(var1);
   }

   public DbMaxReadersExceededException(String var1, int var2) {
      super(var1, var2);
   }
}
