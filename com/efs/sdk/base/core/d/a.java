package com.efs.sdk.base.core.d;

public final class a {
   public String a;
   public byte b = 2;
   public int c = 0;
   public String d = "none";
   public int e = 1;
   long f = 0L;
   int g = 1;

   a(String var1, byte var2) {
      this.a = var1;
      if (var2 > 0 && 3 >= var2) {
         this.b = var2;
      } else {
         throw new IllegalArgumentException("log protocol flag invalid : ".concat(String.valueOf((int)var2)));
      }
   }
}
