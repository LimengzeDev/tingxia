package com.umeng.analytics.pro;

public final class cf extends cg {
   private byte[] a;
   private int b;
   private int c;

   public cf() {
   }

   public cf(byte[] var1) {
      this.a(var1);
   }

   public cf(byte[] var1, int var2, int var3) {
      this.c(var1, var2, var3);
   }

   @Override
   public int a(byte[] var1, int var2, int var3) throws ch {
      int var5 = this.h();
      int var4 = var3;
      if (var3 > var5) {
         var4 = var5;
      }

      if (var4 > 0) {
         System.arraycopy(this.a, this.b, var1, var2, var4);
         this.a(var4);
      }

      return var4;
   }

   @Override
   public void a(int var1) {
      this.b += var1;
   }

   public void a(byte[] var1) {
      this.c(var1, 0, var1.length);
   }

   @Override
   public boolean a() {
      return true;
   }

   @Override
   public void b() throws ch {
   }

   @Override
   public void b(byte[] var1, int var2, int var3) throws ch {
      throw new UnsupportedOperationException("No writing allowed!");
   }

   @Override
   public void c() {
   }

   public void c(byte[] var1, int var2, int var3) {
      this.a = var1;
      this.b = var2;
      this.c = var2 + var3;
   }

   public void e() {
      this.a = null;
   }

   @Override
   public byte[] f() {
      return this.a;
   }

   @Override
   public int g() {
      return this.b;
   }

   @Override
   public int h() {
      return this.c - this.b;
   }
}
