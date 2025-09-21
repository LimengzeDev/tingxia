package com.google.android.material.color;

import java.util.Arrays;

final class ColorUtils {
   private static final float[] WHITE_POINT_D65 = new float[]{95.047F, 100.0F, 108.883F};

   private ColorUtils() {
   }

   public static int blueFromInt(int var0) {
      return var0 & 0xFF;
   }

   public static float delinearized(float var0) {
      return var0 <= 0.0031308F ? var0 * 12.92F : (float)Math.pow((double)var0, 0.41666666F) * 1.055F - 0.055F;
   }

   public static int greenFromInt(int var0) {
      return (var0 & 0xFF00) >> 8;
   }

   public static String hexFromInt(int var0) {
      int var1 = redFromInt(var0);
      int var2 = blueFromInt(var0);
      return String.format("#%02x%02x%02x", var1, greenFromInt(var0), var2);
   }

   public static int intFromLab(double var0, double var2, double var4) {
      double var8 = (var0 + 16.0) / 116.0;
      double var10 = var2 / 500.0 + var8;
      double var6 = var8 - var4 / 200.0;
      var2 = var10 * var10 * var10;
      if (!(var2 > 0.008856451679035631)) {
         var2 = (var10 * 116.0 - 16.0) / 903.2962962962963;
      }

      if (var0 > 8.0) {
         var0 = var8 * var8 * var8;
      } else {
         var0 /= 903.2962962962963;
      }

      var4 = var6 * var6 * var6;
      if (!(var4 > 0.008856451679035631)) {
         var4 = (var6 * 116.0 - 16.0) / 903.2962962962963;
      }

      float[] var12 = WHITE_POINT_D65;
      var8 = (double)var12[0];
      var10 = (double)var12[1];
      var6 = (double)var12[2];
      return intFromXyzComponents((float)(var2 * var8), (float)(var0 * var10), (float)(var4 * var6));
   }

   public static int intFromLstar(float var0) {
      float var3 = (var0 + 16.0F) / 116.0F;
      float var1 = var3 * var3 * var3;
      boolean var4;
      if (var1 > 0.008856452F) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var5;
      if (var0 > 8.0F) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         var0 = var1;
      } else {
         var0 /= 903.2963F;
      }

      float var2;
      if (var4) {
         var2 = var1;
      } else {
         var2 = (var3 * 116.0F - 16.0F) / 903.2963F;
      }

      if (!var4) {
         var1 = (var3 * 116.0F - 16.0F) / 903.2963F;
      }

      float[] var6 = WHITE_POINT_D65;
      return intFromXyz(new float[]{var2 * var6[0], var0 * var6[1], var1 * var6[2]});
   }

   public static int intFromRgb(int var0, int var1, int var2) {
      return ((var0 & 0xFF) << 16 | 0xFF000000 | (var1 & 0xFF) << 8 | var2 & 0xFF) >>> 0;
   }

   public static int intFromXyz(float[] var0) {
      return intFromXyzComponents(var0[0], var0[1], var0[2]);
   }

   public static int intFromXyzComponents(float var0, float var1, float var2) {
      var0 /= 100.0F;
      float var3 = var1 / 100.0F;
      float var4 = var2 / 100.0F;
      var1 = delinearized(3.2406F * var0 + -1.5372F * var3 + -0.4986F * var4);
      var2 = delinearized(-0.9689F * var0 + 1.8758F * var3 + 0.0415F * var4);
      var0 = delinearized(var0 * 0.0557F + var3 * -0.204F + var4 * 1.057F);
      return intFromRgb(
         Math.max(Math.min(255, Math.round(var1 * 255.0F)), 0),
         Math.max(Math.min(255, Math.round(var2 * 255.0F)), 0),
         Math.max(Math.min(255, Math.round(var0 * 255.0F)), 0)
      );
   }

   public static double[] labFromInt(int var0) {
      float[] var9 = xyzFromInt(var0);
      float var7 = var9[1];
      float[] var8 = WHITE_POINT_D65;
      double var1 = (double)(var7 / var8[1]);
      if (var1 > 0.008856451679035631) {
         var1 = Math.cbrt(var1);
      } else {
         var1 = (var1 * 903.2962962962963 + 16.0) / 116.0;
      }

      double var3 = (double)(var9[0] / var8[0]);
      if (var3 > 0.008856451679035631) {
         var3 = Math.cbrt(var3);
      } else {
         var3 = (var3 * 903.2962962962963 + 16.0) / 116.0;
      }

      double var5 = (double)(var9[2] / var8[2]);
      if (var5 > 0.008856451679035631) {
         var5 = Math.cbrt(var5);
      } else {
         var5 = (var5 * 903.2962962962963 + 16.0) / 116.0;
      }

      return new double[]{116.0 * var1 - 16.0, (var3 - var1) * 500.0, (var1 - var5) * 200.0};
   }

   public static float linearized(float var0) {
      return var0 <= 0.04045F ? var0 / 12.92F : (float)Math.pow((double)((var0 + 0.055F) / 1.055F), 2.4F);
   }

   public static float lstarFromInt(int var0) {
      return (float)labFromInt(var0)[0];
   }

   public static int redFromInt(int var0) {
      return (var0 & 0xFF0000) >> 16;
   }

   public static final float[] whitePointD65() {
      return Arrays.copyOf(WHITE_POINT_D65, 3);
   }

   public static float[] xyzFromInt(int var0) {
      float var1 = linearized((float)redFromInt(var0) / 255.0F) * 100.0F;
      float var2 = linearized((float)greenFromInt(var0) / 255.0F) * 100.0F;
      float var3 = linearized((float)blueFromInt(var0) / 255.0F) * 100.0F;
      return new float[]{
         0.41233894F * var1 + 0.35762063F * var2 + 0.18051042F * var3,
         0.2126F * var1 + 0.7152F * var2 + 0.0722F * var3,
         var1 * 0.01932141F + var2 * 0.11916382F + var3 * 0.9503448F
      };
   }

   public static float yFromLstar(float var0) {
      if (var0 > 8.0F) {
         var0 = (float)Math.pow(((double)var0 + 16.0) / 116.0, 3.0);
      } else {
         var0 /= 903.2963F;
      }

      return var0 * 100.0F;
   }
}
