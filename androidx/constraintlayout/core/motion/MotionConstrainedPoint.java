package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.Rect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.Utils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {
   static final int CARTESIAN = 2;
   public static final boolean DEBUG = false;
   static final int PERPENDICULAR = 1;
   public static final String TAG = "MotionPaths";
   static String[] names = new String[]{"position", "x", "y", "width", "height", "pathRotate"};
   private float alpha = 1.0F;
   private boolean applyElevation;
   private float elevation;
   private float height;
   private int mAnimateRelativeTo;
   LinkedHashMap<String, CustomVariable> mCustomVariable;
   private int mDrawPath;
   private Easing mKeyFrameEasing;
   int mMode;
   private float mPathRotate;
   private float mPivotX;
   private float mPivotY;
   private float mProgress;
   double[] mTempDelta;
   double[] mTempValue;
   int mVisibilityMode = 0;
   private float position;
   private float rotation;
   private float rotationX;
   public float rotationY;
   private float scaleX;
   private float scaleY;
   private float translationX;
   private float translationY;
   private float translationZ;
   int visibility;
   private float width;
   private float x;
   private float y;

   public MotionConstrainedPoint() {
      this.applyElevation = false;
      this.elevation = 0.0F;
      this.rotation = 0.0F;
      this.rotationX = 0.0F;
      this.rotationY = 0.0F;
      this.scaleX = 1.0F;
      this.scaleY = 1.0F;
      this.mPivotX = Float.NaN;
      this.mPivotY = Float.NaN;
      this.translationX = 0.0F;
      this.translationY = 0.0F;
      this.translationZ = 0.0F;
      this.mDrawPath = 0;
      this.mPathRotate = Float.NaN;
      this.mProgress = Float.NaN;
      this.mAnimateRelativeTo = -1;
      this.mCustomVariable = new LinkedHashMap<>();
      this.mMode = 0;
      this.mTempValue = new double[18];
      this.mTempDelta = new double[18];
   }

   private boolean diff(float var1, float var2) {
      boolean var5 = Float.isNaN(var1);
      boolean var3 = true;
      boolean var4 = true;
      if (!var5 && !Float.isNaN(var2)) {
         if (Math.abs(var1 - var2) > 1.0E-6F) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
      } else {
         if (Float.isNaN(var1) == Float.isNaN(var2)) {
            var3 = false;
         }

         return var3;
      }
   }

   public void addValues(HashMap<String, SplineSet> var1, int var2) {
      for (String var15 : var1.keySet()) {
         SplineSet var17 = (SplineSet)var1.get(var15);
         var15.hashCode();
         float var3 = 1.0F;
         float var13 = 0.0F;
         float var7 = 0.0F;
         float var8 = 0.0F;
         float var9 = 0.0F;
         float var6 = 0.0F;
         float var10 = 0.0F;
         float var12 = 0.0F;
         float var5 = 0.0F;
         float var4 = 0.0F;
         float var11 = 0.0F;
         switch (var15) {
            case "rotationX":
               if (Float.isNaN(this.rotationX)) {
                  var3 = var4;
               } else {
                  var3 = this.rotationX;
               }

               var17.setPoint(var2, var3);
               break;
            case "rotationY":
               if (Float.isNaN(this.rotationY)) {
                  var3 = var5;
               } else {
                  var3 = this.rotationY;
               }

               var17.setPoint(var2, var3);
               break;
            case "rotationZ":
               if (Float.isNaN(this.rotation)) {
                  var3 = var12;
               } else {
                  var3 = this.rotation;
               }

               var17.setPoint(var2, var3);
               break;
            case "translationX":
               if (Float.isNaN(this.translationX)) {
                  var3 = var10;
               } else {
                  var3 = this.translationX;
               }

               var17.setPoint(var2, var3);
               break;
            case "translationY":
               if (Float.isNaN(this.translationY)) {
                  var3 = var6;
               } else {
                  var3 = this.translationY;
               }

               var17.setPoint(var2, var3);
               break;
            case "translationZ":
               if (Float.isNaN(this.translationZ)) {
                  var3 = var9;
               } else {
                  var3 = this.translationZ;
               }

               var17.setPoint(var2, var3);
               break;
            case "progress":
               if (Float.isNaN(this.mProgress)) {
                  var3 = var8;
               } else {
                  var3 = this.mProgress;
               }

               var17.setPoint(var2, var3);
               break;
            case "pivotX":
               if (Float.isNaN(this.mPivotX)) {
                  var3 = var7;
               } else {
                  var3 = this.mPivotX;
               }

               var17.setPoint(var2, var3);
               break;
            case "pivotY":
               if (Float.isNaN(this.mPivotY)) {
                  var3 = var13;
               } else {
                  var3 = this.mPivotY;
               }

               var17.setPoint(var2, var3);
               break;
            case "scaleX":
               if (!Float.isNaN(this.scaleX)) {
                  var3 = this.scaleX;
               }

               var17.setPoint(var2, var3);
               break;
            case "scaleY":
               if (!Float.isNaN(this.scaleY)) {
                  var3 = this.scaleY;
               }

               var17.setPoint(var2, var3);
               break;
            case "alpha":
               if (!Float.isNaN(this.alpha)) {
                  var3 = this.alpha;
               }

               var17.setPoint(var2, var3);
               break;
            case "pathRotate":
               if (Float.isNaN(this.mPathRotate)) {
                  var3 = var11;
               } else {
                  var3 = this.mPathRotate;
               }

               var17.setPoint(var2, var3);
               break;
            default:
               if (var15.startsWith("CUSTOM")) {
                  String var18 = var15.split(",")[1];
                  if (this.mCustomVariable.containsKey(var18)) {
                     CustomVariable var19 = this.mCustomVariable.get(var18);
                     if (var17 instanceof SplineSet.CustomSpline) {
                        ((SplineSet.CustomSpline)var17).setPoint(var2, var19);
                     } else {
                        StringBuilder var31 = new StringBuilder();
                        var31.append(var15);
                        var31.append(" ViewSpline not a CustomSet frame = ");
                        var31.append(var2);
                        var31.append(", value");
                        var31.append(var19.getValueToInterpolate());
                        var31.append(var17);
                        Utils.loge("MotionPaths", var31.toString());
                     }
                  }
               } else {
                  StringBuilder var30 = new StringBuilder();
                  var30.append("UNKNOWN spline ");
                  var30.append(var15);
                  Utils.loge("MotionPaths", var30.toString());
               }
         }
      }
   }

   public void applyParameters(MotionWidget var1) {
      this.visibility = var1.getVisibility();
      float var2;
      if (var1.getVisibility() != 4) {
         var2 = 0.0F;
      } else {
         var2 = var1.getAlpha();
      }

      this.alpha = var2;
      this.applyElevation = false;
      this.rotation = var1.getRotationZ();
      this.rotationX = var1.getRotationX();
      this.rotationY = var1.getRotationY();
      this.scaleX = var1.getScaleX();
      this.scaleY = var1.getScaleY();
      this.mPivotX = var1.getPivotX();
      this.mPivotY = var1.getPivotY();
      this.translationX = var1.getTranslationX();
      this.translationY = var1.getTranslationY();
      this.translationZ = var1.getTranslationZ();

      for (String var5 : var1.getCustomAttributeNames()) {
         CustomVariable var3 = var1.getCustomAttribute(var5);
         if (var3 != null && var3.isContinuous()) {
            this.mCustomVariable.put(var5, var3);
         }
      }
   }

   public int compareTo(MotionConstrainedPoint var1) {
      return Float.compare(this.position, var1.position);
   }

   void different(MotionConstrainedPoint var1, HashSet<String> var2) {
      if (this.diff(this.alpha, var1.alpha)) {
         var2.add("alpha");
      }

      if (this.diff(this.elevation, var1.elevation)) {
         var2.add("translationZ");
      }

      int var3 = this.visibility;
      int var4 = var1.visibility;
      if (var3 != var4 && this.mVisibilityMode == 0 && (var3 == 4 || var4 == 4)) {
         var2.add("alpha");
      }

      if (this.diff(this.rotation, var1.rotation)) {
         var2.add("rotationZ");
      }

      if (!Float.isNaN(this.mPathRotate) || !Float.isNaN(var1.mPathRotate)) {
         var2.add("pathRotate");
      }

      if (!Float.isNaN(this.mProgress) || !Float.isNaN(var1.mProgress)) {
         var2.add("progress");
      }

      if (this.diff(this.rotationX, var1.rotationX)) {
         var2.add("rotationX");
      }

      if (this.diff(this.rotationY, var1.rotationY)) {
         var2.add("rotationY");
      }

      if (this.diff(this.mPivotX, var1.mPivotX)) {
         var2.add("pivotX");
      }

      if (this.diff(this.mPivotY, var1.mPivotY)) {
         var2.add("pivotY");
      }

      if (this.diff(this.scaleX, var1.scaleX)) {
         var2.add("scaleX");
      }

      if (this.diff(this.scaleY, var1.scaleY)) {
         var2.add("scaleY");
      }

      if (this.diff(this.translationX, var1.translationX)) {
         var2.add("translationX");
      }

      if (this.diff(this.translationY, var1.translationY)) {
         var2.add("translationY");
      }

      if (this.diff(this.translationZ, var1.translationZ)) {
         var2.add("translationZ");
      }

      if (this.diff(this.elevation, var1.elevation)) {
         var2.add("elevation");
      }
   }

   void different(MotionConstrainedPoint var1, boolean[] var2, String[] var3) {
      var2[0] |= this.diff(this.position, var1.position);
      var2[1] |= this.diff(this.x, var1.x);
      var2[2] |= this.diff(this.y, var1.y);
      var2[3] |= this.diff(this.width, var1.width);
      boolean var4 = var2[4];
      var2[4] = this.diff(this.height, var1.height) | var4;
   }

   void fillStandard(double[] var1, int[] var2) {
      float var11 = this.position;
      int var21 = 0;
      float var16 = this.x;
      float var9 = this.y;
      float var7 = this.width;
      float var3 = this.height;
      float var4 = this.alpha;
      float var15 = this.elevation;
      float var17 = this.rotation;
      float var13 = this.rotationX;
      float var20 = this.rotationY;
      float var18 = this.scaleX;
      float var10 = this.scaleY;
      float var12 = this.mPivotX;
      float var5 = this.mPivotY;
      float var19 = this.translationX;
      float var8 = this.translationY;
      float var14 = this.translationZ;
      float var6 = this.mPathRotate;
      int var22 = 0;

      while (var21 < var2.length) {
         int var23 = var22;
         if (var2[var21] < 18) {
            var23 = var2[var21];
            var1[var22] = (double)new float[]{
               var11, var16, var9, var7, var3, var4, var15, var17, var13, var20, var18, var10, var12, var5, var19, var8, var14, var6
            }[var23];
            var23 = var22 + 1;
         }

         var21++;
         var22 = var23;
      }
   }

   int getCustomData(String var1, double[] var2, int var3) {
      CustomVariable var7 = this.mCustomVariable.get(var1);
      if (var7.numberOfInterpolatedValues() == 1) {
         var2[var3] = (double)var7.getValueToInterpolate();
         return 1;
      } else {
         int var5 = var7.numberOfInterpolatedValues();
         float[] var6 = new float[var5];
         var7.getValuesToInterpolate(var6);
         int var4 = 0;

         while (var4 < var5) {
            var2[var3] = (double)var6[var4];
            var4++;
            var3++;
         }

         return var5;
      }
   }

   int getCustomDataCount(String var1) {
      return this.mCustomVariable.get(var1).numberOfInterpolatedValues();
   }

   boolean hasCustomData(String var1) {
      return this.mCustomVariable.containsKey(var1);
   }

   void setBounds(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   public void setState(MotionWidget var1) {
      this.setBounds((float)var1.getX(), (float)var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      this.applyParameters(var1);
   }

   public void setState(Rect var1, MotionWidget var2, int var3, float var4) {
      this.setBounds((float)var1.left, (float)var1.top, (float)var1.width(), (float)var1.height());
      this.applyParameters(var2);
      this.mPivotX = Float.NaN;
      this.mPivotY = Float.NaN;
      if (var3 != 1) {
         if (var3 == 2) {
            this.rotation = var4 + 90.0F;
         }
      } else {
         this.rotation = var4 - 90.0F;
      }
   }
}
