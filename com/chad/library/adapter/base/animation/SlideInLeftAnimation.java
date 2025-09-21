package com.chad.library.adapter.base.animation

import android.animation.Animator
import android.animation.ObjectAnimator
import android.animation.TimeInterpolator
import android.view.View
import android.view.animation.DecelerateInterpolator

class SlideInLeftAnimation : BaseAnimation {
   public override fun animators(view: View): Array<Animator> {
      var var2: ObjectAnimator = ObjectAnimator.ofFloat(var1, "translationX", new float[]{-((float)var1.getRootView().getWidth()), 0.0F});
      var2.setDuration(400L);
      var2.setInterpolator((new DecelerateInterpolator(1.8F)) as TimeInterpolator);
      return new Animator[]{var2 as Animator};
   }
}
