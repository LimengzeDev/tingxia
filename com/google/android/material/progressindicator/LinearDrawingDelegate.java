package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import com.google.android.material.color.MaterialColors;

final class LinearDrawingDelegate extends DrawingDelegate<LinearProgressIndicatorSpec> {
   private float displayedCornerRadius;
   private float displayedTrackThickness;
   private float trackLength = 300.0F;

   public LinearDrawingDelegate(LinearProgressIndicatorSpec var1) {
      super(var1);
   }

   @Override
   public void adjustCanvas(Canvas var1, float var2) {
      Rect var5 = var1.getClipBounds();
      this.trackLength = (float)var5.width();
      float var3 = (float)this.spec.trackThickness;
      var1.translate(
         (float)var5.left + (float)var5.width() / 2.0F,
         (float)var5.top + (float)var5.height() / 2.0F + Math.max(0.0F, (float)(var5.height() - this.spec.trackThickness) / 2.0F)
      );
      if (this.spec.drawHorizontallyInverse) {
         var1.scale(-1.0F, 1.0F);
      }

      if (this.drawable.isShowing() && this.spec.showAnimationBehavior == 1 || this.drawable.isHiding() && this.spec.hideAnimationBehavior == 2) {
         var1.scale(1.0F, -1.0F);
      }

      if (this.drawable.isShowing() || this.drawable.isHiding()) {
         var1.translate(0.0F, (float)this.spec.trackThickness * (var2 - 1.0F) / 2.0F);
      }

      float var4 = this.trackLength;
      var1.clipRect(-var4 / 2.0F, -var3 / 2.0F, var4 / 2.0F, var3 / 2.0F);
      this.displayedTrackThickness = (float)this.spec.trackThickness * var2;
      this.displayedCornerRadius = (float)this.spec.trackCornerRadius * var2;
   }

   @Override
   public void fillIndicator(Canvas var1, Paint var2, float var3, float var4, int var5) {
      if (var3 != var4) {
         float var10 = this.trackLength;
         float var8 = -var10 / 2.0F;
         float var6 = this.displayedCornerRadius;
         float var9 = -var10 / 2.0F;
         var2.setStyle(Style.FILL);
         var2.setAntiAlias(true);
         var2.setColor(var5);
         float var7 = this.displayedTrackThickness;
         RectF var11 = new RectF(var8 + var3 * (var10 - var6 * 2.0F), -var7 / 2.0F, var9 + var4 * (var10 - var6 * 2.0F) + var6 * 2.0F, var7 / 2.0F);
         var3 = this.displayedCornerRadius;
         var1.drawRoundRect(var11, var3, var3, var2);
      }
   }

   @Override
   void fillTrack(Canvas var1, Paint var2) {
      int var6 = MaterialColors.compositeARGBWithAlpha(this.spec.trackColor, this.drawable.getAlpha());
      var2.setStyle(Style.FILL);
      var2.setAntiAlias(true);
      var2.setColor(var6);
      float var4 = this.trackLength;
      float var3 = -var4 / 2.0F;
      float var5 = this.displayedTrackThickness;
      RectF var7 = new RectF(var3, -var5 / 2.0F, var4 / 2.0F, var5 / 2.0F);
      var3 = this.displayedCornerRadius;
      var1.drawRoundRect(var7, var3, var3, var2);
   }

   @Override
   public int getPreferredHeight() {
      return this.spec.trackThickness;
   }

   @Override
   public int getPreferredWidth() {
      return -1;
   }
}
