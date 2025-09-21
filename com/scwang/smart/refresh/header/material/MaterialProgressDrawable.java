package com.scwang.smart.refresh.header.material;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.Path.FillType;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import android.view.animation.Animation.AnimationListener;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class MaterialProgressDrawable extends Drawable implements Animatable {
   private static final int ANIMATION_DURATION = 1332;
   private static final byte ARROW_HEIGHT = 5;
   private static final byte ARROW_HEIGHT_LARGE = 6;
   private static final float ARROW_OFFSET_ANGLE = 5.0F;
   private static final byte ARROW_WIDTH = 10;
   private static final byte ARROW_WIDTH_LARGE = 12;
   private static final float CENTER_RADIUS = 8.75F;
   private static final float CENTER_RADIUS_LARGE = 12.5F;
   private static final byte CIRCLE_DIAMETER = 40;
   private static final byte CIRCLE_DIAMETER_LARGE = 56;
   private static final int[] COLORS = new int[]{-16777216};
   private static final float COLOR_START_DELAY_OFFSET = 0.75F;
   public static final byte DEFAULT = 1;
   private static final float END_TRIM_START_DELAY_OFFSET = 0.5F;
   private static final float FULL_ROTATION = 1080.0F;
   public static final byte LARGE = 0;
   private static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
   static final Interpolator MATERIAL_INTERPOLATOR = new FastOutSlowInInterpolator();
   private static final float MAX_PROGRESS_ARC = 0.8F;
   private static final byte NUM_POINTS = 5;
   private static final float START_TRIM_DURATION_OFFSET = 0.5F;
   private static final float STROKE_WIDTH = 2.5F;
   private static final float STROKE_WIDTH_LARGE = 3.0F;
   private Animation mAnimation;
   private final List<Animation> mAnimators = new ArrayList<>();
   boolean mFinishing;
   private float mHeight;
   private View mParent;
   private final MaterialProgressDrawable.Ring mRing = new MaterialProgressDrawable.Ring(this);
   private float mRotation;
   float mRotationCount;
   private float mWidth;

   public MaterialProgressDrawable(View var1) {
      this.mParent = var1;
      this.setColorSchemeColors(COLORS);
      this.updateSizes(1);
      this.setupAnimators();
   }

   private int evaluateColorChange(float var1, int var2, int var3) {
      int var6 = var2 >> 24 & 0xFF;
      int var4 = var2 >> 16 & 0xFF;
      int var5 = var2 >> 8 & 0xFF;
      var2 &= 255;
      return var6 + (int)((float)((var3 >> 24 & 0xFF) - var6) * var1) << 24
         | var4 + (int)((float)((var3 >> 16 & 0xFF) - var4) * var1) << 16
         | var5 + (int)((float)((var3 >> 8 & 0xFF) - var5) * var1) << 8
         | var2 + (int)(var1 * (float)((var3 & 0xFF) - var2));
   }

   private void setSizeParameters(int var1, int var2, float var3, float var4, float var5, float var6) {
      float var7 = Resources.getSystem().getDisplayMetrics().density;
      this.mWidth = (float)var1 * var7;
      this.mHeight = (float)var2 * var7;
      this.mRing.setColorIndex(0);
      Paint var8 = this.mRing.mPaint;
      var4 *= var7;
      var8.setStrokeWidth(var4);
      this.mRing.mStrokeWidth = var4;
      this.mRing.mRingCenterRadius = (double)(var3 * var7);
      this.mRing.mArrowWidth = (int)(var5 * var7);
      this.mRing.mArrowHeight = (int)(var6 * var7);
      this.mRing.setInsets((int)this.mWidth, (int)this.mHeight);
      this.invalidateSelf();
   }

   private void setupAnimators() {
      MaterialProgressDrawable.Ring var1 = this.mRing;
      Animation var2 = new Animation(this, var1) {
         final MaterialProgressDrawable this$0;
         final MaterialProgressDrawable.Ring val$ring;

         {
            this.this$0 = var1;
            this.val$ring = var2;
         }

         public void applyTransformation(float var1, Transformation var2) {
            if (this.this$0.mFinishing) {
               this.this$0.applyFinishTranslation(var1, this.val$ring);
            } else {
               float var3 = this.this$0.getMinProgressArc(this.val$ring);
               float var4 = this.val$ring.mStartingEndTrim;
               float var7 = this.val$ring.mStartingStartTrim;
               float var5 = this.val$ring.mStartingRotation;
               this.this$0.updateRingColor(var1, this.val$ring);
               if (var1 <= 0.5F) {
                  float var6 = var1 / 0.5F;
                  this.val$ring.mStartTrim = var7 + (0.8F - var3) * MaterialProgressDrawable.MATERIAL_INTERPOLATOR.getInterpolation(var6);
               }

               if (var1 > 0.5F) {
                  float var9 = (var1 - 0.5F) / 0.5F;
                  this.val$ring.mEndTrim = var4 + (0.8F - var3) * MaterialProgressDrawable.MATERIAL_INTERPOLATOR.getInterpolation(var9);
               }

               this.this$0.setProgressRotation(var5 + 0.25F * var1);
               var3 = this.this$0.mRotationCount / 5.0F;
               this.this$0.setRotation(var1 * 216.0F + var3 * 1080.0F);
            }
         }
      };
      var2.setRepeatCount(-1);
      var2.setRepeatMode(1);
      var2.setInterpolator(LINEAR_INTERPOLATOR);
      var2.setAnimationListener(new AnimationListener(this, var1) {
         final MaterialProgressDrawable this$0;
         final MaterialProgressDrawable.Ring val$ring;

         {
            this.this$0 = var1;
            this.val$ring = var2;
         }

         public void onAnimationEnd(Animation var1) {
         }

         public void onAnimationRepeat(Animation var1) {
            this.val$ring.storeOriginals();
            this.val$ring.goToNextColor();
            MaterialProgressDrawable.Ring var2 = this.val$ring;
            var2.mStartTrim = var2.mEndTrim;
            if (this.this$0.mFinishing) {
               this.this$0.mFinishing = false;
               var1.setDuration(1332L);
               this.this$0.showArrow(false);
            } else {
               MaterialProgressDrawable var3 = this.this$0;
               var3.mRotationCount = (var3.mRotationCount + 1.0F) % 5.0F;
            }
         }

         public void onAnimationStart(Animation var1) {
            this.this$0.mRotationCount = 0.0F;
         }
      });
      this.mAnimation = var2;
   }

   void applyFinishTranslation(float var1, MaterialProgressDrawable.Ring var2) {
      this.updateRingColor(var1, var2);
      float var3 = (float)(Math.floor((double)(var2.mStartingRotation / 0.8F)) + 1.0);
      float var4 = this.getMinProgressArc(var2);
      this.setStartEndTrim(var2.mStartingStartTrim + (var2.mStartingEndTrim - var4 - var2.mStartingStartTrim) * var1, var2.mStartingEndTrim);
      this.setProgressRotation(var2.mStartingRotation + (var3 - var2.mStartingRotation) * var1);
   }

   public void draw(Canvas var1) {
      Rect var3 = this.getBounds();
      int var2 = var1.save();
      var1.rotate(this.mRotation, var3.exactCenterX(), var3.exactCenterY());
      this.mRing.draw(var1, var3);
      var1.restoreToCount(var2);
   }

   public int getIntrinsicHeight() {
      return (int)this.mHeight;
   }

   public int getIntrinsicWidth() {
      return (int)this.mWidth;
   }

   float getMinProgressArc(MaterialProgressDrawable.Ring var1) {
      return (float)Math.toRadians((double)var1.mStrokeWidth / (var1.mRingCenterRadius * (Math.PI * 2)));
   }

   public int getOpacity() {
      return -3;
   }

   public boolean isRunning() {
      List var4 = this.mAnimators;
      int var2 = var4.size();

      for (int var1 = 0; var1 < var2; var1++) {
         Animation var3 = (Animation)var4.get(var1);
         if (var3.hasStarted() && !var3.hasEnded()) {
            return true;
         }
      }

      return false;
   }

   public void setAlpha(int var1) {
   }

   public void setArrowScale(float var1) {
      if (this.mRing.mArrowScale != var1) {
         this.mRing.mArrowScale = var1;
         this.invalidateSelf();
      }
   }

   public void setColorFilter(ColorFilter var1) {
      this.mRing.mPaint.setColorFilter(var1);
      this.invalidateSelf();
   }

   public void setColorSchemeColors(int... var1) {
      this.mRing.mColors = var1;
      this.mRing.setColorIndex(0);
   }

   public void setProgressRotation(float var1) {
      this.mRing.mRotation = var1;
      this.invalidateSelf();
   }

   void setRotation(float var1) {
      this.mRotation = var1;
      this.invalidateSelf();
   }

   public void setStartEndTrim(float var1, float var2) {
      this.mRing.mStartTrim = var1;
      this.mRing.mEndTrim = var2;
      this.invalidateSelf();
   }

   public void showArrow(boolean var1) {
      if (this.mRing.mShowArrow != var1) {
         this.mRing.mShowArrow = var1;
         this.invalidateSelf();
      }
   }

   public void start() {
      this.mAnimation.reset();
      this.mRing.storeOriginals();
      if (this.mRing.mEndTrim != this.mRing.mStartTrim) {
         this.mFinishing = true;
         this.mAnimation.setDuration(666L);
         this.mParent.startAnimation(this.mAnimation);
      } else {
         this.mRing.setColorIndex(0);
         this.mRing.resetOriginals();
         this.mAnimation.setDuration(1332L);
         this.mParent.startAnimation(this.mAnimation);
      }
   }

   public void stop() {
      this.mParent.clearAnimation();
      this.mRing.setColorIndex(0);
      this.mRing.resetOriginals();
      this.showArrow(false);
      this.setRotation(0.0F);
   }

   void updateRingColor(float var1, MaterialProgressDrawable.Ring var2) {
      if (var1 > 0.75F) {
         var2.mCurrentColor = this.evaluateColorChange((var1 - 0.75F) / 0.25F, var2.getStartingColor(), var2.getNextColor());
      }
   }

   public void updateSizes(int var1) {
      if (var1 == 0) {
         this.setSizeParameters(56, 56, 12.5F, 3.0F, 12.0F, 6.0F);
      } else {
         this.setSizeParameters(40, 40, 8.75F, 2.5F, 10.0F, 5.0F);
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface ProgressDrawableSize {
   }

   private class Ring {
      Path mArrow;
      int mArrowHeight;
      final Paint mArrowPaint;
      float mArrowScale;
      int mArrowWidth;
      int mColorIndex;
      int[] mColors;
      int mCurrentColor;
      float mEndTrim;
      final Paint mPaint;
      double mRingCenterRadius;
      float mRotation;
      boolean mShowArrow;
      float mStartTrim;
      float mStartingEndTrim;
      float mStartingRotation;
      float mStartingStartTrim;
      float mStrokeInset;
      float mStrokeWidth;
      final RectF mTempBounds;
      final MaterialProgressDrawable this$0;

      Ring(MaterialProgressDrawable var1) {
         this.this$0 = var1;
         this.mTempBounds = new RectF();
         Paint var2 = new Paint();
         this.mPaint = var2;
         Paint var3 = new Paint();
         this.mArrowPaint = var3;
         this.mStartTrim = 0.0F;
         this.mEndTrim = 0.0F;
         this.mRotation = 0.0F;
         this.mStrokeWidth = 5.0F;
         this.mStrokeInset = 2.5F;
         var2.setStrokeCap(Cap.SQUARE);
         var2.setAntiAlias(true);
         var2.setStyle(Style.STROKE);
         var3.setStyle(Style.FILL);
         var3.setAntiAlias(true);
      }

      private void drawTriangle(Canvas var1, float var2, float var3, Rect var4) {
         if (this.mShowArrow) {
            Path var11 = this.mArrow;
            if (var11 == null) {
               var11 = new Path();
               this.mArrow = var11;
               var11.setFillType(FillType.EVEN_ODD);
            } else {
               var11.reset();
            }

            float var5 = (float)((int)this.mStrokeInset / 2);
            float var7 = this.mArrowScale;
            float var10 = (float)(this.mRingCenterRadius * Math.cos(0.0) + (double)var4.exactCenterX());
            float var8 = (float)(this.mRingCenterRadius * Math.sin(0.0) + (double)var4.exactCenterY());
            this.mArrow.moveTo(0.0F, 0.0F);
            this.mArrow.lineTo((float)this.mArrowWidth * this.mArrowScale, 0.0F);
            var11 = this.mArrow;
            float var9 = (float)this.mArrowWidth;
            float var6 = this.mArrowScale;
            var11.lineTo(var9 * var6 / 2.0F, (float)this.mArrowHeight * var6);
            this.mArrow.offset(var10 - var5 * var7, var8);
            this.mArrow.close();
            this.mArrowPaint.setColor(this.mCurrentColor);
            var1.rotate(var2 + var3 - 5.0F, var4.exactCenterX(), var4.exactCenterY());
            var1.drawPath(this.mArrow, this.mArrowPaint);
         }
      }

      private int getNextColorIndex() {
         return (this.mColorIndex + 1) % this.mColors.length;
      }

      public void draw(Canvas var1, Rect var2) {
         RectF var5 = this.mTempBounds;
         var5.set(var2);
         float var3 = this.mStrokeInset;
         var5.inset(var3, var3);
         var3 = this.mStartTrim;
         float var4 = this.mRotation;
         var3 = (var3 + var4) * 360.0F;
         var4 = (this.mEndTrim + var4) * 360.0F - var3;
         if (var4 != 0.0F) {
            this.mPaint.setColor(this.mCurrentColor);
            var1.drawArc(var5, var3, var4, false, this.mPaint);
         }

         this.drawTriangle(var1, var3, var4, var2);
      }

      public int getNextColor() {
         return this.mColors[this.getNextColorIndex()];
      }

      public int getStartingColor() {
         return this.mColors[this.mColorIndex];
      }

      public void goToNextColor() {
         this.setColorIndex(this.getNextColorIndex());
      }

      public void resetOriginals() {
         this.mStartingStartTrim = 0.0F;
         this.mStartingEndTrim = 0.0F;
         this.mStartingRotation = 0.0F;
         this.mStartTrim = 0.0F;
         this.mEndTrim = 0.0F;
         this.mRotation = 0.0F;
      }

      public void setColorIndex(int var1) {
         this.mColorIndex = var1;
         this.mCurrentColor = this.mColors[var1];
      }

      public void setInsets(int var1, int var2) {
         float var5 = (float)Math.min(var1, var2);
         double var3 = this.mRingCenterRadius;
         if (!(var3 <= 0.0) && !(var5 < 0.0F)) {
            var3 = (double)(var5 / 2.0F) - var3;
         } else {
            var3 = Math.ceil((double)(this.mStrokeWidth / 2.0F));
         }

         this.mStrokeInset = (float)var3;
      }

      public void storeOriginals() {
         this.mStartingStartTrim = this.mStartTrim;
         this.mStartingEndTrim = this.mEndTrim;
         this.mStartingRotation = this.mRotation;
      }
   }
}
