package com.youth.banner.transformer;

import android.view.View;

public class RotateYTransformer extends BasePageTransformer {
   private static final float DEFAULT_MAX_ROTATE = 35.0F;
   private float mMaxRotate = 35.0F;

   public RotateYTransformer() {
   }

   public RotateYTransformer(float var1) {
      this.mMaxRotate = var1;
   }

   public void transformPage(View var1, float var2) {
      var1.setPivotY((float)(var1.getHeight() / 2));
      if (var2 < -1.0F) {
         var1.setRotationY(this.mMaxRotate * -1.0F);
         var1.setPivotX((float)var1.getWidth());
      } else if (var2 <= 1.0F) {
         var1.setRotationY(this.mMaxRotate * var2);
         if (var2 < 0.0F) {
            var1.setPivotX((float)var1.getWidth() * (-var2 * 0.5F + 0.5F));
            var1.setPivotX((float)var1.getWidth());
         } else {
            var1.setPivotX((float)var1.getWidth() * 0.5F * (1.0F - var2));
            var1.setPivotX(0.0F);
         }
      } else {
         var1.setRotationY(this.mMaxRotate * 1.0F);
         var1.setPivotX(0.0F);
      }
   }
}
