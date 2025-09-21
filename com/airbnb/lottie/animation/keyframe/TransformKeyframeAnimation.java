package com.airbnb.lottie.animation.keyframe;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.Collections;

public class TransformKeyframeAnimation {
   private BaseKeyframeAnimation<PointF, PointF> anchorPoint;
   private BaseKeyframeAnimation<?, Float> endOpacity;
   private final Matrix matrix = new Matrix();
   private BaseKeyframeAnimation<Integer, Integer> opacity;
   private BaseKeyframeAnimation<?, PointF> position;
   private BaseKeyframeAnimation<Float, Float> rotation;
   private BaseKeyframeAnimation<ScaleXY, ScaleXY> scale;
   private FloatKeyframeAnimation skew;
   private FloatKeyframeAnimation skewAngle;
   private final Matrix skewMatrix1;
   private final Matrix skewMatrix2;
   private final Matrix skewMatrix3;
   private final float[] skewValues;
   private BaseKeyframeAnimation<?, Float> startOpacity;

   public TransformKeyframeAnimation(AnimatableTransform var1) {
      BaseKeyframeAnimation var2;
      if (var1.getAnchorPoint() == null) {
         var2 = null;
      } else {
         var2 = var1.getAnchorPoint().createAnimation();
      }

      this.anchorPoint = var2;
      if (var1.getPosition() == null) {
         var2 = null;
      } else {
         var2 = var1.getPosition().createAnimation();
      }

      this.position = var2;
      if (var1.getScale() == null) {
         var2 = null;
      } else {
         var2 = var1.getScale().createAnimation();
      }

      this.scale = var2;
      if (var1.getRotation() == null) {
         var2 = null;
      } else {
         var2 = var1.getRotation().createAnimation();
      }

      this.rotation = var2;
      FloatKeyframeAnimation var6;
      if (var1.getSkew() == null) {
         var6 = null;
      } else {
         var6 = (FloatKeyframeAnimation)var1.getSkew().createAnimation();
      }

      this.skew = var6;
      if (var6 != null) {
         this.skewMatrix1 = new Matrix();
         this.skewMatrix2 = new Matrix();
         this.skewMatrix3 = new Matrix();
         this.skewValues = new float[9];
      } else {
         this.skewMatrix1 = null;
         this.skewMatrix2 = null;
         this.skewMatrix3 = null;
         this.skewValues = null;
      }

      FloatKeyframeAnimation var7;
      if (var1.getSkewAngle() == null) {
         var7 = null;
      } else {
         var7 = (FloatKeyframeAnimation)var1.getSkewAngle().createAnimation();
      }

      this.skewAngle = var7;
      if (var1.getOpacity() != null) {
         this.opacity = var1.getOpacity().createAnimation();
      }

      if (var1.getStartOpacity() != null) {
         this.startOpacity = var1.getStartOpacity().createAnimation();
      } else {
         this.startOpacity = null;
      }

      if (var1.getEndOpacity() != null) {
         this.endOpacity = var1.getEndOpacity().createAnimation();
      } else {
         this.endOpacity = null;
      }
   }

   private void clearSkewValues() {
      for (int var1 = 0; var1 < 9; var1++) {
         this.skewValues[var1] = 0.0F;
      }
   }

   public void addAnimationsToLayer(BaseLayer var1) {
      var1.addAnimation(this.opacity);
      var1.addAnimation(this.startOpacity);
      var1.addAnimation(this.endOpacity);
      var1.addAnimation(this.anchorPoint);
      var1.addAnimation(this.position);
      var1.addAnimation(this.scale);
      var1.addAnimation(this.rotation);
      var1.addAnimation(this.skew);
      var1.addAnimation(this.skewAngle);
   }

   public void addListener(BaseKeyframeAnimation.AnimationListener var1) {
      BaseKeyframeAnimation var2 = this.opacity;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.startOpacity;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.endOpacity;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.anchorPoint;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.position;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.scale;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      var2 = this.rotation;
      if (var2 != null) {
         var2.addUpdateListener(var1);
      }

      FloatKeyframeAnimation var9 = this.skew;
      if (var9 != null) {
         var9.addUpdateListener(var1);
      }

      FloatKeyframeAnimation var10 = this.skewAngle;
      if (var10 != null) {
         var10.addUpdateListener(var1);
      }
   }

   public <T> boolean applyValueCallback(T var1, LottieValueCallback<T> var2) {
      if (var1 == LottieProperty.TRANSFORM_ANCHOR_POINT) {
         var1 = this.anchorPoint;
         if (var1 == null) {
            this.anchorPoint = new ValueCallbackKeyframeAnimation<>(var2, new PointF());
         } else {
            var1.setValueCallback(var2);
         }
      } else if (var1 == LottieProperty.TRANSFORM_POSITION) {
         var1 = this.position;
         if (var1 == null) {
            this.position = new ValueCallbackKeyframeAnimation<>(var2, new PointF());
         } else {
            var1.setValueCallback(var2);
         }
      } else {
         if (var1 == LottieProperty.TRANSFORM_POSITION_X) {
            BaseKeyframeAnimation var3 = this.position;
            if (var3 instanceof SplitDimensionPathKeyframeAnimation) {
               ((SplitDimensionPathKeyframeAnimation)var3).setXValueCallback(var2);
               return true;
            }
         }

         if (var1 == LottieProperty.TRANSFORM_POSITION_Y) {
            BaseKeyframeAnimation var11 = this.position;
            if (var11 instanceof SplitDimensionPathKeyframeAnimation) {
               ((SplitDimensionPathKeyframeAnimation)var11).setYValueCallback(var2);
               return true;
            }
         }

         if (var1 == LottieProperty.TRANSFORM_SCALE) {
            var1 = this.scale;
            if (var1 == null) {
               this.scale = new ValueCallbackKeyframeAnimation<>(var2, new ScaleXY());
            } else {
               var1.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_ROTATION) {
            var1 = this.rotation;
            if (var1 == null) {
               this.rotation = new ValueCallbackKeyframeAnimation<>(var2, 0.0F);
            } else {
               var1.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_OPACITY) {
            var1 = this.opacity;
            if (var1 == null) {
               this.opacity = new ValueCallbackKeyframeAnimation<>(var2, 100);
            } else {
               var1.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_START_OPACITY) {
            var1 = this.startOpacity;
            if (var1 == null) {
               this.startOpacity = new ValueCallbackKeyframeAnimation<>(var2, 100.0F);
            } else {
               var1.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_END_OPACITY) {
            var1 = this.endOpacity;
            if (var1 == null) {
               this.endOpacity = new ValueCallbackKeyframeAnimation<>(var2, 100.0F);
            } else {
               var1.setValueCallback(var2);
            }
         } else if (var1 == LottieProperty.TRANSFORM_SKEW) {
            if (this.skew == null) {
               this.skew = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe<>(0.0F)));
            }

            this.skew.setValueCallback(var2);
         } else {
            if (var1 != LottieProperty.TRANSFORM_SKEW_ANGLE) {
               return false;
            }

            if (this.skewAngle == null) {
               this.skewAngle = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe<>(0.0F)));
            }

            this.skewAngle.setValueCallback(var2);
         }
      }

      return true;
   }

   public BaseKeyframeAnimation<?, Float> getEndOpacity() {
      return this.endOpacity;
   }

   public Matrix getMatrix() {
      this.matrix.reset();
      BaseKeyframeAnimation var5 = this.position;
      if (var5 != null) {
         PointF var8 = (PointF)var5.getValue();
         if (var8 != null && (var8.x != 0.0F || var8.y != 0.0F)) {
            this.matrix.preTranslate(var8.x, var8.y);
         }
      }

      var5 = this.rotation;
      if (var5 != null) {
         float var1;
         if (var5 instanceof ValueCallbackKeyframeAnimation) {
            var1 = (Float)var5.getValue();
         } else {
            var1 = ((FloatKeyframeAnimation)var5).getFloatValue();
         }

         if (var1 != 0.0F) {
            this.matrix.preRotate(var1);
         }
      }

      FloatKeyframeAnimation var10 = this.skew;
      if (var10 != null) {
         FloatKeyframeAnimation var6 = this.skewAngle;
         float var7;
         if (var6 == null) {
            var7 = 0.0F;
         } else {
            var7 = (float)Math.cos(Math.toRadians((double)(-var6.getFloatValue() + 90.0F)));
         }

         var6 = this.skewAngle;
         float var2;
         if (var6 == null) {
            var2 = 1.0F;
         } else {
            var2 = (float)Math.sin(Math.toRadians((double)(-var6.getFloatValue() + 90.0F)));
         }

         float var3 = (float)Math.tan(Math.toRadians((double)var10.getFloatValue()));
         this.clearSkewValues();
         float[] var11 = this.skewValues;
         var11[0] = var7;
         var11[1] = var2;
         float var4 = -var2;
         var11[3] = var4;
         var11[4] = var7;
         var11[8] = 1.0F;
         this.skewMatrix1.setValues(var11);
         this.clearSkewValues();
         float[] var12 = this.skewValues;
         var12[0] = 1.0F;
         var12[3] = var3;
         var12[4] = 1.0F;
         var12[8] = 1.0F;
         this.skewMatrix2.setValues(var12);
         this.clearSkewValues();
         float[] var13 = this.skewValues;
         var13[0] = var7;
         var13[1] = var4;
         var13[3] = var2;
         var13[4] = var7;
         var13[8] = 1.0F;
         this.skewMatrix3.setValues(var13);
         this.skewMatrix2.preConcat(this.skewMatrix1);
         this.skewMatrix3.preConcat(this.skewMatrix2);
         this.matrix.preConcat(this.skewMatrix3);
      }

      var5 = this.scale;
      if (var5 != null) {
         ScaleXY var15 = (ScaleXY)var5.getValue();
         if (var15.getScaleX() != 1.0F || var15.getScaleY() != 1.0F) {
            this.matrix.preScale(var15.getScaleX(), var15.getScaleY());
         }
      }

      var5 = this.anchorPoint;
      if (var5 != null) {
         PointF var17 = (PointF)var5.getValue();
         if (var17.x != 0.0F || var17.y != 0.0F) {
            this.matrix.preTranslate(-var17.x, -var17.y);
         }
      }

      return this.matrix;
   }

   public Matrix getMatrixForRepeater(float var1) {
      BaseKeyframeAnimation var9 = this.position;
      Object var11 = null;
      PointF var12;
      if (var9 == null) {
         var12 = null;
      } else {
         var12 = (PointF)var9.getValue();
      }

      BaseKeyframeAnimation var10 = this.scale;
      ScaleXY var17;
      if (var10 == null) {
         var17 = null;
      } else {
         var17 = (ScaleXY)var10.getValue();
      }

      this.matrix.reset();
      if (var12 != null) {
         this.matrix.preTranslate(var12.x * var1, var12.y * var1);
      }

      if (var17 != null) {
         Matrix var13 = this.matrix;
         double var4 = (double)var17.getScaleX();
         double var2 = (double)var1;
         var13.preScale((float)Math.pow(var4, var2), (float)Math.pow((double)var17.getScaleY(), var2));
      }

      var9 = this.rotation;
      if (var9 != null) {
         float var8 = (Float)var9.getValue();
         var9 = this.anchorPoint;
         PointF var16;
         if (var9 == null) {
            var16 = (PointF)var11;
         } else {
            var16 = (PointF)var9.getValue();
         }

         Matrix var18 = this.matrix;
         float var7 = 0.0F;
         float var6;
         if (var16 == null) {
            var6 = 0.0F;
         } else {
            var6 = var16.x;
         }

         if (var16 != null) {
            var7 = var16.y;
         }

         var18.preRotate(var8 * var1, var6, var7);
      }

      return this.matrix;
   }

   public BaseKeyframeAnimation<?, Integer> getOpacity() {
      return this.opacity;
   }

   public BaseKeyframeAnimation<?, Float> getStartOpacity() {
      return this.startOpacity;
   }

   public void setProgress(float var1) {
      BaseKeyframeAnimation var2 = this.opacity;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.startOpacity;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.endOpacity;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.anchorPoint;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.position;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.scale;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      var2 = this.rotation;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      FloatKeyframeAnimation var9 = this.skew;
      if (var9 != null) {
         var9.setProgress(var1);
      }

      FloatKeyframeAnimation var10 = this.skewAngle;
      if (var10 != null) {
         var10.setProgress(var1);
      }
   }
}
