package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.L;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseKeyframeAnimation<K, A> {
   private float cachedEndProgress;
   private A cachedGetValue;
   private float cachedStartDelayProgress;
   private boolean isDiscrete;
   private final BaseKeyframeAnimation.KeyframesWrapper<K> keyframesWrapper;
   final List<BaseKeyframeAnimation.AnimationListener> listeners = new ArrayList<>(1);
   protected float progress;
   protected LottieValueCallback<A> valueCallback;

   BaseKeyframeAnimation(List<? extends Keyframe<K>> var1) {
      this.isDiscrete = false;
      this.progress = 0.0F;
      this.cachedGetValue = null;
      this.cachedStartDelayProgress = -1.0F;
      this.cachedEndProgress = -1.0F;
      this.keyframesWrapper = wrap(var1);
   }

   private float getStartDelayProgress() {
      if (this.cachedStartDelayProgress == -1.0F) {
         this.cachedStartDelayProgress = this.keyframesWrapper.getStartDelayProgress();
      }

      return this.cachedStartDelayProgress;
   }

   private static <T> BaseKeyframeAnimation.KeyframesWrapper<T> wrap(List<? extends Keyframe<T>> var0) {
      if (var0.isEmpty()) {
         return new BaseKeyframeAnimation.EmptyKeyframeWrapper<>();
      } else {
         return (BaseKeyframeAnimation.KeyframesWrapper<T>)(var0.size() == 1
            ? new BaseKeyframeAnimation.SingleKeyframeWrapper<>(var0)
            : new BaseKeyframeAnimation.KeyframesWrapperImpl<>(var0));
      }
   }

   public void addUpdateListener(BaseKeyframeAnimation.AnimationListener var1) {
      this.listeners.add(var1);
   }

   protected Keyframe<K> getCurrentKeyframe() {
      L.beginSection("BaseKeyframeAnimation#getCurrentKeyframe");
      Keyframe var1 = this.keyframesWrapper.getCurrentKeyframe();
      L.endSection("BaseKeyframeAnimation#getCurrentKeyframe");
      return var1;
   }

   float getEndProgress() {
      if (this.cachedEndProgress == -1.0F) {
         this.cachedEndProgress = this.keyframesWrapper.getEndProgress();
      }

      return this.cachedEndProgress;
   }

   protected float getInterpolatedCurrentKeyframeProgress() {
      Keyframe var1 = this.getCurrentKeyframe();
      return var1.isStatic() ? 0.0F : var1.interpolator.getInterpolation(this.getLinearCurrentKeyframeProgress());
   }

   float getLinearCurrentKeyframeProgress() {
      if (this.isDiscrete) {
         return 0.0F;
      } else {
         Keyframe var1 = this.getCurrentKeyframe();
         return var1.isStatic() ? 0.0F : (this.progress - var1.getStartProgress()) / (var1.getEndProgress() - var1.getStartProgress());
      }
   }

   public float getProgress() {
      return this.progress;
   }

   public A getValue() {
      float var1 = this.getLinearCurrentKeyframeProgress();
      if (this.valueCallback == null && this.keyframesWrapper.isCachedValueEnabled(var1)) {
         return this.cachedGetValue;
      } else {
         Keyframe var2 = this.getCurrentKeyframe();
         if (var2.xInterpolator != null && var2.yInterpolator != null) {
            var2 = this.getValue(var2, var1, var2.xInterpolator.getInterpolation(var1), var2.yInterpolator.getInterpolation(var1));
         } else {
            var2 = this.getValue(var2, this.getInterpolatedCurrentKeyframeProgress());
         }

         this.cachedGetValue = (A)var2;
         return (A)var2;
      }
   }

   abstract A getValue(Keyframe<K> var1, float var2);

   protected A getValue(Keyframe<K> var1, float var2, float var3, float var4) {
      throw new UnsupportedOperationException("This animation does not support split dimensions!");
   }

   public void notifyListeners() {
      for (int var1 = 0; var1 < this.listeners.size(); var1++) {
         this.listeners.get(var1).onValueChanged();
      }
   }

   public void setIsDiscrete() {
      this.isDiscrete = true;
   }

   public void setProgress(float var1) {
      if (!this.keyframesWrapper.isEmpty()) {
         float var2;
         if (var1 < this.getStartDelayProgress()) {
            var2 = this.getStartDelayProgress();
         } else {
            var2 = var1;
            if (var1 > this.getEndProgress()) {
               var2 = this.getEndProgress();
            }
         }

         if (var2 != this.progress) {
            this.progress = var2;
            if (this.keyframesWrapper.isValueChanged(var2)) {
               this.notifyListeners();
            }
         }
      }
   }

   public void setValueCallback(LottieValueCallback<A> var1) {
      LottieValueCallback var2 = this.valueCallback;
      if (var2 != null) {
         var2.setAnimation(null);
      }

      this.valueCallback = var1;
      if (var1 != null) {
         var1.setAnimation(this);
      }
   }

   public interface AnimationListener {
      void onValueChanged();
   }

   private static final class EmptyKeyframeWrapper<T> implements BaseKeyframeAnimation.KeyframesWrapper<T> {
      private EmptyKeyframeWrapper() {
      }

      @Override
      public Keyframe<T> getCurrentKeyframe() {
         throw new IllegalStateException("not implemented");
      }

      @Override
      public float getEndProgress() {
         return 1.0F;
      }

      @Override
      public float getStartDelayProgress() {
         return 0.0F;
      }

      @Override
      public boolean isCachedValueEnabled(float var1) {
         throw new IllegalStateException("not implemented");
      }

      @Override
      public boolean isEmpty() {
         return true;
      }

      @Override
      public boolean isValueChanged(float var1) {
         return false;
      }
   }

   private interface KeyframesWrapper<T> {
      Keyframe<T> getCurrentKeyframe();

      float getEndProgress();

      float getStartDelayProgress();

      boolean isCachedValueEnabled(float var1);

      boolean isEmpty();

      boolean isValueChanged(float var1);
   }

   private static final class KeyframesWrapperImpl<T> implements BaseKeyframeAnimation.KeyframesWrapper<T> {
      private Keyframe<T> cachedCurrentKeyframe = null;
      private float cachedInterpolatedProgress = -1.0F;
      private Keyframe<T> currentKeyframe;
      private final List<? extends Keyframe<T>> keyframes;

      KeyframesWrapperImpl(List<? extends Keyframe<T>> var1) {
         this.keyframes = var1;
         this.currentKeyframe = this.findKeyframe(0.0F);
      }

      private Keyframe<T> findKeyframe(float var1) {
         List var3 = this.keyframes;
         Keyframe var4 = (Keyframe)var3.get(var3.size() - 1);
         if (var1 >= var4.getStartProgress()) {
            return var4;
         } else {
            for (int var2 = this.keyframes.size() - 2; var2 >= 1; var2--) {
               Keyframe var5 = this.keyframes.get(var2);
               if (this.currentKeyframe != var5 && var5.containsProgress(var1)) {
                  return var5;
               }
            }

            return (Keyframe<T>)this.keyframes.get(0);
         }
      }

      @Override
      public Keyframe<T> getCurrentKeyframe() {
         return this.currentKeyframe;
      }

      @Override
      public float getEndProgress() {
         List var1 = this.keyframes;
         return ((Keyframe)var1.get(var1.size() - 1)).getEndProgress();
      }

      @Override
      public float getStartDelayProgress() {
         return this.keyframes.get(0).getStartProgress();
      }

      @Override
      public boolean isCachedValueEnabled(float var1) {
         Keyframe var3 = this.cachedCurrentKeyframe;
         Keyframe var2 = this.currentKeyframe;
         if (var3 == var2 && this.cachedInterpolatedProgress == var1) {
            return true;
         } else {
            this.cachedCurrentKeyframe = var2;
            this.cachedInterpolatedProgress = var1;
            return false;
         }
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      @Override
      public boolean isValueChanged(float var1) {
         if (this.currentKeyframe.containsProgress(var1)) {
            return this.currentKeyframe.isStatic() ^ true;
         } else {
            this.currentKeyframe = this.findKeyframe(var1);
            return true;
         }
      }
   }

   private static final class SingleKeyframeWrapper<T> implements BaseKeyframeAnimation.KeyframesWrapper<T> {
      private float cachedInterpolatedProgress = -1.0F;
      private final Keyframe<T> keyframe;

      SingleKeyframeWrapper(List<? extends Keyframe<T>> var1) {
         this.keyframe = (Keyframe<T>)var1.get(0);
      }

      @Override
      public Keyframe<T> getCurrentKeyframe() {
         return this.keyframe;
      }

      @Override
      public float getEndProgress() {
         return this.keyframe.getEndProgress();
      }

      @Override
      public float getStartDelayProgress() {
         return this.keyframe.getStartProgress();
      }

      @Override
      public boolean isCachedValueEnabled(float var1) {
         if (this.cachedInterpolatedProgress == var1) {
            return true;
         } else {
            this.cachedInterpolatedProgress = var1;
            return false;
         }
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      @Override
      public boolean isValueChanged(float var1) {
         return this.keyframe.isStatic() ^ true;
      }
   }
}
