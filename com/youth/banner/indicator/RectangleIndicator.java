package com.youth.banner.indicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;

public class RectangleIndicator extends BaseIndicator {
   RectF rectF = new RectF();

   public RectangleIndicator(Context var1) {
      this(var1, null);
   }

   public RectangleIndicator(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public RectangleIndicator(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      int var5 = this.config.getIndicatorSize();
      if (var5 > 1) {
         int var3 = 0;

         for (float var2 = 0.0F; var3 < var5; var3++) {
            Paint var6 = this.mPaint;
            int var4;
            if (this.config.getCurrentPosition() == var3) {
               var4 = this.config.getSelectedColor();
            } else {
               var4 = this.config.getNormalColor();
            }

            var6.setColor(var4);
            if (this.config.getCurrentPosition() == var3) {
               var4 = this.config.getSelectedWidth();
            } else {
               var4 = this.config.getNormalWidth();
            }

            this.rectF.set(var2, 0.0F, (float)var4 + var2, (float)this.config.getHeight());
            var2 += (float)(var4 + this.config.getIndicatorSpace());
            var1.drawRoundRect(this.rectF, (float)this.config.getRadius(), (float)this.config.getRadius(), this.mPaint);
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      var2 = this.config.getIndicatorSize();
      if (var2 > 1) {
         var1 = this.config.getIndicatorSpace();
         this.setMeasuredDimension(var1 * --var2 + this.config.getNormalWidth() * var2 + this.config.getSelectedWidth(), this.config.getHeight());
      }
   }
}
