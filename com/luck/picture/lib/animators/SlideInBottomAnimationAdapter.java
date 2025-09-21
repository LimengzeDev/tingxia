package com.luck.picture.lib.animators;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView.Adapter;

public class SlideInBottomAnimationAdapter extends BaseAnimationAdapter {
   public SlideInBottomAnimationAdapter(Adapter var1) {
      super(var1);
   }

   @Override
   protected Animator[] getAnimators(View var1) {
      return new Animator[]{ObjectAnimator.ofFloat(var1, "translationY", new float[]{(float)var1.getMeasuredHeight(), 0.0F})};
   }
}
