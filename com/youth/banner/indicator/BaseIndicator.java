package com.youth.banner.indicator;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import com.youth.banner.config.IndicatorConfig;

public class BaseIndicator extends View implements Indicator {
   protected IndicatorConfig config = new IndicatorConfig();
   protected Paint mPaint;
   protected float offset;

   public BaseIndicator(Context var1) {
      this(var1, null);
   }

   public BaseIndicator(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public BaseIndicator(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      Paint var4 = new Paint();
      this.mPaint = var4;
      var4.setAntiAlias(true);
      this.mPaint.setColor(0);
      this.mPaint.setColor(this.config.getNormalColor());
   }

   @Override
   public IndicatorConfig getIndicatorConfig() {
      return this.config;
   }

   @Override
   public View getIndicatorView() {
      if (this.config.isAttachToBanner()) {
         LayoutParams var2 = new LayoutParams(-2, -2);
         int var1 = this.config.getGravity();
         if (var1 != 0) {
            if (var1 != 1) {
               if (var1 == 2) {
                  var2.gravity = 8388693;
               }
            } else {
               var2.gravity = 81;
            }
         } else {
            var2.gravity = 8388691;
         }

         var2.leftMargin = this.config.getMargins().leftMargin;
         var2.rightMargin = this.config.getMargins().rightMargin;
         var2.topMargin = this.config.getMargins().topMargin;
         var2.bottomMargin = this.config.getMargins().bottomMargin;
         this.setLayoutParams(var2);
      }

      return this;
   }

   @Override
   public void onPageChanged(int var1, int var2) {
      this.config.setIndicatorSize(var1);
      this.config.setCurrentPosition(var2);
      this.requestLayout();
   }

   @Override
   public void onPageScrollStateChanged(int var1) {
   }

   @Override
   public void onPageScrolled(int var1, float var2, int var3) {
      this.offset = var2;
      this.invalidate();
   }

   @Override
   public void onPageSelected(int var1) {
      this.config.setCurrentPosition(var1);
      this.invalidate();
   }
}
