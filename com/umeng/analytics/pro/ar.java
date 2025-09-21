package com.umeng.analytics.pro;

public class ar {
   private short[] a;
   private int b = -1;

   public ar(int var1) {
      this.a = new short[var1];
   }

   private void d() {
      short[] var2 = this.a;
      short[] var1 = new short[var2.length * 2];
      System.arraycopy(var2, 0, var1, 0, var2.length);
      this.a = var1;
   }

   public short a() {
      short[] var2 = this.a;
      int var1 = this.b--;
      return var2[var1];
   }

   public void a(short var1) {
      if (this.a.length == this.b + 1) {
         this.d();
      }

      short[] var3 = this.a;
      int var2 = this.b + 1;
      this.b = var2;
      var3[var2] = var1;
   }

   public short b() {
      return this.a[this.b];
   }

   public void c() {
      this.b = -1;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("<ShortStack vector:[");

      for (int var1 = 0; var1 < this.a.length; var1++) {
         if (var1 != 0) {
            var2.append(" ");
         }

         if (var1 == this.b) {
            var2.append(">>");
         }

         var2.append(this.a[var1]);
         if (var1 == this.b) {
            var2.append("<<");
         }
      }

      var2.append("]>");
      return var2.toString();
   }
}
