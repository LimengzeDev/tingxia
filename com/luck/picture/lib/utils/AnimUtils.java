package com.luck.picture.lib.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;

public class AnimUtils {
   public static final int DURATION = 250;

   public static void rotateArrow(ImageView var0, boolean var1) {
      float var2 = 0.0F;
      float var3 = 180.0F;
      if (!var1) {
         var2 = 180.0F;
         var3 = 0.0F;
      }

      ObjectAnimator var4 = ObjectAnimator.ofFloat(var0, "rotation", new float[]{var2, var3});
      var4.setDuration(250L);
      var4.setInterpolator(new LinearInterpolator());
      var4.start();
   }

   public static void selectZoom(View var0) {
      AnimatorSet var1 = new AnimatorSet();
      var1.playTogether(
         new Animator[]{
            ObjectAnimator.ofFloat(var0, "scaleX", new float[]{1.0F, 1.1F, 1.0F}), ObjectAnimator.ofFloat(var0, "scaleY", new float[]{1.0F, 1.1F, 1.0F})
         }
      );
      var1.setDuration(250L);
      var1.setInterpolator(new LinearInterpolator());
      var1.start();
   }
}
