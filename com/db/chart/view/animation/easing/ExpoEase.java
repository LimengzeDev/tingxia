package com.db.chart.view.animation.easing;

public class ExpoEase extends BaseEasingMethod {
   @Override
   protected float easeIn(float var1) {
      float var2 = 0.0F;
      if (var1 == 0.0F) {
         var1 = var2;
      } else {
         var1 = (float)Math.pow(2.0, (double)((var1 - 1.0F) * 10.0F));
      }

      return var1;
   }

   @Override
   protected float easeInOut(float var1) {
      if (var1 == 0.0F) {
         return 0.0F;
      } else if (var1 == 1.0F) {
         return 1.0F;
      } else {
         var1 /= 0.5F;
         if (var1 < 1.0F) {
            var1 = (float)Math.pow(2.0, (double)((var1 - 1.0F) * 10.0F));
         } else {
            var1 = -((float)Math.pow(2.0, (double)((var1 - 1.0F) * -10.0F))) + 2.0F;
         }

         return var1 * 0.5F;
      }
   }

   @Override
   protected float easeOut(float var1) {
      float var2 = 1.0F;
      if (var1 == 1.0F) {
         var1 = var2;
      } else {
         var1 = 1.0F + -((float)Math.pow(2.0, (double)(var1 * -10.0F)));
      }

      return var1;
   }
}
