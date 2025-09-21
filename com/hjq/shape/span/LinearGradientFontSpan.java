package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader.TileMode;
import android.text.SpannableStringBuilder;

public class LinearGradientFontSpan extends CommonFontSpan {
   public static final int GRADIENT_ORIENTATION_HORIZONTAL = 0;
   public static final int GRADIENT_ORIENTATION_VERTICAL = 1;
   private int[] mTextGradientColor;
   private int mTextGradientOrientation;
   private float[] mTextGradientPositions;

   public static SpannableStringBuilder buildLinearGradientSpannable(CharSequence var0, int[] var1, float[] var2, int var3) {
      SpannableStringBuilder var4 = new SpannableStringBuilder(var0);
      var4.setSpan(
         new LinearGradientFontSpan().setTextGradientColor(var1).setTextGradientOrientation(var3).setTextGradientPositions(var2), 0, var4.length(), 33
      );
      return var4;
   }

   @Override
   public void onDraw(Canvas var1, Paint var2, CharSequence var3, int var4, int var5, float var6, int var7, int var8, int var9) {
      LinearGradient var10;
      if (this.mTextGradientOrientation == 1) {
         var10 = new LinearGradient(0.0F, 0.0F, 0.0F, var2.descent() - var2.ascent(), this.mTextGradientColor, this.mTextGradientPositions, TileMode.REPEAT);
      } else {
         var10 = new LinearGradient(var6, 0.0F, var6 + this.getMeasureTextWidth(), 0.0F, this.mTextGradientColor, this.mTextGradientPositions, TileMode.REPEAT);
      }

      var2.setShader(var10);
      var1.drawText(var3, var4, var5, var6, (float)var8, var2);
   }

   public LinearGradientFontSpan setTextGradientColor(int[] var1) {
      this.mTextGradientColor = var1;
      return this;
   }

   public LinearGradientFontSpan setTextGradientOrientation(int var1) {
      this.mTextGradientOrientation = var1;
      return this;
   }

   public LinearGradientFontSpan setTextGradientPositions(float[] var1) {
      this.mTextGradientPositions = var1;
      return this;
   }
}
