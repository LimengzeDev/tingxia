package com.lxj.xpopup.animator;

import android.view.View;

public class EmptyAnimator extends PopupAnimator {
   public EmptyAnimator(View var1, int var2) {
      super(var1, var2);
   }

   @Override
   public void animateDismiss() {
      if (!this.animating) {
         this.observerAnimator(this.targetView.animate().alpha(0.0F).setDuration((long)this.animationDuration).withLayer()).start();
      }
   }

   @Override
   public void animateShow() {
      this.targetView.animate().alpha(1.0F).setDuration((long)this.animationDuration).withLayer().start();
   }

   @Override
   public void initAnimator() {
      this.targetView.setAlpha(0.0F);
   }
}
