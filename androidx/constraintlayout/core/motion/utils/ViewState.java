package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.MotionWidget;

public class ViewState {
   public int bottom;
   public int left;
   public int right;
   public float rotation;
   public int top;

   public void getState(MotionWidget var1) {
      this.left = var1.getLeft();
      this.top = var1.getTop();
      this.right = var1.getRight();
      this.bottom = var1.getBottom();
      this.rotation = (float)((int)var1.getRotationZ());
   }

   public int height() {
      return this.bottom - this.top;
   }

   public int width() {
      return this.right - this.left;
   }
}
