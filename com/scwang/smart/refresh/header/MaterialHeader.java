package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View.MeasureSpec;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.scwang.smart.refresh.header.material.CircleImageView;
import com.scwang.smart.refresh.header.material.MaterialProgressDrawable;
import com.scwang.smart.refresh.header.material.R;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smart.refresh.layout.util.SmartUtil;

public class MaterialHeader extends SimpleComponent implements RefreshHeader {
   protected static final int CIRCLE_BG_LIGHT = -328966;
   protected static final int CIRCLE_DIAMETER = 40;
   protected static final int CIRCLE_DIAMETER_LARGE = 56;
   protected static final float MAX_PROGRESS_ANGLE = 0.8F;
   public static final int SIZE_DEFAULT = 1;
   public static final int SIZE_LARGE = 0;
   protected Paint mBezierPaint;
   protected Path mBezierPath;
   protected int mCircleDiameter;
   protected ImageView mCircleView;
   protected boolean mFinished;
   protected int mHeadHeight;
   protected MaterialProgressDrawable mProgress;
   protected boolean mScrollableWhenRefreshing;
   protected boolean mShowBezierWave = false;
   protected RefreshState mState;
   protected int mWaveHeight;

   public MaterialHeader(Context var1) {
      this(var1, null);
   }

   public MaterialHeader(Context var1, AttributeSet var2) {
      super(var1, var2, 0);
      this.mScrollableWhenRefreshing = true;
      this.mSpinnerStyle = SpinnerStyle.MatchLayout;
      this.setMinimumHeight(SmartUtil.dp2px(100.0F));
      MaterialProgressDrawable var5 = new MaterialProgressDrawable(this);
      this.mProgress = var5;
      var5.setColorSchemeColors(-16737844, -48060, -10053376, -5609780, -30720);
      CircleImageView var9 = new CircleImageView(var1, -328966);
      this.mCircleView = var9;
      var9.setImageDrawable(this.mProgress);
      this.mCircleView.setAlpha(0.0F);
      this.addView(this.mCircleView);
      this.mCircleDiameter = (int)(this.getResources().getDisplayMetrics().density * 40.0F);
      this.mBezierPath = new Path();
      Paint var10 = new Paint();
      this.mBezierPaint = var10;
      var10.setAntiAlias(true);
      this.mBezierPaint.setStyle(Style.FILL);
      TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.MaterialHeader);
      this.mShowBezierWave = var6.getBoolean(R.styleable.MaterialHeader_srlShowBezierWave, this.mShowBezierWave);
      this.mScrollableWhenRefreshing = var6.getBoolean(R.styleable.MaterialHeader_srlScrollableWhenRefreshing, this.mScrollableWhenRefreshing);
      this.mBezierPaint.setColor(var6.getColor(R.styleable.MaterialHeader_srlPrimaryColor, -15614977));
      if (var6.hasValue(R.styleable.MaterialHeader_srlShadowRadius)) {
         int var4 = var6.getDimensionPixelOffset(R.styleable.MaterialHeader_srlShadowRadius, 0);
         int var3 = var6.getColor(R.styleable.MaterialHeader_mhShadowColor, -16777216);
         this.mBezierPaint.setShadowLayer((float)var4, 0.0F, 0.0F, var3);
         this.setLayerType(1, null);
      }

      this.mShowBezierWave = var6.getBoolean(R.styleable.MaterialHeader_mhShowBezierWave, this.mShowBezierWave);
      this.mScrollableWhenRefreshing = var6.getBoolean(R.styleable.MaterialHeader_mhScrollableWhenRefreshing, this.mScrollableWhenRefreshing);
      if (var6.hasValue(R.styleable.MaterialHeader_mhPrimaryColor)) {
         this.mBezierPaint.setColor(var6.getColor(R.styleable.MaterialHeader_mhPrimaryColor, -15614977));
      }

      if (var6.hasValue(R.styleable.MaterialHeader_mhShadowRadius)) {
         int var8 = var6.getDimensionPixelOffset(R.styleable.MaterialHeader_mhShadowRadius, 0);
         int var7 = var6.getColor(R.styleable.MaterialHeader_mhShadowColor, -16777216);
         this.mBezierPaint.setShadowLayer((float)var8, 0.0F, 0.0F, var7);
         this.setLayerType(1, null);
      }

      var6.recycle();
   }

   protected void dispatchDraw(Canvas var1) {
      if (this.mShowBezierWave) {
         this.mBezierPath.reset();
         this.mBezierPath.lineTo(0.0F, (float)this.mHeadHeight);
         this.mBezierPath
            .quadTo(
               (float)this.getMeasuredWidth() / 2.0F,
               (float)this.mHeadHeight + (float)this.mWaveHeight * 1.9F,
               (float)this.getMeasuredWidth(),
               (float)this.mHeadHeight
            );
         this.mBezierPath.lineTo((float)this.getMeasuredWidth(), 0.0F);
         var1.drawPath(this.mBezierPath, this.mBezierPaint);
      }

      super.dispatchDraw(var1);
   }

   @Override
   public int onFinish(RefreshLayout var1, boolean var2) {
      ImageView var3 = this.mCircleView;
      this.mProgress.stop();
      var3.animate().scaleX(0.0F).scaleY(0.0F);
      this.mFinished = true;
      return 0;
   }

   @Override
   public void onInitialized(RefreshKernel var1, int var2, int var3) {
      if (!this.mShowBezierWave) {
         var1.requestDefaultTranslationContentFor(this, false);
      }

      if (this.isInEditMode()) {
         var2 /= 2;
         this.mHeadHeight = var2;
         this.mWaveHeight = var2;
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      if (this.getChildCount() != 0) {
         ImageView var6 = this.mCircleView;
         var5 = this.getMeasuredWidth();
         var3 = var6.getMeasuredWidth();
         var2 = var6.getMeasuredHeight();
         if (this.isInEditMode()) {
            var4 = this.mHeadHeight;
            if (var4 > 0) {
               var4 -= var2 / 2;
               var5 /= 2;
               var3 /= 2;
               var6.layout(var5 - var3, var4, var5 + var3, var2 + var4);
               this.mProgress.showArrow(true);
               this.mProgress.setStartEndTrim(0.0F, 0.8F);
               this.mProgress.setArrowScale(1.0F);
               var6.setAlpha(1.0F);
               var6.setVisibility(0);
               return;
            }
         }

         var4 = var5 / 2;
         var3 /= 2;
         var6.layout(var4 - var3, -var2, var4 + var3, 0);
      }
   }

   public void onMeasure(int var1, int var2) {
      super.setMeasuredDimension(MeasureSpec.getSize(var1), MeasureSpec.getSize(var2));
      this.mCircleView.measure(MeasureSpec.makeMeasureSpec(this.mCircleDiameter, 1073741824), MeasureSpec.makeMeasureSpec(this.mCircleDiameter, 1073741824));
   }

   @Override
   public void onMoving(boolean var1, float var2, int var3, int var4, int var5) {
      if (this.mState != RefreshState.Refreshing) {
         if (this.mShowBezierWave) {
            this.mHeadHeight = Math.min(var3, var4);
            this.mWaveHeight = Math.max(0, var3 - var4);
            this.postInvalidate();
         }

         if (var1 || !this.mProgress.isRunning() && !this.mFinished) {
            if (this.mState != RefreshState.Refreshing) {
               var2 = (float)var3;
               float var8 = (float)var4;
               var2 = (float)Math.max((double)Math.min(1.0F, Math.abs(var2 * 1.0F / var8)) - 0.4, 0.0) * 5.0F / 3.0F;
               double var6 = (double)(Math.max(0.0F, Math.min((float)(Math.abs(var3) - var4), var8 * 2.0F) / var8) / 4.0F);
               var8 = (float)(var6 - Math.pow(var6, 2.0));
               this.mProgress.showArrow(true);
               this.mProgress.setStartEndTrim(0.0F, Math.min(0.8F, var2 * 0.8F));
               this.mProgress.setArrowScale(Math.min(1.0F, var2));
               this.mProgress.setProgressRotation((var2 * 0.4F - 0.25F + var8 * 2.0F * 2.0F) * 0.5F);
            }

            ImageView var9 = this.mCircleView;
            var2 = (float)var3;
            var9.setTranslationY(Math.min(var2, var2 / 2.0F + (float)this.mCircleDiameter / 2.0F));
            var9.setAlpha(Math.min(1.0F, var2 * 4.0F / (float)this.mCircleDiameter));
         }
      }
   }

   @Override
   public void onReleased(RefreshLayout var1, int var2, int var3) {
      this.mProgress.start();
   }

   @Override
   public void onStateChanged(RefreshLayout var1, RefreshState var2, RefreshState var3) {
      ImageView var4 = this.mCircleView;
      this.mState = var3;
      if (<unrepresentable>.$SwitchMap$com$scwang$smart$refresh$layout$constant$RefreshState[var3.ordinal()] == 4) {
         this.mFinished = false;
         var4.setVisibility(0);
         var4.setTranslationY(0.0F);
         var4.setScaleX(1.0F);
         var4.setScaleY(1.0F);
      }
   }

   public MaterialHeader setColorSchemeColors(int... var1) {
      this.mProgress.setColorSchemeColors(var1);
      return this;
   }

   public MaterialHeader setColorSchemeResources(int... var1) {
      Context var3 = this.getContext();
      int[] var4 = new int[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var4[var2] = ContextCompat.getColor(var3, var1[var2]);
      }

      return this.setColorSchemeColors(var4);
   }

   @Deprecated
   @Override
   public void setPrimaryColors(int... var1) {
      if (var1.length > 0) {
         this.mBezierPaint.setColor(var1[0]);
      }
   }

   public MaterialHeader setProgressBackgroundColorSchemeColor(int var1) {
      this.mCircleView.setBackgroundColor(var1);
      return this;
   }

   public MaterialHeader setProgressBackgroundColorSchemeResource(int var1) {
      this.setProgressBackgroundColorSchemeColor(ContextCompat.getColor(this.getContext(), var1));
      return this;
   }

   public MaterialHeader setScrollableWhenRefreshing(boolean var1) {
      this.mScrollableWhenRefreshing = var1;
      return this;
   }

   public MaterialHeader setShowBezierWave(boolean var1) {
      this.mShowBezierWave = var1;
      return this;
   }

   public MaterialHeader setSize(int var1) {
      if (var1 != 0 && var1 != 1) {
         return this;
      } else {
         DisplayMetrics var2 = this.getResources().getDisplayMetrics();
         if (var1 == 0) {
            this.mCircleDiameter = (int)(var2.density * 56.0F);
         } else {
            this.mCircleDiameter = (int)(var2.density * 40.0F);
         }

         this.mCircleView.setImageDrawable(null);
         this.mProgress.updateSizes(var1);
         this.mCircleView.setImageDrawable(this.mProgress);
         return this;
      }
   }
}
