package com.db.chart.view.animation.easing;

public class QuadEase extends BaseEasingMethod {
   @Override
   protected float easeIn(float var1) {
      return var1 * var1;
   }

   @Override
   protected float easeInOut(float var1) {
      var1 /= 0.5F;
      if (var1 < 1.0F) {
         return 0.5F * var1 * var1;
      } else {
         var1--;
         return (var1 * (var1 - 2.0F) - 1.0F) * -0.5F;
      }
   }

   @Override
   protected float easeOut(float var1) {
      return -var1 * (var1 - 2.0F);
   }
}
