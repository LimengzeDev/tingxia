package com.youth.banner.indicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;

public class CircleIndicator extends BaseIndicator {
   private int mNormalRadius = this.config.getNormalWidth() / 2;
   private int mSelectedRadius = this.config.getSelectedWidth() / 2;
   private int maxRadius;

   public CircleIndicator(Context var1) {
      this(var1, null);
   }

   public CircleIndicator(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public CircleIndicator(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      int var7 = this.config.getIndicatorSize();
      if (var7 > 1) {
         float var2 = 0.0F;

         for (int var4 = 0; var4 < var7; var4++) {
            Paint var8 = this.mPaint;
            int var5;
            if (this.config.getCurrentPosition() == var4) {
               var5 = this.config.getSelectedColor();
            } else {
               var5 = this.config.getNormalColor();
            }

            var8.setColor(var5);
            if (this.config.getCurrentPosition() == var4) {
               var5 = this.config.getSelectedWidth();
            } else {
               var5 = this.config.getNormalWidth();
            }

            int var6;
            if (this.config.getCurrentPosition() == var4) {
               var6 = this.mSelectedRadius;
            } else {
               var6 = this.mNormalRadius;
            }

            float var3 = (float)var6;
            var1.drawCircle(var2 + var3, (float)this.maxRadius, var3, this.mPaint);
            var2 += (float)(var5 + this.config.getIndicatorSpace());
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      var2 = this.config.getIndicatorSize();
      if (var2 > 1) {
         this.mNormalRadius = this.config.getNormalWidth() / 2;
         var1 = this.config.getSelectedWidth() / 2;
         this.mSelectedRadius = var1;
         this.maxRadius = Math.max(var1, this.mNormalRadius);
         var1 = var2 - 1;
         this.setMeasuredDimension(
            this.config.getIndicatorSpace() * var1 + this.config.getSelectedWidth() + this.config.getNormalWidth() * var1,
            Math.max(this.config.getNormalWidth(), this.config.getSelectedWidth())
         );
      }
   }
}
