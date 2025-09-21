package com.youth.banner.transformer;

import android.view.View;

public class ScaleInTransformer extends BasePageTransformer {
   private static final float DEFAULT_MIN_SCALE = 0.85F;
   private float mMinScale = 0.85F;

   public ScaleInTransformer() {
   }

   public ScaleInTransformer(float var1) {
      this.mMinScale = var1;
   }

   public void transformPage(View var1, float var2) {
      int var4 = var1.getWidth();
      var1.setPivotY((float)(var1.getHeight() / 2));
      var1.setPivotX((float)(var4 / 2));
      if (var2 < -1.0F) {
         var1.setScaleX(this.mMinScale);
         var1.setScaleY(this.mMinScale);
         var1.setPivotX((float)var4);
      } else if (var2 <= 1.0F) {
         if (var2 < 0.0F) {
            float var3 = this.mMinScale;
            var3 = (var2 + 1.0F) * (1.0F - var3) + var3;
            var1.setScaleX(var3);
            var1.setScaleY(var3);
            var1.setPivotX((float)var4 * (-var2 * 0.5F + 0.5F));
         } else {
            var2 = 1.0F - var2;
            float var7 = this.mMinScale;
            var7 = (1.0F - var7) * var2 + var7;
            var1.setScaleX(var7);
            var1.setScaleY(var7);
            var1.setPivotX((float)var4 * var2 * 0.5F);
         }
      } else {
         var1.setPivotX(0.0F);
         var1.setScaleX(this.mMinScale);
         var1.setScaleY(this.mMinScale);
      }
   }
}
