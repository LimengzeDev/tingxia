package androidx.constraintlayout.core.motion.utils;

public class HyperSpline {
   double[][] mCtl;
   HyperSpline.Cubic[][] mCurve;
   double[] mCurveLength;
   int mDimensionality;
   int mPoints;
   double mTotalLength;

   public HyperSpline() {
   }

   public HyperSpline(double[][] var1) {
      this.setup(var1);
   }

   static HyperSpline.Cubic[] calcNaturalCubic(int var0, double[] var1) {
      double[] var13 = new double[var0];
      double[] var12 = new double[var0];
      double[] var11 = new double[var0];
      int var9 = var0 - 1;
      int var6 = 0;
      var13[0] = 0.5;
      int var8 = 1;

      for (int var14 = 1; var14 < var9; var14++) {
         var13[var14] = 1.0 / (4.0 - var13[var14 - 1]);
      }

      int var7 = var9 - 1;
      var13[var9] = 1.0 / (2.0 - var13[var7]);
      var12[0] = (var1[1] - var1[0]) * 3.0 * var13[0];
      var0 = var8;

      while (var0 < var9) {
         var8 = var0 + 1;
         double var2 = var1[var8];
         int var10 = var0 - 1;
         var12[var0] = ((var2 - var1[var10]) * 3.0 - var12[var10]) * var13[var0];
         var0 = var8;
      }

      var12[var9] = ((var1[var9] - var1[var7]) * 3.0 - var12[var7]) * var13[var9];
      var11[var9] = var12[var9];

      for (int var16 = var7; var16 >= 0; var16--) {
         var11[var16] = var12[var16] - var13[var16] * var11[var16 + 1];
      }

      HyperSpline.Cubic[] var21 = new HyperSpline.Cubic[var9];
      var0 = var6;

      while (var0 < var9) {
         double var18 = (double)((float)var1[var0]);
         double var4 = var11[var0];
         var6 = var0 + 1;
         var21[var0] = new HyperSpline.Cubic(
            var18, var4, (var1[var6] - var1[var0]) * 3.0 - var11[var0] * 2.0 - var11[var6], (var1[var0] - var1[var6]) * 2.0 + var11[var0] + var11[var6]
         );
         var0 = var6;
      }

      return var21;
   }

   public double approxLength(HyperSpline.Cubic[] var1) {
      int var14 = var1.length;
      double[] var16 = new double[var1.length];
      double var10 = 0.0;
      double var4 = 0.0;
      double var2 = 0.0;

      while (true) {
         var14 = 0;
         byte var15 = 0;
         double var6 = var10;
         if (!(var4 < 1.0)) {
            while (var14 < var1.length) {
               var4 = var16[var14];
               double var22 = var1[var14].eval(1.0);
               var16[var14] = var22;
               var4 -= var22;
               var6 += var4 * var4;
               var14++;
            }

            return var2 + Math.sqrt(var6);
         }

         var6 = 0.0;

         for (int var24 = var15; var24 < var1.length; var24++) {
            double var12 = var16[var24];
            double var8 = var1[var24].eval(var4);
            var16[var24] = var8;
            var8 = var12 - var8;
            var6 += var8 * var8;
         }

         double var21 = var2;
         if (var4 > 0.0) {
            var21 = var2 + Math.sqrt(var6);
         }

         var4 += 0.1;
         var2 = var21;
      }
   }

   public double getPos(double var1, int var3) {
      var1 *= this.mTotalLength;
      int var4 = 0;

      while (true) {
         double[] var5 = this.mCurveLength;
         if (var4 >= var5.length - 1 || !(var5[var4] < var1)) {
            return this.mCurve[var3][var4].eval(var1 / var5[var4]);
         }

         var1 -= var5[var4];
         var4++;
      }
   }

   public void getPos(double var1, double[] var3) {
      var1 *= this.mTotalLength;
      byte var6 = 0;
      int var4 = 0;

      int var5;
      while (true) {
         double[] var7 = this.mCurveLength;
         var5 = var6;
         if (var4 >= var7.length - 1) {
            break;
         }

         var5 = var6;
         if (!(var7[var4] < var1)) {
            break;
         }

         var1 -= var7[var4];
         var4++;
      }

      while (var5 < var3.length) {
         var3[var5] = this.mCurve[var5][var4].eval(var1 / this.mCurveLength[var4]);
         var5++;
      }
   }

   public void getPos(double var1, float[] var3) {
      var1 *= this.mTotalLength;
      byte var6 = 0;
      int var4 = 0;

      int var5;
      while (true) {
         double[] var7 = this.mCurveLength;
         var5 = var6;
         if (var4 >= var7.length - 1) {
            break;
         }

         var5 = var6;
         if (!(var7[var4] < var1)) {
            break;
         }

         var1 -= var7[var4];
         var4++;
      }

      while (var5 < var3.length) {
         var3[var5] = (float)this.mCurve[var5][var4].eval(var1 / this.mCurveLength[var4]);
         var5++;
      }
   }

   public void getVelocity(double var1, double[] var3) {
      var1 *= this.mTotalLength;
      byte var6 = 0;
      int var4 = 0;

      int var5;
      while (true) {
         double[] var7 = this.mCurveLength;
         var5 = var6;
         if (var4 >= var7.length - 1) {
            break;
         }

         var5 = var6;
         if (!(var7[var4] < var1)) {
            break;
         }

         var1 -= var7[var4];
         var4++;
      }

      while (var5 < var3.length) {
         var3[var5] = this.mCurve[var5][var4].vel(var1 / this.mCurveLength[var4]);
         var5++;
      }
   }

   public void setup(double[][] var1) {
      int var6 = var1[0].length;
      this.mDimensionality = var6;
      int var7 = var1.length;
      this.mPoints = var7;
      this.mCtl = new double[var6][var7];
      this.mCurve = new HyperSpline.Cubic[this.mDimensionality][];

      for (int var11 = 0; var11 < this.mDimensionality; var11++) {
         for (int var14 = 0; var14 < this.mPoints; var14++) {
            this.mCtl[var11][var14] = var1[var14][var11];
         }
      }

      var6 = 0;

      while (true) {
         var7 = this.mDimensionality;
         if (var6 >= var7) {
            this.mCurveLength = new double[this.mPoints - 1];
            this.mTotalLength = 0.0;
            HyperSpline.Cubic[] var17 = new HyperSpline.Cubic[var7];

            for (int var13 = 0; var13 < this.mCurveLength.length; var13++) {
               for (int var16 = 0; var16 < this.mDimensionality; var16++) {
                  var17[var16] = this.mCurve[var16][var13];
               }

               double var4 = this.mTotalLength;
               double[] var10 = this.mCurveLength;
               double var2 = this.approxLength(var17);
               var10[var13] = var2;
               this.mTotalLength = var4 + var2;
            }

            return;
         }

         HyperSpline.Cubic[][] var9 = this.mCurve;
         double[][] var8 = this.mCtl;
         var9[var6] = calcNaturalCubic(var8[var6].length, var8[var6]);
         var6++;
      }
   }

   public static class Cubic {
      double mA;
      double mB;
      double mC;
      double mD;

      public Cubic(double var1, double var3, double var5, double var7) {
         this.mA = var1;
         this.mB = var3;
         this.mC = var5;
         this.mD = var7;
      }

      public double eval(double var1) {
         return ((this.mD * var1 + this.mC) * var1 + this.mB) * var1 + this.mA;
      }

      public double vel(double var1) {
         return (this.mD * 3.0 * var1 + this.mC * 2.0) * var1 + this.mB;
      }
   }
}
