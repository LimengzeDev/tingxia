package com.chad.library.adapter.base.animation

import android.animation.Animator
import android.animation.ObjectAnimator
import android.animation.TimeInterpolator
import android.view.View
import android.view.animation.DecelerateInterpolator

class ScaleInAnimation  public constructor(mFrom: Float) : BaseAnimation {
   @JvmStatic
   public ScaleInAnimation.Companion Companion = new ScaleInAnimation.Companion(null);
   @JvmStatic
   private float DEFAULT_SCALE_FROM = 0.5F;

   private final val mFrom: Float

   fun ScaleInAnimation() {
      this(0.0F, 1, null);
   }

   init {
      this.mFrom = var1;
   }

   public override fun animators(view: View): Array<Animator> {
      var var2: ObjectAnimator = ObjectAnimator.ofFloat(var1, "scaleX", new float[]{this.mFrom, 1.0F});
      var2.setDuration(300L);
      var2.setInterpolator((new DecelerateInterpolator()) as TimeInterpolator);
      var var3: ObjectAnimator = ObjectAnimator.ofFloat(var1, "scaleY", new float[]{this.mFrom, 1.0F});
      var3.setDuration(300L);
      var3.setInterpolator((new DecelerateInterpolator()) as TimeInterpolator);
      var var4: Animator = var2 as Animator;
      return new Animator[]{var4, var3 as Animator};
   }

   companion object Companion private constructor() {
      private const val DEFAULT_SCALE_FROM: Float

   }
}
