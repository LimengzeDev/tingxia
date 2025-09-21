package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

public class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation<PointF, PointF> {
   private final PointF point = new PointF();
   private final PointF pointWithCallbackValues = new PointF();
   private final BaseKeyframeAnimation<Float, Float> xAnimation;
   protected LottieValueCallback<Float> xValueCallback;
   private final BaseKeyframeAnimation<Float, Float> yAnimation;
   protected LottieValueCallback<Float> yValueCallback;

   public SplitDimensionPathKeyframeAnimation(BaseKeyframeAnimation<Float, Float> var1, BaseKeyframeAnimation<Float, Float> var2) {
      super(Collections.emptyList());
      this.xAnimation = var1;
      this.yAnimation = var2;
      this.setProgress(this.getProgress());
   }

   public PointF getValue() {
      return this.getValue(null, 0.0F);
   }

   PointF getValue(Keyframe<PointF> var1, float var2) {
      Object var7;
      label38: {
         LottieValueCallback var9 = this.xValueCallback;
         var7 = null;
         if (var9 != null) {
            Keyframe var6 = this.xAnimation.getCurrentKeyframe();
            if (var6 != null) {
               float var5 = this.xAnimation.getInterpolatedCurrentKeyframeProgress();
               Float var11 = var6.endFrame;
               LottieValueCallback var8 = this.xValueCallback;
               float var4 = var6.startFrame;
               float var3;
               if (var11 == null) {
                  var3 = var6.startFrame;
               } else {
                  var3 = var11;
               }

               var10 = (Float)var8.getValueInternal(var4, var3, var6.startValue, var6.endValue, var2, var2, var5);
               break label38;
            }
         }

         var10 = null;
      }

      Float var17 = var7;
      if (this.yValueCallback != null) {
         Keyframe var20 = this.yAnimation.getCurrentKeyframe();
         var17 = var7;
         if (var20 != null) {
            float var15 = this.yAnimation.getInterpolatedCurrentKeyframeProgress();
            var17 = var20.endFrame;
            var7 = this.yValueCallback;
            float var16 = var20.startFrame;
            float var14;
            if (var17 == null) {
               var14 = var20.startFrame;
            } else {
               var14 = var17;
            }

            var17 = (Float)var7.getValueInternal(var16, var14, var20.startValue, var20.endValue, var2, var2, var15);
         }
      }

      if (var10 == null) {
         this.pointWithCallbackValues.set(this.point.x, 0.0F);
      } else {
         this.pointWithCallbackValues.set(var10, 0.0F);
      }

      if (var17 == null) {
         PointF var12 = this.pointWithCallbackValues;
         var12.set(var12.x, this.point.y);
      } else {
         PointF var13 = this.pointWithCallbackValues;
         var13.set(var13.x, var17);
      }

      return this.pointWithCallbackValues;
   }

   @Override
   public void setProgress(float var1) {
      this.xAnimation.setProgress(var1);
      this.yAnimation.setProgress(var1);
      this.point.set(this.xAnimation.getValue(), this.yAnimation.getValue());

      for (int var2 = 0; var2 < this.listeners.size(); var2++) {
         this.listeners.get(var2).onValueChanged();
      }
   }

   public void setXValueCallback(LottieValueCallback<Float> var1) {
      LottieValueCallback var2 = this.xValueCallback;
      if (var2 != null) {
         var2.setAnimation(null);
      }

      this.xValueCallback = var1;
      if (var1 != null) {
         var1.setAnimation(this);
      }
   }

   public void setYValueCallback(LottieValueCallback<Float> var1) {
      LottieValueCallback var2 = this.yValueCallback;
      if (var2 != null) {
         var2.setAnimation(null);
      }

      this.yValueCallback = var1;
      if (var1 != null) {
         var1.setAnimation(this);
      }
   }
}
