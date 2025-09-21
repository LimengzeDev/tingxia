package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.utils.Easing;
import java.util.Arrays;
import java.util.HashMap;

public class MotionPaths implements Comparable<MotionPaths> {
   public static final int CARTESIAN = 0;
   public static final boolean DEBUG = false;
   static final int OFF_HEIGHT = 4;
   static final int OFF_PATH_ROTATE = 5;
   static final int OFF_POSITION = 0;
   static final int OFF_WIDTH = 3;
   static final int OFF_X = 1;
   static final int OFF_Y = 2;
   public static final boolean OLD_WAY = false;
   public static final int PERPENDICULAR = 1;
   public static final int SCREEN = 2;
   public static final String TAG = "MotionPaths";
   static String[] names = new String[]{"position", "x", "y", "width", "height", "pathRotate"};
   HashMap<String, CustomVariable> customAttributes;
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
   Motion mRelativeToController;
   double[] mTempDelta;
   double[] mTempValue;
   float position;
   float time;
   float width;
   float x;
   float y;

   public MotionPaths() {
      this.mPathMotionArc = -1;
      this.mAnimateRelativeTo = -1;
      this.mRelativeAngle = Float.NaN;
      this.mRelativeToController = null;
      this.customAttributes = new HashMap<>();
      this.mMode = 0;
      this.mTempValue = new double[18];
      this.mTempDelta = new double[18];
   }

   public MotionPaths(int var1, int var2, MotionKeyPosition var3, MotionPaths var4, MotionPaths var5) {
      this.mPathMotionArc = -1;
      this.mAnimateRelativeTo = -1;
      this.mRelativeAngle = Float.NaN;
      this.mRelativeToController = null;
      this.customAttributes = new HashMap<>();
      this.mMode = 0;
      this.mTempValue = new double[18];
      this.mTempDelta = new double[18];
      if (var4.mAnimateRelativeTo != -1) {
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
      boolean var4 = true;
      boolean var3 = true;
      if (!var5 && !Float.isNaN(var2)) {
         if (!(Math.abs(var1 - var2) > 1.0E-6F)) {
            var3 = false;
         }

         return var3;
      } else {
         if (Float.isNaN(var1) != Float.isNaN(var2)) {
            var3 = var4;
         } else {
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

   public void applyParameters(MotionWidget var1) {
      this.mKeyFrameEasing = Easing.getInterpolator(var1.motion.mTransitionEasing);
      this.mPathMotionArc = var1.motion.mPathMotionArc;
      this.mAnimateRelativeTo = var1.motion.mAnimateRelativeTo;
      this.mPathRotate = var1.motion.mPathRotate;
      this.mDrawPath = var1.motion.mDrawPath;
      this.mAnimateCircleAngleTo = var1.motion.mAnimateCircleAngleTo;
      this.mProgress = var1.propertySet.mProgress;
      this.mRelativeAngle = 0.0F;

      for (String var3 : var1.getCustomAttributeNames()) {
         CustomVariable var4 = var1.getCustomAttribute(var3);
         if (var4 != null && var4.isContinuous()) {
            this.customAttributes.put(var3, var4);
         }
      }
   }

   public int compareTo(MotionPaths var1) {
      return Float.compare(this.position, var1.position);
   }

   public void configureRelativeTo(Motion var1) {
      var1.getPos((double)this.mProgress);
   }

   void different(MotionPaths var1, boolean[] var2, String[] var3, boolean var4) {
      boolean var6 = this.diff(this.x, var1.x);
      boolean var7 = this.diff(this.y, var1.y);
      var2[0] |= this.diff(this.position, var1.position);
      boolean var8 = var2[1];
      boolean var5 = var6 | var7 | var4;
      var2[1] = var8 | var5;
      var2[2] |= var5;
      var2[3] |= this.diff(this.width, var1.width);
      var4 = var2[4];
      var2[4] = this.diff(this.height, var1.height) | var4;
   }

   void fillStandard(double[] var1, int[] var2) {
      float var7 = this.position;
      int var9 = 0;
      float var3 = this.x;
      float var8 = this.y;
      float var4 = this.width;
      float var5 = this.height;
      float var6 = this.mPathRotate;
      int var10 = 0;

      while (var9 < var2.length) {
         int var11 = var10;
         if (var2[var9] < 6) {
            var11 = var2[var9];
            var1[var10] = (double)new float[]{var7, var3, var8, var4, var5, var6}[var11];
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

      Motion var21 = this.mRelativeToController;
      float var16 = var13;
      float var22 = var12;
      if (var21 != null) {
         float[] var20 = new float[2];
         var21.getCenter(var1, var20, new float[2]);
         var16 = var20[0];
         var22 = var20[1];
         double var7 = (double)var16;
         var1 = (double)var13;
         double var9 = (double)var12;
         var12 = (float)(var7 + Math.sin(var9) * var1 - (double)(var15 / 2.0F));
         var22 = (float)((double)var22 - var1 * Math.cos(var9) - (double)(var14 / 2.0F));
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
      Motion var33 = this.mRelativeToController;
      if (var33 != null) {
         float[] var32 = new float[2];
         float[] var31 = new float[2];
         var33.getCenter(var1, var32, var31);
         var27 = var32[0];
         var26 = var32[1];
         var36 = var31[0];
         var39 = var31[1];
         double var8 = (double)var27;
         double var10 = (double)var20;
         var1 = (double)var21;
         var20 = (float)(var8 + Math.sin(var1) * var10 - (double)(var23 / 2.0F));
         var21 = (float)((double)var26 - var10 * Math.cos(var1) - (double)(var22 / 2.0F));
         var10 = (double)var36;
         double var16 = (double)var25;
         double var14 = Math.sin(var1);
         double var12 = Math.cos(var1);
         var8 = (double)var24;
         var36 = (float)(var10 + var14 * var16 + var12 * var8);
         var24 = (float)((double)var39 - var16 * Math.cos(var1) + Math.sin(var1) * var8);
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

      Motion var20 = this.mRelativeToController;
      float var16 = var13;
      float var22 = var12;
      if (var20 != null) {
         float[] var21 = new float[2];
         var20.getCenter(var1, var21, new float[2]);
         var16 = var21[0];
         var22 = var21[1];
         var1 = (double)var16;
         double var9 = (double)var13;
         double var7 = (double)var12;
         var16 = (float)(var1 + Math.sin(var7) * var9 - (double)(var15 / 2.0F));
         var22 = (float)((double)var22 - var9 * Math.cos(var7) - (double)(var14 / 2.0F));
      }

      var5[var6] = var16 + var15 / 2.0F + 0.0F;
      var5[var6 + 1] = var22 + var14 / 2.0F + 0.0F;
   }

   int getCustomData(String var1, double[] var2, int var3) {
      CustomVariable var7 = this.customAttributes.get(var1);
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
      CustomVariable var2 = this.customAttributes.get(var1);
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

      Motion var19 = this.mRelativeToController;
      float var16 = var13;
      float var22 = var12;
      if (var19 != null) {
         var16 = var19.getCenterX();
         var22 = this.mRelativeToController.getCenterY();
         double var7 = (double)var16;
         double var9 = (double)var13;
         double var5 = (double)var12;
         var16 = (float)(var7 + Math.sin(var5) * var9 - (double)(var15 / 2.0F));
         var22 = (float)((double)var22 - var9 * Math.cos(var5) - (double)(var14 / 2.0F));
      }

      var12 = var15 + var16;
      var13 = var14 + var22;
      Float.isNaN(Float.NaN);
      Float.isNaN(Float.NaN);
      int var27 = var4 + 1;
      var3[var4] = var16 + 0.0F;
      var4 = var27 + 1;
      var3[var27] = var22 + 0.0F;
      int var30 = var4 + 1;
      var3[var4] = var12 + 0.0F;
      var27 = var30 + 1;
      var3[var30] = var22 + 0.0F;
      var4 = var27 + 1;
      var3[var27] = var12 + 0.0F;
      var27 = var4 + 1;
      var3[var4] = var13 + 0.0F;
      var3[var27] = var16 + 0.0F;
      var3[var27 + 1] = var13 + 0.0F;
   }

   boolean hasCustomData(String var1) {
      return this.customAttributes.containsKey(var1);
   }

   void initCartesian(MotionKeyPosition var1, MotionPaths var2, MotionPaths var3) {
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
      float var12 = var2.width;
      float var11 = var3.height;
      float var7 = var2.height;
      this.position = this.time;
      float var14 = var2.x;
      float var8 = var12 / 2.0F;
      float var13 = var2.y;
      float var15 = var7 / 2.0F;
      float var18 = var3.x;
      float var17 = var10 / 2.0F;
      float var16 = var3.y;
      float var9 = var11 / 2.0F;
      var8 = var18 + var17 - (var8 + var14);
      var9 = var16 + var9 - (var13 + var15);
      var6 = (var10 - var12) * var6;
      var10 = var6 / 2.0F;
      this.x = (float)((int)(var14 + var8 * var4 - var10));
      var5 = (var11 - var7) * var5;
      var11 = var5 / 2.0F;
      this.y = (float)((int)(var13 + var9 * var4 - var11));
      this.width = (float)((int)(var12 + var6));
      this.height = (float)((int)(var7 + var5));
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
      this.y = (float)((int)(var2.y + var8 * var6 + var9 * var4 - var11));
      this.mKeyFrameEasing = Easing.getInterpolator(var1.mTransitionEasing);
      this.mPathMotionArc = var1.mPathMotionArc;
   }

   void initPath(MotionKeyPosition var1, MotionPaths var2, MotionPaths var3) {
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

      float var15 = var3.width;
      float var16 = var2.width;
      float var12 = var3.height;
      float var8 = var2.height;
      this.position = this.time;
      if (!Float.isNaN(var1.mPercentX)) {
         var4 = var1.mPercentX;
      }

      float var17 = var2.x;
      float var11 = var2.width;
      float var19 = var11 / 2.0F;
      float var10 = var2.y;
      float var9 = var2.height;
      float var18 = var9 / 2.0F;
      float var7 = var3.x;
      float var20 = var3.width / 2.0F;
      float var14 = var3.y;
      float var13 = var3.height / 2.0F;
      var7 = var7 + var20 - (var19 + var17);
      var14 = var14 + var13 - (var18 + var10);
      var13 = var7 * var4;
      var16 = (var15 - var16) * var6;
      var6 = var16 / 2.0F;
      this.x = (float)((int)(var17 + var13 - var6));
      var15 = var4 * var14;
      var4 = (var12 - var8) * var5;
      var5 = var4 / 2.0F;
      this.y = (float)((int)(var10 + var15 - var5));
      this.width = (float)((int)(var11 + var16));
      this.height = (float)((int)(var9 + var4));
      if (Float.isNaN(var1.mPercentY)) {
         var4 = 0.0F;
      } else {
         var4 = var1.mPercentY;
      }

      var8 = -var14;
      this.mMode = 1;
      var6 = (float)((int)(var2.x + var13 - var6));
      this.x = var6;
      var5 = (float)((int)(var2.y + var15 - var5));
      this.y = var5;
      this.x = var6 + var8 * var4;
      this.y = var5 + var7 * var4;
      this.mAnimateRelativeTo = this.mAnimateRelativeTo;
      this.mKeyFrameEasing = Easing.getInterpolator(var1.mTransitionEasing);
      this.mPathMotionArc = var1.mPathMotionArc;
   }

   void initPolar(int var1, int var2, MotionKeyPosition var3, MotionPaths var4, MotionPaths var5) {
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

      float var12 = var5.width;
      float var9 = var4.width;
      float var11 = var5.height;
      float var10 = var4.height;
      this.position = this.time;
      this.width = (float)((int)(var9 + (var12 - var9) * var7));
      this.height = (float)((int)(var10 + (var11 - var10) * var8));
      var1 = var3.mPositionType;
      if (var1 != 1) {
         if (var1 != 2) {
            if (Float.isNaN(var3.mPercentX)) {
               var7 = var6;
            } else {
               var7 = var3.mPercentX;
            }

            var8 = var5.x;
            var9 = var4.x;
            this.x = var7 * (var8 - var9) + var9;
            if (!Float.isNaN(var3.mPercentY)) {
               var6 = var3.mPercentY;
            }

            var7 = var5.y;
            var8 = var4.y;
            this.y = var6 * (var7 - var8) + var8;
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
               var7 = var5.y;
               var8 = var4.y;
               var6 = var6 * (var7 - var8) + var8;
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

         var8 = var5.x;
         var9 = var4.x;
         this.x = var7 * (var8 - var9) + var9;
         if (!Float.isNaN(var3.mPercentY)) {
            var6 = var3.mPercentY;
         }

         var7 = var5.y;
         var8 = var4.y;
         this.y = var6 * (var7 - var8) + var8;
      }

      this.mAnimateRelativeTo = var4.mAnimateRelativeTo;
      this.mKeyFrameEasing = Easing.getInterpolator(var3.mTransitionEasing);
      this.mPathMotionArc = var3.mPathMotionArc;
   }

   void initScreen(int var1, int var2, MotionKeyPosition var3, MotionPaths var4, MotionPaths var5) {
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
      float var9 = var4.width;
      float var16 = var5.height;
      float var14 = var4.height;
      this.position = this.time;
      float var18 = var4.x;
      float var17 = var9 / 2.0F;
      float var13 = var4.y;
      float var11 = var14 / 2.0F;
      float var19 = var5.x;
      float var15 = var20 / 2.0F;
      float var12 = var5.y;
      float var10 = var16 / 2.0F;
      var7 = (var20 - var9) * var7;
      this.x = (float)((int)(var18 + (var19 + var15 - (var17 + var18)) * var6 - var7 / 2.0F));
      var8 = (var16 - var14) * var8;
      this.y = (float)((int)(var13 + (var12 + var10 - (var13 + var11)) * var6 - var8 / 2.0F));
      this.width = (float)((int)(var9 + var7));
      this.height = (float)((int)(var14 + var8));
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

   void setView(float var1, MotionWidget var2, int[] var3, double[] var4, double[] var5, double[] var6) {
      float var25 = this.x;
      float var24 = this.y;
      float var27 = this.width;
      float var26 = this.height;
      if (var3.length != 0 && this.mTempValue.length <= var3[var3.length - 1]) {
         int var32 = var3[var3.length - 1] + 1;
         this.mTempValue = new double[var32];
         this.mTempDelta = new double[var32];
      }

      Arrays.fill(this.mTempValue, Double.NaN);

      for (int var52 = 0; var52 < var3.length; var52++) {
         this.mTempValue[var3[var52]] = var4[var52];
         this.mTempDelta[var3[var52]] = var5[var52];
      }

      float var21 = Float.NaN;
      int var53 = 0;
      float var29 = 0.0F;
      float var28 = 0.0F;
      float var31 = 0.0F;
      float var30 = 0.0F;

      while (true) {
         double[] var38 = this.mTempValue;
         if (var53 >= var38.length) {
            Motion var41 = this.mRelativeToController;
            float var46;
            if (var41 != null) {
               float[] var39 = new float[2];
               float[] var40 = new float[2];
               var41.getCenter((double)var1, var39, var40);
               var1 = var39[0];
               var46 = var39[1];
               var30 = var40[0];
               float var48 = var40[1];
               double var11 = (double)var1;
               double var9 = (double)var25;
               double var42 = (double)var24;
               var1 = (float)(var11 + Math.sin(var42) * var9 - (double)(var27 / 2.0F));
               var46 = (float)((double)var46 - Math.cos(var42) * var9 - (double)(var26 / 2.0F));
               double var19 = (double)var30;
               var11 = (double)var29;
               double var15 = Math.sin(var42);
               double var13 = Math.cos(var42);
               double var17 = (double)var28;
               var24 = (float)(var19 + var15 * var11 + var13 * var9 * var17);
               var48 = (float)((double)var48 - var11 * Math.cos(var42) + var9 * Math.sin(var42) * var17);
               if (var5.length >= 2) {
                  var5[0] = (double)var24;
                  var5[1] = (double)var48;
               }

               if (!Float.isNaN(var21)) {
                  var2.setRotationZ((float)((double)var21 + Math.toDegrees(Math.atan2((double)var48, (double)var24))));
               }
            } else {
               var1 = var25;
               var46 = var24;
               if (!Float.isNaN(var21)) {
                  var1 = var31 / 2.0F;
                  var46 = var30 / 2.0F;
                  var2.setRotationZ((float)((double)0.0F + (double)var21 + Math.toDegrees(Math.atan2((double)(var28 + var46), (double)(var29 + var1)))));
                  var46 = var24;
                  var1 = var25;
               }
            }

            var1 += 0.5F;
            var53 = (int)var1;
            var21 = var46 + 0.5F;
            var2.layout(var53, (int)var21, (int)(var1 + var27), (int)(var21 + var26));
            return;
         }

         boolean var33 = Double.isNaN(var38[var53]);
         double var7 = 0.0;
         if (!var33 || var6 != null && var6[var53] != 0.0) {
            if (var6 != null) {
               var7 = var6[var53];
            }

            if (!Double.isNaN(this.mTempValue[var53])) {
               var7 += this.mTempValue[var53];
            }

            float var22 = (float)var7;
            float var23 = (float)this.mTempDelta[var53];
            if (var53 != 1) {
               if (var53 != 2) {
                  if (var53 != 3) {
                     if (var53 != 4) {
                        if (var53 == 5) {
                           var21 = var22;
                        }
                     } else {
                        var26 = var22;
                        var30 = var23;
                     }
                  } else {
                     var27 = var22;
                     var31 = var23;
                  }
               } else {
                  var24 = var22;
                  var28 = var23;
               }
            } else {
               var29 = var23;
               var25 = var22;
            }
         }

         var53++;
      }
   }

   public void setupRelative(Motion var1, MotionPaths var2) {
      double var3 = (double)(this.x + this.width / 2.0F - var2.x - var2.width / 2.0F);
      double var5 = (double)(this.y + this.height / 2.0F - var2.y - var2.height / 2.0F);
      this.mRelativeToController = var1;
      this.x = (float)Math.hypot(var5, var3);
      if (Float.isNaN(this.mRelativeAngle)) {
         this.y = (float)(Math.atan2(var5, var3) + (Math.PI / 2));
      } else {
         this.y = (float)Math.toRadians((double)this.mRelativeAngle);
      }
   }
}
