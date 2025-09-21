package org.jaudiotagger.tag.vorbiscomment.util;

import org.jaudiotagger.audio.generic.Utils;

public class Base64Coder {
   private static final char[] map1 = new char[64];
   private static final byte[] map2;

   static {
      byte var3 = 0;
      char var0 = 'A';

      int var1;
      for (var1 = 0; var0 <= 'Z'; var1++) {
         map1[var1] = var0++;
      }

      for (char var5 = 'a'; var5 <= 'z'; var1++) {
         map1[var1] = var5++;
      }

      for (char var6 = '0'; var6 <= '9'; var1++) {
         map1[var1] = var6++;
      }

      char[] var4 = map1;
      var4[var1] = '+';
      var4[var1 + 1] = '/';
      map2 = new byte[128];
      var1 = 0;

      while (true) {
         byte[] var8 = map2;
         int var2 = var3;
         if (var1 >= var8.length) {
            while (var2 < 64) {
               map2[map1[var2]] = (byte)var2;
               var2++;
            }

            return;
         }

         var8[var1] = -1;
         var1++;
      }
   }

   public static byte[] decode(String var0) {
      return decode(var0.toCharArray());
   }

   public static byte[] decode(char[] var0) {
      int var3 = var0.length;
      if (var3 % 4 != 0) {
         throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
      } else {
         while (var3 > 0 && var0[var3 - 1] == '=') {
            var3--;
         }

         int var7 = var3 * 3 / 4;
         byte[] var10 = new byte[var7];
         int var1 = 0;
         int var2 = 0;

         while (var1 < var3) {
            int var4 = var1 + 1;
            char var9 = var0[var1];
            var1 = var4 + 1;
            char var8 = var0[var4];
            if (var9 != '\r' || var8 != '\n') {
               char var12;
               if (var1 < var3) {
                  int var5 = var1 + 1;
                  var12 = var0[var1];
                  var1 = var5;
               } else {
                  var12 = 65;
               }

               char var14;
               if (var1 < var3) {
                  int var6 = var1 + 1;
                  var14 = var0[var1];
                  var1 = var6;
               } else {
                  var14 = 'A';
               }

               if (var9 <= 127 && var8 <= 127 && var12 <= 127 && var14 <= 127) {
                  byte[] var11 = map2;
                  byte var18 = var11[var9];
                  byte var17 = var11[var8];
                  byte var16 = var11[var12];
                  byte var15 = var11[var14];
                  if (var18 >= 0 && var17 >= 0 && var16 >= 0 && var15 >= 0) {
                     var12 = var2 + 1;
                     var10[var2] = (byte)(var18 << 2 | var17 >>> 4);
                     var2 = var12;
                     if (var12 < var7) {
                        var10[var12] = (byte)((var17 & 15) << 4 | var16 >>> 2);
                        var2 = var12 + 1;
                     }

                     if (var2 < var7) {
                        var10[var2] = (byte)((var16 & 3) << 6 | var15);
                        var2++;
                     }
                     continue;
                  }

                  throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
               }

               throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }
         }

         return var10;
      }
   }

   public static String encode(String var0) {
      return new String(encode(Utils.getDefaultBytes(var0, "ISO-8859-1")));
   }

   public static char[] encode(byte[] var0) {
      int var8 = var0.length;
      int var7 = (var8 * 4 + 2) / 3;
      char[] var12 = new char[(var8 + 2) / 3 * 4];
      int var3 = 0;

      for (int var14 = 0; var3 < var8; var14++) {
         int var5 = var3 + 1;
         int var9 = var0[var3] & 255;
         if (var5 < var8) {
            var3 = var5 + 1;
            var5 = var0[var5] & 255;
         } else {
            var3 = var5;
            var5 = 0;
         }

         int var6;
         if (var3 < var8) {
            var6 = var0[var3] & 255;
            var3++;
         } else {
            var6 = 0;
         }

         int var10 = var14 + 1;
         char[] var11 = map1;
         var12[var14] = var11[var9 >>> 2];
         var14 = var10 + 1;
         var12[var10] = var11[(var9 & 3) << 4 | var5 >>> 4];
         byte var2 = 61;
         char var1;
         if (var14 < var7) {
            var1 = var11[(var5 & 15) << 2 | var6 >>> 6];
         } else {
            var1 = '=';
         }

         var12[var14] = var1;
         var14++;
         var1 = (char)var2;
         if (var14 < var7) {
            var1 = var11[var6 & 63];
         }

         var12[var14] = var1;
      }

      return var12;
   }
}
