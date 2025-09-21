package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.FontMetricsInt;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class MultiFontSpan extends ReplacementSpan {
   private float mMeasureTextWidth;
   private final List<ReplacementSpan> mReplacementSpans;

   public MultiFontSpan(ReplacementSpan... var1) {
      this.mReplacementSpans = Arrays.asList(var1);
   }

   public void draw(Canvas var1, CharSequence var2, int var3, int var4, float var5, int var6, int var7, int var8, Paint var9) {
      Iterator var10 = this.mReplacementSpans.iterator();

      while (var10.hasNext()) {
         ((ReplacementSpan)var10.next()).draw(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   public int getSize(Paint var1, CharSequence var2, int var3, int var4, FontMetricsInt var5) {
      Iterator var7 = this.mReplacementSpans.iterator();

      while (var7.hasNext()) {
         int var6 = ((ReplacementSpan)var7.next()).getSize(var1, var2, var3, var4, var5);
         this.mMeasureTextWidth = Math.max(this.mMeasureTextWidth, (float)var6);
      }

      return (int)this.mMeasureTextWidth;
   }

   public void updateDrawState(TextPaint var1) {
      super.updateDrawState(var1);
      Iterator var2 = this.mReplacementSpans.iterator();

      while (var2.hasNext()) {
         ((ReplacementSpan)var2.next()).updateDrawState(var1);
      }
   }

   public void updateMeasureState(TextPaint var1) {
      super.updateMeasureState(var1);
      Iterator var2 = this.mReplacementSpans.iterator();

      while (var2.hasNext()) {
         ((ReplacementSpan)var2.next()).updateMeasureState(var1);
      }
   }
}
