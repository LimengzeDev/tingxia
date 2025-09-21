package com.lxj.xpopup.animator;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;

public class ShadowBgAnimator extends PopupAnimator {
   public ArgbEvaluator argbEvaluator = new ArgbEvaluator();
   public boolean isZeroDuration;
   public int shadowColor;
   public int startColor = 0;

   public ShadowBgAnimator() {
      this.isZeroDuration = false;
   }

   public ShadowBgAnimator(View var1, int var2, int var3) {
      super(var1, var2);
      this.isZeroDuration = false;
      this.shadowColor = var3;
   }

   @Override
   public void animateDismiss() {
      if (!this.animating) {
         ValueAnimator var3 = ValueAnimator.ofObject(this.argbEvaluator, new Object[]{this.shadowColor, this.startColor});
         var3.addUpdateListener(new AnimatorUpdateListener(this) {
            final ShadowBgAnimator this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               this.this$0.targetView.setBackgroundColor((Integer)var1.getAnimatedValue());
            }
         });
         this.observerAnimator(var3);
         var3.setInterpolator(new FastOutSlowInInterpolator());
         long var1;
         if (this.isZeroDuration) {
            var1 = 0L;
         } else {
            var1 = (long)this.animationDuration;
         }

         var3.setDuration(var1).start();
      }
   }

   @Override
   public void animateShow() {
      ValueAnimator var3 = ValueAnimator.ofObject(this.argbEvaluator, new Object[]{this.startColor, this.shadowColor});
      var3.addUpdateListener(new AnimatorUpdateListener(this) {
         final ShadowBgAnimator this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            this.this$0.targetView.setBackgroundColor((Integer)var1.getAnimatedValue());
         }
      });
      var3.setInterpolator(new FastOutSlowInInterpolator());
      long var1;
      if (this.isZeroDuration) {
         var1 = 0L;
      } else {
         var1 = (long)this.animationDuration;
      }

      var3.setDuration(var1).start();
   }

   public int calculateBgColor(float var1) {
      return (Integer)this.argbEvaluator.evaluate(var1, this.startColor, this.shadowColor);
   }

   @Override
   public void initAnimator() {
      this.targetView.setBackgroundColor(this.startColor);
   }
}
