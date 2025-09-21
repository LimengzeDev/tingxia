package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

public class Oscillator {
   public static final int BOUNCE = 6;
   public static final int COS_WAVE = 5;
   public static final int CUSTOM = 7;
   public static final int REVERSE_SAW_WAVE = 4;
   public static final int SAW_WAVE = 3;
   public static final int SIN_WAVE = 0;
   public static final int SQUARE_WAVE = 1;
   public static String TAG;
   public static final int TRIANGLE_WAVE = 2;
   double PI2;
   double[] mArea;
   MonotonicCurveFit mCustomCurve;
   String mCustomType;
   private boolean mNormalized;
   float[] mPeriod = new float[0];
   double[] mPosition = new double[0];
   int mType;

   public Oscillator() {
      this.PI2 = Math.PI * 2;
      this.mNormalized = false;
   }

   public void addPoint(double var1, float var3) {
      int var6 = this.mPeriod.length + 1;
      int var5 = Arrays.binarySearch(this.mPosition, var1);
      int var4 = var5;
      if (var5 < 0) {
         var4 = -var5 - 1;
      }

      this.mPosition = Arrays.copyOf(this.mPosition, var6);
      this.mPeriod = Arrays.copyOf(this.mPeriod, var6);
      this.mArea = new double[var6];
      double[] var7 = this.mPosition;
      System.arraycopy(var7, var4, var7, var4 + 1, var6 - var4 - 1);
      this.mPosition[var4] = var1;
      this.mPeriod[var4] = var3;
      this.mNormalized = false;
   }

   double getDP(double var1) {
      double var5 = 0.0;
      double var3;
      if (var1 <= 0.0) {
         var3 = 1.0E-5;
      } else {
         var3 = var1;
         if (var1 >= 1.0) {
            var3 = 0.999999;
         }
      }

      int var8 = Arrays.binarySearch(this.mPosition, var3);
      if (var8 > 0) {
         return 0.0;
      } else {
         var1 = var5;
         if (var8 != 0) {
            var8 = -var8 - 1;
            float[] var10 = this.mPeriod;
            float var7 = var10[var8];
            int var9 = var8 - 1;
            var1 = (double)(var7 - var10[var9]);
            double[] var11 = this.mPosition;
            var1 /= var11[var8] - var11[var9];
            var1 = (double)var10[var9] - var1 * var11[var9] + var3 * var1;
         }

         return var1;
      }
   }

   double getP(double var1) {
      double var5 = 1.0;
      double var3;
      if (var1 < 0.0) {
         var3 = 0.0;
      } else {
         var3 = var1;
         if (var1 > 1.0) {
            var3 = 1.0;
         }
      }

      int var8 = Arrays.binarySearch(this.mPosition, var3);
      if (var8 > 0) {
         var1 = var5;
      } else if (var8 != 0) {
         var8 = -var8 - 1;
         float[] var11 = this.mPeriod;
         float var7 = var11[var8];
         int var9 = var8 - 1;
         var1 = (double)(var7 - var11[var9]);
         double[] var10 = this.mPosition;
         var1 /= var10[var8] - var10[var9];
         var1 = this.mArea[var9] + ((double)var11[var9] - var10[var9] * var1) * (var3 - var10[var9]) + var1 * (var3 * var3 - var10[var9] * var10[var9]) / 2.0;
      } else {
         var1 = 0.0;
      }

      return var1;
   }

   public double getSlope(double var1, double var3, double var5) {
      var3 += this.getP(var1);
      var1 = this.getDP(var1) + var5;
      switch (this.mType) {
         case 1:
            return 0.0;
         case 2:
            return var1 * 4.0 * Math.signum((var3 * 4.0 + 3.0) % 4.0 - 2.0);
         case 3:
            return var1 * 2.0;
         case 4:
            return -var1 * 2.0;
         case 5:
            var5 = this.PI2;
            return -var5 * var1 * Math.sin(var5 * var3);
         case 6:
            return var1 * 4.0 * ((var3 * 4.0 + 2.0) % 4.0 - 2.0);
         case 7:
            return this.mCustomCurve.getSlope(var3 % 1.0, 0);
         default:
            var5 = this.PI2;
            return var1 * var5 * Math.cos(var5 * var3);
      }
   }

   public double getValue(double var1, double var3) {
      var1 = this.getP(var1) + var3;
      switch (this.mType) {
         case 1:
            return Math.signum(0.5 - var1 % 1.0);
         case 2:
            var1 = Math.abs((var1 * 4.0 + 1.0) % 4.0 - 2.0);
            break;
         case 3:
            return (var1 * 2.0 + 1.0) % 2.0 - 1.0;
         case 4:
            var1 = (var1 * 2.0 + 1.0) % 2.0;
            break;
         case 5:
            return Math.cos(this.PI2 * (var3 + var1));
         case 6:
            var1 = 1.0 - Math.abs(var1 * 4.0 % 4.0 - 2.0);
            var1 *= var1;
            break;
         case 7:
            return this.mCustomCurve.getPos(var1 % 1.0, 0);
         default:
            return Math.sin(this.PI2 * var1);
      }

      return 1.0 - var1;
   }

   public void normalize() {
      double var1 = 0.0;
      int var6 = 0;

      while (true) {
         float[] var8 = this.mPeriod;
         if (var6 >= var8.length) {
            double var3 = 0.0;
            var6 = 1;

            while (true) {
               var8 = this.mPeriod;
               if (var6 >= var8.length) {
                  var6 = 0;

                  while (true) {
                     var8 = this.mPeriod;
                     if (var6 >= var8.length) {
                        this.mArea[0] = 0.0;
                        var6 = 1;

                        while (true) {
                           var8 = this.mPeriod;
                           if (var6 >= var8.length) {
                              this.mNormalized = true;
                              return;
                           }

                           int var15 = var6 - 1;
                           float var11 = (var8[var15] + var8[var6]) / 2.0F;
                           double[] var20 = this.mPosition;
                           var3 = var20[var6];
                           var1 = var20[var15];
                           double[] var21 = this.mArea;
                           var21[var6] = var21[var15] + (var3 - var1) * (double)var11;
                           var6++;
                        }
                     }

                     var8[var6] = (float)((double)var8[var6] * (var1 / var3));
                     var6++;
                  }
               }

               int var7 = var6 - 1;
               float var5 = (var8[var7] + var8[var6]) / 2.0F;
               double[] var17 = this.mPosition;
               var3 += (var17[var6] - var17[var7]) * (double)var5;
               var6++;
            }
         }

         var1 += (double)var8[var6];
         var6++;
      }
   }

   public void setType(int var1, String var2) {
      this.mType = var1;
      this.mCustomType = var2;
      if (var2 != null) {
         this.mCustomCurve = MonotonicCurveFit.buildWave(var2);
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("pos =");
      var1.append(Arrays.toString(this.mPosition));
      var1.append(" period=");
      var1.append(Arrays.toString(this.mPeriod));
      return var1.toString();
   }
}
