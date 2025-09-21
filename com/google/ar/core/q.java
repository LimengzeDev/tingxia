package com.google.ar.core;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;

final class q implements AnimatorUpdateListener {
   final int a;
   final int b;
   final int c;
   final InstallActivity d;

   q(InstallActivity var1, int var2, int var3, int var4) {
      this.d = var1;
      this.a = var2;
      this.b = var3;
      this.c = var4;
   }

   public final void onAnimationUpdate(ValueAnimator var1) {
      float var2 = 1.0F - var1.getAnimatedFraction();
      float var3 = var1.getAnimatedFraction();
      int var4 = this.a;
      var3 = (float)this.b * var3;
      int var5 = this.c;
      this.d.getWindow().setLayout((int)((float)var4 * var2 + var3), (int)((float)var5 * var2 + var3));
      this.d.getWindow().getDecorView().refreshDrawableState();
   }
}
