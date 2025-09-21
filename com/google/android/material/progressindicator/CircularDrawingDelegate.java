package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import com.google.android.material.color.MaterialColors;

final class CircularDrawingDelegate extends DrawingDelegate<CircularProgressIndicatorSpec> {
   private float adjustedRadius;
   private int arcDirectionFactor = 1;
   private float displayedCornerRadius;
   private float displayedTrackThickness;

   public CircularDrawingDelegate(CircularProgressIndicatorSpec var1) {
      super(var1);
   }

   private void drawRoundedEnd(Canvas var1, Paint var2, float var3, float var4, float var5) {
      var1.save();
      var1.rotate(var5);
      var5 = this.adjustedRadius;
      var3 /= 2.0F;
      var1.drawRoundRect(new RectF(var5 - var3, var4, var5 + var3, -var4), var4, var4, var2);
      var1.restore();
   }

   private int getSize() {
      return this.spec.indicatorSize + this.spec.indicatorInset * 2;
   }

   @Override
   public void adjustCanvas(Canvas var1, float var2) {
      float var4 = (float)this.spec.indicatorSize / 2.0F + (float)this.spec.indicatorInset;
      var1.translate(var4, var4);
      var1.rotate(-90.0F);
      float var3 = -var4;
      var1.clipRect(var3, var3, var4, var4);
      byte var5;
      if (this.spec.indicatorDirection == 0) {
         var5 = 1;
      } else {
         var5 = -1;
      }

      this.arcDirectionFactor = var5;
      this.displayedTrackThickness = (float)this.spec.trackThickness * var2;
      this.displayedCornerRadius = (float)this.spec.trackCornerRadius * var2;
      this.adjustedRadius = (float)(this.spec.indicatorSize - this.spec.trackThickness) / 2.0F;
      if ((!this.drawable.isShowing() || this.spec.showAnimationBehavior != 2) && (!this.drawable.isHiding() || this.spec.hideAnimationBehavior != 1)) {
         if (this.drawable.isShowing() && this.spec.showAnimationBehavior == 1 || this.drawable.isHiding() && this.spec.hideAnimationBehavior == 2) {
            this.adjustedRadius = this.adjustedRadius - (1.0F - var2) * (float)this.spec.trackThickness / 2.0F;
         }
      } else {
         this.adjustedRadius = this.adjustedRadius + (1.0F - var2) * (float)this.spec.trackThickness / 2.0F;
      }
   }

   @Override
   void fillIndicator(Canvas var1, Paint var2, float var3, float var4, int var5) {
      if (var3 != var4) {
         var2.setStyle(Style.STROKE);
         var2.setStrokeCap(Cap.BUTT);
         var2.setAntiAlias(true);
         var2.setColor(var5);
         var2.setStrokeWidth(this.displayedTrackThickness);
         var5 = this.arcDirectionFactor;
         float var6 = var3 * 360.0F * (float)var5;
         if (var4 >= var3) {
            var3 = var4 - var3;
         } else {
            var3 = 1.0F + var4 - var3;
         }

         var4 = var3 * 360.0F * (float)var5;
         var3 = this.adjustedRadius;
         var1.drawArc(new RectF(-var3, -var3, var3, var3), var6, var4, false, var2);
         if (this.displayedCornerRadius > 0.0F && Math.abs(var4) < 360.0F) {
            var2.setStyle(Style.FILL);
            this.drawRoundedEnd(var1, var2, this.displayedTrackThickness, this.displayedCornerRadius, var6);
            this.drawRoundedEnd(var1, var2, this.displayedTrackThickness, this.displayedCornerRadius, var6 + var4);
         }
      }
   }

   @Override
   void fillTrack(Canvas var1, Paint var2) {
      int var4 = MaterialColors.compositeARGBWithAlpha(this.spec.trackColor, this.drawable.getAlpha());
      var2.setStyle(Style.STROKE);
      var2.setStrokeCap(Cap.BUTT);
      var2.setAntiAlias(true);
      var2.setColor(var4);
      var2.setStrokeWidth(this.displayedTrackThickness);
      float var3 = this.adjustedRadius;
      var1.drawArc(new RectF(-var3, -var3, var3, var3), 0.0F, 360.0F, false, var2);
   }

   @Override
   public int getPreferredHeight() {
      return this.getSize();
   }

   @Override
   public int getPreferredWidth() {
      return this.getSize();
   }
}
