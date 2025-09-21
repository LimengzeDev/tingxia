package com.airbnb.lottie.utils;

public class GammaEvaluator {
   private static float EOCF_sRGB(float var0) {
      if (var0 <= 0.04045F) {
         var0 /= 12.92F;
      } else {
         var0 = (float)Math.pow((double)((var0 + 0.055F) / 1.055F), 2.4F);
      }

      return var0;
   }

   private static float OECF_sRGB(float var0) {
      if (var0 <= 0.0031308F) {
         var0 *= 12.92F;
      } else {
         var0 = (float)(Math.pow((double)var0, 0.41666666F) * 1.055F - 0.055F);
      }

      return var0;
   }

   public static int evaluate(float var0, int var1, int var2) {
      if (var1 == var2) {
         return var1;
      } else {
         float var3 = (float)(var1 >> 24 & 0xFF) / 255.0F;
         float var5 = (float)(var1 >> 16 & 0xFF) / 255.0F;
         float var6 = (float)(var1 >> 8 & 0xFF) / 255.0F;
         float var8 = (float)(var1 & 0xFF) / 255.0F;
         float var4 = (float)(var2 >> 24 & 0xFF) / 255.0F;
         float var10 = (float)(var2 >> 16 & 0xFF) / 255.0F;
         float var9 = (float)(var2 >> 8 & 0xFF) / 255.0F;
         float var7 = (float)(var2 & 0xFF) / 255.0F;
         var5 = EOCF_sRGB(var5);
         var6 = EOCF_sRGB(var6);
         var8 = EOCF_sRGB(var8);
         var10 = EOCF_sRGB(var10);
         var9 = EOCF_sRGB(var9);
         var7 = EOCF_sRGB(var7);
         var5 = OECF_sRGB(var5 + (var10 - var5) * var0);
         var6 = OECF_sRGB(var6 + (var9 - var6) * var0);
         var7 = OECF_sRGB(var8 + var0 * (var7 - var8));
         var1 = Math.round((var3 + (var4 - var3) * var0) * 255.0F);
         return Math.round(var5 * 255.0F) << 16 | var1 << 24 | Math.round(var6 * 255.0F) << 8 | Math.round(var7 * 255.0F);
      }
   }
}
