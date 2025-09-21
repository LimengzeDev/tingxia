package com.umeng.analytics.pro;

public abstract class cg {
   public abstract int a(byte[] var1, int var2, int var3) throws ch;

   public void a(int var1) {
   }

   public abstract boolean a();

   public abstract void b() throws ch;

   public void b(byte[] var1) throws ch {
      this.b(var1, 0, var1.length);
   }

   public abstract void b(byte[] var1, int var2, int var3) throws ch;

   public abstract void c();

   public int d(byte[] var1, int var2, int var3) throws ch {
      int var4 = 0;

      while (var4 < var3) {
         int var5 = this.a(var1, var2 + var4, var3 - var4);
         if (var5 <= 0) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Cannot read. Remote side has closed. Tried to read ");
            var6.append(var3);
            var6.append(" bytes, but only got ");
            var6.append(var4);
            var6.append(" bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            throw new ch(var6.toString());
         }

         var4 += var5;
      }

      return var4;
   }

   public void d() throws ch {
   }

   public byte[] f() {
      return null;
   }

   public int g() {
      return 0;
   }

   public int h() {
      return -1;
   }

   public boolean i() {
      return this.a();
   }
}
