package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.state.WidgetFrame;
import java.text.DecimalFormat;
import java.util.Arrays;

public abstract class SplineSet {
   private static final String TAG = "SplineSet";
   private int count;
   protected CurveFit mCurveFit;
   protected int[] mTimePoints = new int[10];
   private String mType;
   protected float[] mValues = new float[10];

   public static SplineSet makeCustomSpline(String var0, KeyFrameArray.CustomArray var1) {
      return new SplineSet.CustomSet(var0, var1);
   }

   public static SplineSet makeCustomSplineSet(String var0, KeyFrameArray.CustomVar var1) {
      return new SplineSet.CustomSpline(var0, var1);
   }

   public static SplineSet makeSpline(String var0, long var1) {
      return new SplineSet.CoreSpline(var0, var1);
   }

   public float get(float var1) {
      return (float)this.mCurveFit.getPos((double)var1, 0);
   }

   public CurveFit getCurveFit() {
      return this.mCurveFit;
   }

   public float getSlope(float var1) {
      return (float)this.mCurveFit.getSlope((double)var1, 0);
   }

   public void setPoint(int var1, float var2) {
      int[] var4 = this.mTimePoints;
      if (var4.length < this.count + 1) {
         this.mTimePoints = Arrays.copyOf(var4, var4.length * 2);
         float[] var5 = this.mValues;
         this.mValues = Arrays.copyOf(var5, var5.length * 2);
      }

      var4 = this.mTimePoints;
      int var3 = this.count;
      var4[var3] = var1;
      this.mValues[var3] = var2;
      this.count = var3 + 1;
   }

   public void setProperty(TypedValues var1, float var2) {
      var1.setValue(TypedValues$AttributesType$-CC.getId(this.mType), this.get(var2));
   }

   public void setType(String var1) {
      this.mType = var1;
   }

   public void setup(int var1) {
      int var2 = this.count;
      if (var2 != 0) {
         SplineSet.Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, var2 - 1);
         int var4 = 1;
         int var3 = 1;

         while (var4 < this.count) {
            int[] var5 = this.mTimePoints;
            var2 = var3;
            if (var5[var4 - 1] != var5[var4]) {
               var2 = var3 + 1;
            }

            var4++;
            var3 = var2;
         }

         double[] var6 = new double[var3];
         double[][] var11 = new double[var3][1];
         var2 = 0;

         for (int var10 = 0; var2 < this.count; var2++) {
            if (var2 > 0) {
               int[] var7 = this.mTimePoints;
               if (var7[var2] == var7[var2 - 1]) {
                  continue;
               }
            }

            var6[var10] = (double)this.mTimePoints[var2] * 0.01;
            var11[var10][0] = (double)this.mValues[var2];
            var10++;
         }

         this.mCurveFit = CurveFit.get(var1, var6, var11);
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
         var4.append(var3.format((double)this.mValues[var1]));
         var4.append("] ");
         var2 = var4.toString();
      }

      return var2;
   }

   private static class CoreSpline extends SplineSet {
      long start;
      String type;

      public CoreSpline(String var1, long var2) {
         this.type = var1;
         this.start = var2;
      }

      @Override
      public void setProperty(TypedValues var1, float var2) {
         var1.setValue(var1.getId(this.type), this.get(var2));
      }
   }

   public static class CustomSet extends SplineSet {
      String mAttributeName;
      KeyFrameArray.CustomArray mConstraintAttributeList;
      float[] mTempValues;

      public CustomSet(String var1, KeyFrameArray.CustomArray var2) {
         this.mAttributeName = var1.split(",")[1];
         this.mConstraintAttributeList = var2;
      }

      @Override
      public void setPoint(int var1, float var2) {
         throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
      }

      public void setPoint(int var1, CustomAttribute var2) {
         this.mConstraintAttributeList.append(var1, var2);
      }

      public void setProperty(WidgetFrame var1, float var2) {
         this.mCurveFit.getPos((double)var2, this.mTempValues);
         var1.setCustomValue(this.mConstraintAttributeList.valueAt(0), this.mTempValues);
      }

      @Override
      public void setup(int var1) {
         int var4 = this.mConstraintAttributeList.size();
         int var2 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
         double[] var6 = new double[var4];
         this.mTempValues = new float[var2];
         double[][] var5 = new double[var4][var2];

         for (int var8 = 0; var8 < var4; var8++) {
            int var3 = this.mConstraintAttributeList.keyAt(var8);
            CustomAttribute var7 = this.mConstraintAttributeList.valueAt(var8);
            var6[var8] = (double)var3 * 0.01;
            var7.getValuesToInterpolate(this.mTempValues);
            var3 = 0;

            while (true) {
               float[] var10 = this.mTempValues;
               if (var3 >= var10.length) {
                  break;
               }

               var5[var8][var3] = (double)var10[var3];
               var3++;
            }
         }

         this.mCurveFit = CurveFit.get(var1, var6, var5);
      }
   }

   public static class CustomSpline extends SplineSet {
      String mAttributeName;
      KeyFrameArray.CustomVar mConstraintAttributeList;
      float[] mTempValues;

      public CustomSpline(String var1, KeyFrameArray.CustomVar var2) {
         this.mAttributeName = var1.split(",")[1];
         this.mConstraintAttributeList = var2;
      }

      @Override
      public void setPoint(int var1, float var2) {
         throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
      }

      public void setPoint(int var1, CustomVariable var2) {
         this.mConstraintAttributeList.append(var1, var2);
      }

      public void setProperty(MotionWidget var1, float var2) {
         this.mCurveFit.getPos((double)var2, this.mTempValues);
         this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(var1, this.mTempValues);
      }

      @Override
      public void setProperty(TypedValues var1, float var2) {
         this.setProperty((MotionWidget)var1, var2);
      }

      @Override
      public void setup(int var1) {
         int var4 = this.mConstraintAttributeList.size();
         int var2 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
         double[] var5 = new double[var4];
         this.mTempValues = new float[var2];
         double[][] var6 = new double[var4][var2];

         for (int var8 = 0; var8 < var4; var8++) {
            int var3 = this.mConstraintAttributeList.keyAt(var8);
            CustomVariable var7 = this.mConstraintAttributeList.valueAt(var8);
            var5[var8] = (double)var3 * 0.01;
            var7.getValuesToInterpolate(this.mTempValues);
            var3 = 0;

            while (true) {
               float[] var10 = this.mTempValues;
               if (var3 >= var10.length) {
                  break;
               }

               var6[var8][var3] = (double)var10[var3];
               var3++;
            }
         }

         this.mCurveFit = CurveFit.get(var1, var5, var6);
      }
   }

   private static class Sort {
      static void doubleQuickSort(int[] var0, float[] var1, int var2, int var3) {
         int[] var7 = new int[var0.length + 10];
         var7[0] = var3;
         var7[1] = var2;
         var2 = 2;

         while (var2 > 0) {
            int var5 = var7[--var2];
            var3 = var2 - 1;
            int var6 = var7[var3];
            var2 = var3;
            if (var5 < var6) {
               int var4 = partition(var0, var1, var5, var6);
               var2 = var3 + 1;
               var7[var3] = var4 - 1;
               var3 = var2 + 1;
               var7[var2] = var5;
               var5 = var3 + 1;
               var7[var3] = var6;
               var2 = var5 + 1;
               var7[var5] = var4 + 1;
            }
         }
      }

      private static int partition(int[] var0, float[] var1, int var2, int var3) {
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

      private static void swap(int[] var0, float[] var1, int var2, int var3) {
         int var5 = var0[var2];
         var0[var2] = var0[var3];
         var0[var3] = var5;
         float var4 = var1[var2];
         var1[var2] = var1[var3];
         var1[var3] = var4;
      }
   }
}
