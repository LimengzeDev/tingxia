package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

public class bl extends bs {
   protected static final int a = -65536;
   protected static final int b = -2147418112;
   private static final bx h = new bx();
   protected boolean c = false;
   protected boolean d = true;
   protected int e;
   protected boolean f = false;
   private byte[] i = new byte[1];
   private byte[] j = new byte[2];
   private byte[] k = new byte[4];
   private byte[] l = new byte[8];
   private byte[] m = new byte[1];
   private byte[] n = new byte[2];
   private byte[] o = new byte[4];
   private byte[] p = new byte[8];

   public bl(cg var1) {
      this(var1, false, true);
   }

   public bl(cg var1, boolean var2, boolean var3) {
      super(var1);
      this.c = var2;
      this.d = var3;
   }

   private int a(byte[] var1, int var2, int var3) throws az {
      this.d(var3);
      return this.g.d(var1, var2, var3);
   }

   @Override
   public ByteBuffer A() throws az {
      int var1 = this.w();
      this.d(var1);
      if (this.g.h() >= var1) {
         ByteBuffer var3 = ByteBuffer.wrap(this.g.f(), this.g.g(), var1);
         this.g.a(var1);
         return var3;
      } else {
         byte[] var2 = new byte[var1];
         this.g.d(var2, 0, var1);
         return ByteBuffer.wrap(var2);
      }
   }

   @Override
   public void a() {
   }

   @Override
   public void a(byte var1) throws az {
      this.i[0] = var1;
      this.g.b(this.i, 0, 1);
   }

   @Override
   public void a(double var1) throws az {
      this.a(Double.doubleToLongBits(var1));
   }

   @Override
   public void a(int var1) throws az {
      byte[] var2 = this.k;
      var2[0] = (byte)(var1 >> 24 & 0xFF);
      var2[1] = (byte)(var1 >> 16 & 0xFF);
      var2[2] = (byte)(var1 >> 8 & 0xFF);
      var2[3] = (byte)(var1 & 0xFF);
      this.g.b(this.k, 0, 4);
   }

   @Override
   public void a(long var1) throws az {
      byte[] var3 = this.l;
      var3[0] = (byte)((int)(var1 >> 56 & 255L));
      var3[1] = (byte)((int)(var1 >> 48 & 255L));
      var3[2] = (byte)((int)(var1 >> 40 & 255L));
      var3[3] = (byte)((int)(var1 >> 32 & 255L));
      var3[4] = (byte)((int)(var1 >> 24 & 255L));
      var3[5] = (byte)((int)(var1 >> 16 & 255L));
      var3[6] = (byte)((int)(var1 >> 8 & 255L));
      var3[7] = (byte)((int)(var1 & 255L));
      this.g.b(this.l, 0, 8);
   }

   @Override
   public void a(bn var1) throws az {
      this.a(var1.b);
      this.a(var1.c);
   }

   @Override
   public void a(bo var1) throws az {
      this.a(var1.a);
      this.a(var1.b);
   }

   @Override
   public void a(bp var1) throws az {
      this.a(var1.a);
      this.a(var1.b);
      this.a(var1.c);
   }

   @Override
   public void a(bq var1) throws az {
      if (this.d) {
         this.a(-2147418112 | var1.b);
         this.a(var1.a);
         this.a(var1.c);
      } else {
         this.a(var1.a);
         this.a(var1.b);
         this.a(var1.c);
      }
   }

   @Override
   public void a(bw var1) throws az {
      this.a(var1.a);
      this.a(var1.b);
   }

   @Override
   public void a(bx var1) {
   }

   @Override
   public void a(String var1) throws az {
      try {
         byte[] var3 = var1.getBytes("UTF-8");
         this.a(var3.length);
         this.g.b(var3, 0, var3.length);
      } catch (UnsupportedEncodingException var2) {
         throw new az("JVM DOES NOT SUPPORT UTF-8");
      }
   }

   @Override
   public void a(ByteBuffer var1) throws az {
      int var2 = var1.limit() - var1.position();
      this.a(var2);
      this.g.b(var1.array(), var1.position() + var1.arrayOffset(), var2);
   }

   @Override
   public void a(short var1) throws az {
      byte[] var2 = this.j;
      var2[0] = (byte)(var1 >> 8 & 0xFF);
      var2[1] = (byte)(var1 & 255);
      this.g.b(this.j, 0, 2);
   }

   @Override
   public void a(boolean var1) throws az {
      this.a(var1);
   }

   public String b(int var1) throws az {
      try {
         this.d(var1);
         byte[] var2 = new byte[var1];
         this.g.d(var2, 0, var1);
         return new String(var2, "UTF-8");
      } catch (UnsupportedEncodingException var3) {
         throw new az("JVM DOES NOT SUPPORT UTF-8");
      }
   }

   @Override
   public void b() {
   }

   @Override
   public void c() {
   }

   public void c(int var1) {
      this.e = var1;
      this.f = true;
   }

   @Override
   public void d() throws az {
      this.a((byte)0);
   }

   protected void d(int var1) throws az {
      if (var1 >= 0) {
         if (this.f) {
            int var2 = this.e - var1;
            this.e = var2;
            if (var2 < 0) {
               StringBuilder var4 = new StringBuilder();
               var4.append("Message length exceeded: ");
               var4.append(var1);
               throw new bt(var4.toString());
            }
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Negative length: ");
         var3.append(var1);
         throw new bt(var3.toString());
      }
   }

   @Override
   public void e() {
   }

   @Override
   public void f() {
   }

   @Override
   public void g() {
   }

   @Override
   public bq h() throws az {
      int var1 = this.w();
      if (var1 < 0) {
         if ((-65536 & var1) == -2147418112) {
            return new bq(this.z(), (byte)(var1 & 0xFF), this.w());
         } else {
            throw new bt(4, "Bad version in readMessageBegin");
         }
      } else if (!this.c) {
         return new bq(this.b(var1), this.u(), this.w());
      } else {
         throw new bt(4, "Missing version in readMessageBegin, old client?");
      }
   }

   @Override
   public void i() {
   }

   @Override
   public bx j() {
      return h;
   }

   @Override
   public void k() {
   }

   @Override
   public bn l() throws az {
      byte var1 = this.u();
      short var2;
      if (var1 == 0) {
         var2 = 0;
      } else {
         var2 = this.v();
      }

      return new bn("", var1, var2);
   }

   @Override
   public void m() {
   }

   @Override
   public bp n() throws az {
      return new bp(this.u(), this.u(), this.w());
   }

   @Override
   public void o() {
   }

   @Override
   public bo p() throws az {
      return new bo(this.u(), this.w());
   }

   @Override
   public void q() {
   }

   @Override
   public bw r() throws az {
      return new bw(this.u(), this.w());
   }

   @Override
   public void s() {
   }

   @Override
   public boolean t() throws az {
      byte var1 = this.u();
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   @Override
   public byte u() throws az {
      if (this.g.h() >= 1) {
         byte var1 = this.g.f()[this.g.g()];
         this.g.a(1);
         return var1;
      } else {
         this.a(this.m, 0, 1);
         return this.m[0];
      }
   }

   @Override
   public short v() throws az {
      byte[] var3 = this.n;
      int var2 = this.g.h();
      int var1 = 0;
      if (var2 >= 2) {
         var3 = this.g.f();
         var1 = this.g.g();
         this.g.a(2);
      } else {
         this.a(this.n, 0, 2);
      }

      byte var4 = var3[var1];
      return (short)(var3[var1 + 1] & 255 | (var4 & 255) << 8);
   }

   @Override
   public int w() throws az {
      byte[] var5 = this.o;
      int var2 = this.g.h();
      int var1 = 0;
      if (var2 >= 4) {
         var5 = this.g.f();
         var1 = this.g.g();
         this.g.a(4);
      } else {
         this.a(this.o, 0, 4);
      }

      byte var6 = var5[var1];
      byte var4 = var5[var1 + 1];
      byte var3 = var5[var1 + 2];
      return var5[var1 + 3] & 0xFF | (var6 & 0xFF) << 24 | (var4 & 0xFF) << 16 | (var3 & 0xFF) << 8;
   }

   @Override
   public long x() throws az {
      byte[] var17 = this.p;
      int var2 = this.g.h();
      int var1 = 0;
      if (var2 >= 8) {
         var17 = this.g.f();
         var1 = this.g.g();
         this.g.a(8);
      } else {
         this.a(this.p, 0, 8);
      }

      long var7 = (long)(var17[var1] & 255);
      long var15 = (long)(var17[var1 + 1] & 255);
      long var3 = (long)(var17[var1 + 2] & 255);
      long var5 = (long)(var17[var1 + 3] & 255);
      long var11 = (long)(var17[var1 + 4] & 255);
      long var9 = (long)(var17[var1 + 5] & 255);
      long var13 = (long)(var17[var1 + 6] & 255);
      return (long)(var17[var1 + 7] & 255) | var7 << 56 | var15 << 48 | var3 << 40 | var5 << 32 | var11 << 24 | var9 << 16 | var13 << 8;
   }

   @Override
   public double y() throws az {
      return Double.longBitsToDouble(this.x());
   }

   @Override
   public String z() throws az {
      int var1 = this.w();
      if (this.g.h() >= var1) {
         try {
            String var2 = new String(this.g.f(), this.g.g(), var1, "UTF-8");
            this.g.a(var1);
            return var2;
         } catch (UnsupportedEncodingException var3) {
            throw new az("JVM DOES NOT SUPPORT UTF-8");
         }
      } else {
         return this.b(var1);
      }
   }

   public static class a implements bu {
      protected boolean a = false;
      protected boolean b = true;
      protected int c;

      public a() {
         this(false, true);
      }

      public a(boolean var1, boolean var2) {
         this(var1, var2, 0);
      }

      public a(boolean var1, boolean var2, int var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }

      @Override
      public bs a(cg var1) {
         bl var3 = new bl(var1, this.a, this.b);
         int var2 = this.c;
         if (var2 != 0) {
            var3.c(var2);
         }

         return var3;
      }
   }
}
