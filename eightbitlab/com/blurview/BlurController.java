package eightbitlab.com.blurview;

import android.graphics.Canvas;

interface BlurController extends BlurViewFacade {
   float DEFAULT_BLUR_RADIUS = 16.0F;
   float DEFAULT_SCALE_FACTOR = 8.0F;

   void destroy();

   boolean draw(Canvas var1);

   void updateBlurViewSize();
}
