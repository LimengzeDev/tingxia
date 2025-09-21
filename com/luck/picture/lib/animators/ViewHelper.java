package com.luck.picture.lib.animators;

import android.view.View;
import androidx.core.view.ViewCompat;

public final class ViewHelper {
   public static void clear(View var0) {
      var0.setAlpha(1.0F);
      var0.setScaleY(1.0F);
      var0.setScaleX(1.0F);
      var0.setTranslationY(0.0F);
      var0.setTranslationX(0.0F);
      var0.setRotation(0.0F);
      var0.setRotationY(0.0F);
      var0.setRotationX(0.0F);
      var0.setPivotY((float)(var0.getMeasuredHeight() / 2));
      var0.setPivotX((float)(var0.getMeasuredWidth() / 2));
      ViewCompat.animate(var0).setInterpolator(null).setStartDelay(0L);
   }
}
