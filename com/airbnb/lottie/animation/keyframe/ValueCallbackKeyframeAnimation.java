package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

public class ValueCallbackKeyframeAnimation<K, A> extends BaseKeyframeAnimation<K, A> {
   private final A valueCallbackValue;

   public ValueCallbackKeyframeAnimation(LottieValueCallback<A> var1) {
      this(var1, null);
   }

   public ValueCallbackKeyframeAnimation(LottieValueCallback<A> var1, A var2) {
      super(Collections.emptyList());
      this.setValueCallback(var1);
      this.valueCallbackValue = (A)var2;
   }

   @Override
   float getEndProgress() {
      return 1.0F;
   }

   @Override
   public A getValue() {
      LottieValueCallback var1 = this.valueCallback;
      Object var2 = this.valueCallbackValue;
      return (A)var1.getValueInternal(0.0F, 0.0F, var2, var2, this.getProgress(), this.getProgress(), this.getProgress());
   }

   @Override
   A getValue(Keyframe<K> var1, float var2) {
      return this.getValue();
   }

   @Override
   public void notifyListeners() {
      if (this.valueCallback != null) {
         super.notifyListeners();
      }
   }

   @Override
   public void setProgress(float var1) {
      this.progress = var1;
   }
}
