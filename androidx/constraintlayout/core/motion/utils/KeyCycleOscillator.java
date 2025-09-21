package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.MotionWidget;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public abstract class KeyCycleOscillator {
   private static final String TAG = "KeyCycleOscillator";
   private CurveFit mCurveFit;
   private KeyCycleOscillator.CycleOscillator mCycleOscillator;
   private String mType;
   public int mVariesBy;
   ArrayList<KeyCycleOscillator.WavePoint> mWavePoints;
   private int mWaveShape = 0;
   private String mWaveString = null;

   public KeyCycleOscillator() {
      this.mVariesBy = 0;
      this.mWavePoints = new ArrayList<>();
   }

   public static KeyCycleOscillator makeWidgetCycle(String var0) {
      return (KeyCycleOscillator)(var0.equals("pathRotate") ? new KeyCycleOscillator.PathRotateSet(var0) : new KeyCycleOscillator.CoreSpline(var0));
   }

   public float get(float var1) {
      return (float)this.mCycleOscillator.getValues(var1);
   }

   public CurveFit getCurveFit() {
      return this.mCurveFit;
   }

   public float getSlope(float var1) {
      return (float)this.mCycleOscillator.getSlope(var1);
   }

   protected void setCustom(Object var1) {
   }

   public void setPoint(int var1, int var2, String var3, int var4, float var5, float var6, float var7, float var8) {
      this.mWavePoints.add(new KeyCycleOscillator.WavePoint(var1, var5, var6, var7, var8));
      if (var4 != -1) {
         this.mVariesBy = var4;
      }

      this.mWaveShape = var2;
      this.mWaveString = var3;
   }

   public void setPoint(int var1, int var2, String var3, int var4, float var5, float var6, float var7, float var8, Object var9) {
      this.mWavePoints.add(new KeyCycleOscillator.WavePoint(var1, var5, var6, var7, var8));
      if (var4 != -1) {
         this.mVariesBy = var4;
      }

      this.mWaveShape = var2;
      this.setCustom(var9);
      this.mWaveString = var3;
   }

   public void setProperty(MotionWidget var1, float var2) {
   }

   public void setType(String var1) {
      this.mType = var1;
   }

   public void setup(float var1) {
      int var2 = this.mWavePoints.size();
      if (var2 != 0) {
         Collections.sort(this.mWavePoints, new Comparator<KeyCycleOscillator.WavePoint>(this) {
            final KeyCycleOscillator this$0;

            {
               this.this$0 = var1;
            }

            public int compare(KeyCycleOscillator.WavePoint var1, KeyCycleOscillator.WavePoint var2) {
               return Integer.compare(var1.mPosition, var2.mPosition);
            }
         });
         double[] var6 = new double[var2];
         double[][] var4 = new double[var2][3];
         this.mCycleOscillator = new KeyCycleOscillator.CycleOscillator(this.mWaveShape, this.mWaveString, this.mVariesBy, var2);
         Iterator var5 = this.mWavePoints.iterator();

         for (int var7 = 0; var5.hasNext(); var7++) {
            KeyCycleOscillator.WavePoint var3 = (KeyCycleOscillator.WavePoint)var5.next();
            var6[var7] = (double)var3.mPeriod * 0.01;
            var4[var7][0] = (double)var3.mValue;
            var4[var7][1] = (double)var3.mOffset;
            var4[var7][2] = (double)var3.mPhase;
            this.mCycleOscillator.setPoint(var7, var3.mPosition, var3.mPeriod, var3.mOffset, var3.mPhase, var3.mValue);
         }

         this.mCycleOscillator.setup(var1);
         this.mCurveFit = CurveFit.get(0, var6, var4);
      }
   }

   @Override
   public String toString() {
      String var1 = this.mType;
      DecimalFormat var3 = new DecimalFormat("##.##");

      for (KeyCycleOscillator.WavePoint var5 : this.mWavePoints) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("[");
         var4.append(var5.mPosition);
         var4.append(" , ");
         var4.append(var3.format((double)var5.mValue));
         var4.append("] ");
         var1 = var4.toString();
      }

      return var1;
   }

   public boolean variesByPath() {
      int var1 = this.mVariesBy;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   private static class CoreSpline extends KeyCycleOscillator {
      String type;
      int typeId;

      public CoreSpline(String var1) {
         this.type = var1;
         this.typeId = TypedValues$CycleType$-CC.getId(var1);
      }

      @Override
      public void setProperty(MotionWidget var1, float var2) {
         var1.setValue(this.typeId, this.get(var2));
      }
   }

   static class CycleOscillator {
      private static final String TAG = "CycleOscillator";
      static final int UNSET = -1;
      private final int OFFST;
      private final int PHASE;
      private final int VALUE;
      CurveFit mCurveFit;
      float[] mOffset;
      Oscillator mOscillator;
      float mPathLength;
      float[] mPeriod;
      float[] mPhase;
      double[] mPosition;
      float[] mScale;
      double[] mSplineSlopeCache;
      double[] mSplineValueCache;
      float[] mValues;
      private final int mVariesBy;
      int mWaveShape;

      CycleOscillator(int var1, String var2, int var3, int var4) {
         Oscillator var5 = new Oscillator();
         this.mOscillator = var5;
         this.OFFST = 0;
         this.PHASE = 1;
         this.VALUE = 2;
         this.mWaveShape = var1;
         this.mVariesBy = var3;
         var5.setType(var1, var2);
         this.mValues = new float[var4];
         this.mPosition = new double[var4];
         this.mPeriod = new float[var4];
         this.mOffset = new float[var4];
         this.mPhase = new float[var4];
         this.mScale = new float[var4];
      }

      public double getLastPhase() {
         return this.mSplineValueCache[1];
      }

      public double getSlope(float var1) {
         CurveFit var6 = this.mCurveFit;
         if (var6 != null) {
            double var2 = (double)var1;
            var6.getSlope(var2, this.mSplineSlopeCache);
            this.mCurveFit.getPos(var2, this.mSplineValueCache);
         } else {
            double[] var9 = this.mSplineSlopeCache;
            var9[0] = 0.0;
            var9[1] = 0.0;
            var9[2] = 0.0;
         }

         Oscillator var10 = this.mOscillator;
         double var4 = (double)var1;
         double var7 = var10.getValue(var4, this.mSplineValueCache[1]);
         var4 = this.mOscillator.getSlope(var4, this.mSplineValueCache[1], this.mSplineSlopeCache[1]);
         double[] var11 = this.mSplineSlopeCache;
         return var11[0] + var7 * var11[2] + var4 * this.mSplineValueCache[2];
      }

      public double getValues(float var1) {
         CurveFit var6 = this.mCurveFit;
         if (var6 != null) {
            var6.getPos((double)var1, this.mSplineValueCache);
         } else {
            double[] var7 = this.mSplineValueCache;
            var7[0] = (double)this.mOffset[0];
            var7[1] = (double)this.mPhase[0];
            var7[2] = (double)this.mValues[0];
         }

         double[] var8 = this.mSplineValueCache;
         double var2 = var8[0];
         double var4 = var8[1];
         return var2 + this.mOscillator.getValue((double)var1, var4) * this.mSplineValueCache[2];
      }

      public void setPoint(int var1, int var2, float var3, float var4, float var5, float var6) {
         this.mPosition[var1] = (double)var2 / 100.0;
         this.mPeriod[var1] = var3;
         this.mOffset[var1] = var4;
         this.mPhase[var1] = var5;
         this.mValues[var1] = var6;
      }

      public void setup(float var1) {
         this.mPathLength = var1;
         double[][] var3 = new double[this.mPosition.length][3];
         float[] var4 = this.mValues;
         this.mSplineValueCache = new double[var4.length + 2];
         this.mSplineSlopeCache = new double[var4.length + 2];
         if (this.mPosition[0] > 0.0) {
            this.mOscillator.addPoint(0.0, this.mPeriod[0]);
         }

         double[] var6 = this.mPosition;
         int var2 = var6.length - 1;
         if (var6[var2] < 1.0) {
            this.mOscillator.addPoint(1.0, this.mPeriod[var2]);
         }

         for (int var5 = 0; var5 < var3.length; var5++) {
            var3[var5][0] = (double)this.mOffset[var5];
            var3[var5][1] = (double)this.mPhase[var5];
            var3[var5][2] = (double)this.mValues[var5];
            this.mOscillator.addPoint(this.mPosition[var5], this.mPeriod[var5]);
         }

         this.mOscillator.normalize();
         double[] var7 = this.mPosition;
         if (var7.length > 1) {
            this.mCurveFit = CurveFit.get(0, var7, var3);
         } else {
            this.mCurveFit = null;
         }
      }
   }

   private static class IntDoubleSort {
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

      static void sort(int[] var0, float[] var1, int var2, int var3) {
         int[] var8 = new int[var0.length + 10];
         var8[0] = var3;
         var8[1] = var2;
         var2 = 2;

         while (var2 > 0) {
            int var5 = var8[--var2];
            var3 = var2 - 1;
            int var4 = var8[var3];
            var2 = var3;
            if (var5 < var4) {
               int var6 = partition(var0, var1, var5, var4);
               int var7 = var3 + 1;
               var8[var3] = var6 - 1;
               var2 = var7 + 1;
               var8[var7] = var5;
               var3 = var2 + 1;
               var8[var2] = var4;
               var2 = var3 + 1;
               var8[var3] = var6 + 1;
            }
         }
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

   private static class IntFloatFloatSort {
      private static int partition(int[] var0, float[] var1, float[] var2, int var3, int var4) {
         int var7 = var0[var4];
         int var6 = var3;

         while (var3 < var4) {
            int var5 = var6;
            if (var0[var3] <= var7) {
               swap(var0, var1, var2, var6, var3);
               var5 = var6 + 1;
            }

            var3++;
            var6 = var5;
         }

         swap(var0, var1, var2, var6, var4);
         return var6;
      }

      static void sort(int[] var0, float[] var1, float[] var2, int var3, int var4) {
         int[] var9 = new int[var0.length + 10];
         var9[0] = var4;
         var9[1] = var3;
         var3 = 2;

         while (var3 > 0) {
            int var6 = var9[--var3];
            var4 = var3 - 1;
            int var5 = var9[var4];
            var3 = var4;
            if (var6 < var5) {
               int var7 = partition(var0, var1, var2, var6, var5);
               int var8 = var4 + 1;
               var9[var4] = var7 - 1;
               var3 = var8 + 1;
               var9[var8] = var6;
               var4 = var3 + 1;
               var9[var3] = var5;
               var3 = var4 + 1;
               var9[var4] = var7 + 1;
            }
         }
      }

      private static void swap(int[] var0, float[] var1, float[] var2, int var3, int var4) {
         int var6 = var0[var3];
         var0[var3] = var0[var4];
         var0[var4] = var6;
         float var5 = var1[var3];
         var1[var3] = var1[var4];
         var1[var4] = var5;
         var5 = var2[var3];
         var2[var3] = var2[var4];
         var2[var4] = var5;
      }
   }

   public static class PathRotateSet extends KeyCycleOscillator {
      String type;
      int typeId;

      public PathRotateSet(String var1) {
         this.type = var1;
         this.typeId = TypedValues$CycleType$-CC.getId(var1);
      }

      public void setPathRotate(MotionWidget var1, float var2, double var3, double var5) {
         var1.setRotationZ(this.get(var2) + (float)Math.toDegrees(Math.atan2(var5, var3)));
      }

      @Override
      public void setProperty(MotionWidget var1, float var2) {
         var1.setValue(this.typeId, this.get(var2));
      }
   }

   static class WavePoint {
      float mOffset;
      float mPeriod;
      float mPhase;
      int mPosition;
      float mValue;

      public WavePoint(int var1, float var2, float var3, float var4, float var5) {
         this.mPosition = var1;
         this.mValue = var5;
         this.mOffset = var3;
         this.mPeriod = var2;
         this.mPhase = var4;
      }
   }
}
