package com.google.common.net;

import com.google.common.base.Preconditions;
import com.google.common.escape.UnicodeEscaper;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class PercentEscaper extends UnicodeEscaper {
   private static final char[] PLUS_SIGN = new char[]{'+'};
   private static final char[] UPPER_HEX_DIGITS = "0123456789ABCDEF".toCharArray();
   private final boolean plusForSpace;
   private final boolean[] safeOctets;

   public PercentEscaper(String var1, boolean var2) {
      Preconditions.checkNotNull(var1);
      if (!var1.matches(".*[0-9A-Za-z].*")) {
         var1 = String.valueOf(var1).concat("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
         if (var2 && var1.contains(" ")) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
         } else {
            this.plusForSpace = var2;
            this.safeOctets = createSafeOctets(var1);
         }
      } else {
         throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
      }
   }

   private static boolean[] createSafeOctets(String var0) {
      char[] var5 = var0.toCharArray();
      int var4 = var5.length;
      byte var3 = 0;
      int var2 = -1;

      for (int var1 = 0; var1 < var4; var1++) {
         var2 = Math.max(var5[var1], var2);
      }

      boolean[] var6 = new boolean[var2 + 1];
      var2 = var5.length;

      for (int var7 = var3; var7 < var2; var7++) {
         var6[var5[var7]] = true;
      }

      return var6;
   }

   @Override
   public String escape(String var1) {
      Preconditions.checkNotNull(var1);
      int var3 = var1.length();
      int var2 = 0;

      String var5;
      while (true) {
         var5 = var1;
         if (var2 >= var3) {
            break;
         }

         char var4 = var1.charAt(var2);
         boolean[] var6 = this.safeOctets;
         if (var4 >= var6.length || !var6[var4]) {
            var5 = this.escapeSlow(var1, var2);
            break;
         }

         var2++;
      }

      return var5;
   }

   @CheckForNull
   @Override
   protected char[] escape(int var1) {
      boolean[] var8 = this.safeOctets;
      if (var1 < var8.length && var8[var1]) {
         return null;
      } else if (var1 == 32 && this.plusForSpace) {
         return PLUS_SIGN;
      } else if (var1 <= 127) {
         char[] var31 = UPPER_HEX_DIGITS;
         char var21 = var31[var1 & 15];
         return new char[]{'%', var31[var1 >>> 4], var21};
      } else if (var1 <= 2047) {
         char[] var30 = UPPER_HEX_DIGITS;
         char var25 = var30[var1 & 15];
         var1 >>>= 4;
         char var20 = var30[var1 & 3 | 8];
         var1 >>>= 2;
         char var23 = var30[var1 & 15];
         return new char[]{'%', var30[var1 >>> 4 | 12], var23, '%', var20, var25};
      } else if (var1 <= 65535) {
         char[] var29 = UPPER_HEX_DIGITS;
         char var26 = var29[var1 & 15];
         var1 >>>= 4;
         char var19 = var29[var1 & 3 | 8];
         var1 >>>= 2;
         char var22 = var29[var1 & 15];
         var1 >>>= 4;
         char var24 = var29[var1 & 3 | 8];
         return new char[]{'%', 'E', var29[var1 >>> 2], '%', var24, var22, '%', var19, var26};
      } else if (var1 <= 1114111) {
         char[] var28 = UPPER_HEX_DIGITS;
         char var5 = var28[var1 & 15];
         var1 >>>= 4;
         char var3 = var28[var1 & 3 | 8];
         var1 >>>= 2;
         char var7 = var28[var1 & 15];
         var1 >>>= 4;
         char var6 = var28[var1 & 3 | 8];
         var1 >>>= 2;
         char var2 = var28[var1 & 15];
         var1 >>>= 4;
         char var4 = var28[var1 & 3 | 8];
         return new char[]{'%', 'F', var28[var1 >>> 2 & 7], '%', var4, var2, '%', var6, var7, '%', var3, var5};
      } else {
         StringBuilder var27 = new StringBuilder(43);
         var27.append("Invalid unicode character value ");
         var27.append(var1);
         throw new IllegalArgumentException(var27.toString());
      }
   }

   @Override
   protected int nextEscapeIndex(CharSequence var1, int var2, int var3) {
      Preconditions.checkNotNull(var1);

      while (var2 < var3) {
         char var4 = var1.charAt(var2);
         boolean[] var5 = this.safeOctets;
         if (var4 >= var5.length || !var5[var4]) {
            break;
         }

         var2++;
      }

      return var2;
   }
}
