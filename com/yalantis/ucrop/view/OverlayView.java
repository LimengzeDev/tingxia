package com.yalantis.ucrop.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.Path.Direction;
import android.graphics.Region.Op;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.callback.OverlayViewChangeListener;
import com.yalantis.ucrop.util.DensityUtil;
import com.yalantis.ucrop.util.RectUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class OverlayView extends View {
   public static final boolean DEFAULT_CIRCLE_DIMMED_LAYER = false;
   public static final int DEFAULT_CROP_GRID_COLUMN_COUNT = 2;
   public static final int DEFAULT_CROP_GRID_ROW_COUNT = 2;
   public static final int DEFAULT_FREESTYLE_CROP_MODE = 0;
   public static final boolean DEFAULT_SHOW_CROP_FRAME = true;
   public static final boolean DEFAULT_SHOW_CROP_GRID = true;
   public static final int FREESTYLE_CROP_MODE_DISABLE = 0;
   public static final int FREESTYLE_CROP_MODE_ENABLE = 1;
   public static final int FREESTYLE_CROP_MODE_ENABLE_WITH_PASS_THROUGH = 2;
   private static final long SMOOTH_CENTER_DURATION = 1000L;
   private boolean isDragCenter;
   private OverlayViewChangeListener mCallback;
   private boolean mCircleDimmedLayer;
   private Path mCircularPath;
   private Paint mCropFrameCornersPaint;
   private Paint mCropFramePaint;
   protected float[] mCropGridCenter;
   private int mCropGridColumnCount;
   protected float[] mCropGridCorners;
   private Paint mCropGridPaint;
   private int mCropGridRowCount;
   private int mCropRectCornerTouchAreaLineLength;
   private int mCropRectMinSize;
   private final RectF mCropViewRect = new RectF();
   private int mCurrentTouchCornerIndex;
   private int mDimmedColor;
   private Paint mDimmedStrokePaint;
   private int mFreestyleCropMode;
   private float[] mGridPoints;
   private float mPreviousTouchX;
   private float mPreviousTouchY;
   private boolean mShouldSetupCropBounds;
   private boolean mShowCropFrame;
   private boolean mShowCropGrid;
   private float mTargetAspectRatio;
   private final RectF mTempRect = new RectF();
   protected int mThisHeight;
   protected int mThisWidth;
   private int mTouchPointThreshold;
   private ValueAnimator smoothAnimator;

   public OverlayView(Context var1) {
      this(var1, null);
   }

   public OverlayView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public OverlayView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mGridPoints = null;
      this.mCircularPath = new Path();
      this.mDimmedStrokePaint = new Paint(1);
      this.mCropGridPaint = new Paint(1);
      this.mCropFramePaint = new Paint(1);
      this.mCropFrameCornersPaint = new Paint(1);
      this.mFreestyleCropMode = 0;
      this.mPreviousTouchX = -1.0F;
      this.mPreviousTouchY = -1.0F;
      this.mCurrentTouchCornerIndex = -1;
      this.mTouchPointThreshold = this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_threshold);
      this.mCropRectMinSize = this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_min_size);
      this.mCropRectCornerTouchAreaLineLength = this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
      this.init();
   }

   private int getCurrentTouchIndex(float var1, float var2) {
      double var3 = (double)this.mTouchPointThreshold;
      int var10 = -1;
      byte var9 = 0;

      while (var9 < 8) {
         double var7 = Math.sqrt(Math.pow((double)(var1 - this.mCropGridCorners[var9]), 2.0) + Math.pow((double)(var2 - this.mCropGridCorners[var9 + 1]), 2.0));
         double var5 = var3;
         if (var7 < var3) {
            var10 = var9 / 2;
            var5 = var7;
         }

         var9 += 2;
         var3 = var5;
      }

      return this.mFreestyleCropMode == 1 && var10 < 0 && this.mCropViewRect.contains(var1, var2) ? 4 : var10;
   }

   private void initCropFrameStyle(TypedArray var1) {
      int var2 = var1.getDimensionPixelSize(
         R.styleable.ucrop_UCropView_ucrop_frame_stroke_size, this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width)
      );
      int var3 = var1.getColor(R.styleable.ucrop_UCropView_ucrop_frame_color, this.getResources().getColor(R.color.ucrop_color_default_crop_frame));
      this.mCropFramePaint.setStrokeWidth((float)var2);
      this.mCropFramePaint.setColor(var3);
      this.mCropFramePaint.setStyle(Style.STROKE);
      this.mCropFrameCornersPaint.setStrokeWidth((float)(var2 * 3));
      this.mCropFrameCornersPaint.setColor(var3);
      this.mCropFrameCornersPaint.setStyle(Style.STROKE);
   }

   private void initCropGridStyle(TypedArray var1) {
      int var3 = var1.getDimensionPixelSize(
         R.styleable.ucrop_UCropView_ucrop_grid_stroke_size, this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width)
      );
      int var2 = var1.getColor(R.styleable.ucrop_UCropView_ucrop_grid_color, this.getResources().getColor(R.color.ucrop_color_default_crop_grid));
      this.mCropGridPaint.setStrokeWidth((float)var3);
      this.mCropGridPaint.setColor(var2);
      this.mCropGridRowCount = var1.getInt(R.styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
      this.mCropGridColumnCount = var1.getInt(R.styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
   }

   private void smoothToCenter() {
      Point var3 = new Point((this.getRight() + this.getLeft()) / 2, (this.getTop() + this.getBottom()) / 2);
      int var1 = (int)((float)var3.y - this.mCropViewRect.centerY());
      int var2 = (int)((float)var3.x - this.mCropViewRect.centerX());
      RectF var5 = new RectF(this.mCropViewRect);
      new RectF(this.mCropViewRect).offset((float)var2, (float)var1);
      ValueAnimator var4 = this.smoothAnimator;
      if (var4 != null) {
         var4.cancel();
      }

      var4 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
      this.smoothAnimator = var4;
      var4.setDuration(1000L);
      this.smoothAnimator.setInterpolator(new OvershootInterpolator(1.0F));
      this.smoothAnimator.addListener(new AnimatorListenerAdapter(this) {
         final OverlayView this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            if (this.this$0.mCallback != null) {
               this.this$0.mCallback.onCropRectUpdated(this.this$0.mCropViewRect);
            }
         }
      });
      this.smoothAnimator
         .addUpdateListener(
            new AnimatorUpdateListener(this, var2, var1, var5) {
               float lastAnimationValue;
               final OverlayView this$0;
               final RectF val$before;
               final int val$offsetX;
               final int val$offsetY;

               {
                  this.this$0 = var1;
                  this.val$offsetX = var2;
                  this.val$offsetY = var3;
                  this.val$before = var4;
                  this.lastAnimationValue = 0.0F;
               }

               public void onAnimationUpdate(ValueAnimator var1) {
                  float var2 = (float)this.val$offsetX * (Float)var1.getAnimatedValue();
                  float var3 = (float)this.val$offsetY * (Float)var1.getAnimatedValue();
                  this.this$0
                     .mCropViewRect
                     .set(new RectF(this.val$before.left + var2, this.val$before.top + var3, this.val$before.right + var2, this.val$before.bottom + var3));
                  this.this$0.updateGridPoints();
                  this.this$0.postInvalidate();
                  if (this.this$0.mCallback != null) {
                     this.this$0
                        .mCallback
                        .postTranslate(
                           (float)this.val$offsetX * ((Float)var1.getAnimatedValue() - this.lastAnimationValue),
                           (float)this.val$offsetY * ((Float)var1.getAnimatedValue() - this.lastAnimationValue)
                        );
                  }

                  this.lastAnimationValue = (Float)var1.getAnimatedValue();
               }
            }
         );
      this.smoothAnimator.start();
   }

   private void updateCropViewRect(float var1, float var2) {
      this.mTempRect.set(this.mCropViewRect);
      int var4 = this.mCurrentTouchCornerIndex;
      boolean var5 = true;
      if (var4 != 0) {
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  if (var4 == 4) {
                     this.mTempRect.offset(var1 - this.mPreviousTouchX, var2 - this.mPreviousTouchY);
                     if (this.mTempRect.left > (float)this.getLeft()
                        && this.mTempRect.top > (float)this.getTop()
                        && this.mTempRect.right < (float)this.getRight()
                        && this.mTempRect.bottom < (float)this.getBottom()) {
                        this.mCropViewRect.set(this.mTempRect);
                        this.updateGridPoints();
                        this.postInvalidate();
                     }

                     return;
                  }
               } else {
                  this.mTempRect.set(var1, this.mCropViewRect.top, this.mCropViewRect.right, var2);
               }
            } else {
               this.mTempRect.set(this.mCropViewRect.left, this.mCropViewRect.top, var1, var2);
            }
         } else {
            this.mTempRect.set(this.mCropViewRect.left, var2, var1, this.mCropViewRect.bottom);
         }
      } else {
         this.mTempRect.set(var1, var2, this.mCropViewRect.right, this.mCropViewRect.bottom);
      }

      boolean var10;
      if (this.mTempRect.height() >= (float)this.mCropRectMinSize) {
         var10 = true;
      } else {
         var10 = false;
      }

      if (!(this.mTempRect.width() >= (float)this.mCropRectMinSize)) {
         var5 = false;
      }

      RectF var7 = this.mCropViewRect;
      if (var5) {
         var1 = this.mTempRect.left;
      } else {
         var1 = var7.left;
      }

      RectF var6;
      if (var10) {
         var6 = this.mTempRect;
      } else {
         var6 = this.mCropViewRect;
      }

      float var3 = var6.top;
      if (var5) {
         var6 = this.mTempRect;
      } else {
         var6 = this.mCropViewRect;
      }

      var2 = var6.right;
      if (var10) {
         var6 = this.mTempRect;
      } else {
         var6 = this.mCropViewRect;
      }

      var7.set(var1, var3, var2, var6.bottom);
      if (var10 || var5) {
         this.updateGridPoints();
         this.postInvalidate();
      }
   }

   private void updateGridPoints() {
      this.mCropGridCorners = RectUtils.getCornersFromRect(this.mCropViewRect);
      this.mCropGridCenter = RectUtils.getCenterFromRect(this.mCropViewRect);
      this.mGridPoints = null;
      this.mCircularPath.reset();
      this.mCircularPath
         .addCircle(
            this.mCropViewRect.centerX(), this.mCropViewRect.centerY(), Math.min(this.mCropViewRect.width(), this.mCropViewRect.height()) / 2.0F, Direction.CW
         );
   }

   protected void drawCropGrid(Canvas var1) {
      if (this.mShowCropGrid) {
         if (this.mGridPoints == null && !this.mCropViewRect.isEmpty()) {
            this.mGridPoints = new float[this.mCropGridRowCount * 4 + this.mCropGridColumnCount * 4];
            byte var8 = 0;
            int var6 = 0;
            int var12 = 0;

            while (true) {
               int var5 = var8;
               int var7 = var12;
               if (var6 >= this.mCropGridRowCount) {
                  while (var5 < this.mCropGridColumnCount) {
                     float[] var22 = this.mGridPoints;
                     var6 = var7 + 1;
                     float var10 = this.mCropViewRect.width();
                     float var11 = (float)var5 + 1.0F;
                     var22[var7] = var10 * (var11 / (float)(this.mCropGridColumnCount + 1)) + this.mCropViewRect.left;
                     var22 = this.mGridPoints;
                     var12 = var6 + 1;
                     var22[var6] = this.mCropViewRect.top;
                     var22 = this.mGridPoints;
                     var6 = var12 + 1;
                     var22[var12] = this.mCropViewRect.width() * (var11 / (float)(this.mCropGridColumnCount + 1)) + this.mCropViewRect.left;
                     var22 = this.mGridPoints;
                     var7 = var6 + 1;
                     var22[var6] = this.mCropViewRect.bottom;
                     var5++;
                  }
                  break;
               }

               float[] var9 = this.mGridPoints;
               var5 = var12 + 1;
               var9[var12] = this.mCropViewRect.left;
               var9 = this.mGridPoints;
               var7 = var5 + 1;
               float var3 = this.mCropViewRect.height();
               float var2 = (float)var6 + 1.0F;
               var9[var5] = var3 * (var2 / (float)(this.mCropGridRowCount + 1)) + this.mCropViewRect.top;
               var9 = this.mGridPoints;
               var12 = var7 + 1;
               var9[var7] = this.mCropViewRect.right;
               this.mGridPoints[var12] = this.mCropViewRect.height() * (var2 / (float)(this.mCropGridRowCount + 1)) + this.mCropViewRect.top;
               var6++;
               var12++;
            }
         }

         float[] var26 = this.mGridPoints;
         if (var26 != null) {
            var1.drawLines(var26, this.mCropGridPaint);
         }
      }

      if (this.mShowCropFrame) {
         var1.drawRect(this.mCropViewRect, this.mCropFramePaint);
      }

      if (this.mFreestyleCropMode != 0) {
         var1.save();
         this.mTempRect.set(this.mCropViewRect);
         RectF var27 = this.mTempRect;
         int var14 = this.mCropRectCornerTouchAreaLineLength;
         var27.inset((float)var14, (float)(-var14));
         var1.clipRect(this.mTempRect, Op.DIFFERENCE);
         this.mTempRect.set(this.mCropViewRect);
         var27 = this.mTempRect;
         var14 = this.mCropRectCornerTouchAreaLineLength;
         var27.inset((float)(-var14), (float)var14);
         var1.clipRect(this.mTempRect, Op.DIFFERENCE);
         var1.drawRect(this.mCropViewRect, this.mCropFrameCornersPaint);
         var1.restore();
      }
   }

   protected void drawDimmedLayer(Canvas var1) {
      var1.save();
      if (this.mCircleDimmedLayer) {
         var1.clipPath(this.mCircularPath, Op.DIFFERENCE);
      } else {
         var1.clipRect(this.mCropViewRect, Op.DIFFERENCE);
      }

      var1.drawColor(this.mDimmedColor);
      var1.restore();
      if (this.mCircleDimmedLayer) {
         var1.drawCircle(
            this.mCropViewRect.centerX(),
            this.mCropViewRect.centerY(),
            Math.min(this.mCropViewRect.width(), this.mCropViewRect.height()) / 2.0F,
            this.mDimmedStrokePaint
         );
      }
   }

   public RectF getCropViewRect() {
      return this.mCropViewRect;
   }

   public int getFreestyleCropMode() {
      return this.mFreestyleCropMode;
   }

   public OverlayViewChangeListener getOverlayViewChangeListener() {
      return this.mCallback;
   }

   protected void init() {
      if (VERSION.SDK_INT < 18) {
         this.setLayerType(1, null);
      }
   }

   @Deprecated
   public boolean isFreestyleCropEnabled() {
      int var1 = this.mFreestyleCropMode;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      this.drawDimmedLayer(var1);
      this.drawCropGrid(var1);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      if (var1) {
         var2 = this.getPaddingLeft();
         var5 = this.getPaddingTop();
         var3 = this.getWidth();
         int var6 = this.getPaddingRight();
         var4 = this.getHeight();
         int var7 = this.getPaddingBottom();
         this.mThisWidth = var3 - var6 - var2;
         this.mThisHeight = var4 - var7 - var5;
         if (this.mShouldSetupCropBounds) {
            this.mShouldSetupCropBounds = false;
            this.setTargetAspectRatio(this.mTargetAspectRatio);
         }
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      boolean var6 = this.mCropViewRect.isEmpty();
      boolean var5 = false;
      if (!var6 && this.mFreestyleCropMode != 0) {
         float var2 = var1.getX();
         float var3 = var1.getY();
         if ((var1.getAction() & 0xFF) == 0) {
            int var4 = this.getCurrentTouchIndex(var2, var3);
            this.mCurrentTouchCornerIndex = var4;
            if (var4 != -1) {
               var5 = true;
            }

            if (!var5) {
               this.mPreviousTouchX = -1.0F;
               this.mPreviousTouchY = -1.0F;
            } else if (this.mPreviousTouchX < 0.0F) {
               this.mPreviousTouchX = var2;
               this.mPreviousTouchY = var3;
            }

            return var5;
         }

         if ((var1.getAction() & 0xFF) == 2 && var1.getPointerCount() == 1 && this.mCurrentTouchCornerIndex != -1) {
            var2 = Math.min(Math.max(var2, (float)this.getPaddingLeft()), (float)(this.getWidth() - this.getPaddingRight()));
            var3 = Math.min(Math.max(var3, (float)this.getPaddingTop()), (float)(this.getHeight() - this.getPaddingBottom()));
            this.updateCropViewRect(var2, var3);
            this.mPreviousTouchX = var2;
            this.mPreviousTouchY = var3;
            return true;
         }

         if ((var1.getAction() & 0xFF) == 1) {
            this.mPreviousTouchX = -1.0F;
            this.mPreviousTouchY = -1.0F;
            this.mCurrentTouchCornerIndex = -1;
            OverlayViewChangeListener var7 = this.mCallback;
            if (var7 != null) {
               var7.onCropRectUpdated(this.mCropViewRect);
            }

            if (this.isDragCenter) {
               this.smoothToCenter();
            }
         }
      }

      return false;
   }

   protected void processStyledAttributes(TypedArray var1) {
      this.mCircleDimmedLayer = var1.getBoolean(R.styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
      int var2 = var1.getColor(R.styleable.ucrop_UCropView_ucrop_dimmed_color, this.getResources().getColor(R.color.ucrop_color_default_dimmed));
      this.mDimmedColor = var2;
      this.mDimmedStrokePaint.setColor(var2);
      this.mDimmedStrokePaint.setStyle(Style.STROKE);
      this.mDimmedStrokePaint.setStrokeWidth((float)DensityUtil.dip2px(this.getContext(), 1.0F));
      this.initCropFrameStyle(var1);
      this.mShowCropFrame = var1.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_frame, true);
      this.initCropGridStyle(var1);
      this.mShowCropGrid = var1.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_grid, true);
   }

   public void setCircleDimmedLayer(boolean var1) {
      this.mCircleDimmedLayer = var1;
   }

   public void setCircleStrokeColor(int var1) {
      this.mDimmedStrokePaint.setColor(var1);
   }

   public void setCropFrameColor(int var1) {
      this.mCropFramePaint.setColor(var1);
   }

   public void setCropFrameStrokeWidth(int var1) {
      this.mCropFramePaint.setStrokeWidth((float)var1);
   }

   public void setCropGridColor(int var1) {
      this.mCropGridPaint.setColor(var1);
   }

   public void setCropGridColumnCount(int var1) {
      this.mCropGridColumnCount = var1;
      this.mGridPoints = null;
   }

   public void setCropGridRowCount(int var1) {
      this.mCropGridRowCount = var1;
      this.mGridPoints = null;
   }

   public void setCropGridStrokeWidth(int var1) {
      this.mCropGridPaint.setStrokeWidth((float)var1);
   }

   public void setDimmedColor(int var1) {
      this.mDimmedColor = var1;
   }

   public void setDimmedStrokeWidth(int var1) {
      this.mDimmedStrokePaint.setStrokeWidth((float)var1);
   }

   public void setDragSmoothToCenter(boolean var1) {
      this.isDragCenter = var1;
   }

   @Deprecated
   public void setFreestyleCropEnabled(boolean var1) {
      this.mFreestyleCropMode = var1;
   }

   public void setFreestyleCropMode(int var1) {
      this.mFreestyleCropMode = var1;
      this.postInvalidate();
   }

   public void setOverlayViewChangeListener(OverlayViewChangeListener var1) {
      this.mCallback = var1;
   }

   public void setShowCropFrame(boolean var1) {
      this.mShowCropFrame = var1;
   }

   public void setShowCropGrid(boolean var1) {
      this.mShowCropGrid = var1;
   }

   public void setTargetAspectRatio(float var1) {
      this.mTargetAspectRatio = var1;
      if (this.mThisWidth > 0) {
         this.setupCropBounds();
         this.postInvalidate();
      } else {
         this.mShouldSetupCropBounds = true;
      }
   }

   public void setupCropBounds() {
      int var4 = this.mThisWidth;
      float var1 = (float)var4;
      float var2 = this.mTargetAspectRatio;
      int var3 = (int)(var1 / var2);
      int var5 = this.mThisHeight;
      if (var3 > var5) {
         var3 = (int)((float)var5 * var2);
         var4 = (var4 - var3) / 2;
         this.mCropViewRect
            .set(
               (float)(this.getPaddingLeft() + var4),
               (float)this.getPaddingTop(),
               (float)(this.getPaddingLeft() + var3 + var4),
               (float)(this.getPaddingTop() + this.mThisHeight)
            );
      } else {
         var4 = (var5 - var3) / 2;
         this.mCropViewRect
            .set(
               (float)this.getPaddingLeft(),
               (float)(this.getPaddingTop() + var4),
               (float)(this.getPaddingLeft() + this.mThisWidth),
               (float)(this.getPaddingTop() + var3 + var4)
            );
      }

      OverlayViewChangeListener var6 = this.mCallback;
      if (var6 != null) {
         var6.onCropRectUpdated(this.mCropViewRect);
      }

      this.updateGridPoints();
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface FreestyleMode {
   }
}
