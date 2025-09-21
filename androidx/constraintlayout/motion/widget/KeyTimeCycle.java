package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.motion.utils.ViewTimeCycle;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;
import java.util.HashSet;

public class KeyTimeCycle extends Key {
   public static final int KEY_TYPE = 3;
   static final String NAME = "KeyTimeCycle";
   public static final int SHAPE_BOUNCE = 6;
   public static final int SHAPE_COS_WAVE = 5;
   public static final int SHAPE_REVERSE_SAW_WAVE = 4;
   public static final int SHAPE_SAW_WAVE = 3;
   public static final int SHAPE_SIN_WAVE = 0;
   public static final int SHAPE_SQUARE_WAVE = 1;
   public static final int SHAPE_TRIANGLE_WAVE = 2;
   private static final String TAG = "KeyTimeCycle";
   public static final String WAVE_OFFSET = "waveOffset";
   public static final String WAVE_PERIOD = "wavePeriod";
   public static final String WAVE_SHAPE = "waveShape";
   private float mAlpha;
   private int mCurveFit = -1;
   private String mCustomWaveShape;
   private float mElevation;
   private float mProgress;
   private float mRotation;
   private float mRotationX;
   private float mRotationY;
   private float mScaleX;
   private float mScaleY;
   private String mTransitionEasing;
   private float mTransitionPathRotate;
   private float mTranslationX;
   private float mTranslationY;
   private float mTranslationZ;
   private float mWaveOffset;
   private float mWavePeriod;
   private int mWaveShape;

   public KeyTimeCycle() {
      this.mAlpha = Float.NaN;
      this.mElevation = Float.NaN;
      this.mRotation = Float.NaN;
      this.mRotationX = Float.NaN;
      this.mRotationY = Float.NaN;
      this.mTransitionPathRotate = Float.NaN;
      this.mScaleX = Float.NaN;
      this.mScaleY = Float.NaN;
      this.mTranslationX = Float.NaN;
      this.mTranslationY = Float.NaN;
      this.mTranslationZ = Float.NaN;
      this.mProgress = Float.NaN;
      this.mWaveShape = 0;
      this.mCustomWaveShape = null;
      this.mWavePeriod = Float.NaN;
      this.mWaveOffset = 0.0F;
      this.mType = 3;
      this.mCustomConstraints = new HashMap<>();
   }

   public void addTimeValues(HashMap<String, ViewTimeCycle> var1) {
      for (String var6 : var1.keySet()) {
         ViewTimeCycle var5 = (ViewTimeCycle)var1.get(var6);
         if (var5 != null) {
            boolean var3 = var6.startsWith("CUSTOM");
            byte var2 = 7;
            if (var3) {
               var6 = var6.substring(7);
               ConstraintAttribute var9 = this.mCustomConstraints.get(var6);
               if (var9 != null) {
                  ((ViewTimeCycle.CustomSet)var5).setPoint(this.mFramePosition, var9, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
               }
            } else {
               label107: {
                  var6.hashCode();
                  switch (var6.hashCode()) {
                     case -1249320806:
                        if (var6.equals("rotationX")) {
                           var2 = 0;
                           break label107;
                        }
                        break;
                     case -1249320805:
                        if (var6.equals("rotationY")) {
                           var2 = 1;
                           break label107;
                        }
                        break;
                     case -1225497657:
                        if (var6.equals("translationX")) {
                           var2 = 2;
                           break label107;
                        }
                        break;
                     case -1225497656:
                        if (var6.equals("translationY")) {
                           var2 = 3;
                           break label107;
                        }
                        break;
                     case -1225497655:
                        if (var6.equals("translationZ")) {
                           var2 = 4;
                           break label107;
                        }
                        break;
                     case -1001078227:
                        if (var6.equals("progress")) {
                           var2 = 5;
                           break label107;
                        }
                        break;
                     case -908189618:
                        if (var6.equals("scaleX")) {
                           var2 = 6;
                           break label107;
                        }
                        break;
                     case -908189617:
                        if (var6.equals("scaleY")) {
                           break label107;
                        }
                        break;
                     case -40300674:
                        if (var6.equals("rotation")) {
                           var2 = 8;
                           break label107;
                        }
                        break;
                     case -4379043:
                        if (var6.equals("elevation")) {
                           var2 = 9;
                           break label107;
                        }
                        break;
                     case 37232917:
                        if (var6.equals("transitionPathRotate")) {
                           var2 = 10;
                           break label107;
                        }
                        break;
                     case 92909918:
                        if (var6.equals("alpha")) {
                           var2 = 11;
                           break label107;
                        }
                  }

                  var2 = -1;
               }

               switch (var2) {
                  case 0:
                     if (!Float.isNaN(this.mRotationX)) {
                        var5.setPoint(this.mFramePosition, this.mRotationX, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 1:
                     if (!Float.isNaN(this.mRotationY)) {
                        var5.setPoint(this.mFramePosition, this.mRotationY, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 2:
                     if (!Float.isNaN(this.mTranslationX)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationX, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 3:
                     if (!Float.isNaN(this.mTranslationY)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationY, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 4:
                     if (!Float.isNaN(this.mTranslationZ)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationZ, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 5:
                     if (!Float.isNaN(this.mProgress)) {
                        var5.setPoint(this.mFramePosition, this.mProgress, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 6:
                     if (!Float.isNaN(this.mScaleX)) {
                        var5.setPoint(this.mFramePosition, this.mScaleX, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 7:
                     if (!Float.isNaN(this.mScaleY)) {
                        var5.setPoint(this.mFramePosition, this.mScaleY, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 8:
                     if (!Float.isNaN(this.mRotation)) {
                        var5.setPoint(this.mFramePosition, this.mRotation, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 9:
                     if (!Float.isNaN(this.mElevation)) {
                        var5.setPoint(this.mFramePosition, this.mElevation, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 10:
                     if (!Float.isNaN(this.mTransitionPathRotate)) {
                        var5.setPoint(this.mFramePosition, this.mTransitionPathRotate, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 11:
                     if (!Float.isNaN(this.mAlpha)) {
                        var5.setPoint(this.mFramePosition, this.mAlpha, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  default:
                     StringBuilder var7 = new StringBuilder();
                     var7.append("UNKNOWN addValues \"");
                     var7.append(var6);
                     var7.append("\"");
                     Log.e("KeyTimeCycles", var7.toString());
               }
            }
         }
      }
   }

   @Override
   public void addValues(HashMap<String, ViewSpline> var1) {
      throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
   }

   @Override
   public Key clone() {
      return new KeyTimeCycle().copy(this);
   }

   @Override
   public Key copy(Key var1) {
      super.copy(var1);
      KeyTimeCycle var2 = (KeyTimeCycle)var1;
      this.mTransitionEasing = var2.mTransitionEasing;
      this.mCurveFit = var2.mCurveFit;
      this.mWaveShape = var2.mWaveShape;
      this.mWavePeriod = var2.mWavePeriod;
      this.mWaveOffset = var2.mWaveOffset;
      this.mProgress = var2.mProgress;
      this.mAlpha = var2.mAlpha;
      this.mElevation = var2.mElevation;
      this.mRotation = var2.mRotation;
      this.mTransitionPathRotate = var2.mTransitionPathRotate;
      this.mRotationX = var2.mRotationX;
      this.mRotationY = var2.mRotationY;
      this.mScaleX = var2.mScaleX;
      this.mScaleY = var2.mScaleY;
      this.mTranslationX = var2.mTranslationX;
      this.mTranslationY = var2.mTranslationY;
      this.mTranslationZ = var2.mTranslationZ;
      return this;
   }

   @Override
   public void getAttributeNames(HashSet<String> var1) {
      if (!Float.isNaN(this.mAlpha)) {
         var1.add("alpha");
      }

      if (!Float.isNaN(this.mElevation)) {
         var1.add("elevation");
      }

      if (!Float.isNaN(this.mRotation)) {
         var1.add("rotation");
      }

      if (!Float.isNaN(this.mRotationX)) {
         var1.add("rotationX");
      }

      if (!Float.isNaN(this.mRotationY)) {
         var1.add("rotationY");
      }

      if (!Float.isNaN(this.mTranslationX)) {
         var1.add("translationX");
      }

      if (!Float.isNaN(this.mTranslationY)) {
         var1.add("translationY");
      }

      if (!Float.isNaN(this.mTranslationZ)) {
         var1.add("translationZ");
      }

      if (!Float.isNaN(this.mTransitionPathRotate)) {
         var1.add("transitionPathRotate");
      }

      if (!Float.isNaN(this.mScaleX)) {
         var1.add("scaleX");
      }

      if (!Float.isNaN(this.mScaleY)) {
         var1.add("scaleY");
      }

      if (!Float.isNaN(this.mProgress)) {
         var1.add("progress");
      }

      if (this.mCustomConstraints.size() > 0) {
         for (String var2 : this.mCustomConstraints.keySet()) {
            StringBuilder var4 = new StringBuilder();
            var4.append("CUSTOM,");
            var4.append(var2);
            var1.add(var4.toString());
         }
      }
   }

   @Override
   public void load(Context var1, AttributeSet var2) {
      KeyTimeCycle.Loader.read(this, var1.obtainStyledAttributes(var2, R.styleable.KeyTimeCycle));
   }

   @Override
   public void setInterpolation(HashMap<String, Integer> var1) {
      if (this.mCurveFit != -1) {
         if (!Float.isNaN(this.mAlpha)) {
            var1.put("alpha", this.mCurveFit);
         }

         if (!Float.isNaN(this.mElevation)) {
            var1.put("elevation", this.mCurveFit);
         }

         if (!Float.isNaN(this.mRotation)) {
            var1.put("rotation", this.mCurveFit);
         }

         if (!Float.isNaN(this.mRotationX)) {
            var1.put("rotationX", this.mCurveFit);
         }

         if (!Float.isNaN(this.mRotationY)) {
            var1.put("rotationY", this.mCurveFit);
         }

         if (!Float.isNaN(this.mTranslationX)) {
            var1.put("translationX", this.mCurveFit);
         }

         if (!Float.isNaN(this.mTranslationY)) {
            var1.put("translationY", this.mCurveFit);
         }

         if (!Float.isNaN(this.mTranslationZ)) {
            var1.put("translationZ", this.mCurveFit);
         }

         if (!Float.isNaN(this.mTransitionPathRotate)) {
            var1.put("transitionPathRotate", this.mCurveFit);
         }

         if (!Float.isNaN(this.mScaleX)) {
            var1.put("scaleX", this.mCurveFit);
         }

         if (!Float.isNaN(this.mScaleX)) {
            var1.put("scaleY", this.mCurveFit);
         }

         if (!Float.isNaN(this.mProgress)) {
            var1.put("progress", this.mCurveFit);
         }

         if (this.mCustomConstraints.size() > 0) {
            for (String var2 : this.mCustomConstraints.keySet()) {
               StringBuilder var4 = new StringBuilder();
               var4.append("CUSTOM,");
               var4.append(var2);
               var1.put(var4.toString(), this.mCurveFit);
            }
         }
      }
   }

   @Override
   public void setValue(String var1, Object var2) {
      var1.hashCode();
      int var4 = var1.hashCode();
      byte var3 = -1;
      switch (var4) {
         case -1913008125:
            if (var1.equals("motionProgress")) {
               var3 = 0;
            }
            break;
         case -1812823328:
            if (var1.equals("transitionEasing")) {
               var3 = 1;
            }
            break;
         case -1249320806:
            if (var1.equals("rotationX")) {
               var3 = 2;
            }
            break;
         case -1249320805:
            if (var1.equals("rotationY")) {
               var3 = 3;
            }
            break;
         case -1225497657:
            if (var1.equals("translationX")) {
               var3 = 4;
            }
            break;
         case -1225497656:
            if (var1.equals("translationY")) {
               var3 = 5;
            }
            break;
         case -1225497655:
            if (var1.equals("translationZ")) {
               var3 = 6;
            }
            break;
         case -908189618:
            if (var1.equals("scaleX")) {
               var3 = 7;
            }
            break;
         case -908189617:
            if (var1.equals("scaleY")) {
               var3 = 8;
            }
            break;
         case -40300674:
            if (var1.equals("rotation")) {
               var3 = 9;
            }
            break;
         case -4379043:
            if (var1.equals("elevation")) {
               var3 = 10;
            }
            break;
         case 37232917:
            if (var1.equals("transitionPathRotate")) {
               var3 = 11;
            }
            break;
         case 92909918:
            if (var1.equals("alpha")) {
               var3 = 12;
            }
            break;
         case 156108012:
            if (var1.equals("waveOffset")) {
               var3 = 13;
            }
            break;
         case 184161818:
            if (var1.equals("wavePeriod")) {
               var3 = 14;
            }
            break;
         case 579057826:
            if (var1.equals("curveFit")) {
               var3 = 15;
            }
            break;
         case 1532805160:
            if (var1.equals("waveShape")) {
               var3 = 16;
            }
      }

      switch (var3) {
         case 0:
            this.mProgress = this.toFloat(var2);
            break;
         case 1:
            this.mTransitionEasing = var2.toString();
            break;
         case 2:
            this.mRotationX = this.toFloat(var2);
            break;
         case 3:
            this.mRotationY = this.toFloat(var2);
            break;
         case 4:
            this.mTranslationX = this.toFloat(var2);
            break;
         case 5:
            this.mTranslationY = this.toFloat(var2);
            break;
         case 6:
            this.mTranslationZ = this.toFloat(var2);
            break;
         case 7:
            this.mScaleX = this.toFloat(var2);
            break;
         case 8:
            this.mScaleY = this.toFloat(var2);
            break;
         case 9:
            this.mRotation = this.toFloat(var2);
            break;
         case 10:
            this.mElevation = this.toFloat(var2);
            break;
         case 11:
            this.mTransitionPathRotate = this.toFloat(var2);
            break;
         case 12:
            this.mAlpha = this.toFloat(var2);
            break;
         case 13:
            this.mWaveOffset = this.toFloat(var2);
            break;
         case 14:
            this.mWavePeriod = this.toFloat(var2);
            break;
         case 15:
            this.mCurveFit = this.toInt(var2);
            break;
         case 16:
            if (var2 instanceof Integer) {
               this.mWaveShape = this.toInt(var2);
            } else {
               this.mWaveShape = 7;
               this.mCustomWaveShape = var2.toString();
            }
      }
   }

   private static class Loader {
      private static final int ANDROID_ALPHA = 1;
      private static final int ANDROID_ELEVATION = 2;
      private static final int ANDROID_ROTATION = 4;
      private static final int ANDROID_ROTATION_X = 5;
      private static final int ANDROID_ROTATION_Y = 6;
      private static final int ANDROID_SCALE_X = 7;
      private static final int ANDROID_SCALE_Y = 14;
      private static final int ANDROID_TRANSLATION_X = 15;
      private static final int ANDROID_TRANSLATION_Y = 16;
      private static final int ANDROID_TRANSLATION_Z = 17;
      private static final int CURVE_FIT = 13;
      private static final int FRAME_POSITION = 12;
      private static final int PROGRESS = 18;
      private static final int TARGET_ID = 10;
      private static final int TRANSITION_EASING = 9;
      private static final int TRANSITION_PATH_ROTATE = 8;
      private static final int WAVE_OFFSET = 21;
      private static final int WAVE_PERIOD = 20;
      private static final int WAVE_SHAPE = 19;
      private static SparseIntArray mAttrMap;

      static {
         SparseIntArray var0 = new SparseIntArray();
         mAttrMap = var0;
         var0.append(R.styleable.KeyTimeCycle_android_alpha, 1);
         mAttrMap.append(R.styleable.KeyTimeCycle_android_elevation, 2);
         mAttrMap.append(R.styleable.KeyTimeCycle_android_rotation, 4);
         mAttrMap.append(R.styleable.KeyTimeCycle_android_rotationX, 5);
         mAttrMap.append(R.styleable.KeyTimeCycle_android_rotationY, 6);
         mAttrMap.append(R.styleable.KeyTimeCycle_android_scaleX, 7);
         mAttrMap.append(R.styleable.KeyTimeCycle_transitionPathRotate, 8);
         mAttrMap.append(R.styleable.KeyTimeCycle_transitionEasing, 9);
         mAttrMap.append(R.styleable.KeyTimeCycle_motionTarget, 10);
         mAttrMap.append(R.styleable.KeyTimeCycle_framePosition, 12);
         mAttrMap.append(R.styleable.KeyTimeCycle_curveFit, 13);
         mAttrMap.append(R.styleable.KeyTimeCycle_android_scaleY, 14);
         mAttrMap.append(R.styleable.KeyTimeCycle_android_translationX, 15);
         mAttrMap.append(R.styleable.KeyTimeCycle_android_translationY, 16);
         mAttrMap.append(R.styleable.KeyTimeCycle_android_translationZ, 17);
         mAttrMap.append(R.styleable.KeyTimeCycle_motionProgress, 18);
         mAttrMap.append(R.styleable.KeyTimeCycle_wavePeriod, 20);
         mAttrMap.append(R.styleable.KeyTimeCycle_waveOffset, 21);
         mAttrMap.append(R.styleable.KeyTimeCycle_waveShape, 19);
      }

      public static void read(KeyTimeCycle var0, TypedArray var1) {
         int var3 = var1.getIndexCount();

         for (int var2 = 0; var2 < var3; var2++) {
            int var4 = var1.getIndex(var2);
            switch (mAttrMap.get(var4)) {
               case 1:
                  var0.mAlpha = var1.getFloat(var4, var0.mAlpha);
                  break;
               case 2:
                  var0.mElevation = var1.getDimension(var4, var0.mElevation);
                  break;
               case 3:
               case 11:
               default:
                  StringBuilder var5 = new StringBuilder();
                  var5.append("unused attribute 0x");
                  var5.append(Integer.toHexString(var4));
                  var5.append("   ");
                  var5.append(mAttrMap.get(var4));
                  Log.e("KeyTimeCycle", var5.toString());
                  break;
               case 4:
                  var0.mRotation = var1.getFloat(var4, var0.mRotation);
                  break;
               case 5:
                  var0.mRotationX = var1.getFloat(var4, var0.mRotationX);
                  break;
               case 6:
                  var0.mRotationY = var1.getFloat(var4, var0.mRotationY);
                  break;
               case 7:
                  var0.mScaleX = var1.getFloat(var4, var0.mScaleX);
                  break;
               case 8:
                  var0.mTransitionPathRotate = var1.getFloat(var4, var0.mTransitionPathRotate);
                  break;
               case 9:
                  var0.mTransitionEasing = var1.getString(var4);
                  break;
               case 10:
                  if (MotionLayout.IS_IN_EDIT_MODE) {
                     var0.mTargetId = var1.getResourceId(var4, var0.mTargetId);
                     if (var0.mTargetId == -1) {
                        var0.mTargetString = var1.getString(var4);
                     }
                  } else if (var1.peekValue(var4).type == 3) {
                     var0.mTargetString = var1.getString(var4);
                  } else {
                     var0.mTargetId = var1.getResourceId(var4, var0.mTargetId);
                  }
                  break;
               case 12:
                  var0.mFramePosition = var1.getInt(var4, var0.mFramePosition);
                  break;
               case 13:
                  var0.mCurveFit = var1.getInteger(var4, var0.mCurveFit);
                  break;
               case 14:
                  var0.mScaleY = var1.getFloat(var4, var0.mScaleY);
                  break;
               case 15:
                  var0.mTranslationX = var1.getDimension(var4, var0.mTranslationX);
                  break;
               case 16:
                  var0.mTranslationY = var1.getDimension(var4, var0.mTranslationY);
                  break;
               case 17:
                  if (VERSION.SDK_INT >= 21) {
                     var0.mTranslationZ = var1.getDimension(var4, var0.mTranslationZ);
                  }
                  break;
               case 18:
                  var0.mProgress = var1.getFloat(var4, var0.mProgress);
                  break;
               case 19:
                  if (var1.peekValue(var4).type == 3) {
                     var0.mCustomWaveShape = var1.getString(var4);
                     var0.mWaveShape = 7;
                  } else {
                     var0.mWaveShape = var1.getInt(var4, var0.mWaveShape);
                  }
                  break;
               case 20:
                  var0.mWavePeriod = var1.getFloat(var4, var0.mWavePeriod);
                  break;
               case 21:
                  if (var1.peekValue(var4).type == 5) {
                     var0.mWaveOffset = var1.getDimension(var4, var0.mWaveOffset);
                  } else {
                     var0.mWaveOffset = var1.getFloat(var4, var0.mWaveOffset);
                  }
            }
         }
      }
   }
}
