package com.scwang.smart.refresh.header;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.content.ContextCompat;
import com.scwang.smart.refresh.header.radar.R;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smart.refresh.layout.util.SmartUtil;

public class BezierRadarHeader extends SimpleComponent implements RefreshHeader {
   protected static final byte PROPERTY_DOT_ALPHA = 2;
   protected static final byte PROPERTY_RADAR_ANGLE = 4;
   protected static final byte PROPERTY_RADAR_SCALE = 0;
   protected static final byte PROPERTY_RIPPLE_RADIUS = 3;
   protected static final byte PROPERTY_WAVE_HEIGHT = 1;
   protected int mAccentColor;
   protected Animator mAnimatorSet;
   protected float mDotAlpha;
   protected float mDotFraction;
   protected float mDotRadius;
   protected boolean mEnableHorizontalDrag = false;
   protected boolean mManualAccentColor;
   protected boolean mManualPrimaryColor;
   protected Paint mPaint;
   protected Path mPath;
   protected int mPrimaryColor;
   protected int mRadarAngle;
   protected float mRadarCircle;
   protected float mRadarRadius;
   protected RectF mRadarRect;
   protected float mRadarScale;
   protected float mRippleRadius;
   protected int mWaveHeight;
   protected int mWaveOffsetX = -1;
   protected int mWaveOffsetY = 0;
   protected boolean mWavePulling;
   protected int mWaveTop;

   public BezierRadarHeader(Context var1) {
      this(var1, null);
   }

   public BezierRadarHeader(Context var1, AttributeSet var2) {
      super(var1, var2, 0);
      this.mRadarAngle = 0;
      this.mRadarRadius = 0.0F;
      this.mRadarCircle = 0.0F;
      this.mRadarScale = 0.0F;
      this.mRadarRect = new RectF(0.0F, 0.0F, 0.0F, 0.0F);
      this.mSpinnerStyle = SpinnerStyle.FixedBehind;
      this.mPath = new Path();
      Paint var3 = new Paint();
      this.mPaint = var3;
      var3.setAntiAlias(true);
      this.mDotRadius = (float)SmartUtil.dp2px(7.0F);
      this.mRadarRadius = (float)SmartUtil.dp2px(20.0F);
      this.mRadarCircle = (float)SmartUtil.dp2px(7.0F);
      this.mPaint.setStrokeWidth((float)SmartUtil.dp2px(3.0F));
      this.setMinimumHeight(SmartUtil.dp2px(100.0F));
      if (this.isInEditMode()) {
         this.mWaveTop = 1000;
         this.mRadarScale = 1.0F;
         this.mRadarAngle = 270;
      } else {
         this.mRadarScale = 0.0F;
      }

      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.BezierRadarHeader);
      this.mEnableHorizontalDrag = var4.getBoolean(R.styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.mEnableHorizontalDrag);
      this.setAccentColor(var4.getColor(R.styleable.BezierRadarHeader_srlAccentColor, -1));
      this.setPrimaryColor(var4.getColor(R.styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
      this.mManualAccentColor = var4.hasValue(R.styleable.BezierRadarHeader_srlAccentColor);
      this.mManualPrimaryColor = var4.hasValue(R.styleable.BezierRadarHeader_srlPrimaryColor);
      var4.recycle();
   }

   protected void dispatchDraw(Canvas var1) {
      int var3 = this.getWidth();
      int var2;
      if (this.isInEditMode()) {
         var2 = this.getHeight();
      } else {
         var2 = this.mWaveOffsetY;
      }

      this.drawWave(var1, var3);
      this.drawDot(var1, var3, var2);
      this.drawRadar(var1, var3, var2);
      this.drawRipple(var1, var3, var2);
      super.dispatchDraw(var1);
   }

   protected void drawDot(Canvas var1, int var2, int var3) {
      float var4 = this.mDotAlpha;
      float var5 = 0.0F;
      if (var4 > 0.0F) {
         this.mPaint.setColor(this.mAccentColor);
         float var6 = SmartUtil.px2dp(var3);
         float var7 = (float)var2;
         float var8 = var7 * 1.0F / 7.0F;
         float var9 = this.mDotFraction;
         if (var9 > 1.0F) {
            var4 = (var9 - 1.0F) * var8 / var9;
         } else {
            var4 = 0.0F;
         }

         float var10 = (float)var3;
         if (var9 > 1.0F) {
            var5 = (var9 - 1.0F) * var10 / 2.0F / var9;
         }

         for (int var13 = 0; var13 < 7; var13++) {
            float var11 = (float)var13 + 1.0F - 4.0F;
            float var12 = Math.abs(var11) / 7.0F;
            this.mPaint.setAlpha((int)((double)(this.mDotAlpha * (1.0F - var12 * 2.0F) * 255.0F) * (1.0 - 1.0 / Math.pow((double)var6 / 800.0 + 1.0, 15.0))));
            var12 = this.mDotRadius * (1.0F - 1.0F / (var6 / 10.0F + 1.0F));
            var1.drawCircle(var7 / 2.0F - var12 / 2.0F + (var8 * var9 - var4) * var11, (var10 - var5) / 2.0F, var12, this.mPaint);
         }

         this.mPaint.setAlpha(255);
      }
   }

   protected void drawRadar(Canvas var1, int var2, int var3) {
      if (this.mAnimatorSet != null || this.isInEditMode()) {
         float var4 = this.mRadarRadius;
         float var6 = this.mRadarScale;
         var4 *= var6;
         float var8 = this.mRadarCircle;
         this.mPaint.setColor(this.mAccentColor);
         this.mPaint.setStyle(Style.FILL);
         float var5 = (float)var2 / 2.0F;
         float var7 = (float)var3 / 2.0F;
         var1.drawCircle(var5, var7, var4, this.mPaint);
         this.mPaint.setStyle(Style.STROKE);
         var6 = var8 * var6 + var4;
         var1.drawCircle(var5, var7, var6, this.mPaint);
         this.mPaint.setColor(this.mPrimaryColor & 16777215 | 1426063360);
         this.mPaint.setStyle(Style.FILL);
         this.mRadarRect.set(var5 - var4, var7 - var4, var5 + var4, var4 + var7);
         var1.drawArc(this.mRadarRect, 270.0F, (float)this.mRadarAngle, true, this.mPaint);
         this.mPaint.setStyle(Style.STROKE);
         this.mRadarRect.set(var5 - var6, var7 - var6, var5 + var6, var7 + var6);
         var1.drawArc(this.mRadarRect, 270.0F, (float)this.mRadarAngle, false, this.mPaint);
         this.mPaint.setStyle(Style.FILL);
      }
   }

   protected void drawRipple(Canvas var1, int var2, int var3) {
      if (this.mRippleRadius > 0.0F) {
         this.mPaint.setColor(this.mAccentColor);
         var1.drawCircle((float)var2 / 2.0F, (float)var3 / 2.0F, this.mRippleRadius, this.mPaint);
      }
   }

   protected void drawWave(Canvas var1, int var2) {
      this.mPath.reset();
      this.mPath.lineTo(0.0F, (float)this.mWaveTop);
      Path var7 = this.mPath;
      int var6 = this.mWaveOffsetX;
      float var3;
      if (var6 >= 0) {
         var3 = (float)var6;
      } else {
         var3 = (float)var2 / 2.0F;
      }

      var6 = this.mWaveTop;
      float var5 = (float)(this.mWaveHeight + var6);
      float var4 = (float)var2;
      var7.quadTo(var3, var5, var4, (float)var6);
      this.mPath.lineTo(var4, 0.0F);
      this.mPaint.setColor(this.mPrimaryColor);
      var1.drawPath(this.mPath, this.mPaint);
   }

   @Override
   public boolean isSupportHorizontalDrag() {
      return this.mEnableHorizontalDrag;
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      Animator var1 = this.mAnimatorSet;
      if (var1 != null) {
         var1.removeAllListeners();
         this.mAnimatorSet.end();
         this.mAnimatorSet = null;
      }
   }

   @Override
   public int onFinish(RefreshLayout var1, boolean var2) {
      Animator var6 = this.mAnimatorSet;
      if (var6 != null) {
         var6.removeAllListeners();
         this.mAnimatorSet.end();
         this.mAnimatorSet = null;
      }

      int var5 = this.getWidth();
      int var4 = this.mWaveOffsetY;
      float var3 = (float)Math.sqrt((double)(var5 * var5 + var4 * var4));
      ValueAnimator var7 = ValueAnimator.ofFloat(new float[]{this.mRadarRadius, var3});
      var7.setDuration(400L);
      var7.addUpdateListener(new BezierRadarHeader.AnimatorUpdater(this, (byte)3));
      var7.start();
      return 400;
   }

   @Override
   public void onHorizontalDrag(float var1, int var2, int var3) {
      this.mWaveOffsetX = var2;
      this.invalidate();
   }

   @Override
   public void onMoving(boolean var1, float var2, int var3, int var4, int var5) {
      this.mWaveOffsetY = var3;
      if (var1 || this.mWavePulling) {
         this.mWavePulling = true;
         this.mWaveTop = Math.min(var4, var3);
         this.mWaveHeight = (int)((float)Math.max(0, var3 - var4) * 1.9F);
         this.mDotFraction = var2;
         this.invalidate();
      }
   }

   @Override
   public void onReleased(RefreshLayout var1, int var2, int var3) {
      this.mWaveTop = var2 - 1;
      this.mWavePulling = false;
      SmartUtil var7 = new SmartUtil(SmartUtil.INTERPOLATOR_DECELERATE);
      ValueAnimator var5 = ValueAnimator.ofFloat(new float[]{1.0F, 0.0F});
      var5.setInterpolator(var7);
      var5.addUpdateListener(new BezierRadarHeader.AnimatorUpdater(this, (byte)2));
      ValueAnimator var4 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
      var5.setInterpolator(var7);
      var4.addUpdateListener(new BezierRadarHeader.AnimatorUpdater(this, (byte)0));
      ValueAnimator var6 = ValueAnimator.ofInt(new int[]{0, 360});
      var6.setDuration(720L);
      var6.setRepeatCount(-1);
      var6.setInterpolator(new AccelerateDecelerateInterpolator());
      var6.addUpdateListener(new BezierRadarHeader.AnimatorUpdater(this, (byte)4));
      AnimatorSet var8 = new AnimatorSet();
      var8.playSequentially(new Animator[]{var5, var4, var6});
      var8.start();
      var2 = this.mWaveHeight;
      var4 = ValueAnimator.ofInt(new int[]{var2, 0, -((int)((float)var2 * 0.8F)), 0, -((int)((float)var2 * 0.4F)), 0});
      var4.addUpdateListener(new BezierRadarHeader.AnimatorUpdater(this, (byte)1));
      var4.setInterpolator(new SmartUtil(SmartUtil.INTERPOLATOR_DECELERATE));
      var4.setDuration(800L);
      var4.start();
      this.mAnimatorSet = var8;
   }

   @Override
   public void onStateChanged(RefreshLayout var1, RefreshState var2, RefreshState var3) {
      int var4 = <unrepresentable>.$SwitchMap$com$scwang$smart$refresh$layout$constant$RefreshState[var3.ordinal()];
      if (var4 == 1 || var4 == 2) {
         this.mDotAlpha = 1.0F;
         this.mRadarScale = 0.0F;
         this.mRippleRadius = 0.0F;
      }
   }

   public BezierRadarHeader setAccentColor(int var1) {
      this.mAccentColor = var1;
      this.mManualAccentColor = true;
      return this;
   }

   public BezierRadarHeader setAccentColorId(int var1) {
      this.setAccentColor(ContextCompat.getColor(this.getContext(), var1));
      return this;
   }

   public BezierRadarHeader setEnableHorizontalDrag(boolean var1) {
      this.mEnableHorizontalDrag = var1;
      if (!var1) {
         this.mWaveOffsetX = -1;
      }

      return this;
   }

   public BezierRadarHeader setPrimaryColor(int var1) {
      this.mPrimaryColor = var1;
      this.mManualPrimaryColor = true;
      return this;
   }

   public BezierRadarHeader setPrimaryColorId(int var1) {
      this.setPrimaryColor(ContextCompat.getColor(this.getContext(), var1));
      return this;
   }

   @Deprecated
   @Override
   public void setPrimaryColors(int... var1) {
      if (var1.length > 0 && !this.mManualPrimaryColor) {
         this.setPrimaryColor(var1[0]);
         this.mManualPrimaryColor = false;
      }

      if (var1.length > 1 && !this.mManualAccentColor) {
         this.setAccentColor(var1[1]);
         this.mManualAccentColor = false;
      }
   }

   protected class AnimatorUpdater implements AnimatorUpdateListener {
      byte propertyName;
      final BezierRadarHeader this$0;

      AnimatorUpdater(BezierRadarHeader var1, byte var2) {
         this.this$0 = var1;
         this.propertyName = var2;
      }

      public void onAnimationUpdate(ValueAnimator var1) {
         byte var2 = this.propertyName;
         if (var2 == 0) {
            this.this$0.mRadarScale = (Float)var1.getAnimatedValue();
         } else if (1 == var2) {
            if (this.this$0.mWavePulling) {
               var1.cancel();
               return;
            }

            this.this$0.mWaveHeight = (Integer)var1.getAnimatedValue() / 2;
         } else if (2 == var2) {
            this.this$0.mDotAlpha = (Float)var1.getAnimatedValue();
         } else if (3 == var2) {
            this.this$0.mRippleRadius = (Float)var1.getAnimatedValue();
         } else if (4 == var2) {
            this.this$0.mRadarAngle = (Integer)var1.getAnimatedValue();
         }

         this.this$0.invalidate();
      }
   }
}
