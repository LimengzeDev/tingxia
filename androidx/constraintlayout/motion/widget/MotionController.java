package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.VelocityMatrix;
import androidx.constraintlayout.motion.utils.CustomSupport;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.motion.utils.ViewState;
import androidx.constraintlayout.motion.utils.ViewTimeCycle;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class MotionController {
   static final int BOUNCE = 4;
   private static final boolean DEBUG = false;
   public static final int DRAW_PATH_AS_CONFIGURED = 4;
   public static final int DRAW_PATH_BASIC = 1;
   public static final int DRAW_PATH_CARTESIAN = 3;
   public static final int DRAW_PATH_NONE = 0;
   public static final int DRAW_PATH_RECTANGLE = 5;
   public static final int DRAW_PATH_RELATIVE = 2;
   public static final int DRAW_PATH_SCREEN = 6;
   static final int EASE_IN = 1;
   static final int EASE_IN_OUT = 0;
   static final int EASE_OUT = 2;
   private static final boolean FAVOR_FIXED_SIZE_VIEWS = false;
   public static final int HORIZONTAL_PATH_X = 2;
   public static final int HORIZONTAL_PATH_Y = 3;
   private static final int INTERPOLATOR_REFERENCE_ID = -2;
   private static final int INTERPOLATOR_UNDEFINED = -3;
   static final int LINEAR = 3;
   static final int OVERSHOOT = 5;
   public static final int PATH_PERCENT = 0;
   public static final int PATH_PERPENDICULAR = 1;
   public static final int ROTATION_LEFT = 2;
   public static final int ROTATION_RIGHT = 1;
   private static final int SPLINE_STRING = -1;
   private static final String TAG = "MotionController";
   public static final int VERTICAL_PATH_X = 4;
   public static final int VERTICAL_PATH_Y = 5;
   private int MAX_DIMENSION;
   String[] attributeTable;
   private CurveFit mArcSpline;
   private int[] mAttributeInterpolatorCount;
   private String[] mAttributeNames;
   private HashMap<String, ViewSpline> mAttributesMap;
   String mConstraintTag;
   float mCurrentCenterX;
   float mCurrentCenterY;
   private int mCurveFitType;
   private HashMap<String, ViewOscillator> mCycleMap;
   private MotionPaths mEndMotionPath;
   private MotionConstrainedPoint mEndPoint;
   boolean mForceMeasure;
   int mId;
   private double[] mInterpolateData;
   private int[] mInterpolateVariables;
   private double[] mInterpolateVelocity;
   private ArrayList<Key> mKeyList;
   private KeyTrigger[] mKeyTriggers;
   private ArrayList<MotionPaths> mMotionPaths;
   float mMotionStagger;
   private boolean mNoMovement;
   private int mPathMotionArc;
   private Interpolator mQuantizeMotionInterpolator;
   private float mQuantizeMotionPhase;
   private int mQuantizeMotionSteps;
   private CurveFit[] mSpline;
   float mStaggerOffset;
   float mStaggerScale;
   private MotionPaths mStartMotionPath;
   private MotionConstrainedPoint mStartPoint;
   Rect mTempRect = new Rect();
   private HashMap<String, ViewTimeCycle> mTimeCycleAttributesMap;
   private int mTransformPivotTarget;
   private View mTransformPivotView;
   private float[] mValuesBuff;
   private float[] mVelocity;
   View mView;

   MotionController(View var1) {
      this.mForceMeasure = false;
      this.mCurveFitType = -1;
      this.mStartMotionPath = new MotionPaths();
      this.mEndMotionPath = new MotionPaths();
      this.mStartPoint = new MotionConstrainedPoint();
      this.mEndPoint = new MotionConstrainedPoint();
      this.mMotionStagger = Float.NaN;
      this.mStaggerOffset = 0.0F;
      this.mStaggerScale = 1.0F;
      this.MAX_DIMENSION = 4;
      this.mValuesBuff = new float[4];
      this.mMotionPaths = new ArrayList<>();
      this.mVelocity = new float[1];
      this.mKeyList = new ArrayList<>();
      this.mPathMotionArc = Key.UNSET;
      this.mTransformPivotTarget = Key.UNSET;
      this.mTransformPivotView = null;
      this.mQuantizeMotionSteps = Key.UNSET;
      this.mQuantizeMotionPhase = Float.NaN;
      this.mQuantizeMotionInterpolator = null;
      this.mNoMovement = false;
      this.setView(var1);
   }

   private float getAdjustedPosition(float var1, float[] var2) {
      float var7 = 0.0F;
      float var8 = 1.0F;
      float var5;
      if (var2 != null) {
         var2[0] = 1.0F;
         var5 = var1;
      } else {
         float var10 = this.mStaggerScale;
         var5 = var1;
         if ((double)var10 != 1.0) {
            float var9 = this.mStaggerOffset;
            float var6 = var1;
            if (var1 < var9) {
               var6 = 0.0F;
            }

            var5 = var6;
            if (var6 > var9) {
               var5 = var6;
               if ((double)var6 < 1.0) {
                  var5 = Math.min((var6 - var9) * var10, 1.0F);
               }
            }
         }
      }

      Easing var11 = this.mStartMotionPath.mKeyFrameEasing;
      var1 = Float.NaN;
      Iterator var12 = this.mMotionPaths.iterator();
      float var17 = var7;

      while (var12.hasNext()) {
         MotionPaths var13 = (MotionPaths)var12.next();
         if (var13.mKeyFrameEasing != null) {
            if (var13.time < var5) {
               var11 = var13.mKeyFrameEasing;
               var17 = var13.time;
            } else if (Float.isNaN(var1)) {
               var1 = var13.time;
            }
         }
      }

      var7 = var5;
      if (var11 != null) {
         if (Float.isNaN(var1)) {
            var1 = var8;
         }

         var1 -= var17;
         double var3 = (double)((var5 - var17) / var1);
         var1 = (float)var11.get(var3) * var1 + var17;
         var7 = var1;
         if (var2 != null) {
            var2[0] = (float)var11.getDiff(var3);
            var7 = var1;
         }
      }

      return var7;
   }

   private static Interpolator getInterpolator(Context var0, int var1, String var2, int var3) {
      if (var1 != -2) {
         if (var1 != -1) {
            if (var1 != 0) {
               if (var1 != 1) {
                  if (var1 != 2) {
                     if (var1 != 4) {
                        return var1 != 5 ? null : new OvershootInterpolator();
                     } else {
                        return new BounceInterpolator();
                     }
                  } else {
                     return new DecelerateInterpolator();
                  }
               } else {
                  return new AccelerateInterpolator();
               }
            } else {
               return new AccelerateDecelerateInterpolator();
            }
         } else {
            return new Interpolator(Easing.getInterpolator(var2)) {
               final Easing val$easing;

               {
                  this.val$easing = var1;
               }

               public float getInterpolation(float var1) {
                  return (float)this.val$easing.get((double)var1);
               }
            };
         }
      } else {
         return AnimationUtils.loadInterpolator(var0, var3);
      }
   }

   private float getPreCycleDistance() {
      float[] var18 = new float[2];
      float var12 = 1.0F / (float)99;
      double var3 = 0.0;
      double var1 = 0.0;
      float var7 = 0.0F;

      for (int var14 = 0; var14 < 100; var14++) {
         float var13 = (float)var14 * var12;
         double var5 = (double)var13;
         Easing var15 = this.mStartMotionPath.mKeyFrameEasing;
         Iterator var17 = this.mMotionPaths.iterator();
         float var8 = Float.NaN;
         float var9 = 0.0F;

         while (var17.hasNext()) {
            MotionPaths var19 = (MotionPaths)var17.next();
            Easing var16 = var15;
            float var10 = var8;
            float var11 = var9;
            if (var19.mKeyFrameEasing != null) {
               if (var19.time < var13) {
                  var16 = var19.mKeyFrameEasing;
                  var11 = var19.time;
                  var10 = var8;
               } else {
                  var16 = var15;
                  var10 = var8;
                  var11 = var9;
                  if (Float.isNaN(var8)) {
                     var10 = var19.time;
                     var11 = var9;
                     var16 = var15;
                  }
               }
            }

            var15 = var16;
            var8 = var10;
            var9 = var11;
         }

         if (var15 != null) {
            float var21 = var8;
            if (Float.isNaN(var8)) {
               var21 = 1.0F;
            }

            var8 = var21 - var9;
            var5 = (double)((float)var15.get((double)((var13 - var9) / var8)) * var8 + var9);
         }

         this.mSpline[0].getPos(var5, this.mInterpolateData);
         this.mStartMotionPath.getCenter(var5, this.mInterpolateVariables, this.mInterpolateData, var18, 0);
         if (var14 > 0) {
            var7 = (float)((double)var7 + Math.hypot(var1 - (double)var18[1], var3 - (double)var18[0]));
         }

         var3 = (double)var18[0];
         var1 = (double)var18[1];
      }

      return var7;
   }

   private void insertKey(MotionPaths var1) {
      int var2 = Collections.binarySearch(this.mMotionPaths, var1);
      if (var2 == 0) {
         StringBuilder var3 = new StringBuilder();
         var3.append(" KeyPath position \"");
         var3.append(var1.position);
         var3.append("\" outside of range");
         Log.e("MotionController", var3.toString());
      }

      this.mMotionPaths.add(-var2 - 1, var1);
   }

   private void readView(MotionPaths var1) {
      var1.setBounds((float)((int)this.mView.getX()), (float)((int)this.mView.getY()), (float)this.mView.getWidth(), (float)this.mView.getHeight());
   }

   public void addKey(Key var1) {
      this.mKeyList.add(var1);
   }

   void addKeys(ArrayList<Key> var1) {
      this.mKeyList.addAll(var1);
   }

   void buildBounds(float[] var1, int var2) {
      float var9 = 1.0F / (float)(var2 - 1);
      HashMap var13 = this.mAttributesMap;
      if (var13 != null) {
         SplineSet var20 = (SplineSet)var13.get("translationX");
      }

      var13 = this.mAttributesMap;
      if (var13 != null) {
         SplineSet var22 = (SplineSet)var13.get("translationY");
      }

      var13 = this.mCycleMap;
      if (var13 != null) {
         ViewOscillator var24 = (ViewOscillator)var13.get("translationX");
      }

      var13 = this.mCycleMap;
      if (var13 != null) {
         ViewOscillator var26 = (ViewOscillator)var13.get("translationY");
      }

      for (int var12 = 0; var12 < var2; var12++) {
         float var7 = (float)var12 * var9;
         float var10 = this.mStaggerScale;
         float var8 = 0.0F;
         float var5 = var7;
         if (var10 != 1.0F) {
            float var11 = this.mStaggerOffset;
            float var6 = var7;
            if (var7 < var11) {
               var6 = 0.0F;
            }

            var5 = var6;
            if (var6 > var11) {
               var5 = var6;
               if ((double)var6 < 1.0) {
                  var5 = Math.min((var6 - var11) * var10, 1.0F);
               }
            }
         }

         double var3 = (double)var5;
         Easing var27 = this.mStartMotionPath.mKeyFrameEasing;
         float var16 = Float.NaN;
         Iterator var14 = this.mMotionPaths.iterator();
         var7 = var8;

         while (var14.hasNext()) {
            MotionPaths var15 = (MotionPaths)var14.next();
            if (var15.mKeyFrameEasing != null) {
               if (var15.time < var5) {
                  var27 = var15.mKeyFrameEasing;
                  var7 = var15.time;
               } else if (Float.isNaN(var16)) {
                  var16 = var15.time;
               }
            }
         }

         if (var27 != null) {
            var8 = var16;
            if (Float.isNaN(var16)) {
               var8 = 1.0F;
            }

            var16 = var8 - var7;
            var3 = (double)((float)var27.get((double)((var5 - var7) / var16)) * var16 + var7);
         }

         this.mSpline[0].getPos(var3, this.mInterpolateData);
         CurveFit var28 = this.mArcSpline;
         if (var28 != null) {
            double[] var29 = this.mInterpolateData;
            if (var29.length > 0) {
               var28.getPos(var3, var29);
            }
         }

         this.mStartMotionPath.getBounds(this.mInterpolateVariables, this.mInterpolateData, var1, var12 * 2);
      }
   }

   int buildKeyBounds(float[] var1, int[] var2) {
      if (var1 == null) {
         return 0;
      } else {
         double[] var6 = this.mSpline[0].getTimePoints();
         if (var2 != null) {
            Iterator var5 = this.mMotionPaths.iterator();

            for (int var3 = 0; var5.hasNext(); var3++) {
               var2[var3] = ((MotionPaths)var5.next()).mMode;
            }
         }

         int var7 = 0;

         byte var4;
         for (var4 = 0; var7 < var6.length; var7++) {
            this.mSpline[0].getPos(var6[var7], this.mInterpolateData);
            this.mStartMotionPath.getBounds(this.mInterpolateVariables, this.mInterpolateData, var1, var4);
            var4 += 2;
         }

         return var4 / 2;
      }
   }

   int buildKeyFrames(float[] var1, int[] var2) {
      if (var1 == null) {
         return 0;
      } else {
         double[] var6 = this.mSpline[0].getTimePoints();
         if (var2 != null) {
            Iterator var5 = this.mMotionPaths.iterator();

            for (int var3 = 0; var5.hasNext(); var3++) {
               var2[var3] = ((MotionPaths)var5.next()).mMode;
            }
         }

         int var7 = 0;

         byte var4;
         for (var4 = 0; var7 < var6.length; var7++) {
            this.mSpline[0].getPos(var6[var7], this.mInterpolateData);
            this.mStartMotionPath.getCenter(var6[var7], this.mInterpolateVariables, this.mInterpolateData, var1, var4);
            var4 += 2;
         }

         return var4 / 2;
      }
   }

   void buildPath(float[] var1, int var2) {
      float var10 = 1.0F / (float)(var2 - 1);
      HashMap var13 = this.mAttributesMap;
      ViewOscillator var16 = null;
      SplineSet var29;
      if (var13 == null) {
         var29 = null;
      } else {
         var29 = (SplineSet)var13.get("translationX");
      }

      HashMap var14 = this.mAttributesMap;
      SplineSet var30;
      if (var14 == null) {
         var30 = null;
      } else {
         var30 = (SplineSet)var14.get("translationY");
      }

      HashMap var15 = this.mCycleMap;
      ViewOscillator var31;
      if (var15 == null) {
         var31 = null;
      } else {
         var31 = (ViewOscillator)var15.get("translationX");
      }

      HashMap var17 = this.mCycleMap;
      if (var17 != null) {
         var16 = (ViewOscillator)var17.get("translationY");
      }

      for (int var11 = 0; var11 < var2; var11++) {
         float var7 = (float)var11 * var10;
         float var8 = this.mStaggerScale;
         float var5 = var7;
         if (var8 != 1.0F) {
            float var9 = this.mStaggerOffset;
            float var6 = var7;
            if (var7 < var9) {
               var6 = 0.0F;
            }

            var5 = var6;
            if (var6 > var9) {
               var5 = var6;
               if ((double)var6 < 1.0) {
                  var5 = Math.min((var6 - var9) * var8, 1.0F);
               }
            }
         }

         double var3 = (double)var5;
         Easing var32 = this.mStartMotionPath.mKeyFrameEasing;
         float var21 = Float.NaN;
         Iterator var19 = this.mMotionPaths.iterator();
         var7 = 0.0F;

         while (var19.hasNext()) {
            MotionPaths var20 = (MotionPaths)var19.next();
            Easing var18 = var32;
            float var26 = var21;
            var8 = var7;
            if (var20.mKeyFrameEasing != null) {
               if (var20.time < var5) {
                  var18 = var20.mKeyFrameEasing;
                  var8 = var20.time;
                  var26 = var21;
               } else {
                  var18 = var32;
                  var26 = var21;
                  var8 = var7;
                  if (Float.isNaN(var21)) {
                     var26 = var20.time;
                     var8 = var7;
                     var18 = var32;
                  }
               }
            }

            var32 = var18;
            var21 = var26;
            var7 = var8;
         }

         if (var32 != null) {
            var8 = var21;
            if (Float.isNaN(var21)) {
               var8 = 1.0F;
            }

            var21 = var8 - var7;
            var3 = (double)((float)var32.get((double)((var5 - var7) / var21)) * var21 + var7);
         }

         this.mSpline[0].getPos(var3, this.mInterpolateData);
         CurveFit var35 = this.mArcSpline;
         if (var35 != null) {
            double[] var33 = this.mInterpolateData;
            if (var33.length > 0) {
               var35.getPos(var3, var33);
            }
         }

         MotionPaths var34 = this.mStartMotionPath;
         int[] var37 = this.mInterpolateVariables;
         double[] var36 = this.mInterpolateData;
         int var12 = var11 * 2;
         var34.getCenter(var3, var37, var36, var1, var12);
         if (var31 != null) {
            var1[var12] += var31.get(var5);
         } else if (var29 != null) {
            var1[var12] += var29.get(var5);
         }

         if (var16 != null) {
            var1[var12] = var1[++var12] + var16.get(var5);
         } else if (var30 != null) {
            var1[var12] = var1[++var12] + var30.get(var5);
         }
      }
   }

   void buildRect(float var1, float[] var2, int var3) {
      var1 = this.getAdjustedPosition(var1, null);
      this.mSpline[0].getPos((double)var1, this.mInterpolateData);
      this.mStartMotionPath.getRect(this.mInterpolateVariables, this.mInterpolateData, var2, var3);
   }

   void buildRectangles(float[] var1, int var2) {
      float var4 = 1.0F / (float)(var2 - 1);

      for (int var5 = 0; var5 < var2; var5++) {
         float var3 = this.getAdjustedPosition((float)var5 * var4, null);
         this.mSpline[0].getPos((double)var3, this.mInterpolateData);
         this.mStartMotionPath.getRect(this.mInterpolateVariables, this.mInterpolateData, var1, var5 * 8);
      }
   }

   void endTrigger(boolean var1) {
      if ("button".equals(Debug.getName(this.mView)) && this.mKeyTriggers != null) {
         int var3 = 0;

         while (true) {
            KeyTrigger[] var4 = this.mKeyTriggers;
            if (var3 >= var4.length) {
               break;
            }

            KeyTrigger var5 = var4[var3];
            float var2;
            if (var1) {
               var2 = -100.0F;
            } else {
               var2 = 100.0F;
            }

            var5.conditionallyFire(var2, this.mView);
            var3++;
         }
      }
   }

   public int getAnimateRelativeTo() {
      return this.mStartMotionPath.mAnimateRelativeTo;
   }

   int getAttributeValues(String var1, float[] var2, int var3) {
      SplineSet var4 = this.mAttributesMap.get(var1);
      if (var4 == null) {
         return -1;
      } else {
         for (int var5 = 0; var5 < var2.length; var5++) {
            var2[var5] = var4.get((float)(var5 / (var2.length - 1)));
         }

         return var2.length;
      }
   }

   public void getCenter(double var1, float[] var3, float[] var4) {
      double[] var5 = new double[4];
      double[] var6 = new double[4];
      this.mSpline[0].getPos(var1, var5);
      this.mSpline[0].getSlope(var1, var6);
      Arrays.fill(var4, 0.0F);
      this.mStartMotionPath.getCenter(var1, this.mInterpolateVariables, var5, var3, var6, var4);
   }

   public float getCenterX() {
      return this.mCurrentCenterX;
   }

   public float getCenterY() {
      return this.mCurrentCenterY;
   }

   void getDpDt(float var1, float var2, float var3, float[] var4) {
      var1 = this.getAdjustedPosition(var1, this.mVelocity);
      CurveFit[] var13 = this.mSpline;
      int var12 = 0;
      if (var13 == null) {
         float var8 = this.mEndMotionPath.x - this.mStartMotionPath.x;
         float var9 = this.mEndMotionPath.y - this.mStartMotionPath.y;
         var1 = this.mEndMotionPath.width;
         float var10 = this.mStartMotionPath.width;
         float var7 = this.mEndMotionPath.height;
         float var11 = this.mStartMotionPath.height;
         var4[0] = var8 * (1.0F - var2) + (var1 - var10 + var8) * var2;
         var4[1] = var9 * (1.0F - var3) + (var7 - var11 + var9) * var3;
      } else {
         CurveFit var18 = var13[0];
         double var5 = (double)var1;
         var18.getSlope(var5, this.mInterpolateVelocity);
         this.mSpline[0].getPos(var5, this.mInterpolateData);
         var1 = this.mVelocity[0];

         while (true) {
            double[] var14 = this.mInterpolateVelocity;
            if (var12 >= var14.length) {
               CurveFit var19 = this.mArcSpline;
               if (var19 != null) {
                  var14 = this.mInterpolateData;
                  if (var14.length > 0) {
                     var19.getPos(var5, var14);
                     this.mArcSpline.getSlope(var5, this.mInterpolateVelocity);
                     this.mStartMotionPath.setDpDt(var2, var3, var4, this.mInterpolateVariables, this.mInterpolateVelocity, this.mInterpolateData);
                  }

                  return;
               } else {
                  this.mStartMotionPath.setDpDt(var2, var3, var4, this.mInterpolateVariables, var14, this.mInterpolateData);
                  return;
               }
            }

            var14[var12] *= (double)var1;
            var12++;
         }
      }
   }

   public int getDrawPath() {
      int var1 = this.mStartMotionPath.mDrawPath;
      Iterator var2 = this.mMotionPaths.iterator();

      while (var2.hasNext()) {
         var1 = Math.max(var1, ((MotionPaths)var2.next()).mDrawPath);
      }

      return Math.max(var1, this.mEndMotionPath.mDrawPath);
   }

   public float getFinalHeight() {
      return this.mEndMotionPath.height;
   }

   public float getFinalWidth() {
      return this.mEndMotionPath.width;
   }

   public float getFinalX() {
      return this.mEndMotionPath.x;
   }

   public float getFinalY() {
      return this.mEndMotionPath.y;
   }

   MotionPaths getKeyFrame(int var1) {
      return this.mMotionPaths.get(var1);
   }

   public int getKeyFrameInfo(int var1, int[] var2) {
      float[] var10 = new float[2];
      Iterator var11 = this.mKeyList.iterator();
      int var6 = 0;
      int var7 = 0;

      while (var11.hasNext()) {
         Key var13 = (Key)var11.next();
         if (var13.mType == var1 || var1 != -1) {
            var2[var7] = 0;
            int var8 = var7 + 1;
            var2[var8] = var13.mType;
            var8++;
            var2[var8] = var13.mFramePosition;
            float var5 = (float)var13.mFramePosition / 100.0F;
            CurveFit var12 = this.mSpline[0];
            double var3 = (double)var5;
            var12.getPos(var3, this.mInterpolateData);
            this.mStartMotionPath.getCenter(var3, this.mInterpolateVariables, this.mInterpolateData, var10, 0);
            var8++;
            var2[var8] = Float.floatToIntBits(var10[0]);
            int var9 = var8 + 1;
            var2[var9] = Float.floatToIntBits(var10[1]);
            var8 = var9;
            if (var13 instanceof KeyPosition) {
               KeyPosition var20 = (KeyPosition)var13;
               var8 = var9 + 1;
               var2[var8] = var20.mPositionType;
               var8++;
               var2[var8] = Float.floatToIntBits(var20.mPercentX);
               var8++;
               var2[var8] = Float.floatToIntBits(var20.mPercentY);
            }

            var8++;
            var2[var7] = var8 - var7;
            var6++;
            var7 = var8;
         }
      }

      return var6;
   }

   float getKeyFrameParameter(int var1, float var2, float var3) {
      float var5 = this.mEndMotionPath.x - this.mStartMotionPath.x;
      float var4 = this.mEndMotionPath.y - this.mStartMotionPath.y;
      float var10 = this.mStartMotionPath.x;
      float var9 = this.mStartMotionPath.width / 2.0F;
      float var8 = this.mStartMotionPath.y;
      float var7 = this.mStartMotionPath.height / 2.0F;
      float var6 = (float)Math.hypot((double)var5, (double)var4);
      if ((double)var6 < 1.0E-7) {
         return Float.NaN;
      } else {
         var2 -= var10 + var9;
         var7 = var3 - (var8 + var7);
         if ((float)Math.hypot((double)var2, (double)var7) == 0.0F) {
            return 0.0F;
         } else {
            var3 = var2 * var5 + var7 * var4;
            if (var1 != 0) {
               if (var1 != 1) {
                  if (var1 != 2) {
                     if (var1 != 3) {
                        if (var1 != 4) {
                           return var1 != 5 ? 0.0F : var7 / var4;
                        } else {
                           return var2 / var4;
                        }
                     } else {
                        return var7 / var5;
                     }
                  } else {
                     return var2 / var5;
                  }
               } else {
                  return (float)Math.sqrt((double)(var6 * var6 - var3 * var3));
               }
            } else {
               return var3 / var6;
            }
         }
      }
   }

   public int getKeyFramePositions(int[] var1, float[] var2) {
      Iterator var8 = this.mKeyList.iterator();
      int var6 = 0;

      for (byte var7 = 0; var8.hasNext(); var6++) {
         Key var9 = (Key)var8.next();
         var1[var6] = var9.mFramePosition + var9.mType * 1000;
         float var5 = (float)var9.mFramePosition / 100.0F;
         CurveFit var10 = this.mSpline[0];
         double var3 = (double)var5;
         var10.getPos(var3, this.mInterpolateData);
         this.mStartMotionPath.getCenter(var3, this.mInterpolateVariables, this.mInterpolateData, var2, var7);
         var7 += 2;
      }

      return var6;
   }

   double[] getPos(double var1) {
      this.mSpline[0].getPos(var1, this.mInterpolateData);
      CurveFit var4 = this.mArcSpline;
      if (var4 != null) {
         double[] var3 = this.mInterpolateData;
         if (var3.length > 0) {
            var4.getPos(var1, var3);
         }
      }

      return this.mInterpolateData;
   }

   KeyPositionBase getPositionKeyframe(int var1, int var2, float var3, float var4) {
      RectF var7 = new RectF();
      var7.left = this.mStartMotionPath.x;
      var7.top = this.mStartMotionPath.y;
      var7.right = var7.left + this.mStartMotionPath.width;
      var7.bottom = var7.top + this.mStartMotionPath.height;
      RectF var5 = new RectF();
      var5.left = this.mEndMotionPath.x;
      var5.top = this.mEndMotionPath.y;
      var5.right = var5.left + this.mEndMotionPath.width;
      var5.bottom = var5.top + this.mEndMotionPath.height;

      for (Key var8 : this.mKeyList) {
         if (var8 instanceof KeyPositionBase) {
            KeyPositionBase var9 = (KeyPositionBase)var8;
            if (var9.intersects(var1, var2, var7, var5, var3, var4)) {
               return var9;
            }
         }
      }

      return null;
   }

   void getPostLayoutDvDp(float var1, int var2, int var3, float var4, float var5, float[] var6) {
      float var10 = this.getAdjustedPosition(var1, this.mVelocity);
      HashMap var16 = this.mAttributesMap;
      ViewOscillator var25 = null;
      SplineSet var32;
      if (var16 == null) {
         var32 = null;
      } else {
         var32 = (SplineSet)var16.get("translationX");
      }

      HashMap var17 = this.mAttributesMap;
      SplineSet var36;
      if (var17 == null) {
         var36 = null;
      } else {
         var36 = (SplineSet)var17.get("translationY");
      }

      HashMap var18 = this.mAttributesMap;
      SplineSet var37;
      if (var18 == null) {
         var37 = null;
      } else {
         var37 = (SplineSet)var18.get("rotation");
      }

      HashMap var19 = this.mAttributesMap;
      SplineSet var38;
      if (var19 == null) {
         var38 = null;
      } else {
         var38 = (SplineSet)var19.get("scaleX");
      }

      HashMap var20 = this.mAttributesMap;
      SplineSet var39;
      if (var20 == null) {
         var39 = null;
      } else {
         var39 = (SplineSet)var20.get("scaleY");
      }

      HashMap var21 = this.mCycleMap;
      ViewOscillator var40;
      if (var21 == null) {
         var40 = null;
      } else {
         var40 = (ViewOscillator)var21.get("translationX");
      }

      HashMap var22 = this.mCycleMap;
      ViewOscillator var41;
      if (var22 == null) {
         var41 = null;
      } else {
         var41 = (ViewOscillator)var22.get("translationY");
      }

      HashMap var23 = this.mCycleMap;
      ViewOscillator var42;
      if (var23 == null) {
         var42 = null;
      } else {
         var42 = (ViewOscillator)var23.get("rotation");
      }

      HashMap var24 = this.mCycleMap;
      ViewOscillator var43;
      if (var24 == null) {
         var43 = null;
      } else {
         var43 = (ViewOscillator)var24.get("scaleX");
      }

      HashMap var26 = this.mCycleMap;
      if (var26 != null) {
         var25 = (ViewOscillator)var26.get("scaleY");
      }

      VelocityMatrix var44 = new VelocityMatrix();
      var44.clear();
      var44.setRotationVelocity(var37, var10);
      var44.setTranslationVelocity(var32, var36, var10);
      var44.setScaleVelocity(var38, var39, var10);
      var44.setRotationVelocity(var42, var10);
      var44.setTranslationVelocity(var40, var41, var10);
      var44.setScaleVelocity(var43, var25, var10);
      CurveFit var27 = this.mArcSpline;
      if (var27 != null) {
         double[] var35 = this.mInterpolateData;
         if (var35.length > 0) {
            double var31 = (double)var10;
            var27.getPos(var31, var35);
            this.mArcSpline.getSlope(var31, this.mInterpolateVelocity);
            this.mStartMotionPath.setDpDt(var4, var5, var6, this.mInterpolateVariables, this.mInterpolateVelocity, this.mInterpolateData);
         }

         var44.applyTransform(var4, var5, var2, var3, var6);
      } else {
         CurveFit[] var45 = this.mSpline;
         int var15 = 0;
         if (var45 == null) {
            float var9 = this.mEndMotionPath.x - this.mStartMotionPath.x;
            var1 = this.mEndMotionPath.y - this.mStartMotionPath.y;
            float var11 = this.mEndMotionPath.width;
            float var13 = this.mStartMotionPath.width;
            float var14 = this.mEndMotionPath.height;
            float var12 = this.mStartMotionPath.height;
            var6[0] = var9 * (1.0F - var4) + (var11 - var13 + var9) * var4;
            var6[1] = var1 * (1.0F - var5) + (var14 - var12 + var1) * var5;
            var44.clear();
            var44.setRotationVelocity(var37, var10);
            var44.setTranslationVelocity(var32, var36, var10);
            var44.setScaleVelocity(var38, var39, var10);
            var44.setRotationVelocity(var42, var10);
            var44.setTranslationVelocity(var40, var41, var10);
            var44.setScaleVelocity(var43, var25, var10);
            var44.applyTransform(var4, var5, var2, var3, var6);
         } else {
            var1 = this.getAdjustedPosition(var10, this.mVelocity);
            CurveFit var33 = this.mSpline[0];
            double var7 = (double)var1;
            var33.getSlope(var7, this.mInterpolateVelocity);
            this.mSpline[0].getPos(var7, this.mInterpolateData);
            var1 = this.mVelocity[0];

            while (true) {
               double[] var34 = this.mInterpolateVelocity;
               if (var15 >= var34.length) {
                  this.mStartMotionPath.setDpDt(var4, var5, var6, this.mInterpolateVariables, var34, this.mInterpolateData);
                  var44.applyTransform(var4, var5, var2, var3, var6);
                  return;
               }

               var34[var15] *= (double)var1;
               var15++;
            }
         }
      }
   }

   public float getStartHeight() {
      return this.mStartMotionPath.height;
   }

   public float getStartWidth() {
      return this.mStartMotionPath.width;
   }

   public float getStartX() {
      return this.mStartMotionPath.x;
   }

   public float getStartY() {
      return this.mStartMotionPath.y;
   }

   public int getTransformPivotTarget() {
      return this.mTransformPivotTarget;
   }

   public View getView() {
      return this.mView;
   }

   boolean interpolate(View var1, float var2, long var3, KeyCache var5) {
      float var8 = this.getAdjustedPosition(var2, null);
      var2 = var8;
      if (this.mQuantizeMotionSteps != Key.UNSET) {
         float var9 = 1.0F / (float)this.mQuantizeMotionSteps;
         float var10 = (float)Math.floor((double)(var8 / var9));
         var8 = var8 % var9 / var9;
         var2 = var8;
         if (!Float.isNaN(this.mQuantizeMotionPhase)) {
            var2 = (var8 + this.mQuantizeMotionPhase) % 1.0F;
         }

         Interpolator var26 = this.mQuantizeMotionInterpolator;
         if (var26 != null) {
            var2 = var26.getInterpolation(var2);
         } else if ((double)var2 > 0.5) {
            var2 = 1.0F;
         } else {
            var2 = 0.0F;
         }

         var2 = var2 * var9 + var10 * var9;
      }

      HashMap var49 = this.mAttributesMap;
      if (var49 != null) {
         Iterator var50 = var49.values().iterator();

         while (var50.hasNext()) {
            ((ViewSpline)var50.next()).setProperty(var1, var2);
         }
      }

      var49 = this.mTimeCycleAttributesMap;
      boolean var24;
      ViewTimeCycle.PathRotate var52;
      if (var49 != null) {
         Iterator var27 = var49.values().iterator();
         var52 = null;
         var24 = false;

         while (var27.hasNext()) {
            ViewTimeCycle var28 = (ViewTimeCycle)var27.next();
            if (var28 instanceof ViewTimeCycle.PathRotate) {
               var52 = (ViewTimeCycle.PathRotate)var28;
            } else {
               var24 |= var28.setProperty(var1, var2, var3, var5);
            }
         }
      } else {
         var52 = null;
         var24 = false;
      }

      CurveFit[] var55 = this.mSpline;
      boolean var25;
      if (var55 != null) {
         CurveFit var56 = var55[0];
         double var6 = (double)var2;
         var56.getPos(var6, this.mInterpolateData);
         this.mSpline[0].getSlope(var6, this.mInterpolateVelocity);
         CurveFit var63 = this.mArcSpline;
         if (var63 != null) {
            double[] var57 = this.mInterpolateData;
            if (var57.length > 0) {
               var63.getPos(var6, var57);
               this.mArcSpline.getSlope(var6, this.mInterpolateVelocity);
            }
         }

         if (!this.mNoMovement) {
            this.mStartMotionPath.setView(var2, var1, this.mInterpolateVariables, this.mInterpolateData, this.mInterpolateVelocity, null, this.mForceMeasure);
            this.mForceMeasure = false;
         }

         if (this.mTransformPivotTarget != Key.UNSET) {
            if (this.mTransformPivotView == null) {
               this.mTransformPivotView = ((View)var1.getParent()).findViewById(this.mTransformPivotTarget);
            }

            View var58 = this.mTransformPivotView;
            if (var58 != null) {
               float var42 = (float)(var58.getTop() + this.mTransformPivotView.getBottom()) / 2.0F;
               float var40 = (float)(this.mTransformPivotView.getLeft() + this.mTransformPivotView.getRight()) / 2.0F;
               if (var1.getRight() - var1.getLeft() > 0 && var1.getBottom() - var1.getTop() > 0) {
                  float var11 = (float)var1.getLeft();
                  var8 = (float)var1.getTop();
                  var1.setPivotX(var40 - var11);
                  var1.setPivotY(var42 - var8);
               }
            }
         }

         HashMap var59 = this.mAttributesMap;
         if (var59 != null) {
            for (SplineSet var29 : var59.values()) {
               if (var29 instanceof ViewSpline.PathRotate) {
                  double[] var64 = this.mInterpolateVelocity;
                  if (var64.length > 1) {
                     ((ViewSpline.PathRotate)var29).setPathRotate(var1, var2, var64[0], var64[1]);
                  }
               }
            }
         }

         if (var52 != null) {
            double[] var61 = this.mInterpolateVelocity;
            var24 |= var52.setPathRotate(var1, var5, var2, var3, var61[0], var61[1]);
         }

         int var20 = 1;

         label119:
         while (true) {
            CurveFit[] var33 = this.mSpline;
            if (var20 >= var33.length) {
               if (this.mStartPoint.mVisibilityMode == 0) {
                  if (var2 <= 0.0F) {
                     var1.setVisibility(this.mStartPoint.visibility);
                  } else if (var2 >= 1.0F) {
                     var1.setVisibility(this.mEndPoint.visibility);
                  } else if (this.mEndPoint.visibility != this.mStartPoint.visibility) {
                     var1.setVisibility(0);
                  }
               }

               var25 = var24;
               if (this.mKeyTriggers != null) {
                  var20 = 0;

                  while (true) {
                     KeyTrigger[] var34 = this.mKeyTriggers;
                     var25 = var24;
                     if (var20 >= var34.length) {
                        break label119;
                     }

                     var34[var20].conditionallyFire(var2, var1);
                     var20++;
                  }
               }
               break;
            }

            var33[var20].getPos(var6, this.mValuesBuff);
            CustomSupport.setInterpolatedValue(this.mStartMotionPath.attributes.get(this.mAttributeNames[var20 - 1]), var1, this.mValuesBuff);
            var20++;
         }
      } else {
         float var19 = this.mStartMotionPath.x;
         float var18 = this.mEndMotionPath.x;
         float var17 = this.mStartMotionPath.x;
         float var15 = this.mStartMotionPath.y;
         float var14 = this.mEndMotionPath.y;
         float var16 = this.mStartMotionPath.y;
         var8 = this.mStartMotionPath.width;
         float var44 = this.mEndMotionPath.width;
         float var43 = this.mStartMotionPath.width;
         float var41 = this.mStartMotionPath.height;
         float var13 = this.mEndMotionPath.height;
         float var12 = this.mStartMotionPath.height;
         var17 = var19 + (var18 - var17) * var2 + 0.5F;
         int var48 = (int)var17;
         var14 = var15 + (var14 - var16) * var2 + 0.5F;
         int var23 = (int)var14;
         int var22 = (int)(var17 + var8 + (var44 - var43) * var2);
         int var21 = (int)(var14 + var41 + (var13 - var12) * var2);
         if (this.mEndMotionPath.width != this.mStartMotionPath.width || this.mEndMotionPath.height != this.mStartMotionPath.height || this.mForceMeasure) {
            var1.measure(MeasureSpec.makeMeasureSpec(var22 - var48, 1073741824), MeasureSpec.makeMeasureSpec(var21 - var23, 1073741824));
            this.mForceMeasure = false;
         }

         var1.layout(var48, var23, var22, var21);
         var25 = var24;
      }

      HashMap var35 = this.mCycleMap;
      if (var35 != null) {
         for (ViewOscillator var53 : var35.values()) {
            if (var53 instanceof ViewOscillator.PathRotateSet) {
               ViewOscillator.PathRotateSet var54 = (ViewOscillator.PathRotateSet)var53;
               double[] var62 = this.mInterpolateVelocity;
               var54.setPathRotate(var1, var2, var62[0], var62[1]);
            } else {
               var53.setProperty(var1, var2);
            }
         }
      }

      return var25;
   }

   String name() {
      return this.mView.getContext().getResources().getResourceEntryName(this.mView.getId());
   }

   void positionKeyframe(View var1, KeyPositionBase var2, float var3, float var4, String[] var5, float[] var6) {
      RectF var8 = new RectF();
      var8.left = this.mStartMotionPath.x;
      var8.top = this.mStartMotionPath.y;
      var8.right = var8.left + this.mStartMotionPath.width;
      var8.bottom = var8.top + this.mStartMotionPath.height;
      RectF var7 = new RectF();
      var7.left = this.mEndMotionPath.x;
      var7.top = this.mEndMotionPath.y;
      var7.right = var7.left + this.mEndMotionPath.width;
      var7.bottom = var7.top + this.mEndMotionPath.height;
      var2.positionAttributes(var1, var8, var7, var3, var4, var5, var6);
   }

   public void remeasure() {
      this.mForceMeasure = true;
   }

   void rotate(Rect var1, Rect var2, int var3, int var4, int var5) {
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               if (var3 == 4) {
                  var5 = var1.left;
                  var3 = var1.right;
                  var2.left = var4 - (var1.bottom + var1.top + var1.width()) / 2;
                  var2.top = (var5 + var3 - var1.height()) / 2;
                  var2.right = var2.left + var1.width();
                  var2.bottom = var2.top + var1.height();
               }
            } else {
               var3 = var1.left + var1.right;
               var4 = var1.top;
               var4 = var1.bottom;
               var2.left = var1.height() / 2 + var1.top - var3 / 2;
               var2.top = var5 - (var3 + var1.height()) / 2;
               var2.right = var2.left + var1.width();
               var2.bottom = var2.top + var1.height();
            }
         } else {
            var5 = var1.left;
            var3 = var1.right;
            var2.left = var4 - (var1.top + var1.bottom + var1.width()) / 2;
            var2.top = (var5 + var3 - var1.height()) / 2;
            var2.right = var2.left + var1.width();
            var2.bottom = var2.top + var1.height();
         }
      } else {
         var4 = var1.left;
         var3 = var1.right;
         var2.left = (var1.top + var1.bottom - var1.width()) / 2;
         var2.top = var5 - (var4 + var3 + var1.height()) / 2;
         var2.right = var2.left + var1.width();
         var2.bottom = var2.top + var1.height();
      }
   }

   void setBothStates(View var1) {
      this.mStartMotionPath.time = 0.0F;
      this.mStartMotionPath.position = 0.0F;
      this.mNoMovement = true;
      this.mStartMotionPath.setBounds(var1.getX(), var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      this.mEndMotionPath.setBounds(var1.getX(), var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      this.mStartPoint.setState(var1);
      this.mEndPoint.setState(var1);
   }

   public void setDrawPath(int var1) {
      this.mStartMotionPath.mDrawPath = var1;
   }

   void setEndState(Rect var1, ConstraintSet var2, int var3, int var4) {
      int var5 = var2.mRotate;
      Rect var6 = var1;
      if (var5 != 0) {
         this.rotate(var1, this.mTempRect, var5, var3, var4);
         var6 = this.mTempRect;
      }

      this.mEndMotionPath.time = 1.0F;
      this.mEndMotionPath.position = 1.0F;
      this.readView(this.mEndMotionPath);
      this.mEndMotionPath.setBounds((float)var6.left, (float)var6.top, (float)var6.width(), (float)var6.height());
      this.mEndMotionPath.applyParameters(var2.getParameters(this.mId));
      this.mEndPoint.setState(var6, var2, var5, this.mId);
   }

   public void setPathMotionArc(int var1) {
      this.mPathMotionArc = var1;
   }

   void setStartCurrentState(View var1) {
      this.mStartMotionPath.time = 0.0F;
      this.mStartMotionPath.position = 0.0F;
      this.mStartMotionPath.setBounds(var1.getX(), var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      this.mStartPoint.setState(var1);
   }

   void setStartState(Rect var1, ConstraintSet var2, int var3, int var4) {
      int var5 = var2.mRotate;
      if (var5 != 0) {
         this.rotate(var1, this.mTempRect, var5, var3, var4);
      }

      this.mStartMotionPath.time = 0.0F;
      this.mStartMotionPath.position = 0.0F;
      this.readView(this.mStartMotionPath);
      this.mStartMotionPath.setBounds((float)var1.left, (float)var1.top, (float)var1.width(), (float)var1.height());
      ConstraintSet.Constraint var6 = var2.getParameters(this.mId);
      this.mStartMotionPath.applyParameters(var6);
      this.mMotionStagger = var6.motion.mMotionStagger;
      this.mStartPoint.setState(var1, var2, var5, this.mId);
      this.mTransformPivotTarget = var6.transform.transformPivotTarget;
      this.mQuantizeMotionSteps = var6.motion.mQuantizeMotionSteps;
      this.mQuantizeMotionPhase = var6.motion.mQuantizeMotionPhase;
      this.mQuantizeMotionInterpolator = getInterpolator(
         this.mView.getContext(), var6.motion.mQuantizeInterpolatorType, var6.motion.mQuantizeInterpolatorString, var6.motion.mQuantizeInterpolatorID
      );
   }

   public void setStartState(ViewState var1, View var2, int var3, int var4, int var5) {
      this.mStartMotionPath.time = 0.0F;
      this.mStartMotionPath.position = 0.0F;
      Rect var7 = new Rect();
      if (var3 != 1) {
         if (var3 == 2) {
            int var6 = var1.left;
            var4 = var1.right;
            var7.left = var5 - (var1.top + var1.bottom + var1.width()) / 2;
            var7.top = (var6 + var4 - var1.height()) / 2;
            var7.right = var7.left + var1.width();
            var7.bottom = var7.top + var1.height();
         }
      } else {
         int var10 = var1.left;
         var5 = var1.right;
         var7.left = (var1.top + var1.bottom - var1.width()) / 2;
         var7.top = var4 - (var10 + var5 + var1.height()) / 2;
         var7.right = var7.left + var1.width();
         var7.bottom = var7.top + var1.height();
      }

      this.mStartMotionPath.setBounds((float)var7.left, (float)var7.top, (float)var7.width(), (float)var7.height());
      this.mStartPoint.setState(var7, var2, var3, var1.rotation);
   }

   public void setTransformPivotTarget(int var1) {
      this.mTransformPivotTarget = var1;
      this.mTransformPivotView = null;
   }

   public void setView(View var1) {
      this.mView = var1;
      this.mId = var1.getId();
      LayoutParams var2 = var1.getLayoutParams();
      if (var2 instanceof ConstraintLayout.LayoutParams) {
         this.mConstraintTag = ((ConstraintLayout.LayoutParams)var2).getConstraintTag();
      }
   }

   public void setup(int var1, int var2, float var3, long var4) {
      Class var16 = double.class;
      new HashSet();
      HashSet var17 = new HashSet();
      HashSet var13 = new HashSet();
      HashSet var15 = new HashSet();
      HashMap var14 = new HashMap();
      if (this.mPathMotionArc != Key.UNSET) {
         this.mStartMotionPath.mPathMotionArc = this.mPathMotionArc;
      }

      this.mStartPoint.different(this.mEndPoint, var13);
      ArrayList var11 = this.mKeyList;
      ArrayList var12;
      if (var11 != null) {
         Iterator var18 = var11.iterator();
         var11 = null;

         while (true) {
            var12 = var11;
            if (!var18.hasNext()) {
               break;
            }

            Key var19 = (Key)var18.next();
            if (var19 instanceof KeyPosition) {
               KeyPosition var71 = (KeyPosition)var19;
               this.insertKey(new MotionPaths(var1, var2, var71, this.mStartMotionPath, this.mEndMotionPath));
               if (var71.mCurveFit != Key.UNSET) {
                  this.mCurveFitType = var71.mCurveFit;
               }
            } else if (var19 instanceof KeyCycle) {
               var19.getAttributeNames(var15);
            } else if (var19 instanceof KeyTimeCycle) {
               var19.getAttributeNames(var17);
            } else if (var19 instanceof KeyTrigger) {
               var12 = var11;
               if (var11 == null) {
                  var12 = new ArrayList();
               }

               var12.add((KeyTrigger)var19);
               var11 = var12;
            } else {
               var19.setInterpolation(var14);
               var19.getAttributeNames(var13);
            }
         }
      } else {
         var12 = null;
      }

      if (var12 != null) {
         this.mKeyTriggers = var12.toArray(new KeyTrigger[0]);
      }

      if (!var13.isEmpty()) {
         this.mAttributesMap = new HashMap<>();

         for (String var98 : var13) {
            ViewSpline var46;
            if (!var98.startsWith("CUSTOM,")) {
               var46 = ViewSpline.makeSpline(var98);
            } else {
               SparseArray var22 = new SparseArray();
               String var20 = var98.split(",")[1];

               for (Key var21 : this.mKeyList) {
                  if (var21.mCustomConstraints != null) {
                     ConstraintAttribute var103 = var21.mCustomConstraints.get(var20);
                     if (var103 != null) {
                        var22.append(var21.mFramePosition, var103);
                     }
                  }
               }

               var46 = ViewSpline.makeCustomSpline(var98, var22);
            }

            if (var46 != null) {
               var46.setType(var98);
               this.mAttributesMap.put(var98, var46);
            }
         }

         var11 = this.mKeyList;
         if (var11 != null) {
            for (Key var48 : var11) {
               if (var48 instanceof KeyAttributes) {
                  var48.addValues(this.mAttributesMap);
               }
            }
         }

         this.mStartPoint.addValues(this.mAttributesMap, 0);
         this.mEndPoint.addValues(this.mAttributesMap, 100);

         for (String var99 : this.mAttributesMap.keySet()) {
            label340: {
               if (var14.containsKey(var99)) {
                  Integer var75 = (Integer)var14.get(var99);
                  if (var75 != null) {
                     var1 = var75;
                     break label340;
                  }
               }

               var1 = 0;
            }

            SplineSet var76 = this.mAttributesMap.get(var99);
            if (var76 != null) {
               var76.setup(var1);
            }
         }
      }

      if (!var17.isEmpty()) {
         if (this.mTimeCycleAttributesMap == null) {
            this.mTimeCycleAttributesMap = new HashMap<>();
         }

         for (String var96 : var17) {
            if (!this.mTimeCycleAttributesMap.containsKey(var96)) {
               ViewTimeCycle var51;
               if (!var96.startsWith("CUSTOM,")) {
                  var51 = ViewTimeCycle.makeSpline(var96, var4);
               } else {
                  SparseArray var100 = new SparseArray();
                  String var50 = var96.split(",")[1];

                  for (Key var106 : this.mKeyList) {
                     if (var106.mCustomConstraints != null) {
                        ConstraintAttribute var108 = var106.mCustomConstraints.get(var50);
                        if (var108 != null) {
                           var100.append(var106.mFramePosition, var108);
                        }
                     }
                  }

                  var51 = ViewTimeCycle.makeCustomSpline(var96, var100);
               }

               if (var51 != null) {
                  var51.setType(var96);
                  this.mTimeCycleAttributesMap.put(var96, var51);
               }
            }
         }

         var11 = this.mKeyList;
         if (var11 != null) {
            for (Key var53 : var11) {
               if (var53 instanceof KeyTimeCycle) {
                  ((KeyTimeCycle)var53).addTimeValues(this.mTimeCycleAttributesMap);
               }
            }
         }

         for (String var54 : this.mTimeCycleAttributesMap.keySet()) {
            if (var14.containsKey(var54)) {
               var1 = (Integer)var14.get(var54);
            } else {
               var1 = 0;
            }

            this.mTimeCycleAttributesMap.get(var54).setup(var1);
         }
      }

      int var9 = this.mMotionPaths.size() + 2;
      MotionPaths[] var97 = new MotionPaths[var9];
      var97[0] = this.mStartMotionPath;
      var97[var9 - 1] = this.mEndMotionPath;
      if (this.mMotionPaths.size() > 0 && this.mCurveFitType == -1) {
         this.mCurveFitType = 0;
      }

      Iterator var55 = this.mMotionPaths.iterator();

      for (int var25 = 1; var55.hasNext(); var25++) {
         var97[var25] = (MotionPaths)var55.next();
      }

      HashSet var94 = new HashSet();

      for (String var101 : this.mEndMotionPath.attributes.keySet()) {
         if (this.mStartMotionPath.attributes.containsKey(var101)) {
            StringBuilder var80 = new StringBuilder();
            var80.append("CUSTOM,");
            var80.append(var101);
            if (!var13.contains(var80.toString())) {
               var94.add(var101);
            }
         }
      }

      String[] var57 = var94.toArray(new String[0]);
      this.mAttributeNames = var57;
      this.mAttributeInterpolatorCount = new int[var57.length];
      var1 = 0;

      while (true) {
         String[] var58 = this.mAttributeNames;
         if (var1 >= var58.length) {
            boolean var10;
            if (var97[0].mPathMotionArc != Key.UNSET) {
               var10 = true;
            } else {
               var10 = false;
            }

            int var8 = 18 + this.mAttributeNames.length;
            boolean[] var60 = new boolean[var8];

            for (int var27 = 1; var27 < var9; var27++) {
               var97[var27].different(var97[var27 - 1], var60, this.mAttributeNames, var10);
            }

            int var7 = 1;
            var2 = 0;

            while (var7 < var8) {
               var1 = var2;
               if (var60[var7]) {
                  var1 = var2 + 1;
               }

               var7++;
               var2 = var1;
            }

            this.mInterpolateVariables = new int[var2];
            var1 = Math.max(2, var2);
            this.mInterpolateData = new double[var1];
            this.mInterpolateVelocity = new double[var1];
            var1 = 1;
            var2 = 0;

            while (var1 < var8) {
               var7 = var2;
               if (var60[var1]) {
                  this.mInterpolateVariables[var2] = var1;
                  var7 = var2 + 1;
               }

               var1++;
               var2 = var7;
            }

            double[][] var105 = (double[][])Array.newInstance(var16, var9, this.mInterpolateVariables.length);
            double[] var102 = new double[var9];

            for (int var31 = 0; var31 < var9; var31++) {
               var97[var31].fillStandard(var105[var31], this.mInterpolateVariables);
               var102[var31] = (double)var97[var31].time;
            }

            var1 = 0;

            while (true) {
               int[] var61 = this.mInterpolateVariables;
               if (var1 >= var61.length) {
                  this.mSpline = new CurveFit[this.mAttributeNames.length + 1];
                  var1 = 0;

                  while (true) {
                     String[] var64 = this.mAttributeNames;
                     if (var1 >= var64.length) {
                        this.mSpline[0] = CurveFit.get(this.mCurveFitType, var102, var105);
                        if (var97[0].mPathMotionArc != Key.UNSET) {
                           int[] var67 = new int[var9];
                           double[] var87 = new double[var9];
                           double[][] var92 = (double[][])Array.newInstance(var16, var9, 2);

                           for (int var34 = 0; var34 < var9; var34++) {
                              var67[var34] = var97[var34].mPathMotionArc;
                              var87[var34] = (double)var97[var34].time;
                              var92[var34][0] = (double)var97[var34].x;
                              var92[var34][1] = (double)var97[var34].y;
                           }

                           this.mArcSpline = CurveFit.getArc(var67, var87, var92);
                        }

                        float var6 = Float.NaN;
                        this.mCycleMap = new HashMap<>();
                        if (this.mKeyList != null) {
                           for (String var93 : var15) {
                              ViewOscillator var68 = ViewOscillator.makeSpline(var93);
                              if (var68 != null) {
                                 var3 = var6;
                                 if (var68.variesByPath()) {
                                    var3 = var6;
                                    if (Float.isNaN(var6)) {
                                       var3 = this.getPreCycleDistance();
                                    }
                                 }

                                 var68.setType(var93);
                                 this.mCycleMap.put(var93, var68);
                                 var6 = var3;
                              }
                           }

                           for (Key var69 : this.mKeyList) {
                              if (var69 instanceof KeyCycle) {
                                 ((KeyCycle)var69).addCycleValues(this.mCycleMap);
                              }
                           }

                           Iterator var70 = this.mCycleMap.values().iterator();

                           while (var70.hasNext()) {
                              ((ViewOscillator)var70.next()).setup(var6);
                           }
                        }

                        return;
                     }

                     String var107 = var64[var1];
                     var2 = 0;
                     double[] var84 = null;
                     var8 = 0;
                     double[][] var65 = null;

                     while (var2 < var9) {
                        double[] var90 = var84;
                        var7 = var8;
                        double[][] var95 = var65;
                        if (var97[var2].hasCustomData(var107)) {
                           var90 = var84;
                           double[][] var85 = var65;
                           if (var65 == null) {
                              var90 = new double[var9];
                              var85 = (double[][])Array.newInstance(var16, var9, var97[var2].getCustomDataCount(var107));
                           }

                           var90[var8] = (double)var97[var2].time;
                           var97[var2].getCustomData(var107, var85[var8], 0);
                           var7 = var8 + 1;
                           var95 = var85;
                        }

                        var2++;
                        var84 = var90;
                        var8 = var7;
                        var65 = var95;
                     }

                     double[] var86 = Arrays.copyOf(var84, var8);
                     double[][] var66 = Arrays.copyOf(var65, var8);
                     CurveFit[] var91 = this.mSpline;
                     var1++;
                     var91[var1] = CurveFit.get(this.mCurveFitType, var86, var66);
                  }
               }

               if (var61[var1] < MotionPaths.names.length) {
                  StringBuilder var62 = new StringBuilder();
                  var62.append(MotionPaths.names[this.mInterpolateVariables[var1]]);
                  var62.append(" [");
                  String var63 = var62.toString();

                  for (int var38 = 0; var38 < var9; var38++) {
                     StringBuilder var83 = new StringBuilder();
                     var83.append(var63);
                     var83.append(var105[var38][var1]);
                     var63 = var83.toString();
                  }
               }

               var1++;
            }
         }

         String var81 = var58[var1];
         this.mAttributeInterpolatorCount[var1] = 0;

         for (int var35 = 0; var35 < var9; var35++) {
            if (var97[var35].attributes.containsKey(var81)) {
               ConstraintAttribute var59 = var97[var35].attributes.get(var81);
               if (var59 != null) {
                  int[] var82 = this.mAttributeInterpolatorCount;
                  var82[var1] += var59.numberOfInterpolatedValues();
                  break;
               }
            }
         }

         var1++;
      }
   }

   public void setupRelative(MotionController var1) {
      this.mStartMotionPath.setupRelative(var1, var1.mStartMotionPath);
      this.mEndMotionPath.setupRelative(var1, var1.mEndMotionPath);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(" start: x: ");
      var1.append(this.mStartMotionPath.x);
      var1.append(" y: ");
      var1.append(this.mStartMotionPath.y);
      var1.append(" end: x: ");
      var1.append(this.mEndMotionPath.x);
      var1.append(" y: ");
      var1.append(this.mEndMotionPath.y);
      return var1.toString();
   }
}
