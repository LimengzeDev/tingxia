package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import java.io.PrintStream;
import java.text.DecimalFormat;

public abstract class TimeCycleSplineSet {
   protected static final int CURVE_OFFSET = 2;
   protected static final int CURVE_PERIOD = 1;
   protected static final int CURVE_VALUE = 0;
   private static final String TAG = "SplineSet";
   protected static float VAL_2PI;
   protected int count;
   protected float last_cycle;
   protected long last_time;
   protected float[] mCache;
   protected boolean mContinue;
   protected CurveFit mCurveFit;
   protected int[] mTimePoints;
   protected String mType;
   protected float[][] mValues;
   protected int mWaveShape = 0;

   public TimeCycleSplineSet() {
      this.mTimePoints = new int[10];
      this.mValues = new float[10][3];
      this.mCache = new float[3];
      this.mContinue = false;
      this.last_cycle = Float.NaN;
   }

   protected float calcWave(float var1) {
      switch (this.mWaveShape) {
         case 1:
            return Math.signum(var1 * VAL_2PI);
         case 2:
            var1 = Math.abs(var1);
            break;
         case 3:
            return (var1 * 2.0F + 1.0F) % 2.0F - 1.0F;
         case 4:
            var1 = (var1 * 2.0F + 1.0F) % 2.0F;
            break;
         case 5:
            return (float)Math.cos((double)(var1 * VAL_2PI));
         case 6:
            var1 = 1.0F - Math.abs(var1 * 4.0F % 4.0F - 2.0F);
            var1 *= var1;
            break;
         default:
            return (float)Math.sin((double)(var1 * VAL_2PI));
      }

      return 1.0F - var1;
   }

   public CurveFit getCurveFit() {
      return this.mCurveFit;
   }

   public void setPoint(int var1, float var2, float var3, int var4, float var5) {
      int[] var7 = this.mTimePoints;
      int var6 = this.count;
      var7[var6] = var1;
      float[][] var8 = this.mValues;
      var8[var6][0] = var2;
      var8[var6][1] = var3;
      var8[var6][2] = var5;
      this.mWaveShape = Math.max(this.mWaveShape, var4);
      this.count++;
   }

   protected void setStartTime(long var1) {
      this.last_time = var1;
   }

   public void setType(String var1) {
      this.mType = var1;
   }

   public void setup(int var1) {
      int var2 = this.count;
      if (var2 == 0) {
         PrintStream var14 = System.err;
         StringBuilder var15 = new StringBuilder();
         var15.append("Error no points added to ");
         var15.append(this.mType);
         var14.println(var15.toString());
      } else {
         TimeCycleSplineSet.Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, var2 - 1);
         int var3 = 1;
         var2 = 0;

         while (true) {
            int[] var5 = this.mTimePoints;
            if (var3 >= var5.length) {
               var3 = var2;
               if (var2 == 0) {
                  var3 = 1;
               }

               double[] var13 = new double[var3];
               double[][] var6 = new double[var3][3];
               var2 = 0;

               for (int var12 = 0; var2 < this.count; var2++) {
                  if (var2 > 0) {
                     int[] var7 = this.mTimePoints;
                     if (var7[var2] == var7[var2 - 1]) {
                        continue;
                     }
                  }

                  var13[var12] = (double)this.mTimePoints[var2] * 0.01;
                  double[] var8 = var6[var12];
                  float[][] var16 = this.mValues;
                  var8[0] = (double)var16[var2][0];
                  var6[var12][1] = (double)var16[var2][1];
                  var6[var12][2] = (double)var16[var2][2];
                  var12++;
               }

               this.mCurveFit = CurveFit.get(var1, var13, var6);
               return;
            }

            int var4 = var2;
            if (var5[var3] != var5[var3 - 1]) {
               var4 = var2 + 1;
            }

            var3++;
            var2 = var4;
         }
      }
   }

   @Override
   public String toString() {
      String var2 = this.mType;
      DecimalFormat var3 = new DecimalFormat("##.##");

      for (int var1 = 0; var1 < this.count; var1++) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var2);
         var4.append("[");
         var4.append(this.mTimePoints[var1]);
         var4.append(" , ");
         var4.append(var3.format(this.mValues[var1]));
         var4.append("] ");
         var2 = var4.toString();
      }

      return var2;
   }

   public static class CustomSet extends TimeCycleSplineSet {
      String mAttributeName;
      float[] mCache;
      KeyFrameArray.CustomArray mConstraintAttributeList;
      float[] mTempValues;
      KeyFrameArray.FloatArray mWaveProperties = new KeyFrameArray.FloatArray();

      public CustomSet(String var1, KeyFrameArray.CustomArray var2) {
         this.mAttributeName = var1.split(",")[1];
         this.mConstraintAttributeList = var2;
      }

      @Override
      public void setPoint(int var1, float var2, float var3, int var4, float var5) {
         throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
      }

      public void setPoint(int var1, CustomAttribute var2, float var3, int var4, float var5) {
         this.mConstraintAttributeList.append(var1, var2);
         this.mWaveProperties.append(var1, new float[]{var3, var5});
         this.mWaveShape = Math.max(this.mWaveShape, var4);
      }

      public boolean setProperty(MotionWidget var1, float var2, long var3, KeyCache var5) {
         this.mCurveFit.getPos((double)var2, this.mTempValues);
         float[] var13 = this.mTempValues;
         var2 = var13[var13.length - 2];
         float var7 = var13[var13.length - 1];
         long var11 = this.last_time;
         if (Float.isNaN(this.last_cycle)) {
            this.last_cycle = var5.getFloatValue(var1, this.mAttributeName, 0);
            if (Float.isNaN(this.last_cycle)) {
               this.last_cycle = 0.0F;
            }
         }

         this.last_cycle = (float)(((double)this.last_cycle + (double)(var3 - var11) * 1.0E-9 * (double)var2) % 1.0);
         this.last_time = var3;
         float var6 = this.calcWave(this.last_cycle);
         this.mContinue = false;

         for (int var8 = 0; var8 < this.mCache.length; var8++) {
            boolean var10 = this.mContinue;
            boolean var9;
            if ((double)this.mTempValues[var8] != 0.0) {
               var9 = true;
            } else {
               var9 = false;
            }

            this.mContinue = var10 | var9;
            this.mCache[var8] = this.mTempValues[var8] * var6 + var7;
         }

         var1.setInterpolatedValue(this.mConstraintAttributeList.valueAt(0), this.mCache);
         if (var2 != 0.0F) {
            this.mContinue = true;
         }

         return this.mContinue;
      }

      @Override
      public void setup(int var1) {
         int var5 = this.mConstraintAttributeList.size();
         int var4 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
         double[] var7 = new double[var5];
         int var2 = var4 + 2;
         this.mTempValues = new float[var2];
         this.mCache = new float[var4];
         double[][] var8 = new double[var5][var2];

         for (int var10 = 0; var10 < var5; var10++) {
            int var3 = this.mConstraintAttributeList.keyAt(var10);
            CustomAttribute var9 = this.mConstraintAttributeList.valueAt(var10);
            float[] var6 = this.mWaveProperties.valueAt(var10);
            var7[var10] = (double)var3 * 0.01;
            var9.getValuesToInterpolate(this.mTempValues);
            var3 = 0;

            while (true) {
               float[] var12 = this.mTempValues;
               if (var3 >= var12.length) {
                  var8[var10][var4] = (double)var6[0];
                  var8[var10][var4 + 1] = (double)var6[1];
                  break;
               }

               var8[var10][var3] = (double)var12[var3];
               var3++;
            }
         }

         this.mCurveFit = CurveFit.get(var1, var7, var8);
      }
   }

   public static class CustomVarSet extends TimeCycleSplineSet {
      String mAttributeName;
      float[] mCache;
      KeyFrameArray.CustomVar mConstraintAttributeList;
      float[] mTempValues;
      KeyFrameArray.FloatArray mWaveProperties = new KeyFrameArray.FloatArray();

      public CustomVarSet(String var1, KeyFrameArray.CustomVar var2) {
         this.mAttributeName = var1.split(",")[1];
         this.mConstraintAttributeList = var2;
      }

      @Override
      public void setPoint(int var1, float var2, float var3, int var4, float var5) {
         throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
      }

      public void setPoint(int var1, CustomVariable var2, float var3, int var4, float var5) {
         this.mConstraintAttributeList.append(var1, var2);
         this.mWaveProperties.append(var1, new float[]{var3, var5});
         this.mWaveShape = Math.max(this.mWaveShape, var4);
      }

      public boolean setProperty(MotionWidget var1, float var2, long var3, KeyCache var5) {
         this.mCurveFit.getPos((double)var2, this.mTempValues);
         float[] var13 = this.mTempValues;
         float var6 = var13[var13.length - 2];
         var2 = var13[var13.length - 1];
         long var10 = this.last_time;
         if (Float.isNaN(this.last_cycle)) {
            this.last_cycle = var5.getFloatValue(var1, this.mAttributeName, 0);
            if (Float.isNaN(this.last_cycle)) {
               this.last_cycle = 0.0F;
            }
         }

         this.last_cycle = (float)(((double)this.last_cycle + (double)(var3 - var10) * 1.0E-9 * (double)var6) % 1.0);
         this.last_time = var3;
         float var7 = this.calcWave(this.last_cycle);
         this.mContinue = false;

         for (int var8 = 0; var8 < this.mCache.length; var8++) {
            boolean var12 = this.mContinue;
            boolean var9;
            if ((double)this.mTempValues[var8] != 0.0) {
               var9 = true;
            } else {
               var9 = false;
            }

            this.mContinue = var12 | var9;
            this.mCache[var8] = this.mTempValues[var8] * var7 + var2;
         }

         this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(var1, this.mCache);
         if (var6 != 0.0F) {
            this.mContinue = true;
         }

         return this.mContinue;
      }

      @Override
      public void setup(int var1) {
         int var4 = this.mConstraintAttributeList.size();
         int var5 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
         double[] var7 = new double[var4];
         int var2 = var5 + 2;
         this.mTempValues = new float[var2];
         this.mCache = new float[var5];
         double[][] var8 = new double[var4][var2];

         for (int var10 = 0; var10 < var4; var10++) {
            int var3 = this.mConstraintAttributeList.keyAt(var10);
            CustomVariable var9 = this.mConstraintAttributeList.valueAt(var10);
            float[] var6 = this.mWaveProperties.valueAt(var10);
            var7[var10] = (double)var3 * 0.01;
            var9.getValuesToInterpolate(this.mTempValues);
            var3 = 0;

            while (true) {
               float[] var12 = this.mTempValues;
               if (var3 >= var12.length) {
                  var8[var10][var5] = (double)var6[0];
                  var8[var10][var5 + 1] = (double)var6[1];
                  break;
               }

               var8[var10][var3] = (double)var12[var3];
               var3++;
            }
         }

         this.mCurveFit = CurveFit.get(var1, var7, var8);
      }
   }

   protected static class Sort {
      static void doubleQuickSort(int[] var0, float[][] var1, int var2, int var3) {
         int[] var8 = new int[var0.length + 10];
         var8[0] = var3;
         var8[1] = var2;
         var2 = 2;

         while (var2 > 0) {
            int var4 = var8[--var2];
            var3 = var2 - 1;
            int var6 = var8[var3];
            var2 = var3;
            if (var4 < var6) {
               int var5 = partition(var0, var1, var4, var6);
               int var7 = var3 + 1;
               var8[var3] = var5 - 1;
               var2 = var7 + 1;
               var8[var7] = var4;
               var3 = var2 + 1;
               var8[var2] = var6;
               var2 = var3 + 1;
               var8[var3] = var5 + 1;
            }
         }
      }

      private static int partition(int[] var0, float[][] var1, int var2, int var3) {
         int var6 = var0[var3];
         int var4 = var2;

         while (var2 < var3) {
            int var5 = var4;
            if (var0[var2] <= var6) {
               swap(var0, var1, var4, var2);
               var5 = var4 + 1;
            }

            var2++;
            var4 = var5;
         }

         swap(var0, var1, var4, var3);
         return var4;
      }

      private static void swap(int[] var0, float[][] var1, int var2, int var3) {
         int var4 = var0[var2];
         var0[var2] = var0[var3];
         var0[var3] = var4;
         float[] var5 = var1[var2];
         var1[var2] = var1[var3];
         var1[var3] = var5;
      }
   }
}
