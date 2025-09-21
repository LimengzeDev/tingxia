package com.google.android.material.color;

final class Blend {
   private static final float HARMONIZE_MAX_DEGREES = 15.0F;
   private static final float HARMONIZE_PERCENTAGE = 0.5F;

   private Blend() {
   }

   public static int blendCam16Ucs(int var0, int var1, float var2) {
      Cam16 var7 = Cam16.fromInt(var0);
      Cam16 var6 = Cam16.fromInt(var1);
      float var3 = var7.getJStar();
      float var4 = var7.getAStar();
      float var5 = var7.getBStar();
      return Cam16.fromUcs(var3 + (var6.getJStar() - var3) * var2, var4 + (var6.getAStar() - var4) * var2, var5 + (var6.getBStar() - var5) * var2).getInt();
   }

   public static int blendHctHue(int var0, int var1, float var2) {
      Cam16 var3 = Cam16.fromInt(blendCam16Ucs(var0, var1, var2));
      Cam16 var4 = Cam16.fromInt(var0);
      return Hct.from(var3.getHue(), var4.getChroma(), ColorUtils.lstarFromInt(var0)).toInt();
   }

   public static int harmonize(int var0, int var1) {
      Hct var3 = Hct.fromInt(var0);
      Hct var4 = Hct.fromInt(var1);
      float var2 = Math.min(MathUtils.differenceDegrees(var3.getHue(), var4.getHue()) * 0.5F, 15.0F);
      return Hct.from(MathUtils.sanitizeDegrees(var3.getHue() + var2 * rotationDirection(var3.getHue(), var4.getHue())), var3.getChroma(), var3.getTone())
         .toInt();
   }

   private static float rotationDirection(float var0, float var1) {
      float var5 = var1 - var0;
      float var3 = var5 + 360.0F;
      float var2 = var5 - 360.0F;
      float var4 = Math.abs(var5);
      var1 = Math.abs(var3);
      float var6 = Math.abs(var2);
      var0 = 1.0F;
      if (var4 <= var1 && var4 <= var6) {
         if (!((double)var5 >= 0.0)) {
            var0 = -1.0F;
         }

         return var0;
      } else if (var1 <= var4 && var1 <= var6) {
         if (!((double)var3 >= 0.0)) {
            var0 = -1.0F;
         }

         return var0;
      } else {
         if (!((double)var2 >= 0.0)) {
            var0 = -1.0F;
         }

         return var0;
      }
   }
}
