package com.scwang.smart.drawable;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Path.Direction;
import android.graphics.drawable.Animatable;

public class ProgressDrawable extends PaintDrawable implements Animatable, AnimatorUpdateListener {
   protected int mHeight;
   protected Path mPath;
   protected int mProgressDegree;
   protected ValueAnimator mValueAnimator;
   protected int mWidth = 0;

   public ProgressDrawable() {
      this.mHeight = 0;
      this.mProgressDegree = 0;
      this.mPath = new Path();
      ValueAnimator var1 = ValueAnimator.ofInt(new int[]{30, 3600});
      this.mValueAnimator = var1;
      var1.setDuration(10000L);
      this.mValueAnimator.setInterpolator(null);
      this.mValueAnimator.setRepeatCount(-1);
      this.mValueAnimator.setRepeatMode(1);
   }

   public void draw(Canvas var1) {
      Rect var9 = this.getBounds();
      int var8 = var9.width();
      int var7 = var9.height();
      float var2 = (float)var8;
      float var3 = Math.max(1.0F, var2 / 22.0F);
      if (this.mWidth != var8 || this.mHeight != var7) {
         this.mPath.reset();
         Path var14 = this.mPath;
         float var4 = var2 - var3;
         float var5 = (float)var7 / 2.0F;
         var14.addCircle(var4, var5, var3, Direction.CW);
         Path var15 = this.mPath;
         float var6 = var2 - 5.0F * var3;
         var15.addRect(var6, var5 - var3, var4, var5 + var3, Direction.CW);
         this.mPath.addCircle(var6, var5, var3, Direction.CW);
         this.mWidth = var8;
         this.mHeight = var7;
      }

      var1.save();
      var3 = (float)this.mProgressDegree;
      var2 /= 2.0F;
      float var12 = (float)var7 / 2.0F;
      var1.rotate(var3, var2, var12);

      for (int var13 = 0; var13 < 12; var13++) {
         this.mPaint.setAlpha((var13 + 5) * 17);
         var1.rotate(30.0F, var2, var12);
         var1.drawPath(this.mPath, this.mPaint);
      }

      var1.restore();
   }

   public boolean isRunning() {
      return this.mValueAnimator.isRunning();
   }

   public void onAnimationUpdate(ValueAnimator var1) {
      this.mProgressDegree = (Integer)var1.getAnimatedValue() / 30 * 30;
      this.invalidateSelf();
   }

   public void start() {
      if (!this.mValueAnimator.isRunning()) {
         this.mValueAnimator.addUpdateListener(this);
         this.mValueAnimator.start();
      }
   }

   public void stop() {
      if (this.mValueAnimator.isRunning()) {
         this.mValueAnimator.removeAllListeners();
         this.mValueAnimator.removeAllUpdateListeners();
         this.mValueAnimator.cancel();
      }
   }
}
