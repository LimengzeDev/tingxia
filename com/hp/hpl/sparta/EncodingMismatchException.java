package com.hp.hpl.sparta;

public class EncodingMismatchException extends ParseException {
   private String declaredEncoding_;

   EncodingMismatchException(String var1, String var2, String var3) {
      char var4 = var2.charAt(var2.length() - 1);
      StringBuilder var5 = new StringBuilder();
      var5.append("encoding '");
      var5.append(var2);
      var5.append("' declared instead of of ");
      var5.append(var3);
      var5.append(" as expected");
      super(var1, 0, var4, var2, var5.toString());
      this.declaredEncoding_ = var2;
   }

   String getDeclaredEncoding() {
      return this.declaredEncoding_;
   }
}
