package com.chad.library.adapter.base.animation

import android.animation.Animator
import android.animation.ObjectAnimator
import android.animation.TimeInterpolator
import android.view.View
import android.view.animation.LinearInterpolator

class AlphaInAnimation  public constructor(mFrom: Float) : BaseAnimation {
   @JvmStatic
   public AlphaInAnimation.Companion Companion = new AlphaInAnimation.Companion(null);
   @JvmStatic
   private float DEFAULT_ALPHA_FROM = 0.0F;

   private final val mFrom: Float

   fun AlphaInAnimation() {
      this(0.0F, 1, null);
   }

   init {
      this.mFrom = var1;
   }

   public override fun animators(view: View): Array<Animator> {
      var var2: ObjectAnimator = ObjectAnimator.ofFloat(var1, "alpha", new float[]{this.mFrom, 1.0F});
      var2.setDuration(300L);
      var2.setInterpolator((new LinearInterpolator()) as TimeInterpolator);
      return new Animator[]{var2 as Animator};
   }

   companion object Companion private constructor() {
      private const val DEFAULT_ALPHA_FROM: Float

   }
}
