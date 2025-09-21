package com.umeng.analytics.pro;

public class aq {
   public static final byte a(byte var0, int var1, boolean var2) {
      return (byte)a((int)var0, var1, var2);
   }

   public static final int a(int var0, int var1, boolean var2) {
      return var2 ? var0 | 1 << var1 : b(var0, var1);
   }

   public static final int a(byte[] var0) {
      return a(var0, 0);
   }

   public static final int a(byte[] var0, int var1) {
      byte var2 = var0[var1];
      byte var4 = var0[var1 + 1];
      byte var3 = var0[var1 + 2];
      return var0[var1 + 3] & 0xFF | (var2 & 0xFF) << 24 | (var4 & 0xFF) << 16 | (var3 & 0xFF) << 8;
   }

   public static final long a(long var0, int var2, boolean var3) {
      return var3 ? var0 | 1L << var2 : b(var0, var2);
   }

   public static final short a(short var0, int var1, boolean var2) {
      return (short)a((int)var0, var1, var2);
   }

   public static final void a(int var0, byte[] var1) {
      a(var0, var1, 0);
   }

   public static final void a(int var0, byte[] var1, int var2) {
      var1[var2] = (byte)(var0 >> 24 & 0xFF);
      var1[var2 + 1] = (byte)(var0 >> 16 & 0xFF);
      var1[var2 + 2] = (byte)(var0 >> 8 & 0xFF);
      var1[var2 + 3] = (byte)(var0 & 0xFF);
   }

   public static final boolean a(byte var0, int var1) {
      return a((int)var0, var1);
   }

   public static final boolean a(int var0, int var1) {
      boolean var2 = true;
      if ((var0 & 1 << var1) == 0) {
         var2 = false;
      }

      return var2;
   }

   public static final boolean a(long var0, int var2) {
      boolean var3;
      if ((var0 & 1L << var2) != 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static final boolean a(short var0, int var1) {
      return a((int)var0, var1);
   }

   public static final byte b(byte var0, int var1) {
      return (byte)b((int)var0, var1);
   }

   public static final int b(int var0, int var1) {
      return var0 & ~(1 << var1);
   }

   public static final long b(long var0, int var2) {
      return var0 & ~(1L << var2);
   }

   public static final short b(short var0, int var1) {
      return (short)b((int)var0, var1);
   }
}
