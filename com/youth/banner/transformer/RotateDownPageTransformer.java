package com.youth.banner.transformer;

import android.view.View;

public class RotateDownPageTransformer extends BasePageTransformer {
   private static final float DEFAULT_MAX_ROTATE = 15.0F;
   private float mMaxRotate = 15.0F;

   public RotateDownPageTransformer() {
   }

   public RotateDownPageTransformer(float var1) {
      this.mMaxRotate = var1;
   }

   public void transformPage(View var1, float var2) {
      if (var2 < -1.0F) {
         var1.setRotation(this.mMaxRotate * -1.0F);
         var1.setPivotX((float)var1.getWidth());
         var1.setPivotY((float)var1.getHeight());
      } else if (var2 <= 1.0F) {
         if (var2 < 0.0F) {
            var1.setPivotX((float)var1.getWidth() * (-var2 * 0.5F + 0.5F));
            var1.setPivotY((float)var1.getHeight());
            var1.setRotation(this.mMaxRotate * var2);
         } else {
            var1.setPivotX((float)var1.getWidth() * 0.5F * (1.0F - var2));
            var1.setPivotY((float)var1.getHeight());
            var1.setRotation(this.mMaxRotate * var2);
         }
      } else {
         var1.setRotation(this.mMaxRotate);
         var1.setPivotX((float)(var1.getWidth() * 0));
         var1.setPivotY((float)var1.getHeight());
      }
   }
}
