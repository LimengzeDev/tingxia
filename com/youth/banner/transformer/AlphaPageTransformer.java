package com.youth.banner.transformer;

import android.view.View;

public class AlphaPageTransformer extends BasePageTransformer {
   private static final float DEFAULT_MIN_ALPHA = 0.5F;
   private float mMinAlpha = 0.5F;

   public AlphaPageTransformer() {
   }

   public AlphaPageTransformer(float var1) {
      this.mMinAlpha = var1;
   }

   public void transformPage(View var1, float var2) {
      var1.setScaleX(0.999F);
      if (var2 < -1.0F) {
         var1.setAlpha(this.mMinAlpha);
      } else if (var2 <= 1.0F) {
         if (var2 < 0.0F) {
            float var3 = this.mMinAlpha;
            var1.setAlpha(var3 + (1.0F - var3) * (var2 + 1.0F));
         } else {
            float var4 = this.mMinAlpha;
            var1.setAlpha(var4 + (1.0F - var4) * (1.0F - var2));
         }
      } else {
         var1.setAlpha(this.mMinAlpha);
      }
   }
}
