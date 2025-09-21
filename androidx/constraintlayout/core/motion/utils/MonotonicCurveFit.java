package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MonotonicCurveFit extends CurveFit {
   private static final String TAG = "MonotonicCurveFit";
   private boolean mExtrapolate;
   double[] mSlopeTemp;
   private double[] mT;
   private double[][] mTangent;
   private double[][] mY;

   public MonotonicCurveFit(double[] var1, double[][] var2) {
      Class var16 = double.class;
      super();
      this.mExtrapolate = true;
      int var14 = var1.length;
      int var13 = var2[0].length;
      this.mSlopeTemp = new double[var13];
      int var12 = var14 - 1;
      double[][] var15 = (double[][])Array.newInstance(var16, var12, var13);
      double[][] var23 = (double[][])Array.newInstance(var16, var14, var13);

      for (int var9 = 0; var9 < var13; var9++) {
         int var10 = 0;

         while (var10 < var12) {
            int var11 = var10 + 1;
            double var3 = var1[var11];
            double var5 = var1[var10];
            var15[var10][var9] = (var2[var11][var9] - var2[var10][var9]) / (var3 - var5);
            if (var10 == 0) {
               var23[var10][var9] = var15[var10][var9];
            } else {
               var23[var10][var9] = (var15[var10 - 1][var9] + var15[var10][var9]) * 0.5;
            }

            var10 = var11;
         }

         var23[var12][var9] = var15[var14 - 2][var9];
      }

      for (int var20 = 0; var20 < var12; var20++) {
         for (int var21 = 0; var21 < var13; var21++) {
            if (var15[var20][var21] == 0.0) {
               var23[var20][var21] = 0.0;
               var23[var20 + 1][var21] = 0.0;
            } else {
               double var17 = var23[var20][var21] / var15[var20][var21];
               int var22 = var20 + 1;
               double var18 = var23[var22][var21] / var15[var20][var21];
               double var7 = Math.hypot(var17, var18);
               if (var7 > 9.0) {
                  var7 = 3.0 / var7;
                  var23[var20][var21] = var17 * var7 * var15[var20][var21];
                  var23[var22][var21] = var7 * var18 * var15[var20][var21];
               }
            }
         }
      }

      this.mT = var1;
      this.mY = var2;
      this.mTangent = var23;
   }

   public static MonotonicCurveFit buildWave(String var0) {
      double[] var4 = new double[var0.length() / 2];
      int var2 = var0.indexOf(40) + 1;
      int var3 = var0.indexOf(44, var2);

      int var1;
      for (var1 = 0; var3 != -1; var1++) {
         var4[var1] = Double.parseDouble(var0.substring(var2, var3).trim());
         var2 = var3 + 1;
         var3 = var0.indexOf(44, var2);
      }

      var4[var1] = Double.parseDouble(var0.substring(var2, var0.indexOf(41, var2)).trim());
      return buildWave(Arrays.copyOf(var4, var1 + 1));
   }

   private static MonotonicCurveFit buildWave(double[] var0) {
      int var7 = var0.length * 3 - 2;
      int var8 = var0.length - 1;
      double var1 = 1.0 / (double)var8;
      double[][] var11 = new double[var7][1];
      double[] var10 = new double[var7];

      for (int var12 = 0; var12 < var0.length; var12++) {
         double var5 = var0[var12];
         int var9 = var12 + var8;
         var11[var9][0] = var5;
         double var3 = (double)var12 * var1;
         var10[var9] = var3;
         if (var12 > 0) {
            var9 = var8 * 2 + var12;
            var11[var9][0] = var5 + 1.0;
            var10[var9] = var3 + 1.0;
            var9 = var12 - 1;
            var11[var9][0] = var5 - 1.0 - var1;
            var10[var9] = var3 - 1.0 - var1;
         }
      }

      return new MonotonicCurveFit(var10, var11);
   }

   private static double diff(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var16 = var2 * var2;
      double var12 = var2 * 6.0;
      double var14 = 3.0 * var0;
      return -6.0 * var16 * var6
         + var12 * var6
         + 6.0 * var16 * var4
         - var12 * var4
         + var14 * var10 * var16
         + var14 * var8 * var16
         - 2.0 * var0 * var10 * var2
         - 4.0 * var0 * var8 * var2
         + var0 * var8;
   }

   private static double interpolate(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var2 * var2;
      double var14 = var12 * var2;
      double var16 = 3.0 * var12;
      var10 = var0 * var10;
      double var18 = var0 * var8;
      return -2.0 * var14 * var6
         + var16 * var6
         + var14 * 2.0 * var4
         - var16 * var4
         + var4
         + var10 * var14
         + var14 * var18
         - var10 * var12
         - var0 * 2.0 * var8 * var12
         + var18 * var2;
   }

   @Override
   public double getPos(double var1, int var3) {
      double[] var14 = this.mT;
      int var12 = var14.length;
      boolean var13 = this.mExtrapolate;
      int var10 = 0;
      if (var13) {
         if (var1 <= var14[0]) {
            return this.mY[0][var3] + (var1 - var14[0]) * this.getSlope(var14[0], var3);
         }

         int var11 = var12 - 1;
         if (var1 >= var14[var11]) {
            return this.mY[var11][var3] + (var1 - var14[var11]) * this.getSlope(var14[var11], var3);
         }
      } else {
         if (var1 <= var14[0]) {
            return this.mY[0][var3];
         }

         int var16 = var12 - 1;
         if (var1 >= var14[var16]) {
            return this.mY[var16][var3];
         }
      }

      while (var10 < var12 - 1) {
         var14 = this.mT;
         if (var1 == var14[var10]) {
            return this.mY[var10][var3];
         }

         int var17 = var10 + 1;
         if (var1 < var14[var17]) {
            double var4 = var14[var17] - var14[var10];
            double var8 = (var1 - var14[var10]) / var4;
            double[][] var19 = this.mY;
            var1 = var19[var10][var3];
            double var6 = var19[var17][var3];
            double[][] var20 = this.mTangent;
            return interpolate(var4, var8, var1, var6, var20[var10][var3], var20[var17][var3]);
         }

         var10 = var17;
      }

      return 0.0;
   }

   @Override
   public void getPos(double var1, double[] var3) {
      double[] var17 = this.mT;
      int var15 = var17.length;
      double[][] var16 = this.mY;
      int var10 = 0;
      byte var12 = 0;
      int var11 = 0;
      int var14 = var16[0].length;
      if (this.mExtrapolate) {
         if (var1 <= var17[0]) {
            this.getSlope(var17[0], this.mSlopeTemp);

            for (int var20 = 0; var20 < var14; var20++) {
               var3[var20] = this.mY[0][var20] + (var1 - this.mT[0]) * this.mSlopeTemp[var20];
            }

            return;
         }

         int var13 = var15 - 1;
         if (var1 >= var17[var13]) {
            this.getSlope(var17[var13], this.mSlopeTemp);

            for (int var19 = var11; var19 < var14; var19++) {
               var3[var19] = this.mY[var13][var19] + (var1 - this.mT[var13]) * this.mSlopeTemp[var19];
            }

            return;
         }
      } else {
         if (var1 <= var17[0]) {
            for (int var22 = 0; var22 < var14; var22++) {
               var3[var22] = this.mY[0][var22];
            }

            return;
         }

         var11 = var15 - 1;
         if (var1 >= var17[var11]) {
            while (var10 < var14) {
               var3[var10] = this.mY[var11][var10];
               var10++;
            }

            return;
         }
      }

      var10 = 0;

      while (var10 < var15 - 1) {
         if (var1 == this.mT[var10]) {
            for (int var24 = 0; var24 < var14; var24++) {
               var3[var24] = this.mY[var10][var24];
            }
         }

         double[] var27 = this.mT;
         int var26 = var10 + 1;
         if (var1 < var27[var26]) {
            double var4 = var27[var26] - var27[var10];
            var1 = (var1 - var27[var10]) / var4;

            for (int var25 = var12; var25 < var14; var25++) {
               var16 = this.mY;
               double var8 = var16[var10][var25];
               double var6 = var16[var26][var25];
               var16 = this.mTangent;
               var3[var25] = interpolate(var4, var1, var8, var6, var16[var10][var25], var16[var26][var25]);
            }

            return;
         }

         var10 = var26;
      }
   }

   @Override
   public void getPos(double var1, float[] var3) {
      double[] var16 = this.mT;
      int var15 = var16.length;
      double[][] var17 = this.mY;
      int var10 = 0;
      byte var12 = 0;
      int var11 = 0;
      int var14 = var17[0].length;
      if (this.mExtrapolate) {
         if (var1 <= var16[0]) {
            this.getSlope(var16[0], this.mSlopeTemp);

            for (int var20 = 0; var20 < var14; var20++) {
               var3[var20] = (float)(this.mY[0][var20] + (var1 - this.mT[0]) * this.mSlopeTemp[var20]);
            }

            return;
         }

         int var13 = var15 - 1;
         if (var1 >= var16[var13]) {
            this.getSlope(var16[var13], this.mSlopeTemp);

            for (int var19 = var11; var19 < var14; var19++) {
               var3[var19] = (float)(this.mY[var13][var19] + (var1 - this.mT[var13]) * this.mSlopeTemp[var19]);
            }

            return;
         }
      } else {
         if (var1 <= var16[0]) {
            for (int var22 = 0; var22 < var14; var22++) {
               var3[var22] = (float)this.mY[0][var22];
            }

            return;
         }

         var11 = var15 - 1;
         if (var1 >= var16[var11]) {
            while (var10 < var14) {
               var3[var10] = (float)this.mY[var11][var10];
               var10++;
            }

            return;
         }
      }

      var10 = 0;

      while (var10 < var15 - 1) {
         if (var1 == this.mT[var10]) {
            for (int var24 = 0; var24 < var14; var24++) {
               var3[var24] = (float)this.mY[var10][var24];
            }
         }

         var16 = this.mT;
         int var26 = var10 + 1;
         if (var1 < var16[var26]) {
            double var4 = var16[var26] - var16[var10];
            double var6 = (var1 - var16[var10]) / var4;

            for (int var25 = var12; var25 < var14; var25++) {
               double[][] var28 = this.mY;
               double var8 = var28[var10][var25];
               var1 = var28[var26][var25];
               double[][] var29 = this.mTangent;
               var3[var25] = (float)interpolate(var4, var6, var8, var1, var29[var10][var25], var29[var26][var25]);
            }

            return;
         }

         var10 = var26;
      }
   }

   @Override
   public double getSlope(double var1, int var3) {
      double[] var13 = this.mT;
      int var12 = var13.length;
      int var10 = 0;
      if (var1 < var13[0]) {
         var1 = var13[0];
      } else {
         int var11 = var12 - 1;
         if (var1 >= var13[var11]) {
            var1 = var13[var11];
         }
      }

      while (var10 < var12 - 1) {
         var13 = this.mT;
         int var15 = var10 + 1;
         if (var1 <= var13[var15]) {
            double var4 = var13[var15] - var13[var10];
            double var6 = (var1 - var13[var10]) / var4;
            double[][] var17 = this.mY;
            double var8 = var17[var10][var3];
            var1 = var17[var15][var3];
            double[][] var18 = this.mTangent;
            return diff(var4, var6, var8, var1, var18[var10][var3], var18[var15][var3]) / var4;
         }

         var10 = var15;
      }

      return 0.0;
   }

   @Override
   public void getSlope(double var1, double[] var3) {
      double[] var16 = this.mT;
      int var14 = var16.length;
      double[][] var15 = this.mY;
      int var11 = 0;
      int var13 = var15[0].length;
      if (var1 <= var16[0]) {
         var1 = var16[0];
      } else {
         int var10 = var14 - 1;
         if (var1 >= var16[var10]) {
            var1 = var16[var10];
         }
      }

      int var18 = 0;

      while (var18 < var14 - 1) {
         double[] var19 = this.mT;
         int var12 = var18 + 1;
         if (var1 <= var19[var12]) {
            double var4 = var19[var12] - var19[var18];

            for (double var6 = (var1 - var19[var18]) / var4; var11 < var13; var11++) {
               var15 = this.mY;
               double var8 = var15[var18][var11];
               var1 = var15[var12][var11];
               var15 = this.mTangent;
               var3[var11] = diff(var4, var6, var8, var1, var15[var18][var11], var15[var12][var11]) / var4;
            }
            break;
         }

         var18 = var12;
      }
   }

   @Override
   public double[] getTimePoints() {
      return this.mT;
   }
}
