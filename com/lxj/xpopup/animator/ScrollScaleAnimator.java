package com.lxj.xpopup.animator;

import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

public class ScrollScaleAnimator extends PopupAnimator {
   private IntEvaluator intEvaluator = new IntEvaluator();
   public boolean isOnlyScaleX;
   private float startAlpha = 0.0F;
   private float startScale = 0.0F;
   private int startScrollX;
   private int startScrollY;

   public ScrollScaleAnimator(View var1, int var2, PopupAnimation var3) {
      super(var1, var2, var3);
      this.isOnlyScaleX = false;
   }

   private void applyPivot() {
      switch (<unrepresentable>.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()]) {
         case 1:
            this.targetView.setPivotX(0.0F);
            this.targetView.setPivotY((float)(this.targetView.getMeasuredHeight() / 2));
            this.startScrollX = this.targetView.getMeasuredWidth();
            this.startScrollY = 0;
            break;
         case 2:
            this.targetView.setPivotX(0.0F);
            this.targetView.setPivotY(0.0F);
            this.startScrollX = this.targetView.getMeasuredWidth();
            this.startScrollY = this.targetView.getMeasuredHeight();
            break;
         case 3:
            this.targetView.setPivotX((float)(this.targetView.getMeasuredWidth() / 2));
            this.targetView.setPivotY(0.0F);
            this.startScrollY = this.targetView.getMeasuredHeight();
            break;
         case 4:
            this.targetView.setPivotX((float)this.targetView.getMeasuredWidth());
            this.targetView.setPivotY(0.0F);
            this.startScrollX = -this.targetView.getMeasuredWidth();
            this.startScrollY = this.targetView.getMeasuredHeight();
            break;
         case 5:
            this.targetView.setPivotX((float)this.targetView.getMeasuredWidth());
            this.targetView.setPivotY((float)(this.targetView.getMeasuredHeight() / 2));
            this.startScrollX = -this.targetView.getMeasuredWidth();
            break;
         case 6:
            this.targetView.setPivotX((float)this.targetView.getMeasuredWidth());
            this.targetView.setPivotY((float)this.targetView.getMeasuredHeight());
            this.startScrollX = -this.targetView.getMeasuredWidth();
            this.startScrollY = -this.targetView.getMeasuredHeight();
            break;
         case 7:
            this.targetView.setPivotX((float)(this.targetView.getMeasuredWidth() / 2));
            this.targetView.setPivotY((float)this.targetView.getMeasuredHeight());
            this.startScrollY = -this.targetView.getMeasuredHeight();
            break;
         case 8:
            this.targetView.setPivotX(0.0F);
            this.targetView.setPivotY((float)this.targetView.getMeasuredHeight());
            this.startScrollX = this.targetView.getMeasuredWidth();
            this.startScrollY = -this.targetView.getMeasuredHeight();
      }
   }

   @Override
   public void animateDismiss() {
      if (!this.animating) {
         ValueAnimator var1 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
         this.observerAnimator(var1);
         var1.addUpdateListener(new AnimatorUpdateListener(this) {
            final ScrollScaleAnimator this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               float var3 = var1.getAnimatedFraction();
               View var6 = this.this$0.targetView;
               float var2 = 1.0F - var3;
               var6.setAlpha(var2);
               View var5 = this.this$0.targetView;
               IntEvaluator var7 = this.this$0.intEvaluator;
               Integer var4 = 0;
               var5.scrollTo(var7.evaluate(var3, var4, this.this$0.startScrollX), this.this$0.intEvaluator.evaluate(var3, var4, this.this$0.startScrollY));
               this.this$0.targetView.setScaleX(var2);
               if (!this.this$0.isOnlyScaleX) {
                  this.this$0.targetView.setScaleY(var2);
               }
            }
         });
         var1.setDuration((long)this.animationDuration).setInterpolator(new FastOutSlowInInterpolator());
         var1.start();
      }
   }

   @Override
   public void animateShow() {
      this.targetView.post(new Runnable(this) {
         final ScrollScaleAnimator this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            ValueAnimator var1 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
            var1.addUpdateListener(new AnimatorUpdateListener(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
               }

               public void onAnimationUpdate(ValueAnimator var1) {
                  float var2 = var1.getAnimatedFraction();
                  this.this$1.this$0.targetView.setAlpha(var2);
                  View var6 = this.this$1.this$0.targetView;
                  IntEvaluator var5 = this.this$1.this$0.intEvaluator;
                  int var3 = this.this$1.this$0.startScrollX;
                  Integer var4 = 0;
                  var6.scrollTo(var5.evaluate(var2, var3, var4), this.this$1.this$0.intEvaluator.evaluate(var2, this.this$1.this$0.startScrollY, var4));
                  this.this$1.this$0.targetView.setScaleX(var2);
                  if (!this.this$1.this$0.isOnlyScaleX) {
                     this.this$1.this$0.targetView.setScaleY(var2);
                  }
               }
            });
            var1.setDuration((long)this.this$0.animationDuration).setInterpolator(new FastOutSlowInInterpolator());
            var1.start();
         }
      });
   }

   @Override
   public void initAnimator() {
      this.targetView.setAlpha(this.startAlpha);
      this.targetView.setScaleX(this.startScale);
      if (!this.isOnlyScaleX) {
         this.targetView.setScaleY(this.startScale);
      }

      this.targetView.post(new Runnable(this) {
         final ScrollScaleAnimator this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.applyPivot();
            this.this$0.targetView.scrollTo(this.this$0.startScrollX, this.this$0.startScrollY);
         }
      });
   }
}
