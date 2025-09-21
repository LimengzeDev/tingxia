package com.youth.banner.transformer;

import android.view.View;

public class ZoomOutPageTransformer extends BasePageTransformer {
   private static final float DEFAULT_MIN_ALPHA = 0.5F;
   private static final float DEFAULT_MIN_SCALE = 0.85F;
   private float mMinAlpha;
   private float mMinScale = 0.85F;

   public ZoomOutPageTransformer() {
      this.mMinAlpha = 0.5F;
   }

   public ZoomOutPageTransformer(float var1, float var2) {
      this.mMinAlpha = 0.5F;
      this.mMinScale = var1;
      this.mMinAlpha = var2;
   }

   public void transformPage(View var1, float var2) {
      int var7 = var1.getWidth();
      int var6 = var1.getHeight();
      if (var2 < -1.0F) {
         var1.setAlpha(0.0F);
      } else if (var2 <= 1.0F) {
         float var3 = Math.max(this.mMinScale, 1.0F - Math.abs(var2));
         float var4 = (float)var6;
         float var5 = 1.0F - var3;
         var4 = var4 * var5 / 2.0F;
         var5 = (float)var7 * var5 / 2.0F;
         if (var2 < 0.0F) {
            var1.setTranslationX(var5 - var4 / 2.0F);
         } else {
            var1.setTranslationX(-var5 + var4 / 2.0F);
         }

         var1.setScaleX(var3);
         var1.setScaleY(var3);
         var2 = this.mMinAlpha;
         var4 = this.mMinScale;
         var1.setAlpha(var2 + (var3 - var4) / (1.0F - var4) * (1.0F - var2));
      } else {
         var1.setAlpha(0.0F);
      }
   }
}
