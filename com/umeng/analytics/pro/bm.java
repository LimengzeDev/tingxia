package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

public class bm extends bs {
   private static final bx d = new bx("");
   private static final bn e = new bn("", (byte)0, (short)0);
   private static final byte[] f;
   private static final byte h = -126;
   private static final byte i = 1;
   private static final byte j = 31;
   private static final byte k = -32;
   private static final int l = 5;
   byte[] a;
   byte[] b;
   byte[] c;
   private ar m = new ar(15);
   private short n = 0;
   private bn o = null;
   private Boolean p = null;
   private final long q;
   private byte[] r;

   static {
      byte[] var0 = new byte[16];
      f = var0;
      var0[0] = 0;
      var0[2] = 1;
      var0[3] = 3;
      var0[6] = 4;
      var0[8] = 5;
      var0[10] = 6;
      var0[4] = 7;
      var0[11] = 8;
      var0[15] = 9;
      var0[14] = 10;
      var0[13] = 11;
      var0[12] = 12;
   }

   public bm(cg var1) {
      this(var1, -1L);
   }

   public bm(cg var1, long var2) {
      super(var1);
      this.a = new byte[5];
      this.b = new byte[10];
      this.r = new byte[1];
      this.c = new byte[1];
      this.q = var2;
   }

   private int E() throws az {
      int var3 = this.g.h();
      byte var1 = 0;
      int var2 = 0;
      if (var3 >= 5) {
         byte[] var6 = this.g.f();
         int var4 = this.g.g();
         var3 = 0;
         var1 = 0;

         while (true) {
            byte var5 = var6[var4 + var2];
            var3 |= (var5 & 127) << var1;
            if ((var5 & 128) != 128) {
               this.g.a(var2 + 1);
               break;
            }

            var1 += 7;
            var2++;
         }
      } else {
         byte var11 = 0;
         var2 = var1;
         var1 = var11;

         while (true) {
            var11 = this.u();
            var2 |= (var11 & 127) << var1;
            if ((var11 & 128) != 128) {
               var3 = var2;
               break;
            }

            var1 += 7;
         }
      }

      return var3;
   }

   private long F() throws az {
      int var2 = this.g.h();
      int var1 = 0;
      byte var3 = 0;
      long var5 = 0L;
      if (var2 >= 10) {
         byte[] var7 = this.g.f();
         int var4 = this.g.g();
         var5 = 0L;
         byte var10 = 0;
         var1 = var3;

         while (true) {
            var3 = var7[var4 + var1];
            var5 |= (long)(var3 & 127) << var10;
            if ((var3 & 128) != 128) {
               this.g.a(var1 + 1);
               break;
            }

            var10 += 7;
            var1++;
         }
      } else {
         while (true) {
            byte var9 = this.u();
            var5 |= (long)(var9 & 127) << var1;
            if ((var9 & 128) != 128) {
               break;
            }

            var1 += 7;
         }
      }

      return var5;
   }

   private long a(byte[] var1) {
      return ((long)var1[7] & 255L) << 56
         | ((long)var1[6] & 255L) << 48
         | ((long)var1[5] & 255L) << 40
         | ((long)var1[4] & 255L) << 32
         | ((long)var1[3] & 255L) << 24
         | ((long)var1[2] & 255L) << 16
         | ((long)var1[1] & 255L) << 8
         | 255L & (long)var1[0];
   }

   private void a(long var1, byte[] var3, int var4) {
      var3[var4 + 0] = (byte)((int)(var1 & 255L));
      var3[var4 + 1] = (byte)((int)(var1 >> 8 & 255L));
      var3[var4 + 2] = (byte)((int)(var1 >> 16 & 255L));
      var3[var4 + 3] = (byte)((int)(var1 >> 24 & 255L));
      var3[var4 + 4] = (byte)((int)(var1 >> 32 & 255L));
      var3[var4 + 5] = (byte)((int)(var1 >> 40 & 255L));
      var3[var4 + 6] = (byte)((int)(var1 >> 48 & 255L));
      var3[var4 + 7] = (byte)((int)(var1 >> 56 & 255L));
   }

   private void a(bn var1, byte var2) throws az {
      byte var3 = var2;
      if (var2 == -1) {
         var3 = this.e(var1.b);
      }

      if (var1.c > this.n && var1.c - this.n <= 15) {
         this.d(var3 | var1.c - this.n << 4);
      } else {
         this.b(var3);
         this.a(var1.c);
      }

      this.n = var1.c;
   }

   private void a(byte[] var1, int var2, int var3) throws az {
      this.b(var3);
      this.g.b(var1, var2, var3);
   }

   private void b(byte var1) throws az {
      this.r[0] = var1;
      this.g.b(this.r);
   }

   private void b(int var1) throws az {
      int var2;
      for (var2 = 0; (var1 & -128) != 0; var2++) {
         this.a[var2] = (byte)(var1 & 127 | 128);
         var1 >>>= 7;
      }

      this.a[var2] = (byte)var1;
      this.g.b(this.a, 0, var2 + 1);
   }

   private void b(long var1) throws az {
      int var3;
      for (var3 = 0; (-128L & var1) != 0L; var3++) {
         this.b[var3] = (byte)((int)(127L & var1 | 128L));
         var1 >>>= 7;
      }

      this.b[var3] = (byte)((int)var1);
      this.g.b(this.b, 0, var3 + 1);
   }

   private int c(int var1) {
      return var1 >> 31 ^ var1 << 1;
   }

   private long c(long var1) {
      return var1 >> 63 ^ var1 << 1;
   }

   private boolean c(byte var1) {
      var1 &= 15;
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != 1) {
         if (var1 == 2) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   private byte d(byte var1) throws bt {
      var1 = (byte)(var1 & 15);
      switch (var1) {
         case 0:
            return 0;
         case 1:
         case 2:
            return 2;
         case 3:
            return 3;
         case 4:
            return 6;
         case 5:
            return 8;
         case 6:
            return 10;
         case 7:
            return 4;
         case 8:
            return 11;
         case 9:
            return 15;
         case 10:
            return 14;
         case 11:
            return 13;
         case 12:
            return 12;
         default:
            StringBuilder var2 = new StringBuilder();
            var2.append("don't know what type: ");
            var2.append((int)var1);
            throw new bt(var2.toString());
      }
   }

   private long d(long var1) {
      return -(var1 & 1L) ^ var1 >>> 1;
   }

   private void d(int var1) throws az {
      this.b((byte)var1);
   }

   private byte e(byte var1) {
      return f[var1];
   }

   private byte[] e(int var1) throws az {
      if (var1 == 0) {
         return new byte[0];
      } else {
         byte[] var2 = new byte[var1];
         this.g.d(var2, 0, var1);
         return var2;
      }
   }

   private void f(int var1) throws bt {
      if (var1 >= 0) {
         long var2 = this.q;
         if (var2 != -1L && (long)var1 > var2) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Length exceeded max allowed: ");
            var5.append(var1);
            throw new bt(var5.toString());
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Negative length: ");
         var4.append(var1);
         throw new bt(var4.toString());
      }
   }

   private int g(int var1) {
      return -(var1 & 1) ^ var1 >>> 1;
   }

   @Override
   public ByteBuffer A() throws az {
      int var1 = this.E();
      this.f(var1);
      if (var1 == 0) {
         return ByteBuffer.wrap(new byte[0]);
      } else {
         byte[] var2 = new byte[var1];
         this.g.d(var2, 0, var1);
         return ByteBuffer.wrap(var2);
      }
   }

   @Override
   public void B() {
      this.m.c();
      this.n = 0;
   }

   @Override
   public void a() throws az {
   }

   @Override
   public void a(byte var1) throws az {
      this.b(var1);
   }

   protected void a(byte var1, int var2) throws az {
      if (var2 <= 14) {
         this.d(this.e(var1) | var2 << 4);
      } else {
         this.d(this.e(var1) | 240);
         this.b(var2);
      }
   }

   @Override
   public void a(double var1) throws az {
      byte[] var3 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0};
      this.a(Double.doubleToLongBits(var1), var3, 0);
      this.g.b(var3);
   }

   @Override
   public void a(int var1) throws az {
      this.b(this.c(var1));
   }

   @Override
   public void a(long var1) throws az {
      this.b(this.c(var1));
   }

   @Override
   public void a(bn var1) throws az {
      if (var1.b == 2) {
         this.o = var1;
      } else {
         this.a(var1, (byte)-1);
      }
   }

   @Override
   public void a(bo var1) throws az {
      this.a(var1.a, var1.b);
   }

   @Override
   public void a(bp var1) throws az {
      if (var1.c == 0) {
         this.d(0);
      } else {
         this.b(var1.c);
         byte var2 = this.e(var1.a);
         this.d(this.e(var1.b) | var2 << 4);
      }
   }

   @Override
   public void a(bq var1) throws az {
      this.b((byte)-126);
      this.d(var1.b << 5 & -32 | 1);
      this.b(var1.c);
      this.a(var1.a);
   }

   @Override
   public void a(bw var1) throws az {
      this.a(var1.a, var1.b);
   }

   @Override
   public void a(bx var1) throws az {
      this.m.a(this.n);
      this.n = 0;
   }

   @Override
   public void a(String var1) throws az {
      try {
         byte[] var3 = var1.getBytes("UTF-8");
         this.a(var3, 0, var3.length);
      } catch (UnsupportedEncodingException var2) {
         throw new az("UTF-8 not supported!");
      }
   }

   @Override
   public void a(ByteBuffer var1) throws az {
      int var2 = var1.limit();
      int var3 = var1.position();
      this.a(var1.array(), var1.position() + var1.arrayOffset(), var2 - var3);
   }

   @Override
   public void a(short var1) throws az {
      this.b(this.c((int)var1));
   }

   @Override
   public void a(boolean var1) throws az {
      bn var4 = this.o;
      byte var3 = 1;
      byte var2 = 1;
      if (var4 != null) {
         if (!var1) {
            var2 = 2;
         }

         this.a(var4, var2);
         this.o = null;
      } else {
         if (var1) {
            var2 = var3;
         } else {
            var2 = 2;
         }

         this.b(var2);
      }
   }

   @Override
   public void b() throws az {
      this.n = this.m.a();
   }

   @Override
   public void c() throws az {
   }

   @Override
   public void d() throws az {
      this.b((byte)0);
   }

   @Override
   public void e() throws az {
   }

   @Override
   public void f() throws az {
   }

   @Override
   public void g() throws az {
   }

   @Override
   public bq h() throws az {
      int var2 = this.u();
      if (var2 == -126) {
         byte var3 = this.u();
         var2 = (byte)(var3 & 31);
         if (var2 == 1) {
            byte var1 = (byte)(var3 >> 5 & 3);
            var2 = this.E();
            return new bq(this.z(), var1, var2);
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Expected version 1 but got ");
            var7.append((int)var2);
            throw new bt(var7.toString());
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Expected protocol id ");
         var4.append(Integer.toHexString(-126));
         var4.append(" but got ");
         var4.append(Integer.toHexString(var2));
         throw new bt(var4.toString());
      }
   }

   @Override
   public void i() throws az {
   }

   @Override
   public bx j() throws az {
      this.m.a(this.n);
      this.n = 0;
      return d;
   }

   @Override
   public void k() throws az {
      this.n = this.m.a();
   }

   @Override
   public bn l() throws az {
      byte var1 = this.u();
      if (var1 == 0) {
         return e;
      } else {
         short var4 = (short)((var1 & 240) >> 4);
         short var3;
         if (var4 == 0) {
            var3 = this.v();
         } else {
            var3 = (short)(this.n + var4);
         }

         byte var2 = (byte)(var1 & 15);
         bn var6 = new bn("", this.d(var2), var3);
         if (this.c(var1)) {
            Boolean var5;
            if (var2 == 1) {
               var5 = Boolean.TRUE;
            } else {
               var5 = Boolean.FALSE;
            }

            this.p = var5;
         }

         this.n = var6.c;
         return var6;
      }
   }

   @Override
   public void m() throws az {
   }

   @Override
   public bp n() throws az {
      int var2 = this.E();
      byte var1;
      if (var2 == 0) {
         var1 = 0;
      } else {
         var1 = this.u();
      }

      return new bp(this.d((byte)(var1 >> 4)), this.d((byte)(var1 & 15)), var2);
   }

   @Override
   public void o() throws az {
   }

   @Override
   public bo p() throws az {
      byte var1 = this.u();
      int var3 = var1 >> 4 & 15;
      int var2 = var3;
      if (var3 == 15) {
         var2 = this.E();
      }

      return new bo(this.d(var1), var2);
   }

   @Override
   public void q() throws az {
   }

   @Override
   public bw r() throws az {
      return new bw(this.p());
   }

   @Override
   public void s() throws az {
   }

   @Override
   public boolean t() throws az {
      Boolean var3 = this.p;
      if (var3 != null) {
         boolean var4 = var3;
         this.p = null;
         return var4;
      } else {
         byte var1 = this.u();
         boolean var2 = true;
         if (var1 != 1) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public byte u() throws az {
      byte var1;
      if (this.g.h() > 0) {
         var1 = this.g.f()[this.g.g()];
         this.g.a(1);
      } else {
         this.g.d(this.c, 0, 1);
         var1 = this.c[0];
      }

      return var1;
   }

   @Override
   public short v() throws az {
      return (short)this.g(this.E());
   }

   @Override
   public int w() throws az {
      return this.g(this.E());
   }

   @Override
   public long x() throws az {
      return this.d(this.F());
   }

   @Override
   public double y() throws az {
      byte[] var1 = new byte[8];
      this.g.d(var1, 0, 8);
      return Double.longBitsToDouble(this.a(var1));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public String z() throws az {
      int var2 = this.E();
      this.f(var2);
      if (var2 == 0) {
         return "";
      } else {
         int var1;
         try {
            var1 = this.g.h();
         } catch (UnsupportedEncodingException var6) {
            boolean var10001 = false;
            throw new az("UTF-8 not supported!");
         }

         if (var1 >= var2) {
            try {
               String var3 = new String(this.g.f(), this.g.g(), var2, "UTF-8");
               this.g.a(var2);
               return var3;
            } catch (UnsupportedEncodingException var4) {
               boolean var7 = false;
            }
         } else {
            try {
               return new String(this.e(var2), "UTF-8");
            } catch (UnsupportedEncodingException var5) {
               boolean var8 = false;
            }
         }

         throw new az("UTF-8 not supported!");
      }
   }

   public static class a implements bu {
      private final long a;

      public a() {
         this.a = -1L;
      }

      public a(int var1) {
         this.a = (long)var1;
      }

      @Override
      public bs a(cg var1) {
         return new bm(var1, this.a);
      }
   }

   private static class b {
      public static final byte a = 1;
      public static final byte b = 2;
      public static final byte c = 3;
      public static final byte d = 4;
      public static final byte e = 5;
      public static final byte f = 6;
      public static final byte g = 7;
      public static final byte h = 8;
      public static final byte i = 9;
      public static final byte j = 10;
      public static final byte k = 11;
      public static final byte l = 12;
   }
}
