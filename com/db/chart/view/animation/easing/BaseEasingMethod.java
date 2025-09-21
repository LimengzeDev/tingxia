package com.db.chart.view.animation.easing;

public abstract class BaseEasingMethod {
   public static final int ENTER = 0;
   public static final int EXIT = 2;
   public static final int UPDATE = 1;
   private static int mState;

   protected abstract float easeIn(float var1);

   protected abstract float easeInOut(float var1);

   protected abstract float easeOut(float var1);

   public int getState() {
      return mState;
   }

   public float next(float var1) {
      int var2 = mState;
      if (var2 == 0) {
         return this.easeOut(var1);
      } else if (var2 == 1) {
         return this.easeInOut(var1);
      } else {
         return var2 == 2 ? this.easeIn(var1) : 1.0F;
      }
   }

   public void setState(int var1) {
      mState = var1;
   }
}
