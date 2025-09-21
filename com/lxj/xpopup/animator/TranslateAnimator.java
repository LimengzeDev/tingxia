package com.lxj.xpopup.animator;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.enums.PopupAnimation;

public class TranslateAnimator extends PopupAnimator {
   private float endTranslationX;
   private float endTranslationY;
   private float startTranslationX;
   private float startTranslationY;

   public TranslateAnimator(View var1, int var2, PopupAnimation var3) {
      super(var1, var2, var3);
   }

   private void applyTranslation() {
      int var1 = <unrepresentable>.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 == 4) {
                  this.targetView.setTranslationY((float)(((View)this.targetView.getParent()).getMeasuredHeight() - this.targetView.getTop()));
               }
            } else {
               this.targetView.setTranslationX((float)(((View)this.targetView.getParent()).getMeasuredWidth() - this.targetView.getLeft()));
            }
         } else {
            this.targetView.setTranslationY((float)(-this.targetView.getBottom()));
         }
      } else {
         this.targetView.setTranslationX((float)(-this.targetView.getRight()));
      }
   }

   @Override
   public void animateDismiss() {
      if (!this.animating) {
         ViewPropertyAnimator var2 = null;
         int var1 = <unrepresentable>.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 == 4) {
                     this.startTranslationY = (float)(((View)this.targetView.getParent()).getMeasuredHeight() - this.targetView.getTop());
                     var2 = this.targetView.animate().translationY(this.startTranslationY);
                  }
               } else {
                  this.startTranslationX = (float)(((View)this.targetView.getParent()).getMeasuredWidth() - this.targetView.getLeft());
                  var2 = this.targetView.animate().translationX(this.startTranslationX);
               }
            } else {
               this.startTranslationY = (float)(-this.targetView.getBottom());
               var2 = this.targetView.animate().translationY(this.startTranslationY);
            }
         } else {
            this.startTranslationX = (float)(-this.targetView.getRight());
            var2 = this.targetView.animate().translationX(this.startTranslationX);
         }

         if (var2 != null) {
            this.observerAnimator(var2.setInterpolator(new FastOutSlowInInterpolator()).setDuration((long)((double)this.animationDuration * 0.8)).withLayer())
               .start();
         }
      }
   }

   @Override
   public void animateShow() {
      ViewPropertyAnimator var2;
      label24: {
         label23: {
            int var1 = <unrepresentable>.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
            if (var1 != 1) {
               if (var1 == 2) {
                  break label23;
               }

               if (var1 != 3) {
                  if (var1 != 4) {
                     var2 = null;
                     break label24;
                  }
                  break label23;
               }
            }

            var2 = this.targetView.animate().translationX(this.endTranslationX);
            break label24;
         }

         var2 = this.targetView.animate().translationY(this.endTranslationY);
      }

      if (var2 != null) {
         var2.setInterpolator(new FastOutSlowInInterpolator()).setDuration((long)this.animationDuration).withLayer().start();
      }
   }

   @Override
   public void initAnimator() {
      this.endTranslationX = this.targetView.getTranslationX();
      this.endTranslationY = this.targetView.getTranslationY();
      this.applyTranslation();
      this.startTranslationX = this.targetView.getTranslationX();
      this.startTranslationY = this.targetView.getTranslationY();
   }
}
