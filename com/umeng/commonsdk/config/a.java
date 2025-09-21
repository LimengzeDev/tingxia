package com.umeng.commonsdk.config;

public class a {
   public static boolean a(int var0, int var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 >= 0) {
         if (var1 > 31) {
            var2 = var3;
         } else {
            var2 = var3;
            if ((var0 & 1 << var1) != 0) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   public static boolean a(long var0, int var2) {
      boolean var4 = false;
      boolean var3 = var4;
      if (var2 >= 0) {
         if (var2 > 63) {
            var3 = var4;
         } else {
            var3 = var4;
            if ((var0 & 1L << var2) != 0L) {
               var3 = true;
            }
         }
      }

      return var3;
   }

   public static int b(int var0, int var1) {
      return var0 | 1 << var1;
   }

   public static long b(long var0, int var2) {
      long var3 = var0;
      if (var2 >= 0) {
         if (var2 > 63) {
            var3 = var0;
         } else {
            var3 = var0 | 1L << var2;
         }
      }

      return var3;
   }

   public static int c(int var0, int var1) {
      return var0 & ~(1 << var1);
   }

   public static long c(long var0, int var2) {
      long var3 = var0;
      if (var2 >= 0) {
         if (var2 > 63) {
            var3 = var0;
         } else {
            var3 = var0 & ~(1L << var2);
         }
      }

      return var3;
   }
}
