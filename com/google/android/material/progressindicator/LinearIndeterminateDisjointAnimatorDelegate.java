package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import java.util.Arrays;

final class LinearIndeterminateDisjointAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {
   private static final Property<LinearIndeterminateDisjointAnimatorDelegate, Float> ANIMATION_FRACTION = new Property<LinearIndeterminateDisjointAnimatorDelegate, Float>(
      Float.class, "animationFraction"
   ) {
      public Float get(LinearIndeterminateDisjointAnimatorDelegate var1) {
         return var1.getAnimationFraction();
      }

      public void set(LinearIndeterminateDisjointAnimatorDelegate var1, Float var2) {
         var1.setAnimationFraction(var2);
      }
   };
   private static final int[] DELAY_TO_MOVE_SEGMENT_ENDS = new int[]{1267, 1000, 333, 0};
   private static final int[] DURATION_TO_MOVE_SEGMENT_ENDS = new int[]{533, 567, 850, 750};
   private static final int TOTAL_DURATION_IN_MS = 1800;
   private float animationFraction;
   private ObjectAnimator animator;
   AnimationCallback animatorCompleteCallback;
   private final BaseProgressIndicatorSpec baseSpec;
   private ObjectAnimator completeEndAnimator;
   private boolean dirtyColors;
   private int indicatorColorIndex = 0;
   private final Interpolator[] interpolatorArray;

   public LinearIndeterminateDisjointAnimatorDelegate(Context var1, LinearProgressIndicatorSpec var2) {
      super(2);
      this.animatorCompleteCallback = null;
      this.baseSpec = var2;
      this.interpolatorArray = new Interpolator[]{
         AnimationUtilsCompat.loadInterpolator(var1, R.animator.linear_indeterminate_line1_head_interpolator),
         AnimationUtilsCompat.loadInterpolator(var1, R.animator.linear_indeterminate_line1_tail_interpolator),
         AnimationUtilsCompat.loadInterpolator(var1, R.animator.linear_indeterminate_line2_head_interpolator),
         AnimationUtilsCompat.loadInterpolator(var1, R.animator.linear_indeterminate_line2_tail_interpolator)
      };
   }

   private float getAnimationFraction() {
      return this.animationFraction;
   }

   private void maybeInitializeAnimators() {
      if (this.animator == null) {
         ObjectAnimator var1 = ObjectAnimator.ofFloat(this, ANIMATION_FRACTION, new float[]{0.0F, 1.0F});
         this.animator = var1;
         var1.setDuration(1800L);
         this.animator.setInterpolator(null);
         this.animator.setRepeatCount(-1);
         this.animator.addListener(new AnimatorListenerAdapter(this) {
            final LinearIndeterminateDisjointAnimatorDelegate this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationRepeat(Animator var1) {
               super.onAnimationRepeat(var1);
               LinearIndeterminateDisjointAnimatorDelegate var2 = this.this$0;
               var2.indicatorColorIndex = (var2.indicatorColorIndex + 1) % this.this$0.baseSpec.indicatorColors.length;
               this.this$0.dirtyColors = true;
            }
         });
      }

      if (this.completeEndAnimator == null) {
         ObjectAnimator var2 = ObjectAnimator.ofFloat(this, ANIMATION_FRACTION, new float[]{1.0F});
         this.completeEndAnimator = var2;
         var2.setDuration(1800L);
         this.completeEndAnimator.setInterpolator(null);
         this.completeEndAnimator.addListener(new AnimatorListenerAdapter(this) {
            final LinearIndeterminateDisjointAnimatorDelegate this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               super.onAnimationEnd(var1);
               this.this$0.cancelAnimatorImmediately();
               if (this.this$0.animatorCompleteCallback != null) {
                  this.this$0.animatorCompleteCallback.onAnimationEnd(this.this$0.drawable);
               }
            }
         });
      }
   }

   private void maybeUpdateSegmentColors() {
      if (this.dirtyColors) {
         Arrays.fill(
            this.segmentColors, MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[this.indicatorColorIndex], this.drawable.getAlpha())
         );
         this.dirtyColors = false;
      }
   }

   private void updateSegmentPositions(int var1) {
      for (int var3 = 0; var3 < 4; var3++) {
         float var2 = this.getFractionInRange(var1, DELAY_TO_MOVE_SEGMENT_ENDS[var3], DURATION_TO_MOVE_SEGMENT_ENDS[var3]);
         var2 = this.interpolatorArray[var3].getInterpolation(var2);
         this.segmentPositions[var3] = Math.max(0.0F, Math.min(1.0F, var2));
      }
   }

   @Override
   public void cancelAnimatorImmediately() {
      ObjectAnimator var1 = this.animator;
      if (var1 != null) {
         var1.cancel();
      }
   }

   @Override
   public void invalidateSpecValues() {
      this.resetPropertiesForNewStart();
   }

   @Override
   public void registerAnimatorsCompleteCallback(AnimationCallback var1) {
      this.animatorCompleteCallback = var1;
   }

   @Override
   public void requestCancelAnimatorAfterCurrentCycle() {
      ObjectAnimator var1 = this.completeEndAnimator;
      if (var1 != null && !var1.isRunning()) {
         this.cancelAnimatorImmediately();
         if (this.drawable.isVisible()) {
            this.completeEndAnimator.setFloatValues(new float[]{this.animationFraction, 1.0F});
            this.completeEndAnimator.setDuration((long)((1.0F - this.animationFraction) * 1800.0F));
            this.completeEndAnimator.start();
         }
      }
   }

   void resetPropertiesForNewStart() {
      this.indicatorColorIndex = 0;
      int var1 = MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[0], this.drawable.getAlpha());
      this.segmentColors[0] = var1;
      this.segmentColors[1] = var1;
   }

   void setAnimationFraction(float var1) {
      this.animationFraction = var1;
      this.updateSegmentPositions((int)(var1 * 1800.0F));
      this.maybeUpdateSegmentColors();
      this.drawable.invalidateSelf();
   }

   @Override
   public void startAnimator() {
      this.maybeInitializeAnimators();
      this.resetPropertiesForNewStart();
      this.animator.start();
   }

   @Override
   public void unregisterAnimatorsCompleteCallback() {
      this.animatorCompleteCallback = null;
   }
}
