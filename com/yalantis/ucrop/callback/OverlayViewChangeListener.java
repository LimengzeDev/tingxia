package com.yalantis.ucrop.callback;

import android.graphics.RectF;

public interface OverlayViewChangeListener {
   void onCropRectUpdated(RectF var1);

   void postTranslate(float var1, float var2);
}
