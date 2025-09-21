package com.umeng.analytics.pro;

public final class bq {
   public final String a;
   public final byte b;
   public final int c;

   public bq() {
      this("", (byte)0, 0);
   }

   public bq(String var1, byte var2, int var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public boolean a(bq var1) {
      boolean var2;
      if (this.a.equals(var1.a) && this.b == var1.b && this.c == var1.c) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof bq ? this.a((bq)var1) : false;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("<TMessage name:'");
      var1.append(this.a);
      var1.append("' type: ");
      var1.append(this.b);
      var1.append(" seqid:");
      var1.append(this.c);
      var1.append(">");
      return var1.toString();
   }
}
