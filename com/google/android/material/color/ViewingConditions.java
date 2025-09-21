package com.google.android.material.color;

final class ViewingConditions {
   public static final ViewingConditions DEFAULT = make(
      ColorUtils.whitePointD65(), (float)((double)ColorUtils.yFromLstar(50.0F) * 63.66197723675813 / 100.0), 50.0F, 2.0F, false
   );
   private final float aw;
   private final float c;
   private final float fl;
   private final float flRoot;
   private final float n;
   private final float nbb;
   private final float nc;
   private final float ncb;
   private final float[] rgbD;
   private final float z;

   private ViewingConditions(float var1, float var2, float var3, float var4, float var5, float var6, float[] var7, float var8, float var9, float var10) {
      this.n = var1;
      this.aw = var2;
      this.nbb = var3;
      this.ncb = var4;
      this.c = var5;
      this.nc = var6;
      this.rgbD = var7;
      this.fl = var8;
      this.flRoot = var9;
      this.z = var10;
   }

   static ViewingConditions make(float[] var0, float var1, float var2, float var3, boolean var4) {
      float[][] var13 = Cam16.XYZ_TO_CAM16RGB;
      float var8 = var0[0] * var13[0][0] + var0[1] * var13[0][1] + var0[2] * var13[0][2];
      float var9 = var0[0] * var13[1][0] + var0[1] * var13[1][1] + var0[2] * var13[1][2];
      float var10 = var0[0] * var13[2][0] + var0[1] * var13[2][1] + var0[2] * var13[2][2];
      float var11 = var3 / 10.0F + 0.8F;
      float var7;
      if ((double)var11 >= 0.9) {
         var7 = MathUtils.lerp(0.59F, 0.69F, (var11 - 0.9F) * 10.0F);
      } else {
         var7 = MathUtils.lerp(0.525F, 0.59F, (var11 - 0.8F) * 10.0F);
      }

      if (var4) {
         var3 = 1.0F;
      } else {
         var3 = (1.0F - (float)Math.exp((double)((-var1 - 42.0F) / 92.0F)) * 0.2777778F) * var11;
      }

      double var5 = (double)var3;
      if (var5 > 1.0) {
         var3 = 1.0F;
      } else if (var5 < 0.0) {
         var3 = 0.0F;
      }

      float[] var24 = new float[]{100.0F / var8 * var3 + 1.0F - var3, 100.0F / var9 * var3 + 1.0F - var3, 100.0F / var10 * var3 + 1.0F - var3};
      var3 = 1.0F / (5.0F * var1 + 1.0F);
      var3 = var3 * var3 * var3 * var3;
      float var12 = 1.0F - var3;
      var1 = var3 * var1 + 0.1F * var12 * var12 * (float)Math.cbrt((double)var1 * 5.0);
      var2 = ColorUtils.yFromLstar(var2) / var0[1];
      var5 = (double)var2;
      var12 = (float)Math.sqrt(var5);
      var3 = 0.725F / (float)Math.pow(var5, 0.2);
      float[] var14 = new float[]{
         (float)Math.pow((double)(var24[0] * var1 * var8) / 100.0, 0.42),
         (float)Math.pow((double)(var24[1] * var1 * var9) / 100.0, 0.42),
         (float)Math.pow((double)(var24[2] * var1 * var10) / 100.0, 0.42)
      };
      var0 = new float[]{var14[0] * 400.0F / (var14[0] + 27.13F), var14[1] * 400.0F / (var14[1] + 27.13F), var14[2] * 400.0F / (var14[2] + 27.13F)};
      return new ViewingConditions(
         var2, (var0[0] * 2.0F + var0[1] + var0[2] * 0.05F) * var3, var3, var3, var7, var11, var24, var1, (float)Math.pow((double)var1, 0.25), var12 + 1.48F
      );
   }

   public float getAw() {
      return this.aw;
   }

   float getC() {
      return this.c;
   }

   float getFl() {
      return this.fl;
   }

   public float getFlRoot() {
      return this.flRoot;
   }

   public float getN() {
      return this.n;
   }

   public float getNbb() {
      return this.nbb;
   }

   float getNc() {
      return this.nc;
   }

   float getNcb() {
      return this.ncb;
   }

   public float[] getRgbD() {
      return this.rgbD;
   }

   float getZ() {
      return this.z;
   }
}
