package com.google.vr.dynamite.client;

public final class d extends Exception {
   private final int a = 1;

   @Override
   public final String getMessage() {
      String var1;
      if (this.a != 1) {
         var1 = "Unknown error";
      } else {
         var1 = "Package not available";
      }

      StringBuilder var2 = new StringBuilder(var1.length() + 17);
      var2.append("LoaderException{");
      var2.append(var1);
      var2.append("}");
      return var2.toString();
   }
}
