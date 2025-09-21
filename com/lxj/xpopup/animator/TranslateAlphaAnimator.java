package com.lxj.xpopup.animator;

import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

public class TranslateAlphaAnimator extends PopupAnimator {
   private float defTranslationX;
   private float defTranslationY;
   private float startTranslationX;
   private float startTranslationY;

   public TranslateAlphaAnimator(View var1, int var2, PopupAnimation var3) {
      super(var1, var2, var3);
   }

   private void applyTranslation() {
      int var1 = <unrepresentable>.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 == 4) {
                  this.targetView.setTranslationY((float)this.targetView.getMeasuredHeight());
               }
            } else {
               this.targetView.setTranslationX((float)this.targetView.getMeasuredWidth());
            }
         } else {
            this.targetView.setTranslationY((float)(-this.targetView.getMeasuredHeight()));
         }
      } else {
         this.targetView.setTranslationX((float)(-this.targetView.getMeasuredWidth()));
      }
   }

   @Override
   public void animateDismiss() {
      if (!this.animating) {
         this.observerAnimator(
               this.targetView
                  .animate()
                  .translationX(this.startTranslationX)
                  .translationY(this.startTranslationY)
                  .alpha(0.0F)
                  .setInterpolator(new FastOutSlowInInterpolator())
                  .setDuration((long)this.animationDuration)
                  .withLayer()
            )
            .start();
      }
   }

   @Override
   public void animateShow() {
      this.targetView
         .animate()
         .translationX(this.defTranslationX)
         .translationY(this.defTranslationY)
         .alpha(1.0F)
         .setInterpolator(new FastOutSlowInInterpolator())
         .setDuration((long)this.animationDuration)
         .withLayer()
         .start();
   }

   @Override
   public void initAnimator() {
      this.defTranslationX = this.targetView.getTranslationX();
      this.defTranslationY = this.targetView.getTranslationY();
      this.targetView.setAlpha(0.0F);
      this.applyTranslation();
      this.startTranslationX = this.targetView.getTranslationX();
      this.startTranslationY = this.targetView.getTranslationY();
   }
}
