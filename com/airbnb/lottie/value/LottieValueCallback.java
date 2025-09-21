package com.airbnb.lottie.value;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;

public class LottieValueCallback<T> {
   private BaseKeyframeAnimation<?, ?> animation;
   private final LottieFrameInfo<T> frameInfo = new LottieFrameInfo<>();
   protected T value = (T)null;

   public LottieValueCallback() {
   }

   public LottieValueCallback(T var1) {
      this.value = (T)var1;
   }

   public T getValue(LottieFrameInfo<T> var1) {
      return this.value;
   }

   public final T getValueInternal(float var1, float var2, T var3, T var4, float var5, float var6, float var7) {
      return this.getValue(this.frameInfo.set(var1, var2, (T)var3, (T)var4, var5, var6, var7));
   }

   public final void setAnimation(BaseKeyframeAnimation<?, ?> var1) {
      this.animation = var1;
   }

   public final void setValue(T var1) {
      this.value = (T)var1;
      var1 = this.animation;
      if (var1 != null) {
         var1.notifyListeners();
      }
   }
}
