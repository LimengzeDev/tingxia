package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.view.View;

class TranslationAnimationCreator {
   private TranslationAnimationCreator() {
   }

   static Animator createAnimation(
      View var0, TransitionValues var1, int var2, int var3, float var4, float var5, float var6, float var7, TimeInterpolator var8, Transition var9
   ) {
      float var12 = var0.getTranslationX();
      float var11 = var0.getTranslationY();
      int[] var15 = (int[])var1.view.getTag(R.id.transition_position);
      if (var15 != null) {
         var5 = (float)(var15[0] - var2) + var12;
         var4 = (float)(var15[1] - var3) + var11;
      } else {
         var4 = var5;
         var5 = var4;
      }

      int var13 = Math.round(var5 - var12);
      int var14 = Math.round(var4 - var11);
      var0.setTranslationX(var5);
      var0.setTranslationY(var4);
      if (var5 == var6 && var4 == var7) {
         return null;
      } else {
         ObjectAnimator var19 = ObjectAnimator.ofPropertyValuesHolder(
            var0,
            new PropertyValuesHolder[]{
               PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{var5, var6}),
               PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{var4, var7})
            }
         );
         TranslationAnimationCreator.TransitionPositionListener var16 = new TranslationAnimationCreator.TransitionPositionListener(
            var0, var1.view, var2 + var13, var3 + var14, var12, var11
         );
         var9.addListener(var16);
         var19.addListener(var16);
         AnimatorUtils.addPauseListener(var19, var16);
         var19.setInterpolator(var8);
         return var19;
      }
   }

   private static class TransitionPositionListener extends AnimatorListenerAdapter implements Transition.TransitionListener {
      private final View mMovingView;
      private float mPausedX;
      private float mPausedY;
      private final int mStartX;
      private final int mStartY;
      private final float mTerminalX;
      private final float mTerminalY;
      private int[] mTransitionPosition;
      private final View mViewInHierarchy;

      TransitionPositionListener(View var1, View var2, int var3, int var4, float var5, float var6) {
         this.mMovingView = var1;
         this.mViewInHierarchy = var2;
         this.mStartX = var3 - Math.round(var1.getTranslationX());
         this.mStartY = var4 - Math.round(var1.getTranslationY());
         this.mTerminalX = var5;
         this.mTerminalY = var6;
         int[] var7 = (int[])var2.getTag(R.id.transition_position);
         this.mTransitionPosition = var7;
         if (var7 != null) {
            var2.setTag(R.id.transition_position, null);
         }
      }

      public void onAnimationCancel(Animator var1) {
         if (this.mTransitionPosition == null) {
            this.mTransitionPosition = new int[2];
         }

         this.mTransitionPosition[0] = Math.round((float)this.mStartX + this.mMovingView.getTranslationX());
         this.mTransitionPosition[1] = Math.round((float)this.mStartY + this.mMovingView.getTranslationY());
         this.mViewInHierarchy.setTag(R.id.transition_position, this.mTransitionPosition);
      }

      public void onAnimationPause(Animator var1) {
         this.mPausedX = this.mMovingView.getTranslationX();
         this.mPausedY = this.mMovingView.getTranslationY();
         this.mMovingView.setTranslationX(this.mTerminalX);
         this.mMovingView.setTranslationY(this.mTerminalY);
      }

      public void onAnimationResume(Animator var1) {
         this.mMovingView.setTranslationX(this.mPausedX);
         this.mMovingView.setTranslationY(this.mPausedY);
      }

      @Override
      public void onTransitionCancel(Transition var1) {
      }

      @Override
      public void onTransitionEnd(Transition var1) {
         this.mMovingView.setTranslationX(this.mTerminalX);
         this.mMovingView.setTranslationY(this.mTerminalY);
         var1.removeListener(this);
      }

      @Override
      public void onTransitionPause(Transition var1) {
      }

      @Override
      public void onTransitionResume(Transition var1) {
      }

      @Override
      public void onTransitionStart(Transition var1) {
      }
   }
}
