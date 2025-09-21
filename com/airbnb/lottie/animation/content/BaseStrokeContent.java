package com.airbnb.lottie.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseStrokeContent implements BaseKeyframeAnimation.AnimationListener, KeyPathElementContent, DrawingContent {
   private BaseKeyframeAnimation<Float, Float> blurAnimation;
   float blurMaskFilterRadius;
   private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
   private final List<BaseKeyframeAnimation<?, Float>> dashPatternAnimations;
   private final BaseKeyframeAnimation<?, Float> dashPatternOffsetAnimation;
   private final float[] dashPatternValues;
   private DropShadowKeyframeAnimation dropShadowAnimation;
   protected final BaseLayer layer;
   private final LottieDrawable lottieDrawable;
   private final BaseKeyframeAnimation<?, Integer> opacityAnimation;
   final Paint paint;
   private final Path path;
   private final List<BaseStrokeContent.PathGroup> pathGroups;
   private final PathMeasure pm = new PathMeasure();
   private final RectF rect;
   private final Path trimPathPath;
   private final BaseKeyframeAnimation<?, Float> widthAnimation;

   BaseStrokeContent(
      LottieDrawable var1,
      BaseLayer var2,
      Cap var3,
      Join var4,
      float var5,
      AnimatableIntegerValue var6,
      AnimatableFloatValue var7,
      List<AnimatableFloatValue> var8,
      AnimatableFloatValue var9
   ) {
      this.path = new Path();
      this.trimPathPath = new Path();
      this.rect = new RectF();
      this.pathGroups = new ArrayList<>();
      LPaint var12 = new LPaint(1);
      this.paint = var12;
      this.blurMaskFilterRadius = 0.0F;
      this.lottieDrawable = var1;
      this.layer = var2;
      var12.setStyle(Style.STROKE);
      var12.setStrokeCap(var3);
      var12.setStrokeJoin(var4);
      var12.setStrokeMiter(var5);
      this.opacityAnimation = var6.createAnimation();
      this.widthAnimation = var7.createAnimation();
      if (var9 == null) {
         this.dashPatternOffsetAnimation = null;
      } else {
         this.dashPatternOffsetAnimation = var9.createAnimation();
      }

      this.dashPatternAnimations = new ArrayList<>(var8.size());
      this.dashPatternValues = new float[var8.size()];
      byte var11 = 0;

      for (int var10 = 0; var10 < var8.size(); var10++) {
         this.dashPatternAnimations.add(((AnimatableFloatValue)var8.get(var10)).createAnimation());
      }

      var2.addAnimation(this.opacityAnimation);
      var2.addAnimation(this.widthAnimation);

      for (int var16 = 0; var16 < this.dashPatternAnimations.size(); var16++) {
         var2.addAnimation(this.dashPatternAnimations.get(var16));
      }

      BaseKeyframeAnimation var13 = this.dashPatternOffsetAnimation;
      if (var13 != null) {
         var2.addAnimation(var13);
      }

      this.opacityAnimation.addUpdateListener(this);
      this.widthAnimation.addUpdateListener(this);

      for (int var17 = var11; var17 < var8.size(); var17++) {
         this.dashPatternAnimations.get(var17).addUpdateListener(this);
      }

      BaseKeyframeAnimation var14 = this.dashPatternOffsetAnimation;
      if (var14 != null) {
         var14.addUpdateListener(this);
      }

      if (var2.getBlurEffect() != null) {
         BaseKeyframeAnimation var15 = var2.getBlurEffect().getBlurriness().createAnimation();
         this.blurAnimation = var15;
         var15.addUpdateListener(this);
         var2.addAnimation(this.blurAnimation);
      }

      if (var2.getDropShadowEffect() != null) {
         this.dropShadowAnimation = new DropShadowKeyframeAnimation(this, var2, var2.getDropShadowEffect());
      }
   }

   private void applyDashPatternIfNeeded(Matrix var1) {
      L.beginSection("StrokeContent#applyDashPattern");
      if (this.dashPatternAnimations.isEmpty()) {
         L.endSection("StrokeContent#applyDashPattern");
      } else {
         float var2 = Utils.getScale(var1);

         for (int var3 = 0; var3 < this.dashPatternAnimations.size(); var3++) {
            this.dashPatternValues[var3] = this.dashPatternAnimations.get(var3).getValue();
            if (var3 % 2 == 0) {
               float[] var4 = this.dashPatternValues;
               if (var4[var3] < 1.0F) {
                  var4[var3] = 1.0F;
               }
            } else {
               float[] var5 = this.dashPatternValues;
               if (var5[var3] < 0.1F) {
                  var5[var3] = 0.1F;
               }
            }

            float[] var6 = this.dashPatternValues;
            var6[var3] *= var2;
         }

         BaseKeyframeAnimation var7 = this.dashPatternOffsetAnimation;
         if (var7 == null) {
            var2 = 0.0F;
         } else {
            var2 *= var7.getValue();
         }

         this.paint.setPathEffect(new DashPathEffect(this.dashPatternValues, var2));
         L.endSection("StrokeContent#applyDashPattern");
      }
   }

   private void applyTrimPath(Canvas var1, BaseStrokeContent.PathGroup var2, Matrix var3) {
      L.beginSection("StrokeContent#applyTrimPath");
      if (var2.trimPath == null) {
         L.endSection("StrokeContent#applyTrimPath");
      } else {
         this.path.reset();

         for (int var11 = var2.paths.size() - 1; var11 >= 0; var11--) {
            this.path.addPath(var2.paths.get(var11).getPath(), var3);
         }

         float var6 = var2.trimPath.getStart().getValue() / 100.0F;
         float var5 = var2.trimPath.getEnd().getValue() / 100.0F;
         float var7 = var2.trimPath.getOffset().getValue() / 360.0F;
         if (var6 < 0.01F && var5 > 0.99F) {
            var1.drawPath(this.path, this.paint);
            L.endSection("StrokeContent#applyTrimPath");
         } else {
            this.pm.setPath(this.path, false);
            float var4 = this.pm.getLength();

            while (this.pm.nextContour()) {
               var4 += this.pm.getLength();
            }

            var7 *= var4;
            float var8 = var6 * var4 + var7;
            float var9 = Math.min(var5 * var4 + var7, var8 + var4 - 1.0F);
            int var20 = var2.paths.size() - 1;

            for (float var12 = 0.0F; var20 >= 0; var20--) {
               float var10;
               label62: {
                  this.trimPathPath.set(var2.paths.get(var20).getPath());
                  this.trimPathPath.transform(var3);
                  this.pm.setPath(this.trimPathPath, false);
                  var10 = this.pm.getLength();
                  if (var9 > var4) {
                     var7 = var9 - var4;
                     if (var7 < var12 + var10 && var12 < var7) {
                        if (var8 > var4) {
                           var6 = (var8 - var4) / var10;
                        } else {
                           var6 = 0.0F;
                        }

                        var7 = Math.min(var7 / var10, 1.0F);
                        Utils.applyTrimPathIfNeeded(this.trimPathPath, var6, var7, 0.0F);
                        var1.drawPath(this.trimPathPath, this.paint);
                        break label62;
                     }
                  }

                  var7 = var12 + var10;
                  if (!(var7 < var8) && !(var12 > var9)) {
                     if (var7 <= var9 && var8 < var12) {
                        var1.drawPath(this.trimPathPath, this.paint);
                     } else {
                        if (var8 < var12) {
                           var6 = 0.0F;
                        } else {
                           var6 = (var8 - var12) / var10;
                        }

                        if (var9 > var7) {
                           var7 = 1.0F;
                        } else {
                           var7 = (var9 - var12) / var10;
                        }

                        Utils.applyTrimPathIfNeeded(this.trimPathPath, var6, var7, 0.0F);
                        var1.drawPath(this.trimPathPath, this.paint);
                     }
                  }
               }

               var12 += var10;
            }

            L.endSection("StrokeContent#applyTrimPath");
         }
      }
   }

   @Override
   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      if (var1 == LottieProperty.OPACITY) {
         this.opacityAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.STROKE_WIDTH) {
         this.widthAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.COLOR_FILTER) {
         var1 = this.colorFilterAnimation;
         if (var1 != null) {
            this.layer.removeAnimation(var1);
         }

         if (var2 == null) {
            this.colorFilterAnimation = null;
         } else {
            ValueCallbackKeyframeAnimation var5 = new ValueCallbackKeyframeAnimation(var2);
            this.colorFilterAnimation = var5;
            var5.addUpdateListener(this);
            this.layer.addAnimation(this.colorFilterAnimation);
         }
      } else if (var1 == LottieProperty.BLUR_RADIUS) {
         var1 = this.blurAnimation;
         if (var1 != null) {
            var1.setValueCallback(var2);
         } else {
            ValueCallbackKeyframeAnimation var7 = new ValueCallbackKeyframeAnimation(var2);
            this.blurAnimation = var7;
            var7.addUpdateListener(this);
            this.layer.addAnimation(this.blurAnimation);
         }
      } else {
         if (var1 == LottieProperty.DROP_SHADOW_COLOR) {
            DropShadowKeyframeAnimation var3 = this.dropShadowAnimation;
            if (var3 != null) {
               var3.setColorCallback(var2);
               return;
            }
         }

         if (var1 == LottieProperty.DROP_SHADOW_OPACITY) {
            DropShadowKeyframeAnimation var9 = this.dropShadowAnimation;
            if (var9 != null) {
               var9.setOpacityCallback(var2);
               return;
            }
         }

         if (var1 == LottieProperty.DROP_SHADOW_DIRECTION) {
            DropShadowKeyframeAnimation var10 = this.dropShadowAnimation;
            if (var10 != null) {
               var10.setDirectionCallback(var2);
               return;
            }
         }

         if (var1 == LottieProperty.DROP_SHADOW_DISTANCE) {
            DropShadowKeyframeAnimation var11 = this.dropShadowAnimation;
            if (var11 != null) {
               var11.setDistanceCallback(var2);
               return;
            }
         }

         if (var1 == LottieProperty.DROP_SHADOW_RADIUS) {
            DropShadowKeyframeAnimation var8 = this.dropShadowAnimation;
            if (var8 != null) {
               var8.setRadiusCallback(var2);
            }
         }
      }
   }

   @Override
   public void draw(Canvas var1, Matrix var2, int var3) {
      L.beginSection("StrokeContent#draw");
      if (Utils.hasZeroScaleAxis(var2)) {
         L.endSection("StrokeContent#draw");
      } else {
         var3 = (int)((float)var3 / 255.0F * (float)((IntegerKeyframeAnimation)this.opacityAnimation).getIntValue() / 100.0F * 255.0F);
         Paint var6 = this.paint;
         byte var5 = 0;
         var6.setAlpha(MiscUtils.clamp(var3, 0, 255));
         this.paint.setStrokeWidth(((FloatKeyframeAnimation)this.widthAnimation).getFloatValue() * Utils.getScale(var2));
         if (this.paint.getStrokeWidth() <= 0.0F) {
            L.endSection("StrokeContent#draw");
         } else {
            this.applyDashPatternIfNeeded(var2);
            BaseKeyframeAnimation var10 = this.colorFilterAnimation;
            if (var10 != null) {
               this.paint.setColorFilter((ColorFilter)var10.getValue());
            }

            BaseKeyframeAnimation var11 = this.blurAnimation;
            if (var11 != null) {
               float var4 = (Float)var11.getValue();
               if (var4 == 0.0F) {
                  this.paint.setMaskFilter(null);
               } else if (var4 != this.blurMaskFilterRadius) {
                  BlurMaskFilter var12 = this.layer.getBlurMaskFilter(var4);
                  this.paint.setMaskFilter(var12);
               }

               this.blurMaskFilterRadius = var4;
            }

            DropShadowKeyframeAnimation var13 = this.dropShadowAnimation;
            var3 = var5;
            if (var13 != null) {
               var13.applyTo(this.paint);
               var3 = var5;
            }

            for (; var3 < this.pathGroups.size(); var3++) {
               BaseStrokeContent.PathGroup var14 = this.pathGroups.get(var3);
               if (var14.trimPath != null) {
                  this.applyTrimPath(var1, var14, var2);
               } else {
                  L.beginSection("StrokeContent#buildPath");
                  this.path.reset();

                  for (int var9 = var14.paths.size() - 1; var9 >= 0; var9--) {
                     this.path.addPath(var14.paths.get(var9).getPath(), var2);
                  }

                  L.endSection("StrokeContent#buildPath");
                  L.beginSection("StrokeContent#drawPath");
                  var1.drawPath(this.path, this.paint);
                  L.endSection("StrokeContent#drawPath");
               }
            }

            L.endSection("StrokeContent#draw");
         }
      }
   }

   @Override
   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      L.beginSection("StrokeContent#getBounds");
      this.path.reset();

      for (int var6 = 0; var6 < this.pathGroups.size(); var6++) {
         BaseStrokeContent.PathGroup var8 = this.pathGroups.get(var6);

         for (int var7 = 0; var7 < var8.paths.size(); var7++) {
            this.path.addPath(var8.paths.get(var7).getPath(), var2);
         }
      }

      this.path.computeBounds(this.rect, false);
      float var5 = ((FloatKeyframeAnimation)this.widthAnimation).getFloatValue();
      RectF var9 = this.rect;
      float var4 = var9.left;
      var5 /= 2.0F;
      var9.set(var4 - var5, this.rect.top - var5, this.rect.right + var5, this.rect.bottom + var5);
      var1.set(this.rect);
      var1.set(var1.left - 1.0F, var1.top - 1.0F, var1.right + 1.0F, var1.bottom + 1.0F);
      L.endSection("StrokeContent#getBounds");
   }

   @Override
   public void onValueChanged() {
      this.lottieDrawable.invalidateSelf();
   }

   @Override
   public void resolveKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
      MiscUtils.resolveKeyPath(var1, var2, var3, var4, this);
   }

   @Override
   public void setContents(List<Content> var1, List<Content> var2) {
      int var3 = var1.size() - 1;
      TrimPathContent var5 = null;

      while (var3 >= 0) {
         Content var6 = (Content)var1.get(var3);
         TrimPathContent var4 = var5;
         if (var6 instanceof TrimPathContent) {
            TrimPathContent var11 = (TrimPathContent)var6;
            var4 = var5;
            if (var11.getType() == ShapeTrimPath.Type.INDIVIDUALLY) {
               var4 = var11;
            }
         }

         var3--;
         var5 = var4;
      }

      if (var5 != null) {
         var5.addListener(this);
      }

      var3 = var2.size() - 1;
      BaseStrokeContent.PathGroup var8 = null;

      while (var3 >= 0) {
         BaseStrokeContent.PathGroup var10;
         label44: {
            Content var12 = (Content)var2.get(var3);
            if (var12 instanceof TrimPathContent) {
               TrimPathContent var7 = (TrimPathContent)var12;
               if (var7.getType() == ShapeTrimPath.Type.INDIVIDUALLY) {
                  if (var8 != null) {
                     this.pathGroups.add(var8);
                  }

                  var10 = new BaseStrokeContent.PathGroup(var7);
                  var7.addListener(this);
                  break label44;
               }
            }

            var10 = var8;
            if (var12 instanceof PathContent) {
               var10 = var8;
               if (var8 == null) {
                  var10 = new BaseStrokeContent.PathGroup(var5);
               }

               var10.paths.add((PathContent)var12);
            }
         }

         var3--;
         var8 = var10;
      }

      if (var8 != null) {
         this.pathGroups.add(var8);
      }
   }

   private static final class PathGroup {
      private final List<PathContent> paths = new ArrayList<>();
      private final TrimPathContent trimPath;

      private PathGroup(TrimPathContent var1) {
         this.trimPath = var1;
      }
   }
}
