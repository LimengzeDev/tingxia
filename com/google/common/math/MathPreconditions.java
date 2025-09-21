package com.google.common.math;

import java.math.BigInteger;
import java.math.RoundingMode;

@ElementTypesAreNonnullByDefault
final class MathPreconditions {
   private MathPreconditions() {
   }

   static void checkInRangeForRoundingInputs(boolean var0, double var1, RoundingMode var3) {
      if (!var0) {
         String var4 = String.valueOf(var3);
         StringBuilder var5 = new StringBuilder(String.valueOf(var4).length() + 83);
         var5.append("rounded value is out of range for input ");
         var5.append(var1);
         var5.append(" and rounding mode ");
         var5.append(var4);
         throw new ArithmeticException(var5.toString());
      }
   }

   static void checkNoOverflow(boolean var0, String var1, int var2, int var3) {
      if (!var0) {
         StringBuilder var4 = new StringBuilder(String.valueOf(var1).length() + 36);
         var4.append("overflow: ");
         var4.append(var1);
         var4.append("(");
         var4.append(var2);
         var4.append(", ");
         var4.append(var3);
         var4.append(")");
         throw new ArithmeticException(var4.toString());
      }
   }

   static void checkNoOverflow(boolean var0, String var1, long var2, long var4) {
      if (!var0) {
         StringBuilder var6 = new StringBuilder(String.valueOf(var1).length() + 54);
         var6.append("overflow: ");
         var6.append(var1);
         var6.append("(");
         var6.append(var2);
         var6.append(", ");
         var6.append(var4);
         var6.append(")");
         throw new ArithmeticException(var6.toString());
      }
   }

   static double checkNonNegative(String var0, double var1) {
      if (var1 >= 0.0) {
         return var1;
      } else {
         StringBuilder var3 = new StringBuilder(String.valueOf(var0).length() + 40);
         var3.append(var0);
         var3.append(" (");
         var3.append(var1);
         var3.append(") must be >= 0");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   static int checkNonNegative(String var0, int var1) {
      if (var1 >= 0) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder(String.valueOf(var0).length() + 27);
         var2.append(var0);
         var2.append(" (");
         var2.append(var1);
         var2.append(") must be >= 0");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   static long checkNonNegative(String var0, long var1) {
      if (var1 >= 0L) {
         return var1;
      } else {
         StringBuilder var3 = new StringBuilder(String.valueOf(var0).length() + 36);
         var3.append(var0);
         var3.append(" (");
         var3.append(var1);
         var3.append(") must be >= 0");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   static BigInteger checkNonNegative(String var0, BigInteger var1) {
      if (var1.signum() >= 0) {
         return var1;
      } else {
         String var3 = String.valueOf(var1);
         StringBuilder var2 = new StringBuilder(String.valueOf(var0).length() + 16 + String.valueOf(var3).length());
         var2.append(var0);
         var2.append(" (");
         var2.append(var3);
         var2.append(") must be >= 0");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   static int checkPositive(String var0, int var1) {
      if (var1 > 0) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder(String.valueOf(var0).length() + 26);
         var2.append(var0);
         var2.append(" (");
         var2.append(var1);
         var2.append(") must be > 0");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   static long checkPositive(String var0, long var1) {
      if (var1 > 0L) {
         return var1;
      } else {
         StringBuilder var3 = new StringBuilder(String.valueOf(var0).length() + 35);
         var3.append(var0);
         var3.append(" (");
         var3.append(var1);
         var3.append(") must be > 0");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   static BigInteger checkPositive(String var0, BigInteger var1) {
      if (var1.signum() > 0) {
         return var1;
      } else {
         String var3 = String.valueOf(var1);
         StringBuilder var2 = new StringBuilder(String.valueOf(var0).length() + 15 + String.valueOf(var3).length());
         var2.append(var0);
         var2.append(" (");
         var2.append(var3);
         var2.append(") must be > 0");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   static void checkRoundingUnnecessary(boolean var0) {
      if (!var0) {
         throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
      }
   }
}
