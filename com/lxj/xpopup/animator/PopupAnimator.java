package com.lxj.xpopup.animator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.lxj.xpopup.enums.PopupAnimation;

public abstract class PopupAnimator {
   protected boolean animating = false;
   public int animationDuration = 0;
   public PopupAnimation popupAnimation;
   public View targetView;

   public PopupAnimator() {
   }

   public PopupAnimator(View var1, int var2) {
      this(var1, var2, null);
   }

   public PopupAnimator(View var1, int var2, PopupAnimation var3) {
      this.targetView = var1;
      this.animationDuration = var2;
      this.popupAnimation = var3;
   }

   public abstract void animateDismiss();

   public abstract void animateShow();

   public int getDuration() {
      return this.animationDuration;
   }

   public abstract void initAnimator();

   protected ValueAnimator observerAnimator(ValueAnimator var1) {
      var1.addListener(new AnimatorListenerAdapter(this) {
         final PopupAnimator this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            super.onAnimationEnd(var1);
            this.this$0.animating = false;
         }

         public void onAnimationStart(Animator var1) {
            super.onAnimationStart(var1);
            this.this$0.animating = true;
         }
      });
      return var1;
   }

   protected ViewPropertyAnimator observerAnimator(ViewPropertyAnimator var1) {
      var1.setListener(new AnimatorListenerAdapter(this) {
         final PopupAnimator this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            super.onAnimationEnd(var1);
            this.this$0.animating = false;
         }

         public void onAnimationStart(Animator var1) {
            super.onAnimationStart(var1);
            this.this$0.animating = true;
         }
      });
      return var1;
   }
}
