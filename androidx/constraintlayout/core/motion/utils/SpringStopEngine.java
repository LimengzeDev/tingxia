package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;

public class SpringStopEngine implements StopEngine {
   private static final double UNSET = Double.MAX_VALUE;
   private int mBoundaryMode;
   double mDamping = 0.5;
   private boolean mInitialized = false;
   private float mLastTime;
   private double mLastVelocity;
   private float mMass;
   private float mPos;
   private double mStiffness;
   private float mStopThreshold;
   private double mTargetPos;
   private float mV;

   public SpringStopEngine() {
      this.mBoundaryMode = 0;
   }

   private void compute(double var1) {
      double var3 = this.mStiffness;
      double var5 = this.mDamping;
      int var19 = (int)(9.0 / (Math.sqrt(var3 / (double)this.mMass) * var1 * 4.0) + 1.0);
      double var7 = var1 / (double)var19;
      int var18 = 0;

      for (double var21 = var5; var18 < var19; var18++) {
         float var15 = this.mPos;
         double var9 = (double)var15;
         var5 = this.mTargetPos;
         double var11 = -var3;
         float var16 = this.mV;
         double var13 = (double)var16;
         float var17 = this.mMass;
         var9 = (var11 * (var9 - var5) - var13 * var21) / (double)var17;
         var9 = (double)var16 + var9 * var7 / 2.0;
         var5 = (-((double)var15 + var7 * var9 / 2.0 - var5) * var3 - var9 * var21) / (double)var17 * var7;
         var11 = (double)var16;
         var9 = var5 / 2.0;
         var16 = (float)((double)var16 + var5);
         this.mV = var16;
         var15 = (float)((double)var15 + (var11 + var9) * var7);
         this.mPos = var15;
         int var20 = this.mBoundaryMode;
         if (var20 > 0) {
            if (var15 < 0.0F && (var20 & 1) == 1) {
               this.mPos = -var15;
               this.mV = -var16;
            }

            var15 = this.mPos;
            if (var15 > 1.0F && (var20 & 2) == 2) {
               this.mPos = 2.0F - var15;
               this.mV = -this.mV;
            }
         }
      }
   }

   @Override
   public String debug(String var1, float var2) {
      return null;
   }

   public float getAcceleration() {
      double var3 = this.mStiffness;
      double var5 = this.mDamping;
      double var1 = (double)this.mPos;
      double var7 = this.mTargetPos;
      return (float)(-var3 * (var1 - var7) - var5 * (double)this.mV) / this.mMass;
   }

   @Override
   public float getInterpolation(float var1) {
      this.compute((double)(var1 - this.mLastTime));
      this.mLastTime = var1;
      return this.mPos;
   }

   @Override
   public float getVelocity() {
      return 0.0F;
   }

   @Override
   public float getVelocity(float var1) {
      return this.mV;
   }

   @Override
   public boolean isStopped() {
      double var5 = (double)this.mPos - this.mTargetPos;
      double var3 = this.mStiffness;
      double var1 = (double)this.mV;
      boolean var7;
      if (Math.sqrt((var1 * var1 * (double)this.mMass + var3 * var5 * var5) / var3) <= (double)this.mStopThreshold) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   void log(String var1) {
      StackTraceElement var3 = new Throwable().getStackTrace()[1];
      StringBuilder var2 = new StringBuilder();
      var2.append(".(");
      var2.append(var3.getFileName());
      var2.append(":");
      var2.append(var3.getLineNumber());
      var2.append(") ");
      var2.append(var3.getMethodName());
      var2.append("() ");
      String var5 = var2.toString();
      PrintStream var6 = System.out;
      StringBuilder var4 = new StringBuilder();
      var4.append(var5);
      var4.append(var1);
      var6.println(var4.toString());
   }

   public void springConfig(float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      this.mTargetPos = (double)var2;
      this.mDamping = (double)var6;
      this.mInitialized = false;
      this.mPos = var1;
      this.mLastVelocity = (double)var3;
      this.mStiffness = (double)var5;
      this.mMass = var4;
      this.mStopThreshold = var7;
      this.mBoundaryMode = var8;
      this.mLastTime = 0.0F;
   }
}
