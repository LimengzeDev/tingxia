package androidx.constraintlayout.motion.utils;

import android.os.Build.VERSION;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class ViewOscillator extends KeyCycleOscillator {
   private static final String TAG = "ViewOscillator";

   public static ViewOscillator makeSpline(String var0) {
      if (var0.startsWith("CUSTOM")) {
         return new ViewOscillator.CustomSet();
      } else {
         var0.hashCode();
         switch (var0) {
            case "rotationX":
               return new ViewOscillator.RotationXset();
            case "rotationY":
               return new ViewOscillator.RotationYset();
            case "translationX":
               return new ViewOscillator.TranslationXset();
            case "translationY":
               return new ViewOscillator.TranslationYset();
            case "translationZ":
               return new ViewOscillator.TranslationZset();
            case "progress":
               return new ViewOscillator.ProgressSet();
            case "scaleX":
               return new ViewOscillator.ScaleXset();
            case "scaleY":
               return new ViewOscillator.ScaleYset();
            case "waveVariesBy":
               return new ViewOscillator.AlphaSet();
            case "rotation":
               return new ViewOscillator.RotationSet();
            case "elevation":
               return new ViewOscillator.ElevationSet();
            case "transitionPathRotate":
               return new ViewOscillator.PathRotateSet();
            case "alpha":
               return new ViewOscillator.AlphaSet();
            case "waveOffset":
               return new ViewOscillator.AlphaSet();
            default:
               return null;
         }
      }
   }

   public abstract void setProperty(View var1, float var2);

   static class AlphaSet extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setAlpha(this.get(var2));
      }
   }

   static class CustomSet extends ViewOscillator {
      protected ConstraintAttribute mCustom;
      float[] value = new float[1];

      @Override
      protected void setCustom(Object var1) {
         this.mCustom = (ConstraintAttribute)var1;
      }

      @Override
      public void setProperty(View var1, float var2) {
         this.value[0] = this.get(var2);
         CustomSupport.setInterpolatedValue(this.mCustom, var1, this.value);
      }
   }

   static class ElevationSet extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         if (VERSION.SDK_INT >= 21) {
            var1.setElevation(this.get(var2));
         }
      }
   }

   public static class PathRotateSet extends ViewOscillator {
      public void setPathRotate(View var1, float var2, double var3, double var5) {
         var1.setRotation(this.get(var2) + (float)Math.toDegrees(Math.atan2(var5, var3)));
      }

      @Override
      public void setProperty(View var1, float var2) {
      }
   }

   static class ProgressSet extends ViewOscillator {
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
                  Log.e("ViewOscillator", "unable to setProgress", var5);
               } catch (InvocationTargetException var6) {
                  Log.e("ViewOscillator", "unable to setProgress", var6);
               }
            }
         }
      }
   }

   static class RotationSet extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setRotation(this.get(var2));
      }
   }

   static class RotationXset extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setRotationX(this.get(var2));
      }
   }

   static class RotationYset extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setRotationY(this.get(var2));
      }
   }

   static class ScaleXset extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setScaleX(this.get(var2));
      }
   }

   static class ScaleYset extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setScaleY(this.get(var2));
      }
   }

   static class TranslationXset extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setTranslationX(this.get(var2));
      }
   }

   static class TranslationYset extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         var1.setTranslationY(this.get(var2));
      }
   }

   static class TranslationZset extends ViewOscillator {
      @Override
      public void setProperty(View var1, float var2) {
         if (VERSION.SDK_INT >= 21) {
            var1.setTranslationZ(this.get(var2));
         }
      }
   }
}
