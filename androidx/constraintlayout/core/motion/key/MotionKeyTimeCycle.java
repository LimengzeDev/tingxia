package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues$CycleType$-CC;
import androidx.constraintlayout.core.motion.utils.Utils;
import java.util.HashMap;
import java.util.HashSet;

public class MotionKeyTimeCycle extends MotionKey {
   public static final int KEY_TYPE = 3;
   static final String NAME = "KeyTimeCycle";
   private static final String TAG = "KeyTimeCycle";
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

   public MotionKeyTimeCycle() {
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
      this.mCustom = new HashMap<>();
   }

   public void addTimeValues(HashMap<String, TimeCycleSplineSet> var1) {
      for (String var6 : var1.keySet()) {
         TimeCycleSplineSet var5 = (TimeCycleSplineSet)var1.get(var6);
         if (var5 != null) {
            boolean var3 = var6.startsWith("CUSTOM");
            byte var2 = 7;
            if (var3) {
               var6 = var6.substring(7);
               CustomVariable var9 = this.mCustom.get(var6);
               if (var9 != null) {
                  ((TimeCycleSplineSet.CustomVarSet)var5).setPoint(this.mFramePosition, var9, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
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
                     case -1249320804:
                        if (var6.equals("rotationZ")) {
                           var2 = 2;
                           break label107;
                        }
                        break;
                     case -1225497657:
                        if (var6.equals("translationX")) {
                           var2 = 3;
                           break label107;
                        }
                        break;
                     case -1225497656:
                        if (var6.equals("translationY")) {
                           var2 = 4;
                           break label107;
                        }
                        break;
                     case -1225497655:
                        if (var6.equals("translationZ")) {
                           var2 = 5;
                           break label107;
                        }
                        break;
                     case -1001078227:
                        if (var6.equals("progress")) {
                           var2 = 6;
                           break label107;
                        }
                        break;
                     case -908189618:
                        if (var6.equals("scaleX")) {
                           break label107;
                        }
                        break;
                     case -908189617:
                        if (var6.equals("scaleY")) {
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
                     case 92909918:
                        if (var6.equals("alpha")) {
                           var2 = 10;
                           break label107;
                        }
                        break;
                     case 803192288:
                        if (var6.equals("pathRotate")) {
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
                     if (!Float.isNaN(this.mRotation)) {
                        var5.setPoint(this.mFramePosition, this.mRotation, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 3:
                     if (!Float.isNaN(this.mTranslationX)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationX, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 4:
                     if (!Float.isNaN(this.mTranslationY)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationY, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 5:
                     if (!Float.isNaN(this.mTranslationZ)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationZ, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 6:
                     if (!Float.isNaN(this.mProgress)) {
                        var5.setPoint(this.mFramePosition, this.mProgress, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 7:
                     if (!Float.isNaN(this.mScaleX)) {
                        var5.setPoint(this.mFramePosition, this.mScaleX, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 8:
                     if (!Float.isNaN(this.mScaleY)) {
                        var5.setPoint(this.mFramePosition, this.mScaleY, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 9:
                     if (!Float.isNaN(this.mTranslationZ)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationZ, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 10:
                     if (!Float.isNaN(this.mAlpha)) {
                        var5.setPoint(this.mFramePosition, this.mAlpha, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  case 11:
                     if (!Float.isNaN(this.mTransitionPathRotate)) {
                        var5.setPoint(this.mFramePosition, this.mTransitionPathRotate, this.mWavePeriod, this.mWaveShape, this.mWaveOffset);
                     }
                     break;
                  default:
                     StringBuilder var7 = new StringBuilder();
                     var7.append("UNKNOWN addValues \"");
                     var7.append(var6);
                     var7.append("\"");
                     Utils.loge("KeyTimeCycles", var7.toString());
               }
            }
         }
      }
   }

   @Override
   public void addValues(HashMap<String, SplineSet> var1) {
   }

   @Override
   public MotionKey clone() {
      return new MotionKeyTimeCycle().copy(this);
   }

   public MotionKeyTimeCycle copy(MotionKey var1) {
      super.copy(var1);
      MotionKeyTimeCycle var2 = (MotionKeyTimeCycle)var1;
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
         var1.add("rotationZ");
      }

      if (!Float.isNaN(this.mRotationX)) {
         var1.add("rotationX");
      }

      if (!Float.isNaN(this.mRotationY)) {
         var1.add("rotationY");
      }

      if (!Float.isNaN(this.mScaleX)) {
         var1.add("scaleX");
      }

      if (!Float.isNaN(this.mScaleY)) {
         var1.add("scaleY");
      }

      if (!Float.isNaN(this.mTransitionPathRotate)) {
         var1.add("pathRotate");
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

      if (this.mCustom.size() > 0) {
         for (String var4 : this.mCustom.keySet()) {
            StringBuilder var2 = new StringBuilder();
            var2.append("CUSTOM,");
            var2.append(var4);
            var1.add(var2.toString());
         }
      }
   }

   @Override
   public int getId(String var1) {
      return TypedValues$CycleType$-CC.getId(var1);
   }

   @Override
   public boolean setValue(int var1, float var2) {
      if (var1 != 315) {
         if (var1 != 401) {
            if (var1 != 403) {
               if (var1 != 416) {
                  if (var1 != 423) {
                     if (var1 != 424) {
                        switch (var1) {
                           case 304:
                              this.mTranslationX = this.toFloat(Float.valueOf(var2));
                              break;
                           case 305:
                              this.mTranslationY = this.toFloat(Float.valueOf(var2));
                              break;
                           case 306:
                              this.mTranslationZ = this.toFloat(Float.valueOf(var2));
                              break;
                           case 307:
                              this.mElevation = this.toFloat(Float.valueOf(var2));
                              break;
                           case 308:
                              this.mRotationX = this.toFloat(Float.valueOf(var2));
                              break;
                           case 309:
                              this.mRotationY = this.toFloat(Float.valueOf(var2));
                              break;
                           case 310:
                              this.mRotation = this.toFloat(Float.valueOf(var2));
                              break;
                           case 311:
                              this.mScaleX = this.toFloat(Float.valueOf(var2));
                              break;
                           case 312:
                              this.mScaleY = this.toFloat(Float.valueOf(var2));
                              break;
                           default:
                              return super.setValue(var1, var2);
                        }
                     } else {
                        this.mWaveOffset = this.toFloat(Float.valueOf(var2));
                     }
                  } else {
                     this.mWavePeriod = this.toFloat(Float.valueOf(var2));
                  }
               } else {
                  this.mTransitionPathRotate = this.toFloat(Float.valueOf(var2));
               }
            } else {
               this.mAlpha = var2;
            }
         } else {
            this.mCurveFit = this.toInt(Float.valueOf(var2));
         }
      } else {
         this.mProgress = this.toFloat(Float.valueOf(var2));
      }

      return true;
   }

   @Override
   public boolean setValue(int var1, int var2) {
      if (var1 != 100) {
         if (var1 != 421) {
            return super.setValue(var1, var2);
         }

         this.mWaveShape = var2;
      } else {
         this.mFramePosition = var2;
      }

      return true;
   }

   @Override
   public boolean setValue(int var1, String var2) {
      if (var1 != 420) {
         if (var1 != 421) {
            return super.setValue(var1, var2);
         }

         this.mWaveShape = 7;
         this.mCustomWaveShape = var2;
      } else {
         this.mTransitionEasing = var2;
      }

      return true;
   }

   @Override
   public boolean setValue(int var1, boolean var2) {
      return super.setValue(var1, var2);
   }
}
