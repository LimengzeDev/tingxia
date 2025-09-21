package androidx.constraintlayout.motion.utils;

import android.view.View;

public class ViewState {
   public int bottom;
   public int left;
   public int right;
   public float rotation;
   public int top;

   public void getState(View var1) {
      this.left = var1.getLeft();
      this.top = var1.getTop();
      this.right = var1.getRight();
      this.bottom = var1.getBottom();
      this.rotation = var1.getRotation();
   }

   public int height() {
      return this.bottom - this.top;
   }

   public int width() {
      return this.right - this.left;
   }
}
