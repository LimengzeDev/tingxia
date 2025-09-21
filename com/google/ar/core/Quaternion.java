package com.google.ar.core;

class Quaternion {
   public static final Quaternion a = new Quaternion();
   private float w;
   private float x = 0.0F;
   private float y = 0.0F;
   private float z = 0.0F;

   public Quaternion() {
      this.w = 1.0F;
      this.j(0.0F, 0.0F, 0.0F, 1.0F);
   }

   public Quaternion(float var1, float var2, float var3, float var4) {
      this.w = 1.0F;
      this.j(var1, var2, var3, var4);
   }

   public Quaternion(Quaternion var1) {
      this.w = 1.0F;
      this.j(var1.x, var1.y, var1.z, var1.w);
   }

   public static Quaternion g(Quaternion var0, Quaternion var1, float var2) {
      Quaternion var8 = new Quaternion();
      float var4 = var0.x * var1.x + var0.y * var1.y + var0.z * var1.z + var0.w * var1.w;
      float var3 = var4;
      Quaternion var7 = var1;
      if (var4 < 0.0F) {
         var7 = new Quaternion(var1);
         var3 = -var4;
         var7.x = -var7.x;
         var7.y = -var7.y;
         var7.z = -var7.z;
         var7.w = -var7.w;
      }

      var4 = (float)Math.acos((double)var3);
      var3 = (float)Math.sqrt((double)(1.0F - var3 * var3));
      if ((double)Math.abs(var3) > 0.001) {
         float var5 = 1.0F / var3;
         var3 = (float)Math.sin((double)((1.0F - var2) * var4)) * var5;
         var4 = (float)Math.sin((double)(var2 * var4)) * var5;
         var2 = var3;
         var3 = var4;
      } else {
         var4 = 1.0F - var2;
         var3 = var2;
         var2 = var4;
      }

      float var6 = var0.x * var2 + var7.x * var3;
      var8.x = var6;
      float var19 = var0.y * var2 + var7.y * var3;
      var8.y = var19;
      var4 = var0.z * var2 + var7.z * var3;
      var8.z = var4;
      var2 = var2 * var0.w + var3 * var7.w;
      var8.w = var2;
      var2 = (float)(1.0 / Math.sqrt((double)(var6 * var6 + var19 * var19 + var4 * var4 + var2 * var2)));
      var8.x *= var2;
      var8.y *= var2;
      var8.z *= var2;
      var8.w *= var2;
      return var8;
   }

   public static void i(Quaternion var0, float[] var1, int var2, float[] var3, int var4) {
      float var13 = var1[var2];
      float var14 = var1[var2 + 1];
      float var12 = var1[var2 + 2];
      float var10 = var0.x;
      float var9 = var0.y;
      float var11 = var0.z;
      float var5 = var0.w;
      float var7 = var5 * var13 + var9 * var12 - var11 * var14;
      float var8 = var5 * var14 + var11 * var13 - var10 * var12;
      float var6 = var5 * var12 + var10 * var14 - var9 * var13;
      var10 = -var10;
      var12 = var13 * var10 - var14 * var9 - var12 * var11;
      var11 = -var11;
      var9 = -var9;
      var3[var4] = var7 * var5 + var12 * var10 + var8 * var11 - var6 * var9;
      var3[var4 + 1] = var8 * var5 + var12 * var9 + var6 * var10 - var7 * var11;
      var3[var4 + 2] = var6 * var5 + var12 * var11 + var7 * var9 - var8 * var10;
   }

   public final float a() {
      return this.w;
   }

   public final float b() {
      return this.x;
   }

   public final float c() {
      return this.y;
   }

   public final float d() {
      return this.z;
   }

   public final Quaternion e(Quaternion var1) {
      Quaternion var11 = new Quaternion();
      float var6 = this.x;
      float var4 = var1.w;
      float var10 = this.y;
      float var5 = var1.z;
      float var3 = this.z;
      float var9 = var1.y;
      float var2 = this.w;
      var11.x = var6 * var4 + var10 * var5 - var3 * var9 + var1.x * var2;
      var6 = this.x;
      float var7 = -var6;
      float var8 = var1.x;
      var11.y = var7 * var5 + var10 * var4 + var3 * var8 + var9 * var2;
      var10 = var1.y;
      var9 = this.y;
      var11.z = var6 * var10 - var9 * var8 + var3 * var4 + var5 * var2;
      var11.w = var7 * var8 - var9 * var10 - this.z * var1.z + var2 * var4;
      return var11;
   }

   public final Quaternion f() {
      return new Quaternion(-this.x, -this.y, -this.z, this.w);
   }

   public final void h(float[] var1, int var2) {
      var1[var2] = this.x;
      var1[var2 + 1] = this.y;
      var1[var2 + 2] = this.z;
      var1[var2 + 3] = this.w;
   }

   public final void j(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.w = var4;
   }

   public final void k(float[] var1, int var2) {
      float var7 = this.x;
      float var5 = this.y;
      float var4 = this.z;
      float var9 = this.w;
      float var6 = var7 * var7 + var5 * var5 + var4 * var4 + var9 * var9;
      float var3 = 0.0F;
      if (var6 > 0.0F) {
         var3 = 2.0F / var6;
      }

      float var10 = var7 * var3;
      float var11 = var5 * var3;
      float var8 = var3 * var4;
      var3 = var9 * var10;
      var6 = var9 * var11;
      var9 *= var8;
      float var12 = var10 * var7;
      var10 = var7 * var11;
      var7 *= var8;
      var11 *= var5;
      var5 *= var8;
      var4 *= var8;
      var1[var2] = 1.0F - (var11 + var4);
      var1[var2 + 4] = var10 - var9;
      var1[var2 + 8] = var7 + var6;
      var1[var2 + 1] = var10 + var9;
      var1[var2 + 5] = 1.0F - (var4 + var12);
      var1[var2 + 9] = var5 - var3;
      var1[var2 + 2] = var7 - var6;
      var1[var2 + 6] = var5 + var3;
      var1[var2 + 10] = 1.0F - (var12 + var11);
   }

   @Override
   public final String toString() {
      return String.format("[%.3f, %.3f, %.3f, %.3f]", this.x, this.y, this.z, this.w);
   }
}
