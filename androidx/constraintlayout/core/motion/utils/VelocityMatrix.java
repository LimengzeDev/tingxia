package androidx.constraintlayout.core.motion.utils;

public class VelocityMatrix {
   private static String TAG;
   float mDRotate;
   float mDScaleX;
   float mDScaleY;
   float mDTranslateX;
   float mDTranslateY;
   float mRotate;

   public void applyTransform(float var1, float var2, int var3, int var4, float[] var5) {
      float var15 = var5[0];
      float var14 = var5[1];
      var1 = (var1 - 0.5F) * 2.0F;
      float var18 = (var2 - 0.5F) * 2.0F;
      var2 = this.mDTranslateX;
      float var19 = this.mDTranslateY;
      float var20 = this.mDScaleX;
      float var16 = this.mDScaleY;
      float var21 = (float)Math.toRadians((double)this.mRotate);
      float var17 = (float)Math.toRadians((double)this.mDRotate);
      double var6 = (double)((float)(-var3) * var1);
      double var12 = (double)var21;
      double var10 = Math.sin(var12);
      double var8 = (double)((float)var4 * var18);
      var21 = (float)(var6 * var10 - Math.cos(var12) * var8);
      float var22 = (float)((double)((float)var3 * var1) * Math.cos(var12) - var8 * Math.sin(var12));
      var5[0] = var15 + var2 + var20 * var1 + var21 * var17;
      var5[1] = var14 + var19 + var16 * var18 + var17 * var22;
   }

   public void clear() {
      this.mDRotate = 0.0F;
      this.mDTranslateY = 0.0F;
      this.mDTranslateX = 0.0F;
      this.mDScaleY = 0.0F;
      this.mDScaleX = 0.0F;
   }

   public void setRotationVelocity(KeyCycleOscillator var1, float var2) {
      if (var1 != null) {
         this.mDRotate = var1.getSlope(var2);
      }
   }

   public void setRotationVelocity(SplineSet var1, float var2) {
      if (var1 != null) {
         this.mDRotate = var1.getSlope(var2);
         this.mRotate = var1.get(var2);
      }
   }

   public void setScaleVelocity(KeyCycleOscillator var1, KeyCycleOscillator var2, float var3) {
      if (var1 != null) {
         this.mDScaleX = var1.getSlope(var3);
      }

      if (var2 != null) {
         this.mDScaleY = var2.getSlope(var3);
      }
   }

   public void setScaleVelocity(SplineSet var1, SplineSet var2, float var3) {
      if (var1 != null) {
         this.mDScaleX = var1.getSlope(var3);
      }

      if (var2 != null) {
         this.mDScaleY = var2.getSlope(var3);
      }
   }

   public void setTranslationVelocity(KeyCycleOscillator var1, KeyCycleOscillator var2, float var3) {
      if (var1 != null) {
         this.mDTranslateX = var1.getSlope(var3);
      }

      if (var2 != null) {
         this.mDTranslateY = var2.getSlope(var3);
      }
   }

   public void setTranslationVelocity(SplineSet var1, SplineSet var2, float var3) {
      if (var1 != null) {
         this.mDTranslateX = var1.getSlope(var3);
      }

      if (var2 != null) {
         this.mDTranslateY = var2.getSlope(var3);
      }
   }
}
