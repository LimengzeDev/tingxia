package eightbitlab.com.blurview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;

public class BlurView extends FrameLayout {
   private static final String TAG = "BlurView";
   BlurController blurController = new NoOpController();
   private int overlayColor;

   public BlurView(Context var1) {
      super(var1);
      this.init(null, 0);
   }

   public BlurView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init(var2, 0);
   }

   public BlurView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var2, var3);
   }

   private void init(AttributeSet var1, int var2) {
      TypedArray var3 = this.getContext().obtainStyledAttributes(var1, R.styleable.BlurView, var2, 0);
      this.overlayColor = var3.getColor(R.styleable.BlurView_blurOverlayColor, 0);
      var3.recycle();
   }

   public void draw(Canvas var1) {
      if (this.blurController.draw(var1)) {
         super.draw(var1);
      }
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (!this.isHardwareAccelerated()) {
         Log.e(TAG, "BlurView can't be used in not hardware-accelerated window!");
      } else {
         this.blurController.setBlurAutoUpdate(true);
      }
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.blurController.setBlurAutoUpdate(false);
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.blurController.updateBlurViewSize();
   }

   public BlurViewFacade setBlurAutoUpdate(boolean var1) {
      return this.blurController.setBlurAutoUpdate(var1);
   }

   public BlurViewFacade setBlurEnabled(boolean var1) {
      return this.blurController.setBlurEnabled(var1);
   }

   public BlurViewFacade setBlurRadius(float var1) {
      return this.blurController.setBlurRadius(var1);
   }

   public BlurViewFacade setOverlayColor(int var1) {
      this.overlayColor = var1;
      return this.blurController.setOverlayColor(var1);
   }

   public BlurViewFacade setupWith(ViewGroup var1) {
      BlockingBlurController var2 = new BlockingBlurController(this, var1, this.overlayColor);
      this.blurController.destroy();
      this.blurController = var2;
      return var2;
   }
}
