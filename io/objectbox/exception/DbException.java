package io.objectbox.exception;

public class DbException extends RuntimeException {
   private final int errorCode;

   public DbException(String var1) {
      super(var1);
      this.errorCode = 0;
   }

   public DbException(String var1, int var2) {
      super(var1);
      this.errorCode = var2;
   }

   public DbException(String var1, Throwable var2) {
      super(var1, var2);
      this.errorCode = 0;
   }

   public int getErrorCode() {
      return this.errorCode;
   }

   @Override
   public String toString() {
      String var1;
      if (this.errorCode == 0) {
         var1 = super.toString();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(super.toString());
         var2.append(" (error code ");
         var2.append(this.errorCode);
         var2.append(")");
         var1 = var2.toString();
      }

      return var1;
   }
}
