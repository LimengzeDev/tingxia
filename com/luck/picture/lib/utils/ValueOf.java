package com.luck.picture.lib.utils;

public class ValueOf {
   public static <T> T to(Object var0, T var1) {
      return (T)(var0 == null ? var1 : var0);
   }

   public static boolean toBoolean(Object var0) {
      return toBoolean(var0, false);
   }

   public static boolean toBoolean(Object var0, boolean var1) {
      if (var0 == null) {
         return false;
      } else {
         boolean var2;
         try {
            var2 = "false".equals(var0.toString().trim().trim());
         } catch (Exception var3) {
            return var1;
         }

         return var2 ^ true;
      }
   }

   public static double toDouble(Object var0) {
      return toDouble(var0, 0);
   }

   public static double toDouble(Object var0, int var1) {
      if (var0 == null) {
         return (double)var1;
      } else {
         double var2;
         try {
            var2 = Double.parseDouble(var0.toString().trim());
         } catch (Exception var4) {
            var2 = (double)var1;
         }

         return var2;
      }
   }

   public static float toFloat(Object var0) {
      return toFloat(var0, 0L);
   }

   public static float toFloat(Object var0, long var1) {
      if (var0 == null) {
         return (float)var1;
      } else {
         float var3;
         try {
            var3 = Float.parseFloat(var0.toString().trim());
         } catch (Exception var4) {
            var3 = (float)var1;
         }

         return var3;
      }
   }

   public static int toInt(Object var0) {
      return toInt(var0, 0);
   }

   public static int toInt(Object var0, int var1) {
      if (var0 == null) {
         return var1;
      } else {
         int var2;
         try {
            var0 = var0.toString().trim();
            if (var0.contains(".")) {
               return Integer.parseInt(var0.substring(0, var0.lastIndexOf(".")));
            }

            var2 = Integer.parseInt(var0);
         } catch (Exception var3) {
            return var1;
         }

         return var2;
      }
   }

   public static long toLong(Object var0) {
      return toLong(var0, 0L);
   }

   public static long toLong(Object var0, long var1) {
      if (var0 == null) {
         return var1;
      } else {
         long var3;
         try {
            var0 = var0.toString().trim();
            if (var0.contains(".")) {
               return Long.parseLong(var0.substring(0, var0.lastIndexOf(".")));
            }

            var3 = Long.parseLong(var0);
         } catch (Exception var5) {
            return var1;
         }

         return var3;
      }
   }

   public static String toString(Object var0) {
      try {
         var0 = var0.toString();
      } catch (Exception var1) {
         var0 = "";
      }

      return var0;
   }
}
