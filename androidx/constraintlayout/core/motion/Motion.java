package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.key.MotionKey;
import androidx.constraintlayout.core.motion.key.MotionKeyAttributes;
import androidx.constraintlayout.core.motion.key.MotionKeyCycle;
import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle;
import androidx.constraintlayout.core.motion.key.MotionKeyTrigger;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.DifferentialInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.FloatRect;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.core.motion.utils.KeyFrameArray;
import androidx.constraintlayout.core.motion.utils.Rect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.motion.utils.Utils;
import androidx.constraintlayout.core.motion.utils.VelocityMatrix;
import androidx.constraintlayout.core.motion.utils.ViewState;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class Motion implements TypedValues {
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
   private HashMap<String, SplineSet> mAttributesMap;
   String mConstraintTag;
   float mCurrentCenterX;
   float mCurrentCenterY;
   private int mCurveFitType;
   private HashMap<String, KeyCycleOscillator> mCycleMap;
   private MotionPaths mEndMotionPath;
   private MotionConstrainedPoint mEndPoint;
   int mId;
   private double[] mInterpolateData;
   private int[] mInterpolateVariables;
   private double[] mInterpolateVelocity;
   private ArrayList<MotionKey> mKeyList;
   private MotionKeyTrigger[] mKeyTriggers;
   private ArrayList<MotionPaths> mMotionPaths;
   float mMotionStagger;
   private boolean mNoMovement;
   private int mPathMotionArc;
   private DifferentialInterpolator mQuantizeMotionInterpolator;
   private float mQuantizeMotionPhase;
   private int mQuantizeMotionSteps;
   private CurveFit[] mSpline;
   float mStaggerOffset;
   float mStaggerScale;
   private MotionPaths mStartMotionPath;
   private MotionConstrainedPoint mStartPoint;
   Rect mTempRect = new Rect();
   private HashMap<String, TimeCycleSplineSet> mTimeCycleAttributesMap;
   private int mTransformPivotTarget;
   private MotionWidget mTransformPivotView;
   private float[] mValuesBuff;
   private float[] mVelocity;
   MotionWidget mView;

   public Motion(MotionWidget var1) {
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
      this.mPathMotionArc = -1;
      this.mTransformPivotTarget = -1;
      this.mTransformPivotView = null;
      this.mQuantizeMotionSteps = -1;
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

   private static DifferentialInterpolator getInterpolator(int var0, String var1, int var2) {
      return var0 != -1 ? null : new DifferentialInterpolator(Easing.getInterpolator(var1)) {
         float mX;
         final Easing val$easing;

         {
            this.val$easing = var1;
         }

         @Override
         public float getInterpolation(float var1) {
            this.mX = var1;
            return (float)this.val$easing.get((double)var1);
         }

         @Override
         public float getVelocity() {
            return (float)this.val$easing.getDiff((double)this.mX);
         }
      };
   }

   private float getPreCycleDistance() {
      float[] var18 = new float[2];
      float var12 = 1.0F / (float)99;
      double var1 = 0.0;
      double var3 = 0.0;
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
            var7 = (float)((double)var7 + Math.hypot(var3 - (double)var18[1], var1 - (double)var18[0]));
         }

         var1 = (double)var18[0];
         var3 = (double)var18[1];
      }

      return var7;
   }

   private void insertKey(MotionPaths var1) {
      Iterator var5 = this.mMotionPaths.iterator();
      MotionPaths var3 = null;

      while (var5.hasNext()) {
         MotionPaths var4 = (MotionPaths)var5.next();
         if (var1.position == var4.position) {
            var3 = var4;
         }
      }

      if (var3 != null) {
         this.mMotionPaths.remove(var3);
      }

      int var2 = Collections.binarySearch(this.mMotionPaths, var1);
      if (var2 == 0) {
         StringBuilder var6 = new StringBuilder();
         var6.append(" KeyPath position \"");
         var6.append(var1.position);
         var6.append("\" outside of range");
         Utils.loge("MotionController", var6.toString());
      }

      this.mMotionPaths.add(-var2 - 1, var1);
   }

   private void readView(MotionPaths var1) {
      var1.setBounds((float)this.mView.getX(), (float)this.mView.getY(), (float)this.mView.getWidth(), (float)this.mView.getHeight());
   }

   public void addKey(MotionKey var1) {
      this.mKeyList.add(var1);
   }

   void addKeys(ArrayList<MotionKey> var1) {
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
         KeyCycleOscillator var24 = (KeyCycleOscillator)var13.get("translationX");
      }

      var13 = this.mCycleMap;
      if (var13 != null) {
         KeyCycleOscillator var26 = (KeyCycleOscillator)var13.get("translationY");
      }

      for (int var12 = 0; var12 < var2; var12++) {
         float var7 = (float)var12 * var9;
         float var11 = this.mStaggerScale;
         float var8 = 0.0F;
         float var5 = var7;
         if (var11 != 1.0F) {
            float var10 = this.mStaggerOffset;
            float var6 = var7;
            if (var7 < var10) {
               var6 = 0.0F;
            }

            var5 = var6;
            if (var6 > var10) {
               var5 = var6;
               if ((double)var6 < 1.0) {
                  var5 = Math.min((var6 - var10) * var11, 1.0F);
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
         double[] var5 = this.mSpline[0].getTimePoints();
         if (var2 != null) {
            Iterator var6 = this.mMotionPaths.iterator();

            for (int var3 = 0; var6.hasNext(); var3++) {
               var2[var3] = ((MotionPaths)var6.next()).mMode;
            }
         }

         int var7 = 0;

         byte var4;
         for (var4 = 0; var7 < var5.length; var7++) {
            this.mSpline[0].getPos(var5[var7], this.mInterpolateData);
            this.mStartMotionPath.getBounds(this.mInterpolateVariables, this.mInterpolateData, var1, var4);
            var4 += 2;
         }

         return var4 / 2;
      }
   }

   public int buildKeyFrames(float[] var1, int[] var2, int[] var3) {
      if (var1 == null) {
         return 0;
      } else {
         double[] var6 = this.mSpline[0].getTimePoints();
         if (var2 != null) {
            Iterator var7 = this.mMotionPaths.iterator();

            for (int var4 = 0; var7.hasNext(); var4++) {
               var2[var4] = ((MotionPaths)var7.next()).mMode;
            }
         }

         if (var3 != null) {
            Iterator var8 = this.mMotionPaths.iterator();

            for (int var9 = 0; var8.hasNext(); var9++) {
               var3[var9] = (int)(((MotionPaths)var8.next()).position * 100.0F);
            }
         }

         int var5 = 0;

         byte var10;
         for (var10 = 0; var5 < var6.length; var5++) {
            this.mSpline[0].getPos(var6[var5], this.mInterpolateData);
            this.mStartMotionPath.getCenter(var6[var5], this.mInterpolateVariables, this.mInterpolateData, var1, var10);
            var10 += 2;
         }

         return var10 / 2;
      }
   }

   public void buildPath(float[] var1, int var2) {
      float var10 = 1.0F / (float)(var2 - 1);
      HashMap var13 = this.mAttributesMap;
      KeyCycleOscillator var16 = null;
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
      KeyCycleOscillator var31;
      if (var15 == null) {
         var31 = null;
      } else {
         var31 = (KeyCycleOscillator)var15.get("translationX");
      }

      HashMap var17 = this.mCycleMap;
      if (var17 != null) {
         var16 = (KeyCycleOscillator)var17.get("translationY");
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
         Easing var18 = this.mStartMotionPath.mKeyFrameEasing;
         float var21 = Float.NaN;
         Iterator var19 = this.mMotionPaths.iterator();
         var7 = 0.0F;

         while (var19.hasNext()) {
            MotionPaths var20 = (MotionPaths)var19.next();
            Easing var32 = var18;
            var8 = var21;
            float var26 = var7;
            if (var20.mKeyFrameEasing != null) {
               if (var20.time < var5) {
                  var32 = var20.mKeyFrameEasing;
                  var26 = var20.time;
                  var8 = var21;
               } else {
                  var32 = var18;
                  var8 = var21;
                  var26 = var7;
                  if (Float.isNaN(var21)) {
                     var8 = var20.time;
                     var26 = var7;
                     var32 = var18;
                  }
               }
            }

            var18 = var32;
            var21 = var8;
            var7 = var26;
         }

         if (var18 != null) {
            var8 = var21;
            if (Float.isNaN(var21)) {
               var8 = 1.0F;
            }

            var21 = var8 - var7;
            var3 = (double)((float)var18.get((double)((var5 - var7) / var21)) * var21 + var7);
         }

         this.mSpline[0].getPos(var3, this.mInterpolateData);
         CurveFit var35 = this.mArcSpline;
         if (var35 != null) {
            double[] var33 = this.mInterpolateData;
            if (var33.length > 0) {
               var35.getPos(var3, var33);
            }
         }

         MotionPaths var37 = this.mStartMotionPath;
         int[] var36 = this.mInterpolateVariables;
         double[] var34 = this.mInterpolateData;
         int var12 = var11 * 2;
         var37.getCenter(var3, var36, var34, var1, var12);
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

   public void buildRect(float var1, float[] var2, int var3) {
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
      double[] var6 = new double[4];
      double[] var5 = new double[4];
      this.mSpline[0].getPos(var1, var6);
      this.mSpline[0].getSlope(var1, var5);
      Arrays.fill(var4, 0.0F);
      this.mStartMotionPath.getCenter(var1, this.mInterpolateVariables, var6, var3, var5, var4);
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
         float var10 = this.mEndMotionPath.x - this.mStartMotionPath.x;
         float var11 = this.mEndMotionPath.y - this.mStartMotionPath.y;
         float var9 = this.mEndMotionPath.width;
         float var7 = this.mStartMotionPath.width;
         var1 = this.mEndMotionPath.height;
         float var8 = this.mStartMotionPath.height;
         var4[0] = var10 * (1.0F - var2) + (var9 - var7 + var10) * var2;
         var4[1] = var11 * (1.0F - var3) + (var1 - var8 + var11) * var3;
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

   @Override
   public int getId(String var1) {
      return 0;
   }

   public MotionPaths getKeyFrame(int var1) {
      return this.mMotionPaths.get(var1);
   }

   public int getKeyFrameInfo(int var1, int[] var2) {
      float[] var10 = new float[2];
      Iterator var11 = this.mKeyList.iterator();
      int var6 = 0;
      int var7 = 0;

      while (var11.hasNext()) {
         MotionKey var13 = (MotionKey)var11.next();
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
            if (var13 instanceof MotionKeyPosition) {
               MotionKeyPosition var20 = (MotionKeyPosition)var13;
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
      float var9 = this.mStartMotionPath.x;
      float var10 = this.mStartMotionPath.width / 2.0F;
      float var7 = this.mStartMotionPath.y;
      float var8 = this.mStartMotionPath.height / 2.0F;
      float var6 = (float)Math.hypot((double)var5, (double)var4);
      if ((double)var6 < 1.0E-7) {
         return Float.NaN;
      } else {
         var2 -= var9 + var10;
         var7 = var3 - (var7 + var8);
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
         MotionKey var9 = (MotionKey)var8.next();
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
      CurveFit var3 = this.mArcSpline;
      if (var3 != null) {
         double[] var4 = this.mInterpolateData;
         if (var4.length > 0) {
            var3.getPos(var1, var4);
         }
      }

      return this.mInterpolateData;
   }

   MotionKeyPosition getPositionKeyframe(int var1, int var2, float var3, float var4) {
      FloatRect var5 = new FloatRect();
      var5.left = this.mStartMotionPath.x;
      var5.top = this.mStartMotionPath.y;
      var5.right = var5.left + this.mStartMotionPath.width;
      var5.bottom = var5.top + this.mStartMotionPath.height;
      FloatRect var6 = new FloatRect();
      var6.left = this.mEndMotionPath.x;
      var6.top = this.mEndMotionPath.y;
      var6.right = var6.left + this.mEndMotionPath.width;
      var6.bottom = var6.top + this.mEndMotionPath.height;

      for (MotionKey var8 : this.mKeyList) {
         if (var8 instanceof MotionKeyPosition) {
            MotionKeyPosition var9 = (MotionKeyPosition)var8;
            if (var9.intersects(var1, var2, var5, var6, var3, var4)) {
               return var9;
            }
         }
      }

      return null;
   }

   void getPostLayoutDvDp(float var1, int var2, int var3, float var4, float var5, float[] var6) {
      var1 = this.getAdjustedPosition(var1, this.mVelocity);
      HashMap var16 = this.mAttributesMap;
      KeyCycleOscillator var25 = null;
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
         var37 = (SplineSet)var18.get("rotationZ");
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
      KeyCycleOscillator var40;
      if (var21 == null) {
         var40 = null;
      } else {
         var40 = (KeyCycleOscillator)var21.get("translationX");
      }

      HashMap var22 = this.mCycleMap;
      KeyCycleOscillator var41;
      if (var22 == null) {
         var41 = null;
      } else {
         var41 = (KeyCycleOscillator)var22.get("translationY");
      }

      HashMap var23 = this.mCycleMap;
      KeyCycleOscillator var42;
      if (var23 == null) {
         var42 = null;
      } else {
         var42 = (KeyCycleOscillator)var23.get("rotationZ");
      }

      HashMap var24 = this.mCycleMap;
      KeyCycleOscillator var43;
      if (var24 == null) {
         var43 = null;
      } else {
         var43 = (KeyCycleOscillator)var24.get("scaleX");
      }

      HashMap var26 = this.mCycleMap;
      if (var26 != null) {
         var25 = (KeyCycleOscillator)var26.get("scaleY");
      }

      VelocityMatrix var44 = new VelocityMatrix();
      var44.clear();
      var44.setRotationVelocity(var37, var1);
      var44.setTranslationVelocity(var32, var36, var1);
      var44.setScaleVelocity(var38, var39, var1);
      var44.setRotationVelocity(var42, var1);
      var44.setTranslationVelocity(var40, var41, var1);
      var44.setScaleVelocity(var43, var25, var1);
      CurveFit var27 = this.mArcSpline;
      if (var27 != null) {
         double[] var35 = this.mInterpolateData;
         if (var35.length > 0) {
            double var31 = (double)var1;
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
            float var12 = this.mEndMotionPath.y - this.mStartMotionPath.y;
            float var11 = this.mEndMotionPath.width;
            float var10 = this.mStartMotionPath.width;
            float var14 = this.mEndMotionPath.height;
            float var13 = this.mStartMotionPath.height;
            var6[0] = var9 * (1.0F - var4) + (var11 - var10 + var9) * var4;
            var6[1] = var12 * (1.0F - var5) + (var14 - var13 + var12) * var5;
            var44.clear();
            var44.setRotationVelocity(var37, var1);
            var44.setTranslationVelocity(var32, var36, var1);
            var44.setScaleVelocity(var38, var39, var1);
            var44.setRotationVelocity(var42, var1);
            var44.setTranslationVelocity(var40, var41, var1);
            var44.setScaleVelocity(var43, var25, var1);
            var44.applyTransform(var4, var5, var2, var3, var6);
         } else {
            var1 = this.getAdjustedPosition(var1, this.mVelocity);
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

   public MotionWidget getView() {
      return this.mView;
   }

   public boolean interpolate(MotionWidget var1, float var2, long var3, KeyCache var5) {
      float var8 = this.getAdjustedPosition(var2, null);
      int var20 = this.mQuantizeMotionSteps;
      var2 = var8;
      if (var20 != -1) {
         float var10 = 1.0F / (float)var20;
         float var9 = (float)Math.floor((double)(var8 / var10));
         var8 = var8 % var10 / var10;
         var2 = var8;
         if (!Float.isNaN(this.mQuantizeMotionPhase)) {
            var2 = (var8 + this.mQuantizeMotionPhase) % 1.0F;
         }

         DifferentialInterpolator var26 = this.mQuantizeMotionInterpolator;
         if (var26 != null) {
            var2 = var26.getInterpolation(var2);
         } else if ((double)var2 > 0.5) {
            var2 = 1.0F;
         } else {
            var2 = 0.0F;
         }

         var2 = var2 * var10 + var9 * var10;
      }

      HashMap var27 = this.mAttributesMap;
      if (var27 != null) {
         Iterator var28 = var27.values().iterator();

         while (var28.hasNext()) {
            ((SplineSet)var28.next()).setProperty(var1, var2);
         }
      }

      CurveFit[] var29 = this.mSpline;
      if (var29 != null) {
         CurveFit var30 = var29[0];
         double var6 = (double)var2;
         var30.getPos(var6, this.mInterpolateData);
         this.mSpline[0].getSlope(var6, this.mInterpolateVelocity);
         CurveFit var31 = this.mArcSpline;
         if (var31 != null) {
            double[] var21 = this.mInterpolateData;
            if (var21.length > 0) {
               var31.getPos(var6, var21);
               this.mArcSpline.getSlope(var6, this.mInterpolateVelocity);
            }
         }

         if (!this.mNoMovement) {
            this.mStartMotionPath.setView(var2, var1, this.mInterpolateVariables, this.mInterpolateData, this.mInterpolateVelocity, null);
         }

         if (this.mTransformPivotTarget != -1) {
            if (this.mTransformPivotView == null) {
               this.mTransformPivotView = var1.getParent().findViewById(this.mTransformPivotTarget);
            }

            MotionWidget var32 = this.mTransformPivotView;
            if (var32 != null) {
               float var11 = (float)(var32.getTop() + this.mTransformPivotView.getBottom()) / 2.0F;
               float var42 = (float)(this.mTransformPivotView.getLeft() + this.mTransformPivotView.getRight()) / 2.0F;
               if (var1.getRight() - var1.getLeft() > 0 && var1.getBottom() - var1.getTop() > 0) {
                  var8 = (float)var1.getLeft();
                  float var40 = (float)var1.getTop();
                  var1.setPivotX(var42 - var8);
                  var1.setPivotY(var11 - var40);
               }
            }
         }

         var20 = 1;

         label92:
         while (true) {
            CurveFit[] var33 = this.mSpline;
            if (var20 >= var33.length) {
               if (this.mStartPoint.mVisibilityMode == 0) {
                  if (var2 <= 0.0F) {
                     var1.setVisibility(this.mStartPoint.visibility);
                  } else if (var2 >= 1.0F) {
                     var1.setVisibility(this.mEndPoint.visibility);
                  } else if (this.mEndPoint.visibility != this.mStartPoint.visibility) {
                     var1.setVisibility(4);
                  }
               }

               if (this.mKeyTriggers != null) {
                  var20 = 0;

                  while (true) {
                     MotionKeyTrigger[] var34 = this.mKeyTriggers;
                     if (var20 >= var34.length) {
                        break label92;
                     }

                     var34[var20].conditionallyFire(var2, var1);
                     var20++;
                  }
               }
               break;
            }

            var33[var20].getPos(var6, this.mValuesBuff);
            this.mStartMotionPath.customAttributes.get(this.mAttributeNames[var20 - 1]).setInterpolatedValue(var1, this.mValuesBuff);
            var20++;
         }
      } else {
         float var19 = this.mStartMotionPath.x;
         float var18 = this.mEndMotionPath.x;
         float var17 = this.mStartMotionPath.x;
         float var14 = this.mStartMotionPath.y;
         float var15 = this.mEndMotionPath.y;
         float var16 = this.mStartMotionPath.y;
         var8 = this.mStartMotionPath.width;
         float var12 = this.mEndMotionPath.width;
         float var13 = this.mStartMotionPath.width;
         float var41 = this.mStartMotionPath.height;
         float var43 = this.mEndMotionPath.height;
         float var44 = this.mStartMotionPath.height;
         var17 = var19 + (var18 - var17) * var2 + 0.5F;
         var20 = (int)var17;
         var14 = var14 + (var15 - var16) * var2 + 0.5F;
         var1.layout(var20, (int)var14, (int)(var17 + var8 + (var12 - var13) * var2), (int)(var14 + var41 + (var43 - var44) * var2));
      }

      HashMap var35 = this.mCycleMap;
      if (var35 != null) {
         for (KeyCycleOscillator var50 : var35.values()) {
            if (var50 instanceof KeyCycleOscillator.PathRotateSet) {
               KeyCycleOscillator.PathRotateSet var51 = (KeyCycleOscillator.PathRotateSet)var50;
               double[] var22 = this.mInterpolateVelocity;
               var51.setPathRotate(var1, var2, var22[0], var22[1]);
            } else {
               var50.setProperty(var1, var2);
            }
         }
      }

      return false;
   }

   String name() {
      return this.mView.getName();
   }

   void positionKeyframe(MotionWidget var1, MotionKeyPosition var2, float var3, float var4, String[] var5, float[] var6) {
      FloatRect var7 = new FloatRect();
      var7.left = this.mStartMotionPath.x;
      var7.top = this.mStartMotionPath.y;
      var7.right = var7.left + this.mStartMotionPath.width;
      var7.bottom = var7.top + this.mStartMotionPath.height;
      FloatRect var8 = new FloatRect();
      var8.left = this.mEndMotionPath.x;
      var8.top = this.mEndMotionPath.y;
      var8.right = var8.left + this.mEndMotionPath.width;
      var8.bottom = var8.top + this.mEndMotionPath.height;
      var2.positionAttributes(var1, var7, var8, var3, var4, var5, var6);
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
            var3 = var1.left;
            var5 = var1.right;
            var2.left = var4 - (var1.top + var1.bottom + var1.width()) / 2;
            var2.top = (var3 + var5 - var1.height()) / 2;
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

   void setBothStates(MotionWidget var1) {
      this.mStartMotionPath.time = 0.0F;
      this.mStartMotionPath.position = 0.0F;
      this.mNoMovement = true;
      this.mStartMotionPath.setBounds((float)var1.getX(), (float)var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      this.mEndMotionPath.setBounds((float)var1.getX(), (float)var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      this.mStartPoint.setState(var1);
      this.mEndPoint.setState(var1);
   }

   public void setDrawPath(int var1) {
      this.mStartMotionPath.mDrawPath = var1;
   }

   public void setEnd(MotionWidget var1) {
      this.mEndMotionPath.time = 1.0F;
      this.mEndMotionPath.position = 1.0F;
      this.readView(this.mEndMotionPath);
      this.mEndMotionPath.setBounds((float)var1.getLeft(), (float)var1.getTop(), (float)var1.getWidth(), (float)var1.getHeight());
      this.mEndMotionPath.applyParameters(var1);
      this.mEndPoint.setState(var1);
   }

   public void setPathMotionArc(int var1) {
      this.mPathMotionArc = var1;
   }

   public void setStart(MotionWidget var1) {
      this.mStartMotionPath.time = 0.0F;
      this.mStartMotionPath.position = 0.0F;
      this.mStartMotionPath.setBounds((float)var1.getX(), (float)var1.getY(), (float)var1.getWidth(), (float)var1.getHeight());
      this.mStartMotionPath.applyParameters(var1);
      this.mStartPoint.setState(var1);
   }

   public void setStartState(ViewState var1, MotionWidget var2, int var3, int var4, int var5) {
      this.mStartMotionPath.time = 0.0F;
      this.mStartMotionPath.position = 0.0F;
      Rect var7 = new Rect();
      if (var3 != 1) {
         if (var3 == 2) {
            var4 = var1.left;
            int var6 = var1.right;
            var7.left = var5 - (var1.top + var1.bottom + var1.width()) / 2;
            var7.top = (var4 + var6 - var1.height()) / 2;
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

   @Override
   public boolean setValue(int var1, float var2) {
      return false;
   }

   @Override
   public boolean setValue(int var1, int var2) {
      if (var1 != 509) {
         return var1 == 704;
      } else {
         this.setPathMotionArc(var2);
         return true;
      }
   }

   @Override
   public boolean setValue(int var1, String var2) {
      if (705 == var1) {
         PrintStream var4 = System.out;
         StringBuilder var3 = new StringBuilder();
         var3.append("TYPE_INTERPOLATOR  ");
         var3.append(var2);
         var4.println(var3.toString());
         this.mQuantizeMotionInterpolator = getInterpolator(-1, var2, 0);
      }

      return false;
   }

   @Override
   public boolean setValue(int var1, boolean var2) {
      return false;
   }

   public void setView(MotionWidget var1) {
      this.mView = var1;
   }

   public void setup(int var1, int var2, float var3, long var4) {
      Class var13 = double.class;
      new HashSet();
      HashSet var17 = new HashSet();
      HashSet var14 = new HashSet();
      HashSet var15 = new HashSet();
      HashMap var16 = new HashMap();
      int var7 = this.mPathMotionArc;
      if (var7 != -1) {
         this.mStartMotionPath.mPathMotionArc = var7;
      }

      this.mStartPoint.different(this.mEndPoint, var14);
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

            MotionKey var19 = (MotionKey)var18.next();
            if (var19 instanceof MotionKeyPosition) {
               MotionKeyPosition var68 = (MotionKeyPosition)var19;
               this.insertKey(new MotionPaths(var1, var2, var68, this.mStartMotionPath, this.mEndMotionPath));
               if (var68.mCurveFit != -1) {
                  this.mCurveFitType = var68.mCurveFit;
               }
            } else if (var19 instanceof MotionKeyCycle) {
               var19.getAttributeNames(var15);
            } else if (var19 instanceof MotionKeyTimeCycle) {
               var19.getAttributeNames(var17);
            } else if (var19 instanceof MotionKeyTrigger) {
               var12 = var11;
               if (var11 == null) {
                  var12 = new ArrayList();
               }

               var12.add((MotionKeyTrigger)var19);
               var11 = var12;
            } else {
               var19.setInterpolation(var16);
               var19.getAttributeNames(var14);
            }
         }
      } else {
         var12 = null;
      }

      if (var12 != null) {
         this.mKeyTriggers = var12.toArray(new MotionKeyTrigger[0]);
      }

      if (!var14.isEmpty()) {
         this.mAttributesMap = new HashMap<>();

         for (String var98 : var14) {
            SplineSet var71;
            if (!var98.startsWith("CUSTOM,")) {
               var71 = SplineSet.makeSpline(var98, var4);
            } else {
               KeyFrameArray.CustomVar var70 = new KeyFrameArray.CustomVar();
               String var20 = var98.split(",")[1];

               for (MotionKey var21 : this.mKeyList) {
                  if (var21.mCustom != null) {
                     CustomVariable var22 = var21.mCustom.get(var20);
                     if (var22 != null) {
                        var70.append(var21.mFramePosition, var22);
                     }
                  }
               }

               var71 = SplineSet.makeCustomSplineSet(var98, var70);
            }

            if (var71 != null) {
               var71.setType(var98);
               this.mAttributesMap.put(var98, var71);
            }
         }

         var11 = this.mKeyList;
         if (var11 != null) {
            for (MotionKey var72 : var11) {
               if (var72 instanceof MotionKeyAttributes) {
                  var72.addValues(this.mAttributesMap);
               }
            }
         }

         this.mStartPoint.addValues(this.mAttributesMap, 0);
         this.mEndPoint.addValues(this.mAttributesMap, 100);

         for (String var99 : this.mAttributesMap.keySet()) {
            label340: {
               if (var16.containsKey(var99)) {
                  Integer var73 = (Integer)var16.get(var99);
                  if (var73 != null) {
                     var1 = var73;
                     break label340;
                  }
               }

               var1 = 0;
            }

            SplineSet var74 = this.mAttributesMap.get(var99);
            if (var74 != null) {
               var74.setup(var1);
            }
         }
      }

      if (!var17.isEmpty()) {
         if (this.mTimeCycleAttributesMap == null) {
            this.mTimeCycleAttributesMap = new HashMap<>();
         }

         for (String var95 : var17) {
            if (!this.mTimeCycleAttributesMap.containsKey(var95)) {
               SplineSet var50;
               if (!var95.startsWith("CUSTOM,")) {
                  var50 = SplineSet.makeSpline(var95, var4);
               } else {
                  KeyFrameArray.CustomVar var107 = new KeyFrameArray.CustomVar();
                  String var49 = var95.split(",")[1];

                  for (MotionKey var106 : this.mKeyList) {
                     if (var106.mCustom != null) {
                        CustomVariable var100 = var106.mCustom.get(var49);
                        if (var100 != null) {
                           var107.append(var106.mFramePosition, var100);
                        }
                     }
                  }

                  var50 = SplineSet.makeCustomSplineSet(var95, var107);
               }

               if (var50 != null) {
                  var50.setType(var95);
               }
            }
         }

         var11 = this.mKeyList;
         if (var11 != null) {
            for (MotionKey var76 : var11) {
               if (var76 instanceof MotionKeyTimeCycle) {
                  ((MotionKeyTimeCycle)var76).addTimeValues(this.mTimeCycleAttributesMap);
               }
            }
         }

         for (String var53 : this.mTimeCycleAttributesMap.keySet()) {
            if (var16.containsKey(var53)) {
               var1 = (Integer)var16.get(var53);
            } else {
               var1 = 0;
            }

            this.mTimeCycleAttributesMap.get(var53).setup(var1);
         }
      }

      int var8 = this.mMotionPaths.size() + 2;
      MotionPaths[] var94 = new MotionPaths[var8];
      var94[0] = this.mStartMotionPath;
      var94[var8 - 1] = this.mEndMotionPath;
      if (this.mMotionPaths.size() > 0 && this.mCurveFitType == MotionKey.UNSET) {
         this.mCurveFitType = 0;
      }

      Iterator var54 = this.mMotionPaths.iterator();

      for (int var25 = 1; var54.hasNext(); var25++) {
         var94[var25] = (MotionPaths)var54.next();
      }

      var17 = new HashSet();

      for (String var101 : this.mEndMotionPath.customAttributes.keySet()) {
         if (this.mStartMotionPath.customAttributes.containsKey(var101)) {
            StringBuilder var55 = new StringBuilder();
            var55.append("CUSTOM,");
            var55.append(var101);
            if (!var14.contains(var55.toString())) {
               var17.add(var101);
            }
         }
      }

      String[] var56 = var17.toArray(new String[0]);
      this.mAttributeNames = var56;
      this.mAttributeInterpolatorCount = new int[var56.length];
      var1 = 0;

      while (true) {
         String[] var57 = this.mAttributeNames;
         if (var1 >= var57.length) {
            boolean var10;
            if (var94[0].mPathMotionArc != -1) {
               var10 = true;
            } else {
               var10 = false;
            }

            int var9 = 18 + this.mAttributeNames.length;
            boolean[] var59 = new boolean[var9];

            for (int var27 = 1; var27 < var8; var27++) {
               var94[var27].different(var94[var27 - 1], var59, this.mAttributeNames, var10);
            }

            var1 = 1;
            var2 = 0;

            while (var1 < var9) {
               var7 = var2;
               if (var59[var1]) {
                  var7 = var2 + 1;
               }

               var1++;
               var2 = var7;
            }

            this.mInterpolateVariables = new int[var2];
            var1 = Math.max(2, var2);
            this.mInterpolateData = new double[var1];
            this.mInterpolateVelocity = new double[var1];
            var1 = 1;
            var2 = 0;

            while (var1 < var9) {
               var7 = var2;
               if (var59[var1]) {
                  this.mInterpolateVariables[var2] = var1;
                  var7 = var2 + 1;
               }

               var1++;
               var2 = var7;
            }

            double[][] var102 = (double[][])Array.newInstance(var13, var8, this.mInterpolateVariables.length);
            double[] var97 = new double[var8];

            for (int var31 = 0; var31 < var8; var31++) {
               var94[var31].fillStandard(var102[var31], this.mInterpolateVariables);
               var97[var31] = (double)var94[var31].time;
            }

            var1 = 0;

            while (true) {
               int[] var60 = this.mInterpolateVariables;
               if (var1 >= var60.length) {
                  this.mSpline = new CurveFit[this.mAttributeNames.length + 1];
                  var1 = 0;
                  Class var63 = var13;

                  while (true) {
                     String[] var87 = this.mAttributeNames;
                     if (var1 >= var87.length) {
                        this.mSpline[0] = CurveFit.get(this.mCurveFitType, var97, var102);
                        if (var94[0].mPathMotionArc != -1) {
                           int[] var84 = new int[var8];
                           double[] var90 = new double[var8];
                           double[][] var64 = (double[][])Array.newInstance(var63, var8, 2);

                           for (int var34 = 0; var34 < var8; var34++) {
                              var84[var34] = var94[var34].mPathMotionArc;
                              var90[var34] = (double)var94[var34].time;
                              var64[var34][0] = (double)var94[var34].x;
                              var64[var34][1] = (double)var94[var34].y;
                           }

                           this.mArcSpline = CurveFit.getArc(var84, var90, var64);
                        }

                        float var6 = Float.NaN;
                        this.mCycleMap = new HashMap<>();
                        if (this.mKeyList != null) {
                           for (String var65 : var15) {
                              KeyCycleOscillator var91 = KeyCycleOscillator.makeWidgetCycle(var65);
                              if (var91 != null) {
                                 var3 = var6;
                                 if (var91.variesByPath()) {
                                    var3 = var6;
                                    if (Float.isNaN(var6)) {
                                       var3 = this.getPreCycleDistance();
                                    }
                                 }

                                 var91.setType(var65);
                                 this.mCycleMap.put(var65, var91);
                                 var6 = var3;
                              }
                           }

                           for (MotionKey var86 : this.mKeyList) {
                              if (var86 instanceof MotionKeyCycle) {
                                 ((MotionKeyCycle)var86).addCycleValues(this.mCycleMap);
                              }
                           }

                           Iterator var67 = this.mCycleMap.values().iterator();

                           while (var67.hasNext()) {
                              ((KeyCycleOscillator)var67.next()).setup(var6);
                           }
                        }

                        return;
                     }

                     double[][] var82 = (double[][])null;
                     String var105 = var87[var1];
                     double[] var88 = null;
                     var2 = 0;

                     for (var7 = 0; var2 < var8; var2++) {
                        if (var94[var2].hasCustomData(var105)) {
                           double[][] var92 = var82;
                           if (var82 == null) {
                              var88 = new double[var8];
                              var92 = (double[][])Array.newInstance(var63, var8, var94[var2].getCustomDataCount(var105));
                           }

                           var88[var7] = (double)var94[var2].time;
                           var94[var2].getCustomData(var105, var92[var7], 0);
                           var7++;
                           var82 = var92;
                        }
                     }

                     double[] var89 = Arrays.copyOf(var88, var7);
                     double[][] var83 = Arrays.copyOf(var82, var7);
                     CurveFit[] var93 = this.mSpline;
                     var1++;
                     var93[var1] = CurveFit.get(this.mCurveFitType, var89, var83);
                  }
               }

               if (var60[var1] < MotionPaths.names.length) {
                  StringBuilder var61 = new StringBuilder();
                  var61.append(MotionPaths.names[this.mInterpolateVariables[var1]]);
                  var61.append(" [");
                  String var62 = var61.toString();

                  for (int var38 = 0; var38 < var8; var38++) {
                     StringBuilder var81 = new StringBuilder();
                     var81.append(var62);
                     var81.append(var102[var38][var1]);
                     var62 = var81.toString();
                  }
               }

               var1++;
            }
         }

         String var79 = var57[var1];
         this.mAttributeInterpolatorCount[var1] = 0;

         for (int var35 = 0; var35 < var8; var35++) {
            if (var94[var35].customAttributes.containsKey(var79)) {
               CustomVariable var58 = var94[var35].customAttributes.get(var79);
               if (var58 != null) {
                  int[] var80 = this.mAttributeInterpolatorCount;
                  var80[var1] += var58.numberOfInterpolatedValues();
                  break;
               }
            }
         }

         var1++;
      }
   }

   public void setupRelative(Motion var1) {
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
