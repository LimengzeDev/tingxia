package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.animation.Animation;

public class ViewTransition<R> implements Transition<R> {
   private final ViewTransition.ViewTransitionAnimationFactory viewTransitionAnimationFactory;

   ViewTransition(ViewTransition.ViewTransitionAnimationFactory var1) {
      this.viewTransitionAnimationFactory = var1;
   }

   @Override
   public boolean transition(R var1, Transition.ViewAdapter var2) {
      var1 = var2.getView();
      if (var1 != null) {
         var1.clearAnimation();
         var1.startAnimation(this.viewTransitionAnimationFactory.build(var1.getContext()));
      }

      return false;
   }

   interface ViewTransitionAnimationFactory {
      Animation build(Context var1);
   }
}
