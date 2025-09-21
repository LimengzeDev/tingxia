package com.db.chart.view.animation.easing;

public class SineEase extends BaseEasingMethod {
   @Override
   protected float easeIn(float var1) {
      return -((float)Math.cos((double)var1 * (Math.PI / 2))) + 1.0F;
   }

   @Override
   protected float easeInOut(float var1) {
      return ((float)Math.cos((double)var1 * Math.PI) - 1.0F) * -0.5F;
   }

   @Override
   protected float easeOut(float var1) {
      return (float)Math.sin((double)var1 * (Math.PI / 2));
   }
}
