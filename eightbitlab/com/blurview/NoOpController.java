package eightbitlab.com.blurview;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

class NoOpController implements BlurController {
   @Override
   public void destroy() {
   }

   @Override
   public boolean draw(Canvas var1) {
      return true;
   }

   @Override
   public BlurViewFacade setBlurAlgorithm(BlurAlgorithm var1) {
      return this;
   }

   @Override
   public BlurViewFacade setBlurAutoUpdate(boolean var1) {
      return this;
   }

   @Override
   public BlurViewFacade setBlurEnabled(boolean var1) {
      return this;
   }

   @Override
   public BlurViewFacade setBlurRadius(float var1) {
      return this;
   }

   @Override
   public BlurViewFacade setFrameClearDrawable(Drawable var1) {
      return this;
   }

   @Override
   public BlurViewFacade setHasFixedTransformationMatrix(boolean var1) {
      return this;
   }

   @Override
   public BlurViewFacade setOverlayColor(int var1) {
      return this;
   }

   @Override
   public void updateBlurViewSize() {
   }
}
