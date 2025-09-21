package com.db.chart.view.animation.easing;

public class CircEase extends BaseEasingMethod {
   @Override
   protected float easeIn(float var1) {
      return -((float)Math.sqrt((double)(1.0F - var1 * var1)) - 1.0F);
   }

   @Override
   protected float easeInOut(float var1) {
      float var2 = 0.5F;
      float var3 = var1 / 0.5F;
      if (var3 < 1.0F) {
         var1 = -0.5F;
         var2 = (float)Math.sqrt((double)(1.0F - var3 * var3)) - 1.0F;
      } else {
         var1 = var3 - 2.0F;
         var3 = (float)Math.sqrt((double)(1.0F - var1 * var1)) + 1.0F;
         var1 = var2;
         var2 = var3;
      }

      return var2 * var1;
   }

   @Override
   protected float easeOut(float var1) {
      var1--;
      return (float)Math.sqrt((double)(1.0F - var1 * var1)) * 1.0F;
   }
}
