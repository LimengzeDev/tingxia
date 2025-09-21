package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint.Style;

public class StrokeFontSpan extends CommonFontSpan {
   private final Paint mStrokePaint = new Paint();
   private int mTextStrokeColor;
   private int mTextStrokeSize;

   @Override
   public void onDraw(Canvas var1, Paint var2, CharSequence var3, int var4, int var5, float var6, int var7, int var8, int var9) {
      this.mStrokePaint.set(var2);
      this.mStrokePaint.setAntiAlias(true);
      this.mStrokePaint.setDither(true);
      this.mStrokePaint.setTextSize(var2.getTextSize());
      this.mStrokePaint.setStrokeWidth((float)this.mTextStrokeSize);
      this.mStrokePaint.setStyle(Style.STROKE);
      this.mStrokePaint.setColor(this.mTextStrokeColor);
      var1.drawText(var3, var4, var5, var6, (float)var8, this.mStrokePaint);
   }

   @Override
   public float onMeasure(Paint var1, FontMetricsInt var2, CharSequence var3, int var4, int var5) {
      return super.onMeasure(var1, var2, var3, var4, var5);
   }

   public StrokeFontSpan setTextStrokeColor(int var1) {
      this.mTextStrokeColor = var1;
      return this;
   }

   public StrokeFontSpan setTextStrokeSize(int var1) {
      this.mTextStrokeSize = var1;
      return this;
   }
}
