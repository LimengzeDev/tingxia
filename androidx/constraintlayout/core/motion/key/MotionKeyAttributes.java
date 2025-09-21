package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues$AttributesType$-CC;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.HashSet;

public class MotionKeyAttributes extends MotionKey {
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
   private int mVisibility = 0;

   public MotionKeyAttributes() {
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
      this.mCustom = new HashMap<>();
   }

   private float getFloatValue(int var1) {
      if (var1 != 100) {
         switch (var1) {
            case 303:
               return this.mAlpha;
            case 304:
               return this.mTranslationX;
            case 305:
               return this.mTranslationY;
            case 306:
               return this.mTranslationZ;
            case 307:
               return this.mElevation;
            case 308:
               return this.mRotationX;
            case 309:
               return this.mRotationY;
            case 310:
               return this.mRotation;
            case 311:
               return this.mScaleX;
            case 312:
               return this.mScaleY;
            case 313:
               return this.mPivotX;
            case 314:
               return this.mPivotY;
            case 315:
               return this.mProgress;
            case 316:
               return this.mTransitionPathRotate;
            default:
               return Float.NaN;
         }
      } else {
         return (float)this.mFramePosition;
      }
   }

   @Override
   public void addValues(HashMap<String, SplineSet> var1) {
      for (String var6 : var1.keySet()) {
         SplineSet var5 = (SplineSet)var1.get(var6);
         if (var5 != null) {
            boolean var3 = var6.startsWith("CUSTOM");
            byte var2 = 7;
            if (var3) {
               var6 = var6.substring(7);
               CustomVariable var10 = this.mCustom.get(var6);
               if (var10 != null) {
                  ((SplineSet.CustomSpline)var5).setPoint(this.mFramePosition, var10);
               }
            } else {
               label121: {
                  var6.hashCode();
                  switch (var6.hashCode()) {
                     case -1249320806:
                        if (var6.equals("rotationX")) {
                           var2 = 0;
                           break label121;
                        }
                        break;
                     case -1249320805:
                        if (var6.equals("rotationY")) {
                           var2 = 1;
                           break label121;
                        }
                        break;
                     case -1249320804:
                        if (var6.equals("rotationZ")) {
                           var2 = 2;
                           break label121;
                        }
                        break;
                     case -1225497657:
                        if (var6.equals("translationX")) {
                           var2 = 3;
                           break label121;
                        }
                        break;
                     case -1225497656:
                        if (var6.equals("translationY")) {
                           var2 = 4;
                           break label121;
                        }
                        break;
                     case -1225497655:
                        if (var6.equals("translationZ")) {
                           var2 = 5;
                           break label121;
                        }
                        break;
                     case -1001078227:
                        if (var6.equals("progress")) {
                           var2 = 6;
                           break label121;
                        }
                        break;
                     case -987906986:
                        if (var6.equals("pivotX")) {
                           break label121;
                        }
                        break;
                     case -987906985:
                        if (var6.equals("pivotY")) {
                           var2 = 8;
                           break label121;
                        }
                        break;
                     case -908189618:
                        if (var6.equals("scaleX")) {
                           var2 = 9;
                           break label121;
                        }
                        break;
                     case -908189617:
                        if (var6.equals("scaleY")) {
                           var2 = 10;
                           break label121;
                        }
                        break;
                     case -4379043:
                        if (var6.equals("elevation")) {
                           var2 = 11;
                           break label121;
                        }
                        break;
                     case 92909918:
                        if (var6.equals("alpha")) {
                           var2 = 12;
                           break label121;
                        }
                        break;
                     case 803192288:
                        if (var6.equals("pathRotate")) {
                           var2 = 13;
                           break label121;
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
                     if (!Float.isNaN(this.mRotation)) {
                        var5.setPoint(this.mFramePosition, this.mRotation);
                     }
                     break;
                  case 3:
                     if (!Float.isNaN(this.mTranslationX)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationX);
                     }
                     break;
                  case 4:
                     if (!Float.isNaN(this.mTranslationY)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationY);
                     }
                     break;
                  case 5:
                     if (!Float.isNaN(this.mTranslationZ)) {
                        var5.setPoint(this.mFramePosition, this.mTranslationZ);
                     }
                     break;
                  case 6:
                     if (!Float.isNaN(this.mProgress)) {
                        var5.setPoint(this.mFramePosition, this.mProgress);
                     }
                     break;
                  case 7:
                     if (!Float.isNaN(this.mRotationX)) {
                        var5.setPoint(this.mFramePosition, this.mPivotX);
                     }
                     break;
                  case 8:
                     if (!Float.isNaN(this.mRotationY)) {
                        var5.setPoint(this.mFramePosition, this.mPivotY);
                     }
                     break;
                  case 9:
                     if (!Float.isNaN(this.mScaleX)) {
                        var5.setPoint(this.mFramePosition, this.mScaleX);
                     }
                     break;
                  case 10:
                     if (!Float.isNaN(this.mScaleY)) {
                        var5.setPoint(this.mFramePosition, this.mScaleY);
                     }
                     break;
                  case 11:
                     if (!Float.isNaN(this.mElevation)) {
                        var5.setPoint(this.mFramePosition, this.mElevation);
                     }
                     break;
                  case 12:
                     if (!Float.isNaN(this.mAlpha)) {
                        var5.setPoint(this.mFramePosition, this.mAlpha);
                     }
                     break;
                  case 13:
                     if (!Float.isNaN(this.mTransitionPathRotate)) {
                        var5.setPoint(this.mFramePosition, this.mTransitionPathRotate);
                     }
                     break;
                  default:
                     PrintStream var7 = System.err;
                     StringBuilder var8 = new StringBuilder();
                     var8.append("not supported by KeyAttributes ");
                     var8.append(var6);
                     var7.println(var8.toString());
               }
            }
         }
      }
   }

   @Override
   public MotionKey clone() {
      return null;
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

      if (!Float.isNaN(this.mPivotX)) {
         var1.add("pivotX");
      }

      if (!Float.isNaN(this.mPivotY)) {
         var1.add("pivotY");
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
         var1.add("pathRotate");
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

      if (this.mCustom.size() > 0) {
         for (String var2 : this.mCustom.keySet()) {
            StringBuilder var3 = new StringBuilder();
            var3.append("CUSTOM,");
            var3.append(var2);
            var1.add(var3.toString());
         }
      }
   }

   public int getCurveFit() {
      return this.mCurveFit;
   }

   @Override
   public int getId(String var1) {
      return TypedValues$AttributesType$-CC.getId(var1);
   }

   public void printAttributes() {
      HashSet var5 = new HashSet();
      this.getAttributeNames(var5);
      PrintStream var3 = System.out;
      StringBuilder var4 = new StringBuilder();
      var4.append(" ------------- ");
      var4.append(this.mFramePosition);
      var4.append(" -------------");
      var3.println(var4.toString());
      int var1 = 0;

      for (String[] var7 = var5.toArray(new String[0]); var1 < var7.length; var1++) {
         int var2 = TypedValues$AttributesType$-CC.getId(var7[var1]);
         PrintStream var8 = System.out;
         StringBuilder var6 = new StringBuilder();
         var6.append(var7[var1]);
         var6.append(":");
         var6.append(this.getFloatValue(var2));
         var8.println(var6.toString());
      }
   }

   @Override
   public void setInterpolation(HashMap<String, Integer> var1) {
      if (!Float.isNaN(this.mAlpha)) {
         var1.put("alpha", this.mCurveFit);
      }

      if (!Float.isNaN(this.mElevation)) {
         var1.put("elevation", this.mCurveFit);
      }

      if (!Float.isNaN(this.mRotation)) {
         var1.put("rotationZ", this.mCurveFit);
      }

      if (!Float.isNaN(this.mRotationX)) {
         var1.put("rotationX", this.mCurveFit);
      }

      if (!Float.isNaN(this.mRotationY)) {
         var1.put("rotationY", this.mCurveFit);
      }

      if (!Float.isNaN(this.mPivotX)) {
         var1.put("pivotX", this.mCurveFit);
      }

      if (!Float.isNaN(this.mPivotY)) {
         var1.put("pivotY", this.mCurveFit);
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
         var1.put("pathRotate", this.mCurveFit);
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

      if (this.mCustom.size() > 0) {
         for (String var3 : this.mCustom.keySet()) {
            StringBuilder var4 = new StringBuilder();
            var4.append("CUSTOM,");
            var4.append(var3);
            var1.put(var4.toString(), this.mCurveFit);
         }
      }
   }

   @Override
   public boolean setValue(int var1, float var2) {
      if (var1 != 100) {
         switch (var1) {
            case 303:
               this.mAlpha = var2;
               break;
            case 304:
               this.mTranslationX = var2;
               break;
            case 305:
               this.mTranslationY = var2;
               break;
            case 306:
               this.mTranslationZ = var2;
               break;
            case 307:
               this.mElevation = var2;
               break;
            case 308:
               this.mRotationX = var2;
               break;
            case 309:
               this.mRotationY = var2;
               break;
            case 310:
               this.mRotation = var2;
               break;
            case 311:
               this.mScaleX = var2;
               break;
            case 312:
               this.mScaleY = var2;
               break;
            case 313:
               this.mPivotX = var2;
               break;
            case 314:
               this.mPivotY = var2;
               break;
            case 315:
               this.mProgress = var2;
               break;
            case 316:
               this.mTransitionPathRotate = var2;
               break;
            default:
               return super.setValue(var1, var2);
         }
      } else {
         this.mTransitionPathRotate = var2;
      }

      return true;
   }

   @Override
   public boolean setValue(int var1, int var2) {
      if (var1 != 100) {
         if (var1 != 301) {
            if (var1 != 302) {
               if (!this.setValue(var1, var2)) {
                  return super.setValue(var1, var2);
               }
            } else {
               this.mVisibility = var2;
            }
         } else {
            this.mCurveFit = var2;
         }
      } else {
         this.mFramePosition = var2;
      }

      return true;
   }

   @Override
   public boolean setValue(int var1, String var2) {
      if (var1 != 101) {
         if (var1 != 317) {
            return super.setValue(var1, var2);
         }

         this.mTransitionEasing = var2;
      } else {
         this.mTargetString = var2;
      }

      return true;
   }
}
