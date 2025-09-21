package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.FontMetricsInt;
import android.text.style.ReplacementSpan;

public abstract class CommonFontSpan extends ReplacementSpan {
   private float mMeasureTextWidth;

   public void draw(Canvas var1, CharSequence var2, int var3, int var4, float var5, int var6, int var7, int var8, Paint var9) {
      int var10 = var9.getAlpha();
      if (var10 != 255) {
         var9.setAlpha(255);
      }

      this.onDraw(var1, var9, var2, var3, var4, var5, var6, var7, var8);
      var9.setAlpha(var10);
   }

   public float getMeasureTextWidth() {
      return this.mMeasureTextWidth;
   }

   public int getSize(Paint var1, CharSequence var2, int var3, int var4, FontMetricsInt var5) {
      this.mMeasureTextWidth = this.onMeasure(var1, var5, var2, var3, var4);
      FontMetricsInt var6 = var1.getFontMetricsInt();
      if (var5 != null) {
         var5.top = var6.top;
         var5.ascent = var6.ascent;
         var5.descent = var6.descent;
         var5.bottom = var6.bottom;
      }

      return (int)this.mMeasureTextWidth;
   }

   public abstract void onDraw(Canvas var1, Paint var2, CharSequence var3, int var4, int var5, float var6, int var7, int var8, int var9);

   public float onMeasure(Paint var1, FontMetricsInt var2, CharSequence var3, int var4, int var5) {
      return var1.measureText(var3, var4, var5);
   }
}
