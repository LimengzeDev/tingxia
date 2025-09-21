package com.scwang.smart.drawable;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.drawable.Drawable;

public abstract class PaintDrawable extends Drawable {
   protected Paint mPaint;

   protected PaintDrawable() {
      Paint var1 = new Paint();
      this.mPaint = var1;
      var1.setStyle(Style.FILL);
      this.mPaint.setAntiAlias(true);
      this.mPaint.setColor(-5592406);
   }

   public int getOpacity() {
      return -3;
   }

   public void setAlpha(int var1) {
      this.mPaint.setAlpha(var1);
   }

   public void setColor(int var1) {
      this.mPaint.setColor(var1);
   }

   public void setColorFilter(ColorFilter var1) {
      this.mPaint.setColorFilter(var1);
   }
}
