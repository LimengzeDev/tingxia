package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;
import java.util.HashSet;

public class KeyAttributes extends Key {
   private static final boolean DEBUG = false;
   public static final int KEY_TYPE = 1;
   static final String NAME = "KeyAttribute";
   private static final String TAG = "KeyAttributes";
   private float mAlpha;
   private int mCurveFit = -1;
   private float mElevation;
   private float mPivotX;
   private float mPivotY;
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
   private boolean mVisibility = false;

   public KeyAttributes() {
      this.mAlpha = Float.NaN;
      this.mElevation = Float.NaN;
      this.mRotation = Float.NaN;
      this.mRotationX = Float.NaN;
      this.mRotationY = Float.NaN;
      this.mPivotX = Float.NaN;
      this.mPivotY = Float.NaN;
      this.mTransitionPathRotate = Float.NaN;
      this.mScaleX = Float.NaN;
      this.mScaleY = Float.NaN;
      this.mTranslationX = Float.NaN;
      this.mTranslationY = Float.NaN;
      this.mTranslationZ = Float.NaN;
      this.mProgress = Float.NaN;
      this.mType = 1;
      this.mCustomConstraints = new HashMap<>();
   }

   @Override
   public void addValues(HashMap<String, ViewSpline> var1) {
      for (String var6 : var1.keySet()) {
         SplineSet var5 = (SplineSet)var1.get(var6);
         if (var5 != null) {
            boolean var3 = var6.startsWith("CUSTOM");
            byte var2 = 7;
            if (var3) {
               var6 = var6.substring(7);
               ConstraintAttribute var8 = this.mCustomConstraints.get(var6);
               if (var8 != null) {
                  ((ViewSpline.CustomSet)var5).setPoint(this.mFramePosition, var8);
               }
            } else {
               label122: {
                  var6.hashCode();
                  switch (var6.hashCode()) {
                     case -1249320806:
                        if (var6.equals("rotationX")) {
                           var2 = 0;
                           break label122;
                        }
                        break;
                     case -1249320805:
                        if (var6.equals("rotationY")) {
                           var2 = 1;
                           break label122;
                        }
                        break;
                     case -1225497657:
                        if (var6.equals("translationX")) {
                           var2 = 2;
                           break label122;
                        }
                        break;
                     case -1225497656:
                        if (var6.equals("translationY")) {
                           var2 = 3;
                           break label122;
                        }
                        break;
                     case -1225497655:
                        if (var6.equals("translationZ")) {
                           var2 = 4;
                           break label122;
                        }
                        break;
                     case -1001078227:
                        if (var6.equals("progress")) {
                           var2 = 5;
                           break label122;
                        }
                        break;
                     case -908189618:
                        if (var6.equals("scaleX")) {
                           var2 = 6;
                           break label122;
                        }
                        break;
                     case -908189617:
                        if (var6.equals("scaleY")) {
                           break label122;
                        }
                        break;
                     case -760884510:
                        if (var6.equals("transformPivotX")) {
                           var2 = 8;
                           break label122;
                        }
                        break;
                     case -760884509:
                        if (var6.equals("transformPivotY")) {
                           var2 = 9;
                           break label122;
                        }
                        break;
                     case -40300674:
                        if (var6.equals("rotation")) {
                           var2 = 10;
                           break label122;
                        }
                        break;
                     case -4379043:
                        if (var6.equals("elevation")) {
                           var2 = 11;
                           break label122;
                        }
                        break;
                     case 37232917:
                        if (var6.equals("transitionPathRotate")) {
                           var2 = 12;
                           break label122;
                        }
                        break;
                     case 92909918:
                        if (var6.equals("alpha")) {
                           var2 = 13;
                           break label122;
                        }
                  }

                  var2 = -1;
               }

               switch (var2) {
                  case 0:
                     if (!Float.isNaN(this.mRotationX)) {
                        var5.setPoint(this.mFramePosition, this.mRotationX);
                     }
                     break;
                  case 1:
                     if (!Float.isNaN(this.mRotationY)) {
                        var5.setPoint(this.mFramePosition, this.mRotationY);
                     }
                     break;
                  case 2:
                     if (!Float.isNaN(this.mTranslationX)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationX);
                     }
                     break;
                  case 3:
                     if (!Float.isNaN(this.mTranslationY)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationY);
                     }
                     break;
                  case 4:
                     if (!Float.isNaN(this.mTranslationZ)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationZ);
                     }
                     break;
                  case 5:
                     if (!Float.isNaN(this.mProgress)) {
                        var5.setPoint(this.mFramePosition, this.mProgress);
                     }
                     break;
                  case 6:
                     if (!Float.isNaN(this.mScaleX)) {
                        var5.setPoint(this.mFramePosition, this.mScaleX);
                     }
                     break;
                  case 7:
                     if (!Float.isNaN(this.mScaleY)) {
                        var5.setPoint(this.mFramePosition, this.mScaleY);
                     }
                     break;
                  case 8:
                     if (!Float.isNaN(this.mRotationX)) {
                        var5.setPoint(this.mFramePosition, this.mPivotX);
                     }
                     break;
                  case 9:
                     if (!Float.isNaN(this.mRotationY)) {
                        var5.setPoint(this.mFramePosition, this.mPivotY);
                     }
                     break;
                  case 10:
                     if (!Float.isNaN(this.mRotation)) {
                        var5.setPoint(this.mFramePosition, this.mRotation);
                     }
                     break;
                  case 11:
                     if (!Float.isNaN(this.mElevation)) {
                        var5.setPoint(this.mFramePosition, this.mElevation);
                     }
                     break;
                  case 12:
                     if (!Float.isNaN(this.mTransitionPathRotate)) {
                        var5.setPoint(this.mFramePosition, this.mTransitionPathRotate);
                     }
                     break;
                  case 13:
                     if (!Float.isNaN(this.mAlpha)) {
                        var5.setPoint(this.mFramePosition, this.mAlpha);
                     }
               }
            }
         }
      }
   }

   @Override
   public Key clone() {
      return new KeyAttributes().copy(this);
   }

   @Override
   public Key copy(Key var1) {
      super.copy(var1);
      KeyAttributes var2 = (KeyAttributes)var1;
      this.mCurveFit = var2.mCurveFit;
      this.mVisibility = var2.mVisibility;
      this.mAlpha = var2.mAlpha;
      this.mElevation = var2.mElevation;
      this.mRotation = var2.mRotation;
      this.mRotationX = var2.mRotationX;
      this.mRotationY = var2.mRotationY;
      this.mPivotX = var2.mPivotX;
      this.mPivotY = var2.mPivotY;
      this.mTransitionPathRotate = var2.mTransitionPathRotate;
      this.mScaleX = var2.mScaleX;
      this.mScaleY = var2.mScaleY;
      this.mTranslationX = var2.mTranslationX;
      this.mTranslationY = var2.mTranslationY;
      this.mTranslationZ = var2.mTranslationZ;
      this.mProgress = var2.mProgress;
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

      if (!Float.isNaN(this.mPivotX)) {
         var1.add("transformPivotX");
      }

      if (!Float.isNaN(this.mPivotY)) {
         var1.add("transformPivotY");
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
         for (String var3 : this.mCustomConstraints.keySet()) {
            StringBuilder var2 = new StringBuilder();
            var2.append("CUSTOM,");
            var2.append(var3);
            var1.add(var2.toString());
         }
      }
   }

   int getCurveFit() {
      return this.mCurveFit;
   }

   @Override
   public void load(Context var1, AttributeSet var2) {
      KeyAttributes.Loader.read(this, var1.obtainStyledAttributes(var2, R.styleable.KeyAttribute));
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

         if (!Float.isNaN(this.mPivotX)) {
            var1.put("transformPivotX", this.mCurveFit);
         }

         if (!Float.isNaN(this.mPivotY)) {
            var1.put("transformPivotY", this.mCurveFit);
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

         if (!Float.isNaN(this.mScaleY)) {
            var1.put("scaleY", this.mCurveFit);
         }

         if (!Float.isNaN(this.mProgress)) {
            var1.put("progress", this.mCurveFit);
         }

         if (this.mCustomConstraints.size() > 0) {
            for (String var4 : this.mCustomConstraints.keySet()) {
               StringBuilder var2 = new StringBuilder();
               var2.append("CUSTOM,");
               var2.append(var4);
               var1.put(var2.toString(), this.mCurveFit);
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
         case -760884510:
            if (var1.equals("transformPivotX")) {
               var3 = 9;
            }
            break;
         case -760884509:
            if (var1.equals("transformPivotY")) {
               var3 = 10;
            }
            break;
         case -40300674:
            if (var1.equals("rotation")) {
               var3 = 11;
            }
            break;
         case -4379043:
            if (var1.equals("elevation")) {
               var3 = 12;
            }
            break;
         case 37232917:
            if (var1.equals("transitionPathRotate")) {
               var3 = 13;
            }
            break;
         case 92909918:
            if (var1.equals("alpha")) {
               var3 = 14;
            }
            break;
         case 579057826:
            if (var1.equals("curveFit")) {
               var3 = 15;
            }
            break;
         case 1941332754:
            if (var1.equals("visibility")) {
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
            this.mPivotX = this.toFloat(var2);
            break;
         case 10:
            this.mPivotY = this.toFloat(var2);
            break;
         case 11:
            this.mRotation = this.toFloat(var2);
            break;
         case 12:
            this.mElevation = this.toFloat(var2);
            break;
         case 13:
            this.mTransitionPathRotate = this.toFloat(var2);
            break;
         case 14:
            this.mAlpha = this.toFloat(var2);
            break;
         case 15:
            this.mCurveFit = this.toInt(var2);
            break;
         case 16:
            this.mVisibility = this.toBoolean(var2);
      }
   }

   private static class Loader {
      private static final int ANDROID_ALPHA = 1;
      private static final int ANDROID_ELEVATION = 2;
      private static final int ANDROID_PIVOT_X = 19;
      private static final int ANDROID_PIVOT_Y = 20;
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
      private static SparseIntArray mAttrMap;

      static {
         SparseIntArray var0 = new SparseIntArray();
         mAttrMap = var0;
         var0.append(R.styleable.KeyAttribute_android_alpha, 1);
         mAttrMap.append(R.styleable.KeyAttribute_android_elevation, 2);
         mAttrMap.append(R.styleable.KeyAttribute_android_rotation, 4);
         mAttrMap.append(R.styleable.KeyAttribute_android_rotationX, 5);
         mAttrMap.append(R.styleable.KeyAttribute_android_rotationY, 6);
         mAttrMap.append(R.styleable.KeyAttribute_android_transformPivotX, 19);
         mAttrMap.append(R.styleable.KeyAttribute_android_transformPivotY, 20);
         mAttrMap.append(R.styleable.KeyAttribute_android_scaleX, 7);
         mAttrMap.append(R.styleable.KeyAttribute_transitionPathRotate, 8);
         mAttrMap.append(R.styleable.KeyAttribute_transitionEasing, 9);
         mAttrMap.append(R.styleable.KeyAttribute_motionTarget, 10);
         mAttrMap.append(R.styleable.KeyAttribute_framePosition, 12);
         mAttrMap.append(R.styleable.KeyAttribute_curveFit, 13);
         mAttrMap.append(R.styleable.KeyAttribute_android_scaleY, 14);
         mAttrMap.append(R.styleable.KeyAttribute_android_translationX, 15);
         mAttrMap.append(R.styleable.KeyAttribute_android_translationY, 16);
         mAttrMap.append(R.styleable.KeyAttribute_android_translationZ, 17);
         mAttrMap.append(R.styleable.KeyAttribute_motionProgress, 18);
      }

      public static void read(KeyAttributes var0, TypedArray var1) {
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
                  Log.e("KeyAttribute", var5.toString());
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
                  var0.mPivotX = var1.getDimension(var4, var0.mPivotX);
                  break;
               case 20:
                  var0.mPivotY = var1.getDimension(var4, var0.mPivotY);
            }
         }
      }
   }
}
