package com.google.android.material.color;

final class MathUtils {
   private MathUtils() {
   }

   static float clamp(float var0, float var1, float var2) {
      return Math.min(Math.max(var2, var0), var1);
   }

   public static float differenceDegrees(float var0, float var1) {
      return 180.0F - Math.abs(Math.abs(var0 - var1) - 180.0F);
   }

   public static float lerp(float var0, float var1, float var2) {
      return (1.0F - var2) * var0 + var2 * var1;
   }

   public static float sanitizeDegrees(float var0) {
      if (var0 < 0.0F) {
         return var0 % 360.0F + 360.0F;
      } else {
         float var1 = var0;
         if (var0 >= 360.0F) {
            var1 = var0 % 360.0F;
         }

         return var1;
      }
   }

   public static int sanitizeDegrees(int var0) {
      if (var0 < 0) {
         return var0 % 360 + 360;
      } else {
         int var1 = var0;
         if (var0 >= 360) {
            var1 = var0 % 360;
         }

         return var1;
      }
   }

   static float toDegrees(float var0) {
      return var0 * 180.0F / (float) Math.PI;
   }

   static float toRadians(float var0) {
      return var0 / 180.0F * (float) Math.PI;
   }
}
