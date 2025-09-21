package com.luck.picture.lib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.luck.picture.lib.R;

public class MediumBoldTextView extends AppCompatTextView {
   private float mStrokeWidth = 0.6F;

   public MediumBoldTextView(Context var1) {
      this(var1, null);
   }

   public MediumBoldTextView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public MediumBoldTextView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var4 = var1.getTheme().obtainStyledAttributes(var2, R.styleable.PictureMediumBoldTextView, var3, 0);
      this.mStrokeWidth = var4.getFloat(R.styleable.PictureMediumBoldTextView_stroke_Width, this.mStrokeWidth);
      var4.recycle();
   }

   protected void onDraw(Canvas var1) {
      TextPaint var4 = this.getPaint();
      float var3 = var4.getStrokeWidth();
      float var2 = this.mStrokeWidth;
      if (var3 != var2) {
         var4.setStrokeWidth(var2);
         var4.setStyle(Style.FILL_AND_STROKE);
      }

      super.onDraw(var1);
   }

   public void setStrokeWidth(float var1) {
      this.mStrokeWidth = var1;
      this.invalidate();
   }
}
