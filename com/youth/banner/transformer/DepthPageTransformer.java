package com.youth.banner.transformer;

import android.view.View;

public class DepthPageTransformer extends BasePageTransformer {
   private static final float DEFAULT_MIN_SCALE = 0.75F;
   private float mMinScale = 0.75F;

   public DepthPageTransformer() {
   }

   public DepthPageTransformer(float var1) {
      this.mMinScale = var1;
   }

   public void transformPage(View var1, float var2) {
      int var4 = var1.getWidth();
      if (var2 < -1.0F) {
         var1.setAlpha(0.0F);
      } else if (var2 <= 0.0F) {
         var1.setAlpha(1.0F);
         var1.setTranslationX(0.0F);
         var1.setScaleX(1.0F);
         var1.setScaleY(1.0F);
      } else if (var2 <= 1.0F) {
         var1.setVisibility(0);
         var1.setAlpha(1.0F - var2);
         var1.setTranslationX((float)var4 * -var2);
         float var3 = this.mMinScale;
         var3 += (1.0F - var3) * (1.0F - Math.abs(var2));
         var1.setScaleX(var3);
         var1.setScaleY(var3);
         if (var2 == 1.0F) {
            var1.setVisibility(4);
         }
      } else {
         var1.setAlpha(0.0F);
      }
   }
}
