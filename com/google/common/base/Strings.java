package com.google.common.base;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Strings {
   private Strings() {
   }

   public static String commonPrefix(CharSequence var0, CharSequence var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      int var3 = Math.min(var0.length(), var1.length());
      int var2 = 0;

      while (var2 < var3 && var0.charAt(var2) == var1.charAt(var2)) {
         var2++;
      }

      int var4 = var2 - 1;
      if (!validSurrogatePairAt(var0, var4) && !validSurrogatePairAt(var1, var4)) {
         return var0.subSequence(0, var2).toString();
      } else {
         var3 = var2 - 1;
         return var0.subSequence(0, var3).toString();
      }
   }

   public static String commonSuffix(CharSequence var0, CharSequence var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      int var3 = Math.min(var0.length(), var1.length());
      int var2 = 0;

      while (var2 < var3 && var0.charAt(var0.length() - var2 - 1) == var1.charAt(var1.length() - var2 - 1)) {
         var2++;
      }

      if (!validSurrogatePairAt(var0, var0.length() - var2 - 1) && !validSurrogatePairAt(var1, var1.length() - var2 - 1)) {
         return var0.subSequence(var0.length() - var2, var0.length()).toString();
      } else {
         var3 = var2 - 1;
         return var0.subSequence(var0.length() - var3, var0.length()).toString();
      }
   }

   @CheckForNull
   public static String emptyToNull(@CheckForNull String var0) {
      return Platform.emptyToNull(var0);
   }

   public static boolean isNullOrEmpty(@CheckForNull String var0) {
      return Platform.stringIsNullOrEmpty(var0);
   }

   public static String lenientFormat(@CheckForNull String var0, @CheckForNull Object... var1) {
      String var5 = String.valueOf(var0);
      int var4 = 0;
      Object[] var6;
      if (var1 == null) {
         var6 = new Object[]{"(Object[])null"};
      } else {
         int var2 = 0;

         while (true) {
            var6 = var1;
            if (var2 >= var1.length) {
               break;
            }

            var1[var2] = lenientToString(var1[var2]);
            var2++;
         }
      }

      StringBuilder var7 = new StringBuilder(var5.length() + var6.length * 16);
      int var3 = 0;

      int var8;
      for (var8 = var4; var8 < var6.length; var8++) {
         var4 = var5.indexOf("%s", var3);
         if (var4 == -1) {
            break;
         }

         var7.append(var5, var3, var4);
         var7.append(var6[var8]);
         var3 = var4 + 2;
      }

      var7.append(var5, var3, var5.length());
      if (var8 < var6.length) {
         var7.append(" [");
         var3 = var8 + 1;
         var7.append(var6[var8]);

         for (int var9 = var3; var9 < var6.length; var9++) {
            var7.append(", ");
            var7.append(var6[var9]);
         }

         var7.append(']');
      }

      return var7.toString();
   }

   private static String lenientToString(@CheckForNull Object var0) {
      if (var0 == null) {
         return "null";
      } else {
         try {
            return var0.toString();
         } catch (Exception var5) {
            String var2 = var0.getClass().getName();
            var0 = Integer.toHexString(System.identityHashCode(var0));
            StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 1 + String.valueOf(var0).length());
            var3.append(var2);
            var3.append('@');
            var3.append(var0);
            var2 = var3.toString();
            Logger var11 = Logger.getLogger("com.google.common.base.Strings");
            Level var4 = Level.WARNING;
            var0 = String.valueOf(var2);
            if (var0.length() != 0) {
               var0 = "Exception during lenientFormat for ".concat(var0);
            } else {
               var0 = new String("Exception during lenientFormat for ");
            }

            var11.log(var4, var0, (Throwable)var5);
            String var1 = var5.getClass().getName();
            StringBuilder var9 = new StringBuilder(String.valueOf(var2).length() + 9 + String.valueOf(var1).length());
            var9.append("<");
            var9.append(var2);
            var9.append(" threw ");
            var9.append(var1);
            var9.append(">");
            return var9.toString();
         }
      }
   }

   public static String nullToEmpty(@CheckForNull String var0) {
      return Platform.nullToEmpty(var0);
   }

   public static String padEnd(String var0, int var1, char var2) {
      Preconditions.checkNotNull(var0);
      if (var0.length() >= var1) {
         return var0;
      } else {
         StringBuilder var4 = new StringBuilder(var1);
         var4.append(var0);

         for (int var3 = var0.length(); var3 < var1; var3++) {
            var4.append(var2);
         }

         return var4.toString();
      }
   }

   public static String padStart(String var0, int var1, char var2) {
      Preconditions.checkNotNull(var0);
      if (var0.length() >= var1) {
         return var0;
      } else {
         StringBuilder var4 = new StringBuilder(var1);

         for (int var3 = var0.length(); var3 < var1; var3++) {
            var4.append(var2);
         }

         var4.append(var0);
         return var4.toString();
      }
   }

   public static String repeat(String var0, int var1) {
      Preconditions.checkNotNull(var0);
      boolean var4 = true;
      if (var1 <= 1) {
         if (var1 < 0) {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "invalid count: %s", var1);
         if (var1 == 0) {
            var0 = "";
         }

         return var0;
      } else {
         int var2 = var0.length();
         long var5 = (long)var2 * (long)var1;
         int var3 = (int)var5;
         if ((long)var3 != var5) {
            StringBuilder var8 = new StringBuilder(51);
            var8.append("Required array size too large: ");
            var8.append(var5);
            throw new ArrayIndexOutOfBoundsException(var8.toString());
         } else {
            char[] var7 = new char[var3];
            var0.getChars(0, var2, var7, 0);
            var1 = var2;

            while (true) {
               var2 = var3 - var1;
               if (var1 >= var2) {
                  System.arraycopy(var7, 0, var7, var1, var2);
                  return new String(var7);
               }

               System.arraycopy(var7, 0, var7, var1, var1);
               var1 <<= 1;
            }
         }
      }
   }

   static boolean validSurrogatePairAt(CharSequence var0, int var1) {
      boolean var2 = true;
      if (var1 < 0 || var1 > var0.length() - 2 || !Character.isHighSurrogate(var0.charAt(var1)) || !Character.isLowSurrogate(var0.charAt(var1 + 1))) {
         var2 = false;
      }

      return var2;
   }
}
