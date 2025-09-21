package com.youth.banner.indicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import com.youth.banner.R;

public class DrawableIndicator extends BaseIndicator {
   private Bitmap normalBitmap;
   private Bitmap selectedBitmap;

   public DrawableIndicator(Context var1) {
      this(var1, null);
   }

   public DrawableIndicator(Context var1, int var2, int var3) {
      super(var1);
      this.normalBitmap = BitmapFactory.decodeResource(this.getResources(), var2);
      this.selectedBitmap = BitmapFactory.decodeResource(this.getResources(), var3);
   }

   public DrawableIndicator(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public DrawableIndicator(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.DrawableIndicator);
      if (var5 != null) {
         BitmapDrawable var4 = (BitmapDrawable)var5.getDrawable(R.styleable.DrawableIndicator_normal_drawable);
         BitmapDrawable var6 = (BitmapDrawable)var5.getDrawable(R.styleable.DrawableIndicator_selected_drawable);
         this.normalBitmap = var4.getBitmap();
         this.selectedBitmap = var6.getBitmap();
      }
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      int var4 = this.config.getIndicatorSize();
      if (var4 > 1 && this.normalBitmap != null && this.selectedBitmap != null) {
         int var3 = 0;

         for (float var2 = 0.0F; var3 < var4; var3++) {
            Bitmap var5;
            if (this.config.getCurrentPosition() == var3) {
               var5 = this.selectedBitmap;
            } else {
               var5 = this.normalBitmap;
            }

            var1.drawBitmap(var5, var2, 0.0F, this.mPaint);
            var2 += (float)(this.normalBitmap.getWidth() + this.config.getIndicatorSpace());
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      var2 = this.config.getIndicatorSize();
      if (var2 > 1) {
         var1 = this.selectedBitmap.getWidth();
         this.setMeasuredDimension(
            var1 * --var2 + this.selectedBitmap.getWidth() + this.config.getIndicatorSpace() * var2,
            Math.max(this.normalBitmap.getHeight(), this.selectedBitmap.getHeight())
         );
      }
   }
}
