package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.yalantis.ucrop.R;

public class HorizontalProgressWheelView extends View {
   private final Rect mCanvasClipBounds = new Rect();
   private float mLastTouchedPosition;
   private int mMiddleLineColor;
   private int mProgressLineHeight;
   private int mProgressLineMargin;
   private Paint mProgressLinePaint;
   private int mProgressLineWidth;
   private Paint mProgressMiddleLinePaint;
   private boolean mScrollStarted;
   private HorizontalProgressWheelView.ScrollingListener mScrollingListener;
   private float mTotalScrollDistance;

   public HorizontalProgressWheelView(Context var1) {
      this(var1, null);
   }

   public HorizontalProgressWheelView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public HorizontalProgressWheelView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   public HorizontalProgressWheelView(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   private void init() {
      this.mMiddleLineColor = ContextCompat.getColor(this.getContext(), R.color.ucrop_color_widget_rotate_mid_line);
      this.mProgressLineWidth = this.getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_horizontal_wheel_progress_line);
      this.mProgressLineHeight = this.getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_height_horizontal_wheel_progress_line);
      this.mProgressLineMargin = this.getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_margin_horizontal_wheel_progress_line);
      Paint var1 = new Paint(1);
      this.mProgressLinePaint = var1;
      var1.setStyle(Style.STROKE);
      this.mProgressLinePaint.setStrokeWidth((float)this.mProgressLineWidth);
      this.mProgressLinePaint.setColor(this.getResources().getColor(R.color.ucrop_color_progress_wheel_line));
      var1 = new Paint(this.mProgressLinePaint);
      this.mProgressMiddleLinePaint = var1;
      var1.setColor(this.mMiddleLineColor);
      this.mProgressMiddleLinePaint.setStrokeCap(Cap.ROUND);
      this.mProgressMiddleLinePaint
         .setStrokeWidth((float)this.getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_middle_wheel_progress_line));
   }

   private void onScrollEvent(MotionEvent var1, float var2) {
      this.mTotalScrollDistance -= var2;
      this.postInvalidate();
      this.mLastTouchedPosition = var1.getX();
      HorizontalProgressWheelView.ScrollingListener var3 = this.mScrollingListener;
      if (var3 != null) {
         var3.onScroll(-var2, this.mTotalScrollDistance);
      }
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      var1.getClipBounds(this.mCanvasClipBounds);
      int var8 = this.mCanvasClipBounds.width();
      int var7 = this.mProgressLineWidth;
      int var9 = this.mProgressLineMargin;
      var8 /= var7 + var9;
      float var3 = this.mTotalScrollDistance;
      float var4 = (float)(var9 + var7);

      for (int var13 = 0; var13 < var8; var13++) {
         var9 = var8 / 4;
         if (var13 < var9) {
            this.mProgressLinePaint.setAlpha((int)((float)var13 / (float)var9 * 255.0F));
         } else if (var13 > var8 * 3 / 4) {
            this.mProgressLinePaint.setAlpha((int)((float)(var8 - var13) / (float)var9 * 255.0F));
         } else {
            this.mProgressLinePaint.setAlpha(255);
         }

         float var2 = -(var3 % var4);
         var1.drawLine(
            (float)this.mCanvasClipBounds.left + var2 + (float)((this.mProgressLineWidth + this.mProgressLineMargin) * var13),
            (float)this.mCanvasClipBounds.centerY() - (float)this.mProgressLineHeight / 4.0F,
            var2 + (float)this.mCanvasClipBounds.left + (float)((this.mProgressLineWidth + this.mProgressLineMargin) * var13),
            (float)this.mCanvasClipBounds.centerY() + (float)this.mProgressLineHeight / 4.0F,
            this.mProgressLinePaint
         );
      }

      var4 = (float)this.mCanvasClipBounds.centerX();
      float var5 = (float)this.mCanvasClipBounds.centerY();
      var3 = (float)this.mProgressLineHeight / 2.0F;
      float var10 = (float)this.mCanvasClipBounds.centerX();
      float var6 = (float)this.mCanvasClipBounds.centerY();
      var1.drawLine(var4, var5 - var3, var10, (float)this.mProgressLineHeight / 2.0F + var6, this.mProgressMiddleLinePaint);
   }

   public boolean onTouchEvent(MotionEvent var1) {
      int var3 = var1.getAction();
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 == 2) {
               float var2 = var1.getX() - this.mLastTouchedPosition;
               if (var2 != 0.0F) {
                  if (!this.mScrollStarted) {
                     this.mScrollStarted = true;
                     HorizontalProgressWheelView.ScrollingListener var4 = this.mScrollingListener;
                     if (var4 != null) {
                        var4.onScrollStart();
                     }
                  }

                  this.onScrollEvent(var1, var2);
               }
            }
         } else {
            HorizontalProgressWheelView.ScrollingListener var5 = this.mScrollingListener;
            if (var5 != null) {
               this.mScrollStarted = false;
               var5.onScrollEnd();
            }
         }
      } else {
         this.mLastTouchedPosition = var1.getX();
      }

      return true;
   }

   public void setMiddleLineColor(int var1) {
      this.mMiddleLineColor = var1;
      this.mProgressMiddleLinePaint.setColor(var1);
      this.invalidate();
   }

   public void setScrollingListener(HorizontalProgressWheelView.ScrollingListener var1) {
      this.mScrollingListener = var1;
   }

   public interface ScrollingListener {
      void onScroll(float var1, float var2);

      void onScrollEnd();

      void onScrollStart();
   }
}
