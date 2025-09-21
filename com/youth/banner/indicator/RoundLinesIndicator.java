package com.youth.banner.indicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.util.AttributeSet;

public class RoundLinesIndicator extends BaseIndicator {
   public RoundLinesIndicator(Context var1) {
      this(var1, null);
   }

   public RoundLinesIndicator(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public RoundLinesIndicator(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mPaint.setStyle(Style.FILL);
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      if (this.config.getIndicatorSize() > 1) {
         this.mPaint.setColor(this.config.getNormalColor());
         var1.drawRoundRect(
            new RectF(0.0F, 0.0F, (float)var1.getWidth(), (float)this.config.getHeight()),
            (float)this.config.getRadius(),
            (float)this.config.getRadius(),
            this.mPaint
         );
         this.mPaint.setColor(this.config.getSelectedColor());
         int var2 = this.config.getCurrentPosition() * this.config.getSelectedWidth();
         var1.drawRoundRect(
            new RectF((float)var2, 0.0F, (float)(var2 + this.config.getSelectedWidth()), (float)this.config.getHeight()),
            (float)this.config.getRadius(),
            (float)this.config.getRadius(),
            this.mPaint
         );
      }
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      var1 = this.config.getIndicatorSize();
      if (var1 > 1) {
         this.setMeasuredDimension(this.config.getSelectedWidth() * var1, this.config.getHeight());
      }
   }
}
