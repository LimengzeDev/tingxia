package androidx.constraintlayout.core.motion.utils;

public class LinearCurveFit extends CurveFit {
   private static final String TAG = "LinearCurveFit";
   private boolean mExtrapolate;
   double[] mSlopeTemp;
   private double[] mT;
   private double mTotalLength = Double.NaN;
   private double[][] mY;

   public LinearCurveFit(double[] var1, double[][] var2) {
      this.mExtrapolate = true;
      int var11 = var1.length;
      var11 = var2[0].length;
      this.mSlopeTemp = new double[var11];
      this.mT = var1;
      this.mY = var2;
      if (var11 > 2) {
         double var5 = 0.0;
         double var3 = 0.0;
         var11 = 0;

         while (var11 < var1.length) {
            double var9 = var2[var11][0];
            double var7 = var2[var11][0];
            if (var11 > 0) {
               Math.hypot(var9 - var5, var7 - var3);
            }

            var11++;
            var5 = var9;
            var3 = var7;
         }

         this.mTotalLength = 0.0;
      }
   }

   private double getLength2D(double var1) {
      if (Double.isNaN(this.mTotalLength)) {
         return 0.0;
      } else {
         double[] var22 = this.mT;
         int var19 = var22.length;
         if (var1 <= var22[0]) {
            return 0.0;
         } else {
            int var21 = var19 - 1;
            if (var1 >= var22[var21]) {
               return this.mTotalLength;
            } else {
               double var7 = 0.0;
               double var5 = 0.0;
               double var9 = var5;
               var19 = 0;

               while (var19 < var21) {
                  double[][] var30 = this.mY;
                  double var13 = var30[var19][0];
                  double var11 = var30[var19][1];
                  double var3 = var7;
                  if (var19 > 0) {
                     var3 = var7 + Math.hypot(var13 - var5, var11 - var9);
                  }

                  var22 = this.mT;
                  if (var1 == var22[var19]) {
                     return var3;
                  }

                  int var20 = var19 + 1;
                  if (var1 < var22[var20]) {
                     var5 = var22[var20];
                     var7 = var22[var19];
                     var5 = (var1 - var22[var19]) / (var5 - var7);
                     double[][] var32 = this.mY;
                     var1 = var32[var19][0];
                     var7 = var32[var20][0];
                     double var15 = var32[var19][1];
                     double var17 = var32[var20][1];
                     var9 = 1.0 - var5;
                     return var3 + Math.hypot(var11 - (var15 * var9 + var17 * var5), var13 - (var1 * var9 + var7 * var5));
                  }

                  var19 = var20;
                  var5 = var13;
                  var9 = var11;
                  var7 = var3;
               }

               return 0.0;
            }
         }
      }
   }

   @Override
   public double getPos(double var1, int var3) {
      double[] var12 = this.mT;
      int var10 = var12.length;
      boolean var11 = this.mExtrapolate;
      int var8 = 0;
      if (var11) {
         if (var1 <= var12[0]) {
            return this.mY[0][var3] + (var1 - var12[0]) * this.getSlope(var12[0], var3);
         }

         int var9 = var10 - 1;
         if (var1 >= var12[var9]) {
            return this.mY[var9][var3] + (var1 - var12[var9]) * this.getSlope(var12[var9], var3);
         }
      } else {
         if (var1 <= var12[0]) {
            return this.mY[0][var3];
         }

         int var14 = var10 - 1;
         if (var1 >= var12[var14]) {
            return this.mY[var14][var3];
         }
      }

      while (var8 < var10 - 1) {
         var12 = this.mT;
         if (var1 == var12[var8]) {
            return this.mY[var8][var3];
         }

         int var15 = var8 + 1;
         if (var1 < var12[var15]) {
            double var4 = var12[var15];
            double var6 = var12[var8];
            var1 = (var1 - var12[var8]) / (var4 - var6);
            double[][] var17 = this.mY;
            return var17[var8][var3] * (1.0 - var1) + var17[var15][var3] * var1;
         }

         var8 = var15;
      }

      return 0.0;
   }

   @Override
   public void getPos(double var1, double[] var3) {
      double[] var15 = this.mT;
      int var13 = var15.length;
      double[][] var14 = this.mY;
      int var8 = 0;
      byte var10 = 0;
      int var9 = 0;
      int var12 = var14[0].length;
      if (this.mExtrapolate) {
         if (var1 <= var15[0]) {
            this.getSlope(var15[0], this.mSlopeTemp);

            for (int var18 = 0; var18 < var12; var18++) {
               var3[var18] = this.mY[0][var18] + (var1 - this.mT[0]) * this.mSlopeTemp[var18];
            }

            return;
         }

         int var11 = var13 - 1;
         if (var1 >= var15[var11]) {
            this.getSlope(var15[var11], this.mSlopeTemp);

            for (int var17 = var9; var17 < var12; var17++) {
               var3[var17] = this.mY[var11][var17] + (var1 - this.mT[var11]) * this.mSlopeTemp[var17];
            }

            return;
         }
      } else {
         if (var1 <= var15[0]) {
            for (int var20 = 0; var20 < var12; var20++) {
               var3[var20] = this.mY[0][var20];
            }

            return;
         }

         var9 = var13 - 1;
         if (var1 >= var15[var9]) {
            while (var8 < var12) {
               var3[var8] = this.mY[var9][var8];
               var8++;
            }

            return;
         }
      }

      var8 = 0;

      while (var8 < var13 - 1) {
         if (var1 == this.mT[var8]) {
            for (int var22 = 0; var22 < var12; var22++) {
               var3[var22] = this.mY[var8][var22];
            }
         }

         double[] var25 = this.mT;
         int var24 = var8 + 1;
         if (var1 < var25[var24]) {
            double var4 = var25[var24];
            double var6 = var25[var8];
            var1 = (var1 - var25[var8]) / (var4 - var6);

            for (int var23 = var10; var23 < var12; var23++) {
               var14 = this.mY;
               var3[var23] = var14[var8][var23] * (1.0 - var1) + var14[var24][var23] * var1;
            }

            return;
         }

         var8 = var24;
      }
   }

   @Override
   public void getPos(double var1, float[] var3) {
      double[] var15 = this.mT;
      int var13 = var15.length;
      double[][] var14 = this.mY;
      int var8 = 0;
      byte var10 = 0;
      int var9 = 0;
      int var12 = var14[0].length;
      if (this.mExtrapolate) {
         if (var1 <= var15[0]) {
            this.getSlope(var15[0], this.mSlopeTemp);

            for (int var18 = 0; var18 < var12; var18++) {
               var3[var18] = (float)(this.mY[0][var18] + (var1 - this.mT[0]) * this.mSlopeTemp[var18]);
            }

            return;
         }

         int var11 = var13 - 1;
         if (var1 >= var15[var11]) {
            this.getSlope(var15[var11], this.mSlopeTemp);

            for (int var17 = var9; var17 < var12; var17++) {
               var3[var17] = (float)(this.mY[var11][var17] + (var1 - this.mT[var11]) * this.mSlopeTemp[var17]);
            }

            return;
         }
      } else {
         if (var1 <= var15[0]) {
            for (int var20 = 0; var20 < var12; var20++) {
               var3[var20] = (float)this.mY[0][var20];
            }

            return;
         }

         var9 = var13 - 1;
         if (var1 >= var15[var9]) {
            while (var8 < var12) {
               var3[var8] = (float)this.mY[var9][var8];
               var8++;
            }

            return;
         }
      }

      var8 = 0;

      while (var8 < var13 - 1) {
         if (var1 == this.mT[var8]) {
            for (int var22 = 0; var22 < var12; var22++) {
               var3[var22] = (float)this.mY[var8][var22];
            }
         }

         double[] var25 = this.mT;
         int var24 = var8 + 1;
         if (var1 < var25[var24]) {
            double var4 = var25[var24];
            double var6 = var25[var8];
            var1 = (var1 - var25[var8]) / (var4 - var6);

            for (int var23 = var10; var23 < var12; var23++) {
               var14 = this.mY;
               var3[var23] = (float)(var14[var8][var23] * (1.0 - var1) + var14[var24][var23] * var1);
            }

            return;
         }

         var8 = var24;
      }
   }

   @Override
   public double getSlope(double var1, int var3) {
      double[] var12 = this.mT;
      int var10 = var12.length;
      int var9 = 0;
      double var4;
      int var8;
      if (var1 < var12[0]) {
         var4 = var12[0];
         var8 = var9;
      } else {
         int var11 = var10 - 1;
         var8 = var9;
         var4 = var1;
         if (var1 >= var12[var11]) {
            var4 = var12[var11];
            var8 = var9;
         }
      }

      while (var8 < var10 - 1) {
         var12 = this.mT;
         var9 = var8 + 1;
         if (var4 <= var12[var9]) {
            var4 = var12[var9];
            var1 = var12[var8];
            double var6 = var12[var8];
            double[][] var18 = this.mY;
            var6 = var18[var8][var3];
            return (var18[var9][var3] - var6) / (var4 - var1);
         }

         var8 = var9;
      }

      return 0.0;
   }

   @Override
   public void getSlope(double var1, double[] var3) {
      double[] var14 = this.mT;
      int var12 = var14.length;
      double[][] var13 = this.mY;
      int var9 = 0;
      int var11 = var13[0].length;
      double var4;
      if (var1 <= var14[0]) {
         var4 = var14[0];
      } else {
         int var8 = var12 - 1;
         var4 = var1;
         if (var1 >= var14[var8]) {
            var4 = var14[var8];
         }
      }

      int var18 = 0;

      while (var18 < var12 - 1) {
         double[] var19 = this.mT;
         int var10 = var18 + 1;
         if (var4 <= var19[var10]) {
            var1 = var19[var10];
            var4 = var19[var18];

            for (double var6 = var19[var18]; var9 < var11; var9++) {
               var13 = this.mY;
               var6 = var13[var18][var9];
               var3[var9] = (var13[var10][var9] - var6) / (var1 - var4);
            }
            break;
         }

         var18 = var10;
      }
   }

   @Override
   public double[] getTimePoints() {
      return this.mT;
   }
}
