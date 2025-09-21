package androidx.constraintlayout.motion.utils;

import android.os.Build.VERSION;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class ViewSpline extends SplineSet {
   private static final String TAG = "ViewSpline";

   public static ViewSpline makeCustomSpline(String var0, SparseArray<ConstraintAttribute> var1) {
      return new ViewSpline.CustomSet(var0, var1);
   }

   public static ViewSpline makeSpline(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1249320806:
            if (var0.equals("rotationX")) {
               var1 = 0;
            }
            break;
         case -1249320805:
            if (var0.equals("rotationY")) {
               var1 = 1;
            }
            break;
         case -1225497657:
            if (var0.equals("translationX")) {
               var1 = 2;
            }
            break;
         case -1225497656:
            if (var0.equals("translationY")) {
               var1 = 3;
            }
            break;
         case -1225497655:
            if (var0.equals("translationZ")) {
               var1 = 4;
            }
            break;
         case -1001078227:
            if (var0.equals("progress")) {
               var1 = 5;
            }
            break;
         case -908189618:
            if (var0.equals("scaleX")) {
               var1 = 6;
            }
            break;
         case -908189617:
            if (var0.equals("scaleY")) {
               var1 = 7;
            }
            break;
         case -797520672:
            if (var0.equals("waveVariesBy")) {
               var1 = 8;
            }
            break;
         case -760884510:
            if (var0.equals("transformPivotX")) {
               var1 = 9;
            }
            break;
         case -760884509:
            if (var0.equals("transformPivotY")) {
               var1 = 10;
            }
            break;
         case -40300674:
            if (var0.equals("rotation")) {
               var1 = 11;
            }
            break;
         case -4379043:
            if (var0.equals("elevation")) {
               var1 = 12;
            }
            break;
         case 37232917:
            if (var0.equals("transitionPathRotate")) {
               var1 = 13;
            }
            break;
         case 92909918:
            if (var0.equals("alpha")) {
               var1 = 14;
            }
            break;
         case 156108012:
            if (var0.equals("waveOffset")) {
               var1 = 15;
            }
      }

      switch (var1) {
         case 0:
            return new ViewSpline.RotationXset();
         case 1:
            return new ViewSpline.RotationYset();
         case 2:
            return new ViewSpline.TranslationXset();
         case 3:
            return new ViewSpline.TranslationYset();
         case 4:
            return new ViewSpline.TranslationZset();
         case 5:
            return new ViewSpline.ProgressSet();
         case 6:
            return new ViewSpline.ScaleXset();
         case 7:
            return new ViewSpline.ScaleYset();
         case 8:
            return new ViewSpline.AlphaSet();
         case 9:
            return new ViewSpline.PivotXset();
         case 10:
            return new ViewSpline.PivotYset();
         case 11:
            return new ViewSpline.RotationSet();
         case 12:
            return new ViewSpline.ElevationSet();
         case 13:
            return new ViewSpline.PathRotate();
         case 14:
            return new ViewSpline.AlphaSet();
         case 15:
            return new ViewSpline.AlphaSet();
         default:
            return null;
      }
   }

   public abstract void setProperty(View var1, float var2);

   static class AlphaSet extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setAlpha(this.get(var2));
      }
   }

   public static class CustomSet extends ViewSpline {
      String mAttributeName;
      SparseArray<ConstraintAttribute> mConstraintAttributeList;
      float[] mTempValues;

      public CustomSet(String var1, SparseArray<ConstraintAttribute> var2) {
         this.mAttributeName = var1.split(",")[1];
         this.mConstraintAttributeList = var2;
      }

      @Override
      public void setPoint(int var1, float var2) {
         throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
      }

      public void setPoint(int var1, ConstraintAttribute var2) {
         this.mConstraintAttributeList.append(var1, var2);
      }

      @Override
      public void setProperty(View var1, float var2) {
         this.mCurveFit.getPos((double)var2, this.mTempValues);
         CustomSupport.setInterpolatedValue((ConstraintAttribute)this.mConstraintAttributeList.valueAt(0), var1, this.mTempValues);
      }

      @Override
      public void setup(int var1) {
         int var4 = this.mConstraintAttributeList.size();
         int var2 = ((ConstraintAttribute)this.mConstraintAttributeList.valueAt(0)).numberOfInterpolatedValues();
         double[] var5 = new double[var4];
         this.mTempValues = new float[var2];
         double[][] var6 = new double[var4][var2];

         for (int var8 = 0; var8 < var4; var8++) {
            int var3 = this.mConstraintAttributeList.keyAt(var8);
            ConstraintAttribute var7 = (ConstraintAttribute)this.mConstraintAttributeList.valueAt(var8);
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

   static class ElevationSet extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         if (VERSION.SDK_INT >= 21) {
            var1.setElevation(this.get(var2));
         }
      }
   }

   public static class PathRotate extends ViewSpline {
      public void setPathRotate(View var1, float var2, double var3, double var5) {
         var1.setRotation(this.get(var2) + (float)Math.toDegrees(Math.atan2(var5, var3)));
      }

      @Override
      public void setProperty(View var1, float var2) {
      }
   }

   static class PivotXset extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setPivotX(this.get(var2));
      }
   }

   static class PivotYset extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setPivotY(this.get(var2));
      }
   }

   static class ProgressSet extends ViewSpline {
      boolean mNoMethod = false;

      @Override
      public void setProperty(View var1, float var2) {
         if (var1 instanceof MotionLayout) {
            ((MotionLayout)var1).setProgress(this.get(var2));
         } else {
            if (this.mNoMethod) {
               return;
            }

            Method var3 = null;

            label26: {
               Method var4;
               try {
                  var4 = var1.getClass().getMethod("setProgress", float.class);
               } catch (NoSuchMethodException var7) {
                  this.mNoMethod = true;
                  break label26;
               }

               var3 = var4;
            }

            if (var3 != null) {
               try {
                  var3.invoke(var1, this.get(var2));
               } catch (IllegalAccessException var5) {
                  Log.e("ViewSpline", "unable to setProgress", var5);
               } catch (InvocationTargetException var6) {
                  Log.e("ViewSpline", "unable to setProgress", var6);
               }
            }
         }
      }
   }

   static class RotationSet extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setRotation(this.get(var2));
      }
   }

   static class RotationXset extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setRotationX(this.get(var2));
      }
   }

   static class RotationYset extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setRotationY(this.get(var2));
      }
   }

   static class ScaleXset extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setScaleX(this.get(var2));
      }
   }

   static class ScaleYset extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setScaleY(this.get(var2));
      }
   }

   static class TranslationXset extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setTranslationX(this.get(var2));
      }
   }

   static class TranslationYset extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setTranslationY(this.get(var2));
      }
   }

   static class TranslationZset extends ViewSpline {
      @Override
      public void setProperty(View var1, float var2) {
         if (VERSION.SDK_INT >= 21) {
            var1.setTranslationZ(this.get(var2));
         }
      }
   }
}
