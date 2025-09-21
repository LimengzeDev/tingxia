package com.umeng.analytics.pro;

public class bn {
   public final String a;
   public final byte b;
   public final short c;

   public bn() {
      this("", (byte)0, (short)0);
   }

   public bn(String var1, byte var2, short var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public boolean a(bn var1) {
      boolean var2;
      if (this.b == var1.b && this.c == var1.c) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("<TField name:'");
      var1.append(this.a);
      var1.append("' type:");
      var1.append(this.b);
      var1.append(" field-id:");
      var1.append(this.c);
      var1.append(">");
      return var1.toString();
   }
}
