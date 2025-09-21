package com.lxj.xpopup.animator;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

public class ScaleAlphaAnimator extends PopupAnimator {
   float startScale = 0.75F;

   public ScaleAlphaAnimator(View var1, int var2, PopupAnimation var3) {
      super(var1, var2, var3);
   }

   private void applyPivot() {
      int var1 = <unrepresentable>.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  if (var1 == 5) {
                     this.targetView.setPivotX((float)this.targetView.getMeasuredWidth());
                     this.targetView.setPivotY((float)this.targetView.getMeasuredHeight());
                  }
               } else {
                  this.targetView.setPivotX(0.0F);
                  this.targetView.setPivotY((float)this.targetView.getMeasuredHeight());
               }
            } else {
               this.targetView.setPivotX((float)this.targetView.getMeasuredWidth());
               this.targetView.setPivotY(0.0F);
            }
         } else {
            this.targetView.setPivotX(0.0F);
            this.targetView.setPivotY(0.0F);
         }
      } else {
         this.targetView.setPivotX((float)(this.targetView.getMeasuredWidth() / 2));
         this.targetView.setPivotY((float)(this.targetView.getMeasuredHeight() / 2));
      }
   }

   @Override
   public void animateDismiss() {
      if (!this.animating) {
         this.observerAnimator(
               this.targetView
                  .animate()
                  .scaleX(this.startScale)
                  .scaleY(this.startScale)
                  .alpha(0.0F)
                  .setDuration((long)this.animationDuration)
                  .setInterpolator(new FastOutSlowInInterpolator())
            )
            .start();
      }
   }

   @Override
   public void animateShow() {
      this.targetView
         .post(
            new Runnable(this) {
               final ScaleAlphaAnimator this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  this.this$0
                     .targetView
                     .animate()
                     .scaleX(1.0F)
                     .scaleY(1.0F)
                     .alpha(1.0F)
                     .setDuration((long)this.this$0.animationDuration)
                     .setInterpolator(new OvershootInterpolator(1.0F))
                     .start();
               }
            }
         );
   }

   @Override
   public void initAnimator() {
      this.targetView.setScaleX(this.startScale);
      this.targetView.setScaleY(this.startScale);
      this.targetView.setAlpha(0.0F);
      this.targetView.post(new Runnable(this) {
         final ScaleAlphaAnimator this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.applyPivot();
         }
      });
   }
}
