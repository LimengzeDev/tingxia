package com.luck.picture.lib.animators;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView.Adapter;

public class AlphaInAnimationAdapter extends BaseAnimationAdapter {
   private static final float DEFAULT_ALPHA_FROM = 0.0F;
   private final float mFrom;

   public AlphaInAnimationAdapter(Adapter var1) {
      this(var1, 0.0F);
   }

   public AlphaInAnimationAdapter(Adapter var1, float var2) {
      super(var1);
      this.mFrom = var2;
   }

   @Override
   protected Animator[] getAnimators(View var1) {
      return new Animator[]{ObjectAnimator.ofFloat(var1, "alpha", new float[]{this.mFrom, 1.0F})};
   }
}
