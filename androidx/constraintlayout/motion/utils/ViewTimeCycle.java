package androidx.constraintlayout.motion.utils;

import android.os.Build.VERSION;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class ViewTimeCycle extends TimeCycleSplineSet {
   private static final String TAG = "ViewTimeCycle";

   public static ViewTimeCycle makeCustomSpline(String var0, SparseArray<ConstraintAttribute> var1) {
      return new ViewTimeCycle.CustomSet(var0, var1);
   }

   public static ViewTimeCycle makeSpline(String var0, long var1) {
      var0.hashCode();
      int var4 = var0.hashCode();
      byte var3 = -1;
      switch (var4) {
         case -1249320806:
            if (var0.equals("rotationX")) {
               var3 = 0;
            }
            break;
         case -1249320805:
            if (var0.equals("rotationY")) {
               var3 = 1;
            }
            break;
         case -1225497657:
            if (var0.equals("translationX")) {
               var3 = 2;
            }
            break;
         case -1225497656:
            if (var0.equals("translationY")) {
               var3 = 3;
            }
            break;
         case -1225497655:
            if (var0.equals("translationZ")) {
               var3 = 4;
            }
            break;
         case -1001078227:
            if (var0.equals("progress")) {
               var3 = 5;
            }
            break;
         case -908189618:
            if (var0.equals("scaleX")) {
               var3 = 6;
            }
            break;
         case -908189617:
            if (var0.equals("scaleY")) {
               var3 = 7;
            }
            break;
         case -40300674:
            if (var0.equals("rotation")) {
               var3 = 8;
            }
            break;
         case -4379043:
            if (var0.equals("elevation")) {
               var3 = 9;
            }
            break;
         case 37232917:
            if (var0.equals("transitionPathRotate")) {
               var3 = 10;
            }
            break;
         case 92909918:
            if (var0.equals("alpha")) {
               var3 = 11;
            }
      }

      Object var5;
      switch (var3) {
         case 0:
            var5 = new ViewTimeCycle.RotationXset();
            break;
         case 1:
            var5 = new ViewTimeCycle.RotationYset();
            break;
         case 2:
            var5 = new ViewTimeCycle.TranslationXset();
            break;
         case 3:
            var5 = new ViewTimeCycle.TranslationYset();
            break;
         case 4:
            var5 = new ViewTimeCycle.TranslationZset();
            break;
         case 5:
            var5 = new ViewTimeCycle.ProgressSet();
            break;
         case 6:
            var5 = new ViewTimeCycle.ScaleXset();
            break;
         case 7:
            var5 = new ViewTimeCycle.ScaleYset();
            break;
         case 8:
            var5 = new ViewTimeCycle.RotationSet();
            break;
         case 9:
            var5 = new ViewTimeCycle.ElevationSet();
            break;
         case 10:
            var5 = new ViewTimeCycle.PathRotate();
            break;
         case 11:
            var5 = new ViewTimeCycle.AlphaSet();
            break;
         default:
            return null;
      }

      ((ViewTimeCycle)var5).setStartTime(var1);
      return (ViewTimeCycle)var5;
   }

   public float get(float var1, long var2, View var4, KeyCache var5) {
      this.mCurveFit.getPos((double)var1, this.mCache);
      var1 = this.mCache[1];
      float var14;
      int var8 = (var14 = var1 - 0.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
      if (!var8) {
         this.mContinue = false;
         return this.mCache[2];
      } else {
         if (Float.isNaN(this.last_cycle)) {
            this.last_cycle = var5.getFloatValue(var4, this.mType, 0);
            if (Float.isNaN(this.last_cycle)) {
               this.last_cycle = 0.0F;
            }
         }

         long var9 = this.last_time;
         this.last_cycle = (float)(((double)this.last_cycle + (double)(var2 - var9) * 1.0E-9 * (double)var1) % 1.0);
         var5.setFloatValue(var4, this.mType, 0, this.last_cycle);
         this.last_time = var2;
         float var6 = this.mCache[0];
         float var7 = this.calcWave(this.last_cycle);
         var1 = this.mCache[2];
         boolean var11;
         if (var6 == 0.0F && !var8) {
            var11 = false;
         } else {
            var11 = true;
         }

         this.mContinue = var11;
         return var7 * var6 + var1;
      }
   }

   public abstract boolean setProperty(View var1, float var2, long var3, KeyCache var5);

   static class AlphaSet extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         var1.setAlpha(this.get(var2, var3, var1, var5));
         return this.mContinue;
      }
   }

   public static class CustomSet extends ViewTimeCycle {
      String mAttributeName;
      float[] mCache;
      SparseArray<ConstraintAttribute> mConstraintAttributeList;
      float[] mTempValues;
      SparseArray<float[]> mWaveProperties = new SparseArray();

      public CustomSet(String var1, SparseArray<ConstraintAttribute> var2) {
         this.mAttributeName = var1.split(",")[1];
         this.mConstraintAttributeList = var2;
      }

      @Override
      public void setPoint(int var1, float var2, float var3, int var4, float var5) {
         throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
      }

      public void setPoint(int var1, ConstraintAttribute var2, float var3, int var4, float var5) {
         this.mConstraintAttributeList.append(var1, var2);
         this.mWaveProperties.append(var1, new float[]{var3, var5});
         this.mWaveShape = Math.max(this.mWaveShape, var4);
      }

      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         this.mCurveFit.getPos((double)var2, this.mTempValues);
         float[] var13 = this.mTempValues;
         float var7 = var13[var13.length - 2];
         var2 = var13[var13.length - 1];
         long var10 = this.last_time;
         if (Float.isNaN(this.last_cycle)) {
            this.last_cycle = var5.getFloatValue(var1, this.mAttributeName, 0);
            if (Float.isNaN(this.last_cycle)) {
               this.last_cycle = 0.0F;
            }
         }

         this.last_cycle = (float)(((double)this.last_cycle + (double)(var3 - var10) * 1.0E-9 * (double)var7) % 1.0);
         this.last_time = var3;
         float var6 = this.calcWave(this.last_cycle);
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
            this.mCache[var8] = this.mTempValues[var8] * var6 + var2;
         }

         CustomSupport.setInterpolatedValue((ConstraintAttribute)this.mConstraintAttributeList.valueAt(0), var1, this.mCache);
         if (var7 != 0.0F) {
            this.mContinue = true;
         }

         return this.mContinue;
      }

      @Override
      public void setup(int var1) {
         int var5 = this.mConstraintAttributeList.size();
         int var4 = ((ConstraintAttribute)this.mConstraintAttributeList.valueAt(0)).numberOfInterpolatedValues();
         double[] var6 = new double[var5];
         int var2 = var4 + 2;
         this.mTempValues = new float[var2];
         this.mCache = new float[var4];
         double[][] var8 = new double[var5][var2];

         for (int var10 = 0; var10 < var5; var10++) {
            int var3 = this.mConstraintAttributeList.keyAt(var10);
            ConstraintAttribute var9 = (ConstraintAttribute)this.mConstraintAttributeList.valueAt(var10);
            float[] var7 = (float[])this.mWaveProperties.valueAt(var10);
            var6[var10] = (double)var3 * 0.01;
            var9.getValuesToInterpolate(this.mTempValues);
            var3 = 0;

            while (true) {
               float[] var12 = this.mTempValues;
               if (var3 >= var12.length) {
                  var8[var10][var4] = (double)var7[0];
                  var8[var10][var4 + 1] = (double)var7[1];
                  break;
               }

               var8[var10][var3] = (double)var12[var3];
               var3++;
            }
         }

         this.mCurveFit = CurveFit.get(var1, var6, var8);
      }
   }

   static class ElevationSet extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         if (VERSION.SDK_INT >= 21) {
            var1.setElevation(this.get(var2, var3, var1, var5));
         }

         return this.mContinue;
      }
   }

   public static class PathRotate extends ViewTimeCycle {
      public boolean setPathRotate(View var1, KeyCache var2, float var3, long var4, double var6, double var8) {
         var1.setRotation(this.get(var3, var4, var1, var2) + (float)Math.toDegrees(Math.atan2(var8, var6)));
         return this.mContinue;
      }

      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         return this.mContinue;
      }
   }

   static class ProgressSet extends ViewTimeCycle {
      boolean mNoMethod = false;

      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         if (var1 instanceof MotionLayout) {
            ((MotionLayout)var1).setProgress(this.get(var2, var3, var1, var5));
         } else {
            if (this.mNoMethod) {
               return false;
            }

            Method var6 = null;

            label26: {
               Method var7;
               try {
                  var7 = var1.getClass().getMethod("setProgress", float.class);
               } catch (NoSuchMethodException var10) {
                  this.mNoMethod = true;
                  break label26;
               }

               var6 = var7;
            }

            if (var6 != null) {
               try {
                  var6.invoke(var1, this.get(var2, var3, var1, var5));
               } catch (IllegalAccessException var8) {
                  Log.e("ViewTimeCycle", "unable to setProgress", var8);
               } catch (InvocationTargetException var9) {
                  Log.e("ViewTimeCycle", "unable to setProgress", var9);
               }
            }
         }

         return this.mContinue;
      }
   }

   static class RotationSet extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         var1.setRotation(this.get(var2, var3, var1, var5));
         return this.mContinue;
      }
   }

   static class RotationXset extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         var1.setRotationX(this.get(var2, var3, var1, var5));
         return this.mContinue;
      }
   }

   static class RotationYset extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         var1.setRotationY(this.get(var2, var3, var1, var5));
         return this.mContinue;
      }
   }

   static class ScaleXset extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         var1.setScaleX(this.get(var2, var3, var1, var5));
         return this.mContinue;
      }
   }

   static class ScaleYset extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         var1.setScaleY(this.get(var2, var3, var1, var5));
         return this.mContinue;
      }
   }

   static class TranslationXset extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         var1.setTranslationX(this.get(var2, var3, var1, var5));
         return this.mContinue;
      }
   }

   static class TranslationYset extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         var1.setTranslationY(this.get(var2, var3, var1, var5));
         return this.mContinue;
      }
   }

   static class TranslationZset extends ViewTimeCycle {
      @Override
      public boolean setProperty(View var1, float var2, long var3, KeyCache var5) {
         if (VERSION.SDK_INT >= 21) {
            var1.setTranslationZ(this.get(var2, var3, var1, var5));
         }

         return this.mContinue;
      }
   }
}
