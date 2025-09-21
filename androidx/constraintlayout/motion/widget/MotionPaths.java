package androidx.constraintlayout.motion.widget;

import android.view.View;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Arrays;
import java.util.LinkedHashMap;

class MotionPaths implements Comparable<MotionPaths> {
   static final int CARTESIAN = 0;
   public static final boolean DEBUG = false;
   static final int OFF_HEIGHT = 4;
   static final int OFF_PATH_ROTATE = 5;
   static final int OFF_POSITION = 0;
   static final int OFF_WIDTH = 3;
   static final int OFF_X = 1;
   static final int OFF_Y = 2;
   public static final boolean OLD_WAY = false;
   static final int PERPENDICULAR = 1;
   static final int SCREEN = 2;
   public static final String TAG = "MotionPaths";
   static String[] names = new String[]{"position", "x", "y", "width", "height", "pathRotate"};
   LinkedHashMap<String, ConstraintAttribute> attributes;
   float height;
   int mAnimateCircleAngleTo;
   int mAnimateRelativeTo;
   int mDrawPath = 0;
   Easing mKeyFrameEasing;
   int mMode;
   int mPathMotionArc;
   float mPathRotate = Float.NaN;
   float mProgress = Float.NaN;
   float mRelativeAngle;
   MotionController mRelativeToController;
   double[] mTempDelta;
   double[] mTempValue;
   float position;
   float time;
   float width;
   float x;
   float y;

   public MotionPaths() {
      this.mPathMotionArc = Key.UNSET;
      this.mAnimateRelativeTo = Key.UNSET;
      this.mRelativeAngle = Float.NaN;
      this.mRelativeToController = null;
      this.attributes = new LinkedHashMap<>();
      this.mMode = 0;
      this.mTempValue = new double[18];
      this.mTempDelta = new double[18];
   }

   public MotionPaths(int var1, int var2, KeyPosition var3, MotionPaths var4, MotionPaths var5) {
      this.mPathMotionArc = Key.UNSET;
      this.mAnimateRelativeTo = Key.UNSET;
      this.mRelativeAngle = Float.NaN;
      this.mRelativeToController = null;
      this.attributes = new LinkedHashMap<>();
      this.mMode = 0;
      this.mTempValue = new double[18];
      this.mTempDelta = new double[18];
      if (var4.mAnimateRelativeTo != Key.UNSET) {
         this.initPolar(var1, var2, var3, var4, var5);
      } else {
         int var6 = var3.mPositionType;
         if (var6 != 1) {
            if (var6 != 2) {
               this.initCartesian(var3, var4, var5);
            } else {
               this.initScreen(var1, var2, var3, var4, var5);
            }
         } else {
            this.initPath(var3, var4, var5);
         }
      }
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

   private static final float xRotate(float var0, float var1, float var2, float var3, float var4, float var5) {
      return (var4 - var2) * var1 - (var5 - var3) * var0 + var2;
   }

   private static final float yRotate(float var0, float var1, float var2, float var3, float var4, float var5) {
      return (var4 - var2) * var0 + (var5 - var3) * var1 + var3;
   }

   public void applyParameters(ConstraintSet.Constraint var1) {
      this.mKeyFrameEasing = Easing.getInterpolator(var1.motion.mTransitionEasing);
      this.mPathMotionArc = var1.motion.mPathMotionArc;
      this.mAnimateRelativeTo = var1.motion.mAnimateRelativeTo;
      this.mPathRotate = var1.motion.mPathRotate;
      this.mDrawPath = var1.motion.mDrawPath;
      this.mAnimateCircleAngleTo = var1.motion.mAnimateCircleAngleTo;
      this.mProgress = var1.propertySet.mProgress;
      this.mRelativeAngle = var1.layout.circleAngle;

      for (String var3 : var1.mCustomConstraints.keySet()) {
         ConstraintAttribute var2 = var1.mCustomConstraints.get(var3);
         if (var2 != null && var2.isContinuous()) {
            this.attributes.put(var3, var2);
         }
      }
   }

   public int compareTo(MotionPaths var1) {
      return Float.compare(this.position, var1.position);
   }

   public void configureRelativeTo(MotionController var1) {
      var1.getPos((double)this.mProgress);
   }

   void different(MotionPaths var1, boolean[] var2, String[] var3, boolean var4) {
      boolean var8 = this.diff(this.x, var1.x);
      boolean var7 = this.diff(this.y, var1.y);
      var2[0] |= this.diff(this.position, var1.position);
      boolean var6 = var2[1];
      boolean var5 = var8 | var7 | var4;
      var2[1] = var6 | var5;
      var2[2] |= var5;
      var2[3] |= this.diff(this.width, var1.width);
      var4 = var2[4];
      var2[4] = this.diff(this.height, var1.height) | var4;
   }

   void fillStandard(double[] var1, int[] var2) {
      float var3 = this.position;
      int var9 = 0;
      float var7 = this.x;
      float var8 = this.y;
      float var5 = this.width;
      float var4 = this.height;
      float var6 = this.mPathRotate;
      int var10 = 0;

      while (var9 < var2.length) {
         int var11 = var10;
         if (var2[var9] < 6) {
            var11 = var2[var9];
            var1[var10] = (double)new float[]{var3, var7, var8, var5, var4, var6}[var11];
            var11 = var10 + 1;
         }

         var9++;
         var10 = var11;
      }
   }

   void getBounds(int[] var1, double[] var2, float[] var3, int var4) {
      float var6 = this.width;
      float var5 = this.height;

      for (int var8 = 0; var8 < var1.length; var8++) {
         float var7 = (float)var2[var8];
         int var9 = var1[var8];
         if (var9 != 3) {
            if (var9 == 4) {
               var5 = var7;
            }
         } else {
            var6 = var7;
         }
      }

      var3[var4] = var6;
      var3[var4 + 1] = var5;
   }

   void getCenter(double var1, int[] var3, double[] var4, float[] var5, int var6) {
      float var13 = this.x;
      float var12 = this.y;
      float var15 = this.width;
      float var14 = this.height;

      for (int var17 = 0; var17 < var3.length; var17++) {
         float var11 = (float)var4[var17];
         int var18 = var3[var17];
         if (var18 != 1) {
            if (var18 != 2) {
               if (var18 != 3) {
                  if (var18 == 4) {
                     var14 = var11;
                  }
               } else {
                  var15 = var11;
               }
            } else {
               var12 = var11;
            }
         } else {
            var13 = var11;
         }
      }

      MotionController var20 = this.mRelativeToController;
      float var16 = var13;
      float var22 = var12;
      if (var20 != null) {
         float[] var21 = new float[2];
         var20.getCenter(var1, var21, new float[2]);
         var16 = var21[0];
         var22 = var21[1];
         var1 = (double)var16;
         double var7 = (double)var13;
         double var9 = (double)var12;
         var12 = (float)(var1 + Math.sin(var9) * var7 - (double)(var15 / 2.0F));
         var22 = (float)((double)var22 - var7 * Math.cos(var9) - (double)(var14 / 2.0F));
         var16 = var12;
      }

      var5[var6] = var16 + var15 / 2.0F + 0.0F;
      var5[var6 + 1] = var22 + var14 / 2.0F + 0.0F;
   }

   void getCenter(double var1, int[] var3, double[] var4, float[] var5, double[] var6, float[] var7) {
      float var20 = this.x;
      float var21 = this.y;
      float var23 = this.width;
      float var22 = this.height;
      int var28 = 0;
      float var25 = 0.0F;
      float var27 = 0.0F;
      float var24 = 0.0F;

      float var26;
      for (var26 = 0.0F; var28 < var3.length; var28++) {
         float var19 = (float)var4[var28];
         float var18 = (float)var6[var28];
         int var29 = var3[var28];
         if (var29 != 1) {
            if (var29 != 2) {
               if (var29 != 3) {
                  if (var29 == 4) {
                     var22 = var19;
                     var26 = var18;
                  }
               } else {
                  var23 = var19;
                  var27 = var18;
               }
            } else {
               var21 = var19;
               var24 = var18;
            }
         } else {
            var25 = var18;
            var20 = var19;
         }
      }

      float var39 = var27 / 2.0F + var25;
      float var36 = var26 / 2.0F + var24;
      MotionController var32 = this.mRelativeToController;
      if (var32 != null) {
         float[] var33 = new float[2];
         float[] var31 = new float[2];
         var32.getCenter(var1, var33, var31);
         var27 = var33[0];
         var26 = var33[1];
         var36 = var31[0];
         var39 = var31[1];
         double var10 = (double)var27;
         double var8 = (double)var20;
         var1 = (double)var21;
         var20 = (float)(var10 + Math.sin(var1) * var8 - (double)(var23 / 2.0F));
         var21 = (float)((double)var26 - var8 * Math.cos(var1) - (double)(var22 / 2.0F));
         double var16 = (double)var36;
         double var14 = (double)var25;
         var8 = Math.sin(var1);
         var10 = Math.cos(var1);
         double var12 = (double)var24;
         var36 = (float)(var16 + var8 * var14 + var10 * var12);
         var24 = (float)((double)var39 - var14 * Math.cos(var1) + Math.sin(var1) * var12);
         var39 = var36;
         var36 = var24;
      }

      var5[0] = var20 + var23 / 2.0F + 0.0F;
      var5[1] = var21 + var22 / 2.0F + 0.0F;
      var7[0] = var39;
      var7[1] = var36;
   }

   void getCenterVelocity(double var1, int[] var3, double[] var4, float[] var5, int var6) {
      float var13 = this.x;
      float var12 = this.y;
      float var15 = this.width;
      float var14 = this.height;

      for (int var17 = 0; var17 < var3.length; var17++) {
         float var11 = (float)var4[var17];
         int var18 = var3[var17];
         if (var18 != 1) {
            if (var18 != 2) {
               if (var18 != 3) {
                  if (var18 == 4) {
                     var14 = var11;
                  }
               } else {
                  var15 = var11;
               }
            } else {
               var12 = var11;
            }
         } else {
            var13 = var11;
         }
      }

      MotionController var20 = this.mRelativeToController;
      float var16 = var13;
      float var22 = var12;
      if (var20 != null) {
         float[] var21 = new float[2];
         var20.getCenter(var1, var21, new float[2]);
         var16 = var21[0];
         var22 = var21[1];
         double var9 = (double)var16;
         double var7 = (double)var13;
         var1 = (double)var12;
         var16 = (float)(var9 + Math.sin(var1) * var7 - (double)(var15 / 2.0F));
         var22 = (float)((double)var22 - var7 * Math.cos(var1) - (double)(var14 / 2.0F));
      }

      var5[var6] = var16 + var15 / 2.0F + 0.0F;
      var5[var6 + 1] = var22 + var14 / 2.0F + 0.0F;
   }

   int getCustomData(String var1, double[] var2, int var3) {
      ConstraintAttribute var7 = this.attributes.get(var1);
      int var4 = 0;
      if (var7 == null) {
         return 0;
      } else if (var7.numberOfInterpolatedValues() == 1) {
         var2[var3] = (double)var7.getValueToInterpolate();
         return 1;
      } else {
         int var5 = var7.numberOfInterpolatedValues();
         float[] var6 = new float[var5];
         var7.getValuesToInterpolate(var6);

         while (var4 < var5) {
            var2[var3] = (double)var6[var4];
            var4++;
            var3++;
         }

         return var5;
      }
   }

   int getCustomDataCount(String var1) {
      ConstraintAttribute var2 = this.attributes.get(var1);
      return var2 == null ? 0 : var2.numberOfInterpolatedValues();
   }

   void getRect(int[] var1, double[] var2, float[] var3, int var4) {
      float var13 = this.x;
      float var12 = this.y;
      float var15 = this.width;
      float var14 = this.height;

      for (int var17 = 0; var17 < var1.length; var17++) {
         float var11 = (float)var2[var17];
         int var18 = var1[var17];
         if (var18 != 1) {
            if (var18 != 2) {
               if (var18 != 3) {
                  if (var18 == 4) {
                     var14 = var11;
                  }
               } else {
                  var15 = var11;
               }
            } else {
               var12 = var11;
            }
         } else {
            var13 = var11;
         }
      }

      MotionController var19 = this.mRelativeToController;
      float var16 = var13;
      float var22 = var12;
      if (var19 != null) {
         var16 = var19.getCenterX();
         var22 = this.mRelativeToController.getCenterY();
         double var5 = (double)var16;
         double var9 = (double)var13;
         double var7 = (double)var12;
         var16 = (float)(var5 + Math.sin(var7) * var9 - (double)(var15 / 2.0F));
         var22 = (float)((double)var22 - var9 * Math.cos(var7) - (double)(var14 / 2.0F));
      }

      var12 = var15 + var16;
      var13 = var14 + var22;
      Float.isNaN(Float.NaN);
      Float.isNaN(Float.NaN);
      int var27 = var4 + 1;
      var3[var4] = var16 + 0.0F;
      int var30 = var27 + 1;
      var3[var27] = var22 + 0.0F;
      var4 = var30 + 1;
      var3[var30] = var12 + 0.0F;
      var27 = var4 + 1;
      var3[var4] = var22 + 0.0F;
      var4 = var27 + 1;
      var3[var27] = var12 + 0.0F;
      var27 = var4 + 1;
      var3[var4] = var13 + 0.0F;
      var3[var27] = var16 + 0.0F;
      var3[var27 + 1] = var13 + 0.0F;
   }

   boolean hasCustomData(String var1) {
      return this.attributes.containsKey(var1);
   }

   void initCartesian(KeyPosition var1, MotionPaths var2, MotionPaths var3) {
      float var4 = (float)var1.mFramePosition / 100.0F;
      this.time = var4;
      this.mDrawPath = var1.mDrawPath;
      float var6;
      if (Float.isNaN(var1.mPercentWidth)) {
         var6 = var4;
      } else {
         var6 = var1.mPercentWidth;
      }

      float var5;
      if (Float.isNaN(var1.mPercentHeight)) {
         var5 = var4;
      } else {
         var5 = var1.mPercentHeight;
      }

      float var10 = var3.width;
      float var11 = var2.width;
      float var12 = var3.height;
      float var13 = var2.height;
      this.position = this.time;
      float var14 = var2.x;
      float var17 = var11 / 2.0F;
      float var7 = var2.y;
      float var9 = var13 / 2.0F;
      float var18 = var3.x;
      float var8 = var10 / 2.0F;
      float var15 = var3.y;
      float var16 = var12 / 2.0F;
      var8 = var18 + var8 - (var17 + var14);
      var9 = var15 + var16 - (var7 + var9);
      var6 = (var10 - var11) * var6;
      var10 = var6 / 2.0F;
      this.x = (float)((int)(var14 + var8 * var4 - var10));
      var5 = (var12 - var13) * var5;
      var12 = var5 / 2.0F;
      this.y = (float)((int)(var7 + var9 * var4 - var12));
      this.width = (float)((int)(var11 + var6));
      this.height = (float)((int)(var13 + var5));
      if (Float.isNaN(var1.mPercentX)) {
         var5 = var4;
      } else {
         var5 = var1.mPercentX;
      }

      boolean var19 = Float.isNaN(var1.mAltPercentY);
      var7 = 0.0F;
      if (var19) {
         var6 = 0.0F;
      } else {
         var6 = var1.mAltPercentY;
      }

      if (!Float.isNaN(var1.mPercentY)) {
         var4 = var1.mPercentY;
      }

      if (!Float.isNaN(var1.mAltPercentX)) {
         var7 = var1.mAltPercentX;
      }

      this.mMode = 0;
      this.x = (float)((int)(var2.x + var5 * var8 + var7 * var9 - var10));
      this.y = (float)((int)(var2.y + var8 * var6 + var9 * var4 - var12));
      this.mKeyFrameEasing = Easing.getInterpolator(var1.mTransitionEasing);
      this.mPathMotionArc = var1.mPathMotionArc;
   }

   void initPath(KeyPosition var1, MotionPaths var2, MotionPaths var3) {
      float var4 = (float)var1.mFramePosition / 100.0F;
      this.time = var4;
      this.mDrawPath = var1.mDrawPath;
      float var6;
      if (Float.isNaN(var1.mPercentWidth)) {
         var6 = var4;
      } else {
         var6 = var1.mPercentWidth;
      }

      float var5;
      if (Float.isNaN(var1.mPercentHeight)) {
         var5 = var4;
      } else {
         var5 = var1.mPercentHeight;
      }

      float var17 = var3.width;
      float var16 = var2.width;
      float var10 = var3.height;
      float var11 = var2.height;
      this.position = this.time;
      if (!Float.isNaN(var1.mPercentX)) {
         var4 = var1.mPercentX;
      }

      float var14 = var2.x;
      float var8 = var2.width;
      float var20 = var8 / 2.0F;
      float var9 = var2.y;
      float var12 = var2.height;
      float var15 = var12 / 2.0F;
      float var19 = var3.x;
      float var7 = var3.width / 2.0F;
      float var18 = var3.y;
      float var13 = var3.height / 2.0F;
      var7 = var19 + var7 - (var20 + var14);
      var15 = var18 + var13 - (var15 + var9);
      var13 = var7 * var4;
      var16 = (var17 - var16) * var6;
      var6 = var16 / 2.0F;
      this.x = (float)((int)(var14 + var13 - var6));
      var14 = var4 * var15;
      var4 = (var10 - var11) * var5;
      var5 = var4 / 2.0F;
      this.y = (float)((int)(var9 + var14 - var5));
      this.width = (float)((int)(var8 + var16));
      this.height = (float)((int)(var12 + var4));
      if (Float.isNaN(var1.mPercentY)) {
         var4 = 0.0F;
      } else {
         var4 = var1.mPercentY;
      }

      var8 = -var15;
      this.mMode = 1;
      var6 = (float)((int)(var2.x + var13 - var6));
      this.x = var6;
      var5 = (float)((int)(var2.y + var14 - var5));
      this.y = var5;
      this.x = var6 + var8 * var4;
      this.y = var5 + var7 * var4;
      this.mAnimateRelativeTo = this.mAnimateRelativeTo;
      this.mKeyFrameEasing = Easing.getInterpolator(var1.mTransitionEasing);
      this.mPathMotionArc = var1.mPathMotionArc;
   }

   void initPolar(int var1, int var2, KeyPosition var3, MotionPaths var4, MotionPaths var5) {
      float var6 = (float)var3.mFramePosition / 100.0F;
      this.time = var6;
      this.mDrawPath = var3.mDrawPath;
      this.mMode = var3.mPositionType;
      float var7;
      if (Float.isNaN(var3.mPercentWidth)) {
         var7 = var6;
      } else {
         var7 = var3.mPercentWidth;
      }

      float var8;
      if (Float.isNaN(var3.mPercentHeight)) {
         var8 = var6;
      } else {
         var8 = var3.mPercentHeight;
      }

      float var9 = var5.width;
      float var12 = var4.width;
      float var10 = var5.height;
      float var11 = var4.height;
      this.position = this.time;
      this.width = (float)((int)(var12 + (var9 - var12) * var7));
      this.height = (float)((int)(var11 + (var10 - var11) * var8));
      var1 = var3.mPositionType;
      if (var1 != 1) {
         if (var1 != 2) {
            if (Float.isNaN(var3.mPercentX)) {
               var7 = var6;
            } else {
               var7 = var3.mPercentX;
            }

            var9 = var5.x;
            var8 = var4.x;
            this.x = var7 * (var9 - var8) + var8;
            if (!Float.isNaN(var3.mPercentY)) {
               var6 = var3.mPercentY;
            }

            var8 = var5.y;
            var7 = var4.y;
            this.y = var6 * (var8 - var7) + var7;
         } else {
            if (Float.isNaN(var3.mPercentX)) {
               var8 = var5.x;
               var7 = var4.x;
               var7 = (var8 - var7) * var6 + var7;
            } else {
               var9 = var3.mPercentX;
               var7 = Math.min(var8, var7) * var9;
            }

            this.x = var7;
            if (Float.isNaN(var3.mPercentY)) {
               var8 = var5.y;
               var7 = var4.y;
               var6 = var6 * (var8 - var7) + var7;
            } else {
               var6 = var3.mPercentY;
            }

            this.y = var6;
         }
      } else {
         if (Float.isNaN(var3.mPercentX)) {
            var7 = var6;
         } else {
            var7 = var3.mPercentX;
         }

         var9 = var5.x;
         var8 = var4.x;
         this.x = var7 * (var9 - var8) + var8;
         if (!Float.isNaN(var3.mPercentY)) {
            var6 = var3.mPercentY;
         }

         var8 = var5.y;
         var7 = var4.y;
         this.y = var6 * (var8 - var7) + var7;
      }

      this.mAnimateRelativeTo = var4.mAnimateRelativeTo;
      this.mKeyFrameEasing = Easing.getInterpolator(var3.mTransitionEasing);
      this.mPathMotionArc = var3.mPathMotionArc;
   }

   void initScreen(int var1, int var2, KeyPosition var3, MotionPaths var4, MotionPaths var5) {
      float var6 = (float)var3.mFramePosition / 100.0F;
      this.time = var6;
      this.mDrawPath = var3.mDrawPath;
      float var7;
      if (Float.isNaN(var3.mPercentWidth)) {
         var7 = var6;
      } else {
         var7 = var3.mPercentWidth;
      }

      float var8;
      if (Float.isNaN(var3.mPercentHeight)) {
         var8 = var6;
      } else {
         var8 = var3.mPercentHeight;
      }

      float var20 = var5.width;
      float var10 = var4.width;
      float var19 = var5.height;
      float var9 = var4.height;
      this.position = this.time;
      float var15 = var4.x;
      float var16 = var10 / 2.0F;
      float var14 = var4.y;
      float var12 = var9 / 2.0F;
      float var17 = var5.x;
      float var18 = var20 / 2.0F;
      float var11 = var5.y;
      float var13 = var19 / 2.0F;
      var7 = (var20 - var10) * var7;
      this.x = (float)((int)(var15 + (var17 + var18 - (var16 + var15)) * var6 - var7 / 2.0F));
      var8 = (var19 - var9) * var8;
      this.y = (float)((int)(var14 + (var11 + var13 - (var14 + var12)) * var6 - var8 / 2.0F));
      this.width = (float)((int)(var10 + var7));
      this.height = (float)((int)(var9 + var8));
      this.mMode = 2;
      if (!Float.isNaN(var3.mPercentX)) {
         var1 = (int)((float)var1 - this.width);
         this.x = (float)((int)(var3.mPercentX * (float)var1));
      }

      if (!Float.isNaN(var3.mPercentY)) {
         var1 = (int)((float)var2 - this.height);
         this.y = (float)((int)(var3.mPercentY * (float)var1));
      }

      this.mAnimateRelativeTo = this.mAnimateRelativeTo;
      this.mKeyFrameEasing = Easing.getInterpolator(var3.mTransitionEasing);
      this.mPathMotionArc = var3.mPathMotionArc;
   }

   void setBounds(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   void setDpDt(float var1, float var2, float[] var3, int[] var4, double[] var5, double[] var6) {
      int var14 = 0;
      float var13 = 0.0F;
      float var11 = 0.0F;
      float var12 = 0.0F;

      float var10;
      for (var10 = 0.0F; var14 < var4.length; var14++) {
         float var9 = (float)var5[var14];
         double var7 = var6[var14];
         int var15 = var4[var14];
         if (var15 != 1) {
            if (var15 != 2) {
               if (var15 != 3) {
                  if (var15 == 4) {
                     var10 = var9;
                  }
               } else {
                  var11 = var9;
               }
            } else {
               var12 = var9;
            }
         } else {
            var13 = var9;
         }
      }

      float var16 = var13 - 0.0F * var11 / 2.0F;
      var12 -= 0.0F * var10 / 2.0F;
      var3[0] = var16 * (1.0F - var1) + (var11 * 1.0F + var16) * var1 + 0.0F;
      var3[1] = var12 * (1.0F - var2) + (var10 * 1.0F + var12) * var2 + 0.0F;
   }

   void setView(float var1, View var2, int[] var3, double[] var4, double[] var5, double[] var6, boolean var7) {
      float var26 = this.x;
      float var25 = this.y;
      float var28 = this.width;
      float var27 = this.height;
      if (var3.length != 0 && this.mTempValue.length <= var3[var3.length - 1]) {
         int var33 = var3[var3.length - 1] + 1;
         this.mTempValue = new double[var33];
         this.mTempDelta = new double[var33];
      }

      Arrays.fill(this.mTempValue, Double.NaN);

      for (int var59 = 0; var59 < var3.length; var59++) {
         this.mTempValue[var3[var59]] = var4[var59];
         this.mTempDelta[var3[var59]] = var5[var59];
      }

      float var22 = Float.NaN;
      int var60 = 0;
      float var30 = 0.0F;
      float var29 = 0.0F;
      float var32 = 0.0F;
      float var31 = 0.0F;

      while (true) {
         double[] var45 = this.mTempValue;
         if (var60 >= var45.length) {
            MotionController var48 = this.mRelativeToController;
            float var53;
            if (var48 != null) {
               float[] var46 = new float[2];
               float[] var47 = new float[2];
               var48.getCenter((double)var1, var46, var47);
               var1 = var46[0];
               var53 = var46[1];
               var31 = var47[0];
               float var55 = var47[1];
               double var12 = (double)var1;
               double var49 = (double)var26;
               double var10 = (double)var25;
               var1 = (float)(var12 + Math.sin(var10) * var49 - (double)(var28 / 2.0F));
               var53 = (float)((double)var53 - Math.cos(var10) * var49 - (double)(var27 / 2.0F));
               var12 = (double)var31;
               double var20 = (double)var30;
               double var14 = Math.sin(var10);
               double var18 = Math.cos(var10);
               double var16 = (double)var29;
               var25 = (float)(var12 + var14 * var20 + var18 * var49 * var16);
               var55 = (float)((double)var55 - var20 * Math.cos(var10) + var49 * Math.sin(var10) * var16);
               if (var5.length >= 2) {
                  var5[0] = (double)var25;
                  var5[1] = (double)var55;
               }

               if (!Float.isNaN(var22)) {
                  var2.setRotation((float)((double)var22 + Math.toDegrees(Math.atan2((double)var55, (double)var25))));
               }
            } else {
               var1 = var26;
               var53 = var25;
               if (!Float.isNaN(var22)) {
                  var1 = var32 / 2.0F;
                  var53 = var31 / 2.0F;
                  var2.setRotation((float)((double)0.0F + (double)var22 + Math.toDegrees(Math.atan2((double)(var29 + var53), (double)(var30 + var1)))));
                  var53 = var25;
                  var1 = var26;
               }
            }

            boolean var61 = false;
            if (var2 instanceof FloatLayout) {
               ((FloatLayout)var2).layout(var1, var53, var28 + var1, var53 + var27);
               return;
            }

            var1 += 0.5F;
            int var34 = (int)var1;
            var22 = var53 + 0.5F;
            int var35 = (int)var22;
            int var36 = (int)(var1 + var28);
            int var37 = (int)(var22 + var27);
            int var39 = var36 - var34;
            int var38 = var37 - var35;
            if (var39 != var2.getMeasuredWidth() || var38 != var2.getMeasuredHeight()) {
               var61 = true;
            }

            if (var61 || var7) {
               var2.measure(MeasureSpec.makeMeasureSpec(var39, 1073741824), MeasureSpec.makeMeasureSpec(var38, 1073741824));
            }

            var2.layout(var34, var35, var36, var37);
            return;
         }

         boolean var40 = Double.isNaN(var45[var60]);
         double var8 = 0.0;
         if (!var40 || var6 != null && var6[var60] != 0.0) {
            if (var6 != null) {
               var8 = var6[var60];
            }

            if (!Double.isNaN(this.mTempValue[var60])) {
               var8 += this.mTempValue[var60];
            }

            float var23 = (float)var8;
            float var24 = (float)this.mTempDelta[var60];
            if (var60 != 1) {
               if (var60 != 2) {
                  if (var60 != 3) {
                     if (var60 != 4) {
                        if (var60 == 5) {
                           var22 = var23;
                        }
                     } else {
                        var27 = var23;
                        var31 = var24;
                     }
                  } else {
                     var28 = var23;
                     var32 = var24;
                  }
               } else {
                  var25 = var23;
                  var29 = var24;
               }
            } else {
               var30 = var24;
               var26 = var23;
            }
         }

         var60++;
      }
   }

   public void setupRelative(MotionController var1, MotionPaths var2) {
      double var5 = (double)(this.x + this.width / 2.0F - var2.x - var2.width / 2.0F);
      double var3 = (double)(this.y + this.height / 2.0F - var2.y - var2.height / 2.0F);
      this.mRelativeToController = var1;
      this.x = (float)Math.hypot(var3, var5);
      if (Float.isNaN(this.mRelativeAngle)) {
         this.y = (float)(Math.atan2(var3, var5) + (Math.PI / 2));
      } else {
         this.y = (float)Math.toRadians((double)this.mRelativeAngle);
      }
   }
}
