package com.alibaba.fastjson.util;

import java.util.Arrays;

public class Base64 {
   public static final char[] CA;
   public static final int[] IA;

   static {
      char[] var2 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
      CA = var2;
      int[] var3 = new int[256];
      IA = var3;
      Arrays.fill(var3, -1);
      int var1 = var2.length;
      int var0 = 0;

      while (var0 < var1) {
         IA[CA[var0]] = var0++;
      }

      IA[61] = 0;
   }

   public static byte[] decodeFast(String var0) {
      int var2 = var0.length();
      byte var7 = 0;
      if (var2 == 0) {
         return new byte[0];
      } else {
         int var1 = var2 - 1;
         int var3 = 0;

         int var5;
         while (true) {
            var5 = var1;
            if (var3 >= var1) {
               break;
            }

            var5 = var1;
            if (IA[var0.charAt(var3) & 255] >= 0) {
               break;
            }

            var3++;
         }

         while (var5 > 0 && IA[var0.charAt(var5) & 255] < 0) {
            var5--;
         }

         byte var16;
         if (var0.charAt(var5) == '=') {
            if (var0.charAt(var5 - 1) == '=') {
               var16 = 2;
            } else {
               var16 = 1;
            }
         } else {
            var16 = 0;
         }

         int var4 = var5 - var3 + 1;
         int var6;
         if (var2 > 76) {
            if (var0.charAt(76) == '\r') {
               var2 = var4 / 78;
            } else {
               var2 = 0;
            }

            var6 = var2 << 1;
         } else {
            var6 = 0;
         }

         int var8 = ((var4 - var6) * 6 >> 3) - var16;
         byte[] var15 = new byte[var8];
         int var9 = var8 / 3;
         var2 = 0;
         var4 = 0;

         while (var2 < var9 * 3) {
            int var27;
            label66: {
               int[] var14 = IA;
               int var11 = var3 + 1;
               int var10 = var14[var0.charAt(var3)];
               var3 = var11 + 1;
               var11 = var14[var0.charAt(var11)];
               int var12 = var3 + 1;
               int var13 = var14[var0.charAt(var3)];
               var3 = var12 + 1;
               var11 = var10 << 18 | var11 << 12 | var13 << 6 | var14[var0.charAt(var12)];
               var12 = var2 + 1;
               var15[var2] = (byte)(var11 >> 16);
               var27 = var12 + 1;
               var15[var12] = (byte)(var11 >> 8);
               var15[var27] = (byte)var11;
               var2 = var4;
               if (var6 > 0) {
                  var2 = ++var4;
                  if (var4 == 19) {
                     var3 += 2;
                     var4 = 0;
                     break label66;
                  }
               }

               var4 = var2;
            }

            var2 = var27 + 1;
         }

         if (var2 < var8) {
            var6 = 0;
            var4 = var3;

            for (var3 = var7; var4 <= var5 - var16; var4++) {
               var3 |= IA[var0.charAt(var4)] << 18 - var6 * 6;
               var6++;
            }

            for (byte var17 = 16; var2 < var8; var2++) {
               var15[var2] = (byte)(var3 >> var17);
               var17 -= 8;
            }
         }

         return var15;
      }
   }

   public static byte[] decodeFast(String var0, int var1, int var2) {
      byte var7 = 0;
      if (var2 == 0) {
         return new byte[0];
      } else {
         int var4 = var1 + var2 - 1;
         int var3 = var1;

         int var5;
         while (true) {
            var5 = var4;
            if (var3 >= var4) {
               break;
            }

            var5 = var4;
            if (IA[var0.charAt(var3)] >= 0) {
               break;
            }

            var3++;
         }

         while (var5 > 0 && IA[var0.charAt(var5)] < 0) {
            var5--;
         }

         byte var16;
         if (var0.charAt(var5) == '=') {
            if (var0.charAt(var5 - 1) == '=') {
               var16 = 2;
            } else {
               var16 = 1;
            }
         } else {
            var16 = 0;
         }

         var4 = var5 - var3 + 1;
         int var6;
         if (var2 > 76) {
            if (var0.charAt(76) == '\r') {
               var2 = var4 / 78;
            } else {
               var2 = 0;
            }

            var6 = var2 << 1;
         } else {
            var6 = 0;
         }

         int var9 = ((var4 - var6) * 6 >> 3) - var16;
         byte[] var15 = new byte[var9];
         int var10 = var9 / 3;
         var2 = 0;
         int var8 = 0;
         var4 = var3;
         var3 = var8;

         while (var2 < var10 * 3) {
            label66: {
               int[] var14 = IA;
               int var11 = var4 + 1;
               int var28 = var14[var0.charAt(var4)];
               var4 = var11 + 1;
               var11 = var14[var0.charAt(var11)];
               int var12 = var4 + 1;
               int var13 = var14[var0.charAt(var4)];
               var4 = var12 + 1;
               var11 = var28 << 18 | var11 << 12 | var13 << 6 | var14[var0.charAt(var12)];
               var12 = var2 + 1;
               var15[var2] = (byte)(var11 >> 16);
               var8 = var12 + 1;
               var15[var12] = (byte)(var11 >> 8);
               var15[var8] = (byte)var11;
               var2 = var3;
               if (var6 > 0) {
                  var2 = ++var3;
                  if (var3 == 19) {
                     var4 += 2;
                     var3 = 0;
                     break label66;
                  }
               }

               var3 = var2;
            }

            var2 = var8 + 1;
         }

         if (var2 < var9) {
            var6 = 0;

            for (var3 = var7; var4 <= var5 - var16; var4++) {
               var3 |= IA[var0.charAt(var4)] << 18 - var6 * 6;
               var6++;
            }

            for (byte var17 = 16; var2 < var9; var2++) {
               var15[var2] = (byte)(var3 >> var17);
               var17 -= 8;
            }
         }

         return var15;
      }
   }

   public static byte[] decodeFast(char[] var0, int var1, int var2) {
      byte var7 = 0;
      if (var2 == 0) {
         return new byte[0];
      } else {
         int var4 = var1 + var2 - 1;
         int var3 = var1;

         int var5;
         while (true) {
            var5 = var4;
            if (var3 >= var4) {
               break;
            }

            var5 = var4;
            if (IA[var0[var3]] >= 0) {
               break;
            }

            var3++;
         }

         while (var5 > 0 && IA[var0[var5]] < 0) {
            var5--;
         }

         byte var16;
         if (var0[var5] == '=') {
            if (var0[var5 - 1] == '=') {
               var16 = 2;
            } else {
               var16 = 1;
            }
         } else {
            var16 = 0;
         }

         var4 = var5 - var3 + 1;
         int var6;
         if (var2 > 76) {
            if (var0[76] == '\r') {
               var2 = var4 / 78;
            } else {
               var2 = 0;
            }

            var6 = var2 << 1;
         } else {
            var6 = 0;
         }

         int var9 = ((var4 - var6) * 6 >> 3) - var16;
         byte[] var15 = new byte[var9];
         int var10 = var9 / 3;
         var2 = 0;
         int var8 = 0;
         var4 = var3;
         var3 = var8;

         while (var2 < var10 * 3) {
            label66: {
               int[] var14 = IA;
               int var11 = var4 + 1;
               int var28 = var14[var0[var4]];
               var4 = var11 + 1;
               var11 = var14[var0[var11]];
               int var12 = var4 + 1;
               int var13 = var14[var0[var4]];
               var4 = var12 + 1;
               var11 = var28 << 18 | var11 << 12 | var13 << 6 | var14[var0[var12]];
               var12 = var2 + 1;
               var15[var2] = (byte)(var11 >> 16);
               var8 = var12 + 1;
               var15[var12] = (byte)(var11 >> 8);
               var15[var8] = (byte)var11;
               var2 = var3;
               if (var6 > 0) {
                  var2 = ++var3;
                  if (var3 == 19) {
                     var4 += 2;
                     var3 = 0;
                     break label66;
                  }
               }

               var3 = var2;
            }

            var2 = var8 + 1;
         }

         if (var2 < var9) {
            var6 = 0;

            for (var3 = var7; var4 <= var5 - var16; var4++) {
               var3 |= IA[var0[var4]] << 18 - var6 * 6;
               var6++;
            }

            for (byte var17 = 16; var2 < var9; var2++) {
               var15[var2] = (byte)(var3 >> var17);
               var17 -= 8;
            }
         }

         return var15;
      }
   }
}
