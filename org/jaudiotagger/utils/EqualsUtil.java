package org.jaudiotagger.utils;

public final class EqualsUtil {
   public static boolean areEqual(char var0, char var1) {
      boolean var2;
      if (var0 == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean areEqual(double var0, double var2) {
      boolean var4;
      if (Double.doubleToLongBits(var0) == Double.doubleToLongBits(var2)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public static boolean areEqual(float var0, float var1) {
      boolean var2;
      if (Float.floatToIntBits(var0) == Float.floatToIntBits(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean areEqual(long var0, long var2) {
      boolean var4;
      if (var0 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public static boolean areEqual(Object var0, Object var1) {
      boolean var2;
      if (var0 == null) {
         if (var1 == null) {
            var2 = true;
         } else {
            var2 = false;
         }
      } else {
         var2 = var0.equals(var1);
      }

      return var2;
   }

   public static boolean areEqual(boolean var0, boolean var1) {
      if (var0 == var1) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }
}
