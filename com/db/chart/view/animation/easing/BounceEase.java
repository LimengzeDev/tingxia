package com.db.chart.view.animation.easing;

public class BounceEase extends BaseEasingMethod {
   @Override
   protected float easeIn(float var1) {
      return 1.0F - this.easeOut(1.0F - var1);
   }

   @Override
   protected float easeInOut(float var1) {
      return var1 < 0.5F ? this.easeIn(var1 * 2.0F) * 0.5F : this.easeOut(var1 * 2.0F - 1.0F) * 0.5F + 0.5F;
   }

   @Override
   protected float easeOut(float var1) {
      var1 /= 1.0F;
      if (var1 < 0.36363637F) {
         return 7.5625F * var1 * var1;
      } else if (var1 < 0.72727275F) {
         var1 -= 0.54545456F;
         return 7.5625F * var1 * var1 + 0.75F;
      } else if ((double)var1 < 0.9090909090909091) {
         var1 -= 0.8181818F;
         return 7.5625F * var1 * var1 + 0.9375F;
      } else {
         var1 -= 0.95454544F;
         return 7.5625F * var1 * var1 + 0.984375F;
      }
   }
}
