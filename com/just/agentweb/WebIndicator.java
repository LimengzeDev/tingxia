package com.just.agentweb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Cap;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout.LayoutParams;

public class WebIndicator extends BaseIndicatorView {
   public static final int DO_END_ANIMATION_DURATION = 600;
   public static final int FINISH = 2;
   public static final int MAX_DECELERATE_SPEED_DURATION = 450;
   public static final int MAX_UNIFORM_SPEED_DURATION = 8000;
   public static final int STARTED = 1;
   public static final int UN_START = 0;
   private int indicatorStatus;
   private Animator mAnimator;
   private AnimatorListenerAdapter mAnimatorListenerAdapter;
   private AnimatorUpdateListener mAnimatorUpdateListener;
   private int mColor;
   private int mCurrentDoEndAnimationDuration;
   private int mCurrentMaxDecelerateSpeedDuration;
   private int mCurrentMaxUniformSpeedDuration;
   private float mCurrentProgress;
   private Paint mPaint;
   private int mTargetWidth = 0;
   public int mWebIndicatorDefaultHeight;

   public WebIndicator(Context var1) {
      this(var1, null);
   }

   public WebIndicator(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public WebIndicator(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mCurrentMaxUniformSpeedDuration = 8000;
      this.mCurrentMaxDecelerateSpeedDuration = 450;
      this.mCurrentDoEndAnimationDuration = 600;
      this.indicatorStatus = 0;
      this.mCurrentProgress = 0.0F;
      this.mWebIndicatorDefaultHeight = 3;
      this.mAnimatorUpdateListener = new AnimatorUpdateListener(this) {
         final WebIndicator this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            float var2 = (Float)var1.getAnimatedValue();
            this.this$0.mCurrentProgress = var2;
            this.this$0.invalidate();
         }
      };
      this.mAnimatorListenerAdapter = new AnimatorListenerAdapter(this) {
         final WebIndicator this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.doEnd();
         }
      };
      this.init(var1, var2, var3);
   }

   private void doEnd() {
      if (this.indicatorStatus == 2 && this.mCurrentProgress == 100.0F) {
         this.setVisibility(8);
         this.mCurrentProgress = 0.0F;
         this.setAlpha(1.0F);
      }

      this.indicatorStatus = 0;
   }

   private void init(Context var1, AttributeSet var2, int var3) {
      this.mPaint = new Paint();
      this.mColor = Color.parseColor("#1aad19");
      this.mPaint.setAntiAlias(true);
      this.mPaint.setColor(this.mColor);
      this.mPaint.setDither(true);
      this.mPaint.setStrokeCap(Cap.SQUARE);
      this.mTargetWidth = var1.getResources().getDisplayMetrics().widthPixels;
      this.mWebIndicatorDefaultHeight = AgentWebUtils.dp2px(var1, 3.0F);
   }

   private void startAnim(boolean var1) {
      float var2;
      if (var1) {
         var2 = 100.0F;
      } else {
         var2 = 95.0F;
      }

      Animator var9 = this.mAnimator;
      if (var9 != null && var9.isStarted()) {
         this.mAnimator.cancel();
      }

      float var4 = this.mCurrentProgress;
      float var3 = var4;
      if (var4 == 0.0F) {
         var3 = 1.0E-8F;
      }

      this.mCurrentProgress = var3;
      if (!var1) {
         AnimatorSet var11 = new AnimatorSet();
         var3 = var2 * 0.6F;
         ValueAnimator var10 = ValueAnimator.ofFloat(new float[]{this.mCurrentProgress, var3});
         ValueAnimator var15 = ValueAnimator.ofFloat(new float[]{var3, var2});
         var2 = (float)((long)((1.0F - this.mCurrentProgress / 100.0F - 0.05F) * (float)this.mCurrentMaxUniformSpeedDuration));
         long var7 = (long)(0.6F * var2);
         long var5 = (long)(var2 * 0.4F);
         var10.setInterpolator(new LinearInterpolator());
         var10.setDuration(var5);
         var10.addUpdateListener(this.mAnimatorUpdateListener);
         var15.setInterpolator(new LinearInterpolator());
         var15.setDuration(var7);
         var15.addUpdateListener(this.mAnimatorUpdateListener);
         var11.play(var15).after(var10);
         var11.start();
         this.mAnimator = var11;
      } else {
         ValueAnimator var16 = null;
         if (var3 < 95.0F) {
            var16 = ValueAnimator.ofFloat(new float[]{var3, 95.0F});
            var16.setDuration((long)((1.0F - this.mCurrentProgress / 100.0F - 0.05F) * (float)this.mCurrentMaxDecelerateSpeedDuration));
            var16.setInterpolator(new DecelerateInterpolator());
            var16.addUpdateListener(this.mAnimatorUpdateListener);
         }

         ObjectAnimator var12 = ObjectAnimator.ofFloat(this, "alpha", new float[]{1.0F, 0.0F});
         var12.setDuration((long)this.mCurrentDoEndAnimationDuration);
         ValueAnimator var17 = ValueAnimator.ofFloat(new float[]{95.0F, 100.0F});
         var17.setDuration((long)this.mCurrentDoEndAnimationDuration);
         var17.addUpdateListener(this.mAnimatorUpdateListener);
         AnimatorSet var19 = new AnimatorSet();
         var19.playTogether(new Animator[]{var12, var17});
         AnimatorSet var18 = var19;
         if (var16 != null) {
            var18 = new AnimatorSet();
            var18.play(var19).after(var16);
         }

         var18.addListener(this.mAnimatorListenerAdapter);
         var18.start();
         this.mAnimator = var18;
      }

      this.indicatorStatus = 1;
   }

   protected void dispatchDraw(Canvas var1) {
      var1.drawRect(0.0F, 0.0F, this.mCurrentProgress / 100.0F * Float.valueOf((float)this.getWidth()), (float)this.getHeight(), this.mPaint);
   }

   @Override
   public void hide() {
      this.indicatorStatus = 2;
   }

   @Override
   public LayoutParams offerLayoutParams() {
      return new LayoutParams(-1, this.mWebIndicatorDefaultHeight);
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      Animator var1 = this.mAnimator;
      if (var1 != null && var1.isStarted()) {
         this.mAnimator.cancel();
         this.mAnimator = null;
      }
   }

   protected void onDraw(Canvas var1) {
   }

   protected void onMeasure(int var1, int var2) {
      int var5 = MeasureSpec.getMode(var1);
      int var3 = MeasureSpec.getSize(var1);
      int var4 = MeasureSpec.getMode(var2);
      var2 = MeasureSpec.getSize(var2);
      var1 = var3;
      if (var5 == Integer.MIN_VALUE) {
         if (var3 <= this.getContext().getResources().getDisplayMetrics().widthPixels) {
            var1 = var3;
         } else {
            var1 = this.getContext().getResources().getDisplayMetrics().widthPixels;
         }
      }

      if (var4 == Integer.MIN_VALUE) {
         var2 = this.mWebIndicatorDefaultHeight;
      }

      this.setMeasuredDimension(var1, var2);
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.mTargetWidth = this.getMeasuredWidth();
      var1 = this.getContext().getResources().getDisplayMetrics().widthPixels;
      var2 = this.mTargetWidth;
      if (var2 >= var1) {
         var1 = 450;
         this.mCurrentMaxDecelerateSpeedDuration = 450;
         this.mCurrentMaxUniformSpeedDuration = 8000;
      } else {
         float var5 = (float)var2 / Float.valueOf((float)var1);
         this.mCurrentMaxUniformSpeedDuration = (int)(8000.0F * var5);
         this.mCurrentMaxDecelerateSpeedDuration = (int)(450.0F * var5);
         var1 = (int)(var5 * 600.0F);
      }

      this.mCurrentDoEndAnimationDuration = var1;
      StringBuilder var6 = new StringBuilder();
      var6.append("CURRENT_MAX_UNIFORM_SPEED_DURATION");
      var6.append(this.mCurrentMaxUniformSpeedDuration);
      LogUtils.i("WebProgress", var6.toString());
   }

   @Override
   public void reset() {
      this.mCurrentProgress = 0.0F;
      Animator var1 = this.mAnimator;
      if (var1 != null && var1.isStarted()) {
         this.mAnimator.cancel();
      }
   }

   public void setColor(int var1) {
      this.mColor = var1;
      this.mPaint.setColor(var1);
   }

   public void setColor(String var1) {
      this.setColor(Color.parseColor(var1));
   }

   public void setProgress(float var1) {
      if (this.getVisibility() == 8) {
         this.setVisibility(0);
      }

      if (!(var1 < 95.0F)) {
         if (this.indicatorStatus != 2) {
            this.startAnim(true);
         }
      }
   }

   @Override
   public void setProgress(int var1) {
      this.setProgress(Float.valueOf((float)var1));
   }

   @Override
   public void show() {
      if (this.getVisibility() == 8) {
         this.setVisibility(0);
         this.mCurrentProgress = 0.0F;
         this.startAnim(false);
      }
   }
}
