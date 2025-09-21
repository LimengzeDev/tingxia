package eightbitlab.com.blurview;

import android.graphics.drawable.Drawable;

public interface BlurViewFacade {
   BlurViewFacade setBlurAlgorithm(BlurAlgorithm var1);

   BlurViewFacade setBlurAutoUpdate(boolean var1);

   BlurViewFacade setBlurEnabled(boolean var1);

   BlurViewFacade setBlurRadius(float var1);

   BlurViewFacade setFrameClearDrawable(Drawable var1);

   BlurViewFacade setHasFixedTransformationMatrix(boolean var1);

   BlurViewFacade setOverlayColor(int var1);
}
