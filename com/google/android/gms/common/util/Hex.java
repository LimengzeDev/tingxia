package com.google.android.gms.common.util;

public class Hex {
   private static final char[] zza = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
   private static final char[] zzb = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

   public static String bytesToStringLowercase(byte[] var0) {
      int var1 = var0.length;
      char[] var5 = new char[var1 + var1];
      int var2 = 0;

      for (int var7 = 0; var2 < var0.length; var2++) {
         int var3 = var0[var2] & 255;
         int var4 = var7 + 1;
         char[] var6 = zzb;
         var5[var7] = var6[var3 >>> 4];
         var7 = var4 + 1;
         var5[var4] = var6[var3 & 15];
      }

      return new String(var5);
   }

   public static String bytesToStringUppercase(byte[] var0) {
      return bytesToStringUppercase(var0, false);
   }

   public static String bytesToStringUppercase(byte[] var0, boolean var1) {
      int var3 = var0.length;
      StringBuilder var5 = new StringBuilder(var3 + var3);

      for (int var2 = 0; var2 < var3 && (!var1 || var2 != var3 - 1 || (var0[var2] & 255) != 0); var2++) {
         char[] var4 = zza;
         var5.append(var4[(var0[var2] & 240) >>> 4]);
         var5.append(var4[var0[var2] & 15]);
      }

      return var5.toString();
   }

   public static byte[] stringToBytes(String var0) throws IllegalArgumentException {
      int var3 = var0.length();
      if (var3 % 2 != 0) {
         throw new IllegalArgumentException("Hex string has odd number of characters");
      } else {
         byte[] var4 = new byte[var3 / 2];
         int var1 = 0;

         while (var1 < var3) {
            int var2 = var1 + 2;
            var4[var1 / 2] = (byte)Integer.parseInt(var0.substring(var1, var2), 16);
            var1 = var2;
         }

         return var4;
      }
   }
}
