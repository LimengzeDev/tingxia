package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.RoundedCornersContent;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;

public class RoundedCorners implements ContentModel {
   private final AnimatableValue<Float, Float> cornerRadius;
   private final String name;

   public RoundedCorners(String var1, AnimatableValue<Float, Float> var2) {
      this.name = var1;
      this.cornerRadius = var2;
   }

   public AnimatableValue<Float, Float> getCornerRadius() {
      return this.cornerRadius;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public Content toContent(LottieDrawable var1, BaseLayer var2) {
      return new RoundedCornersContent(var1, var2, this);
   }
}
