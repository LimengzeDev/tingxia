package com.google.android.material.color;

final class Cam16 {
   static final float[][] CAM16RGB_TO_XYZ = new float[][]{
      {1.8620678F, -1.0112547F, 0.14918678F}, {0.38752654F, 0.62144744F, -0.00897398F}, {-0.0158415F, -0.03412294F, 1.0499644F}
   };
   static final float[][] XYZ_TO_CAM16RGB;
   private final float astar;
   private final float bstar;
   private final float chroma;
   private final float hue;
   private final float j;
   private final float jstar;
   private final float m;
   private final float q;
   private final float s;

   static {
      float[] var0 = new float[]{-0.002079F, 0.048952F, 0.953127F};
      XYZ_TO_CAM16RGB = new float[][]{{0.401288F, 0.650173F, -0.051461F}, {-0.250268F, 1.204414F, 0.045854F}, var0};
   }

   private Cam16(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.hue = var1;
      this.chroma = var2;
      this.j = var3;
      this.q = var4;
      this.m = var5;
      this.s = var6;
      this.jstar = var7;
      this.astar = var8;
      this.bstar = var9;
   }

   public static Cam16 fromInt(int var0) {
      return fromIntInViewingConditions(var0, ViewingConditions.DEFAULT);
   }

   static Cam16 fromIntInViewingConditions(int var0, ViewingConditions var1) {
      float var11 = ColorUtils.linearized((float)((0xFF0000 & var0) >> 16) / 255.0F) * 100.0F;
      float var12 = ColorUtils.linearized((float)((0xFF00 & var0) >> 8) / 255.0F) * 100.0F;
      float var10 = ColorUtils.linearized((float)(var0 & 0xFF) / 255.0F) * 100.0F;
      float var9 = 0.41233894F * var11 + 0.35762063F * var12 + 0.18051042F * var10;
      float var8 = 0.2126F * var11 + 0.7152F * var12 + 0.0722F * var10;
      float var14 = var11 * 0.01932141F + var12 * 0.11916382F + var10 * 0.9503448F;
      float[][] var20 = XYZ_TO_CAM16RGB;
      float var18 = var20[0][0];
      float var19 = var20[0][1];
      var10 = var20[0][2];
      float var16 = var20[1][0];
      float var17 = var20[1][1];
      float var15 = var20[1][2];
      float var13 = var20[2][0];
      var12 = var20[2][1];
      var11 = var20[2][2];
      var10 = var1.getRgbD()[0] * (var18 * var9 + var19 * var8 + var10 * var14);
      var15 = var1.getRgbD()[1] * (var16 * var9 + var17 * var8 + var15 * var14);
      var11 = var1.getRgbD()[2] * (var9 * var13 + var8 * var12 + var14 * var11);
      var8 = (float)Math.pow((double)(var1.getFl() * Math.abs(var10)) / 100.0, 0.42);
      var12 = (float)Math.pow((double)(var1.getFl() * Math.abs(var15)) / 100.0, 0.42);
      var9 = (float)Math.pow((double)(var1.getFl() * Math.abs(var11)) / 100.0, 0.42);
      var8 = Math.signum(var10) * 400.0F * var8 / (var8 + 27.13F);
      var10 = Math.signum(var15) * 400.0F * var12 / (var12 + 27.13F);
      var12 = Math.signum(var11) * 400.0F * var9 / (var9 + 27.13F);
      double var6 = (double)var8;
      double var4 = (double)var10;
      double var2 = (double)var12;
      var11 = (float)(var6 * 11.0 + var4 * -12.0 + var2) / 11.0F;
      var9 = (float)((double)(var8 + var10) - var2 * 2.0) / 9.0F;
      var13 = var10 * 20.0F;
      var10 = (var8 * 20.0F + var13 + 21.0F * var12) / 20.0F;
      var12 = (var8 * 40.0F + var13 + var12) / 20.0F;
      var4 = (double)var9;
      var2 = (double)var11;
      var9 = (float)Math.atan2(var4, var2) * 180.0F / (float) Math.PI;
      if (var9 < 0.0F) {
         var8 = var9 + 360.0F;
      } else {
         var8 = var9;
         if (var9 >= 360.0F) {
            var8 = var9 - 360.0F;
         }
      }

      var11 = (float) Math.PI * var8 / 180.0F;
      var16 = (float)Math.pow((double)(var12 * var1.getNbb() / var1.getAw()), (double)(var1.getC() * var1.getZ())) * 100.0F;
      var14 = 4.0F / var1.getC();
      var15 = (float)Math.sqrt((double)(var16 / 100.0F));
      var13 = var1.getAw();
      var12 = var1.getFlRoot();
      if ((double)var8 < 20.14) {
         var9 = 360.0F + var8;
      } else {
         var9 = var8;
      }

      var9 = (float)(Math.cos(Math.toRadians((double)var9) + 2.0) + 3.8)
         * 0.25F
         * 3846.1538F
         * var1.getNc()
         * var1.getNcb()
         * (float)Math.hypot(var2, var4)
         / (var10 + 0.305F);
      var17 = (float)Math.pow(1.64 - Math.pow(0.29, (double)var1.getN()), 0.73) * (float)Math.pow((double)var9, 0.9);
      var10 = var17 * (float)Math.sqrt((double)var16 / 100.0);
      var9 = var10 * var1.getFlRoot();
      var17 = (float)Math.sqrt((double)(var17 * var1.getC() / (var1.getAw() + 4.0F)));
      var18 = 1.7F * var16 / (0.007F * var16 + 1.0F);
      var19 = (float)Math.log1p((double)(0.0228F * var9)) * 43.85965F;
      var2 = (double)var11;
      return new Cam16(
         var8, var10, var16, var14 * var15 * (var13 + 4.0F) * var12, var9, var17 * 50.0F, var18, var19 * (float)Math.cos(var2), var19 * (float)Math.sin(var2)
      );
   }

   static Cam16 fromJch(float var0, float var1, float var2) {
      return fromJchInViewingConditions(var0, var1, var2, ViewingConditions.DEFAULT);
   }

   private static Cam16 fromJchInViewingConditions(float var0, float var1, float var2, ViewingConditions var3) {
      float var8 = 4.0F / var3.getC();
      double var4 = (double)var0 / 100.0;
      float var9 = (float)Math.sqrt(var4);
      float var13 = var3.getAw();
      float var10 = var3.getFlRoot();
      float var12 = var1 * var3.getFlRoot();
      float var11 = (float)Math.sqrt((double)(var1 / (float)Math.sqrt(var4) * var3.getC() / (var3.getAw() + 4.0F)));
      float var6 = (float) Math.PI * var2 / 180.0F;
      float var7 = 1.7F * var0 / (0.007F * var0 + 1.0F);
      float var14 = (float)Math.log1p((double)var12 * 0.0228) * 43.85965F;
      var4 = (double)var6;
      return new Cam16(
         var2, var1, var0, var8 * var9 * (var13 + 4.0F) * var10, var12, var11 * 50.0F, var7, var14 * (float)Math.cos(var4), var14 * (float)Math.sin(var4)
      );
   }

   public static Cam16 fromUcs(float var0, float var1, float var2) {
      return fromUcsInViewingConditions(var0, var1, var2, ViewingConditions.DEFAULT);
   }

   public static Cam16 fromUcsInViewingConditions(float var0, float var1, float var2, ViewingConditions var3) {
      double var6 = (double)var1;
      double var4 = (double)var2;
      double var8 = Math.expm1(Math.hypot(var6, var4) * 0.0228F) / 0.0228F / (double)var3.getFlRoot();
      var6 = Math.atan2(var4, var6) * (180.0 / Math.PI);
      var4 = var6;
      if (var6 < 0.0) {
         var4 = var6 + 360.0;
      }

      return fromJchInViewingConditions(var0 / (1.0F - (var0 - 100.0F) * 0.007F), (float)var8, (float)var4, var3);
   }

   float distance(Cam16 var1) {
      float var3 = this.getJStar() - var1.getJStar();
      float var2 = this.getAStar() - var1.getAStar();
      float var4 = this.getBStar() - var1.getBStar();
      return (float)(Math.pow(Math.sqrt((double)(var3 * var3 + var2 * var2 + var4 * var4)), 0.63) * 1.41);
   }

   public float getAStar() {
      return this.astar;
   }

   public float getBStar() {
      return this.bstar;
   }

   public float getChroma() {
      return this.chroma;
   }

   public float getHue() {
      return this.hue;
   }

   public int getInt() {
      return this.viewed(ViewingConditions.DEFAULT);
   }

   public float getJ() {
      return this.j;
   }

   public float getJStar() {
      return this.jstar;
   }

   public float getM() {
      return this.m;
   }

   public float getQ() {
      return this.q;
   }

   public float getS() {
      return this.s;
   }

   int viewed(ViewingConditions var1) {
      float var4;
      if ((double)this.getChroma() != 0.0 && (double)this.getJ() != 0.0) {
         var4 = this.getChroma() / (float)Math.sqrt((double)this.getJ() / 100.0);
      } else {
         var4 = 0.0F;
      }

      float var6 = (float)Math.pow((double)var4 / Math.pow(1.64 - Math.pow(0.29, (double)var1.getN()), 0.73), 1.1111111111111112);
      double var2 = (double)(this.getHue() * (float) Math.PI / 180.0F);
      float var5 = (float)(Math.cos(2.0 + var2) + 3.8);
      var4 = var1.getAw();
      float var9 = (float)Math.pow((double)this.getJ() / 100.0, 1.0 / (double)var1.getC() / (double)var1.getZ());
      float var7 = var1.getNc();
      float var8 = var1.getNcb();
      var4 = var4 * var9 / var1.getNbb();
      var9 = (float)Math.sin(var2);
      float var10 = (float)Math.cos(var2);
      var6 = (0.305F + var4) * 23.0F * var6 / (var5 * 0.25F * 3846.1538F * var7 * var8 * 23.0F + 11.0F * var6 * var10 + var6 * 108.0F * var9);
      var5 = var10 * var6;
      var7 = var6 * var9;
      var8 = var4 * 460.0F;
      var4 = (451.0F * var5 + var8 + 288.0F * var7) / 1403.0F;
      var6 = (var8 - 891.0F * var5 - 261.0F * var7) / 1403.0F;
      var9 = (var8 - var5 * 220.0F - var7 * 6300.0F) / 1403.0F;
      var7 = (float)Math.max(0.0, (double)Math.abs(var4) * 27.13 / (400.0 - (double)Math.abs(var4)));
      var4 = Math.signum(var4);
      var5 = 100.0F / var1.getFl();
      var8 = (float)Math.pow((double)var7, 2.380952380952381);
      var10 = (float)Math.max(0.0, (double)Math.abs(var6) * 27.13 / (400.0 - (double)Math.abs(var6)));
      var6 = Math.signum(var6);
      var7 = 100.0F / var1.getFl();
      var10 = (float)Math.pow((double)var10, 2.380952380952381);
      float var12 = (float)Math.max(0.0, (double)Math.abs(var9) * 27.13 / (400.0 - (double)Math.abs(var9)));
      var9 = Math.signum(var9);
      float var11 = 100.0F / var1.getFl();
      var12 = (float)Math.pow((double)var12, 2.380952380952381);
      var4 = var4 * var5 * var8 / var1.getRgbD()[0];
      var5 = var6 * var7 * var10 / var1.getRgbD()[1];
      var6 = var9 * var11 * var12 / var1.getRgbD()[2];
      float[][] var13 = CAM16RGB_TO_XYZ;
      return ColorUtils.intFromXyzComponents(
         var13[0][0] * var4 + var13[0][1] * var5 + var13[0][2] * var6,
         var13[1][0] * var4 + var13[1][1] * var5 + var13[1][2] * var6,
         var4 * var13[2][0] + var5 * var13[2][1] + var6 * var13[2][2]
      );
   }
}
