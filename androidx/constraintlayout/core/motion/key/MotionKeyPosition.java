package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.utils.FloatRect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues$PositionType$-CC;
import java.util.HashMap;
import java.util.HashSet;

public class MotionKeyPosition extends MotionKey {
   static final int KEY_TYPE = 2;
   static final String NAME = "KeyPosition";
   protected static final float SELECTION_SLOPE = 20.0F;
   public static final int TYPE_CARTESIAN = 0;
   public static final int TYPE_PATH = 1;
   public static final int TYPE_SCREEN = 2;
   public float mAltPercentX;
   public float mAltPercentY;
   private float mCalculatedPositionX;
   private float mCalculatedPositionY;
   public int mCurveFit = UNSET;
   public int mDrawPath;
   public int mPathMotionArc;
   public float mPercentHeight;
   public float mPercentWidth;
   public float mPercentX;
   public float mPercentY;
   public int mPositionType;
   public String mTransitionEasing = null;

   public MotionKeyPosition() {
      this.mPathMotionArc = UNSET;
      this.mDrawPath = 0;
      this.mPercentWidth = Float.NaN;
      this.mPercentHeight = Float.NaN;
      this.mPercentX = Float.NaN;
      this.mPercentY = Float.NaN;
      this.mAltPercentX = Float.NaN;
      this.mAltPercentY = Float.NaN;
      this.mPositionType = 0;
      this.mCalculatedPositionX = Float.NaN;
      this.mCalculatedPositionY = Float.NaN;
      this.mType = 2;
   }

   private void calcCartesianPosition(float var1, float var2, float var3, float var4) {
      float var7 = var3 - var1;
      float var8 = var4 - var2;
      boolean var9 = Float.isNaN(this.mPercentX);
      float var6 = 0.0F;
      if (var9) {
         var3 = 0.0F;
      } else {
         var3 = this.mPercentX;
      }

      if (Float.isNaN(this.mAltPercentY)) {
         var4 = 0.0F;
      } else {
         var4 = this.mAltPercentY;
      }

      float var5;
      if (Float.isNaN(this.mPercentY)) {
         var5 = 0.0F;
      } else {
         var5 = this.mPercentY;
      }

      if (!Float.isNaN(this.mAltPercentX)) {
         var6 = this.mAltPercentX;
      }

      this.mCalculatedPositionX = (float)((int)(var1 + var3 * var7 + var6 * var8));
      this.mCalculatedPositionY = (float)((int)(var2 + var7 * var4 + var8 * var5));
   }

   private void calcPathPosition(float var1, float var2, float var3, float var4) {
      var3 -= var1;
      float var7 = var4 - var2;
      var4 = -var7;
      float var5 = this.mPercentX;
      float var6 = this.mPercentY;
      this.mCalculatedPositionX = var1 + var3 * var5 + var4 * var6;
      this.mCalculatedPositionY = var2 + var7 * var5 + var3 * var6;
   }

   private void calcScreenPosition(int var1, int var2) {
      float var3 = (float)(var1 - 0);
      float var5 = this.mPercentX;
      float var4 = (float)0;
      this.mCalculatedPositionX = var3 * var5 + var4;
      this.mCalculatedPositionY = (float)(var2 - 0) * var5 + var4;
   }

   @Override
   public void addValues(HashMap<String, SplineSet> var1) {
   }

   void calcPosition(int var1, int var2, float var3, float var4, float var5, float var6) {
      int var7 = this.mPositionType;
      if (var7 != 1) {
         if (var7 != 2) {
            this.calcCartesianPosition(var3, var4, var5, var6);
         } else {
            this.calcScreenPosition(var1, var2);
         }
      } else {
         this.calcPathPosition(var3, var4, var5, var6);
      }
   }

   @Override
   public MotionKey clone() {
      return new MotionKeyPosition().copy(this);
   }

   @Override
   public MotionKey copy(MotionKey var1) {
      super.copy(var1);
      MotionKeyPosition var2 = (MotionKeyPosition)var1;
      this.mTransitionEasing = var2.mTransitionEasing;
      this.mPathMotionArc = var2.mPathMotionArc;
      this.mDrawPath = var2.mDrawPath;
      this.mPercentWidth = var2.mPercentWidth;
      this.mPercentHeight = Float.NaN;
      this.mPercentX = var2.mPercentX;
      this.mPercentY = var2.mPercentY;
      this.mAltPercentX = var2.mAltPercentX;
      this.mAltPercentY = var2.mAltPercentY;
      this.mCalculatedPositionX = var2.mCalculatedPositionX;
      this.mCalculatedPositionY = var2.mCalculatedPositionY;
      return this;
   }

   @Override
   public void getAttributeNames(HashSet<String> var1) {
   }

   @Override
   public int getId(String var1) {
      return TypedValues$PositionType$-CC.getId(var1);
   }

   float getPositionX() {
      return this.mCalculatedPositionX;
   }

   float getPositionY() {
      return this.mCalculatedPositionY;
   }

   public boolean intersects(int var1, int var2, FloatRect var3, FloatRect var4, float var5, float var6) {
      this.calcPosition(var1, var2, var3.centerX(), var3.centerY(), var4.centerX(), var4.centerY());
      return Math.abs(var5 - this.mCalculatedPositionX) < 20.0F && Math.abs(var6 - this.mCalculatedPositionY) < 20.0F;
   }

   public void positionAttributes(MotionWidget var1, FloatRect var2, FloatRect var3, float var4, float var5, String[] var6, float[] var7) {
      int var8 = this.mPositionType;
      if (var8 != 1) {
         if (var8 != 2) {
            this.positionCartAttributes(var2, var3, var4, var5, var6, var7);
         } else {
            this.positionScreenAttributes(var1, var2, var3, var4, var5, var6, var7);
         }
      } else {
         this.positionPathAttributes(var2, var3, var4, var5, var6, var7);
      }
   }

   void positionCartAttributes(FloatRect var1, FloatRect var2, float var3, float var4, String[] var5, float[] var6) {
      float var8 = var1.centerX();
      float var7 = var1.centerY();
      float var9 = var2.centerX();
      float var10 = var2.centerY();
      var9 -= var8;
      var10 -= var7;
      if (var5[0] != null) {
         if ("percentX".equals(var5[0])) {
            var6[0] = (var3 - var8) / var9;
            var6[1] = (var4 - var7) / var10;
         } else {
            var6[1] = (var3 - var8) / var9;
            var6[0] = (var4 - var7) / var10;
         }
      } else {
         var5[0] = "percentX";
         var6[0] = (var3 - var8) / var9;
         var5[1] = "percentY";
         var6[1] = (var4 - var7) / var10;
      }
   }

   void positionPathAttributes(FloatRect var1, FloatRect var2, float var3, float var4, String[] var5, float[] var6) {
      float var7 = var1.centerX();
      float var9 = var1.centerY();
      float var10 = var2.centerX();
      float var8 = var2.centerY();
      var10 -= var7;
      float var11 = var8 - var9;
      var8 = (float)Math.hypot((double)var10, (double)var11);
      if ((double)var8 < 1.0E-4) {
         System.out.println("distance ~ 0");
         var6[0] = 0.0F;
         var6[1] = 0.0F;
      } else {
         var10 /= var8;
         var11 /= var8;
         var4 -= var9;
         var7 = var3 - var7;
         var3 = (var10 * var4 - var7 * var11) / var8;
         var4 = (var10 * var7 + var11 * var4) / var8;
         if (var5[0] != null) {
            if ("percentX".equals(var5[0])) {
               var6[0] = var4;
               var6[1] = var3;
            }
         } else {
            var5[0] = "percentX";
            var5[1] = "percentY";
            var6[0] = var4;
            var6[1] = var3;
         }
      }
   }

   void positionScreenAttributes(MotionWidget var1, FloatRect var2, FloatRect var3, float var4, float var5, String[] var6, float[] var7) {
      var2.centerX();
      var2.centerY();
      var3.centerX();
      var3.centerY();
      var1 = var1.getParent();
      int var9 = var1.getWidth();
      int var8 = var1.getHeight();
      if (var6[0] != null) {
         if ("percentX".equals(var6[0])) {
            var7[0] = var4 / (float)var9;
            var7[1] = var5 / (float)var8;
         } else {
            var7[1] = var4 / (float)var9;
            var7[0] = var5 / (float)var8;
         }
      } else {
         var6[0] = "percentX";
         var7[0] = var4 / (float)var9;
         var6[1] = "percentY";
         var7[1] = var5 / (float)var8;
      }
   }

   @Override
   public boolean setValue(int var1, float var2) {
      switch (var1) {
         case 503:
            this.mPercentWidth = var2;
            break;
         case 504:
            this.mPercentHeight = var2;
            break;
         case 505:
            this.mPercentWidth = var2;
            this.mPercentHeight = var2;
            break;
         case 506:
            this.mPercentX = var2;
            break;
         case 507:
            this.mPercentY = var2;
            break;
         default:
            return super.setValue(var1, var2);
      }

      return true;
   }

   @Override
   public boolean setValue(int var1, int var2) {
      if (var1 != 100) {
         if (var1 != 508) {
            if (var1 != 510) {
               return super.setValue(var1, var2);
            }

            this.mPositionType = var2;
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
      if (var1 != 501) {
         return super.setValue(var1, var2);
      } else {
         this.mTransitionEasing = var2.toString();
         return true;
      }
   }
}
