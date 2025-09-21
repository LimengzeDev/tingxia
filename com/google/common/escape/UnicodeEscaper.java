package com.google.common.escape;

import com.google.common.base.Preconditions;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class UnicodeEscaper extends Escaper {
   private static final int DEST_PAD = 32;

   protected UnicodeEscaper() {
   }

   protected static int codePointAt(CharSequence var0, int var1, int var2) {
      Preconditions.checkNotNull(var0);
      if (var1 < var2) {
         int var5 = var1 + 1;
         char var3 = var0.charAt(var1);
         if (var3 < '\ud800' || var3 > '\udfff') {
            return var3;
         } else if (var3 > '\udbff') {
            String var9 = String.valueOf(var0);
            StringBuilder var8 = new StringBuilder(String.valueOf(var9).length() + 88);
            var8.append("Unexpected low surrogate character '");
            var8.append(var3);
            var8.append("' with value ");
            var8.append((int)var3);
            var8.append(" at index ");
            var8.append(var5 - 1);
            var8.append(" in '");
            var8.append(var9);
            var8.append("'");
            throw new IllegalArgumentException(var8.toString());
         } else if (var5 == var2) {
            return -var3;
         } else {
            char var4 = var0.charAt(var5);
            if (Character.isLowSurrogate(var4)) {
               return Character.toCodePoint(var3, var4);
            } else {
               String var7 = String.valueOf(var0);
               StringBuilder var6 = new StringBuilder(String.valueOf(var7).length() + 89);
               var6.append("Expected low surrogate but got char '");
               var6.append(var4);
               var6.append("' with value ");
               var6.append((int)var4);
               var6.append(" at index ");
               var6.append(var5);
               var6.append(" in '");
               var6.append(var7);
               var6.append("'");
               throw new IllegalArgumentException(var6.toString());
            }
         }
      } else {
         throw new IndexOutOfBoundsException("Index exceeds specified range");
      }
   }

   private static char[] growBuffer(char[] var0, int var1, int var2) {
      if (var2 >= 0) {
         char[] var3 = new char[var2];
         if (var1 > 0) {
            System.arraycopy(var0, 0, var3, 0, var1);
         }

         return var3;
      } else {
         throw new AssertionError("Cannot increase internal buffer any further");
      }
   }

   @Override
   public String escape(String var1) {
      Preconditions.checkNotNull(var1);
      int var2 = var1.length();
      int var3 = this.nextEscapeIndex(var1, 0, var2);
      if (var3 != var2) {
         var1 = this.escapeSlow(var1, var3);
      }

      return var1;
   }

   @CheckForNull
   protected abstract char[] escape(int var1);

   protected final String escapeSlow(String var1, int var2) {
      int var8 = var1.length();
      char[] var10 = Platform.charBufferFromThreadLocal();
      int var4 = 0;
      int var3 = 0;
      int var5 = var2;
      var2 = var3;

      while (var5 < var8) {
         var3 = codePointAt(var1, var5, var8);
         if (var3 < 0) {
            throw new IllegalArgumentException("Trailing high surrogate at end of input");
         }

         char[] var12 = this.escape(var3);
         byte var16;
         if (Character.isSupplementaryCodePoint(var3)) {
            var16 = 2;
         } else {
            var16 = 1;
         }

         int var7 = var16 + var5;
         char[] var11 = var10;
         int var6 = var4;
         var16 = var2;
         if (var12 != null) {
            int var9 = var5 - var4;
            var6 = var2 + var9;
            var16 = var12.length + var6;
            var11 = var10;
            if (var10.length < var16) {
               var11 = growBuffer(var10, var2, var16 + (var8 - var5) + 32);
            }

            var16 = var2;
            if (var9 > 0) {
               var1.getChars(var4, var5, var11, var2);
               var16 = var6;
            }

            var2 = var16;
            if (var12.length > 0) {
               System.arraycopy(var12, 0, var11, var16, var12.length);
               var2 = var16 + var12.length;
            }

            var6 = var7;
            var16 = var2;
         }

         var5 = this.nextEscapeIndex(var1, var7, var8);
         var10 = var11;
         var4 = var6;
         var2 = var16;
      }

      var5 = var8 - var4;
      char[] var23 = var10;
      var3 = var2;
      if (var5 > 0) {
         var3 = var5 + var2;
         var23 = var10;
         if (var10.length < var3) {
            var23 = growBuffer(var10, var2, var3);
         }

         var1.getChars(var4, var8, var23, var2);
      }

      return new String(var23, 0, var3);
   }

   protected int nextEscapeIndex(CharSequence var1, int var2, int var3) {
      while (var2 < var3) {
         int var4 = codePointAt(var1, var2, var3);
         if (var4 >= 0 && this.escape(var4) == null) {
            byte var5;
            if (Character.isSupplementaryCodePoint(var4)) {
               var5 = 2;
            } else {
               var5 = 1;
            }

            var2 += var5;
            continue;
         }
         break;
      }

      return var2;
   }
}
