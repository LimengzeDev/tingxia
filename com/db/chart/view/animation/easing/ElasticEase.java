package com.db.chart.view.animation.easing;

public class ElasticEase extends BaseEasingMethod {
   @Override
   protected float easeIn(float var1) {
      if (var1 == 0.0F) {
         return 0.0F;
      } else {
         return var1 == 1.0F
            ? 1.0F
            : -((float)Math.pow(2.0, (double)(10.0F * --var1)) * (float)Math.sin((double)(var1 - 0.075F) * (Math.PI * 2) / (double)0.3F));
      }
   }

   @Override
   protected float easeInOut(float var1) {
      if (var1 == 0.0F) {
         return 0.0F;
      } else {
         float var2 = var1 / 0.5F;
         if (var2 == 2.0F) {
            return 1.0F;
         } else {
            var1 = 0.07161973F * (float)Math.asin(1.0);
            return var2 < 1.0F
               ? (float)Math.pow(2.0, (double)(10.0F * --var2)) * (float)Math.sin((double)(var2 * 1.0F - var1) * (Math.PI * 2) / (double)0.45000002F) * -0.5F
               : (float)Math.pow(2.0, (double)(-10.0F * --var2)) * (float)Math.sin((double)(var2 * 1.0F - var1) * (Math.PI * 2) / (double)0.45000002F) * 0.5F
                  + 1.0F;
         }
      }
   }

   @Override
   protected float easeOut(float var1) {
      if (var1 == 0.0F) {
         return 0.0F;
      } else {
         return var1 == 1.0F
            ? 1.0F
            : (float)Math.pow(2.0, (double)(-10.0F * var1)) * 1.0F * (float)Math.sin((double)((var1 * 1.0F - 0.075F) * (float) (Math.PI * 2) / 0.3F)) + 1.0F;
      }
   }
}
