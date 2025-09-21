package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class RectangleContent implements BaseKeyframeAnimation.AnimationListener, KeyPathElementContent, PathContent {
   private final BaseKeyframeAnimation<?, Float> cornerRadiusAnimation;
   private final boolean hidden;
   private boolean isPathValid;
   private final LottieDrawable lottieDrawable;
   private final String name;
   private final Path path = new Path();
   private final BaseKeyframeAnimation<?, PointF> positionAnimation;
   private final RectF rect = new RectF();
   private BaseKeyframeAnimation<Float, Float> roundedCornersAnimation;
   private final BaseKeyframeAnimation<?, PointF> sizeAnimation;
   private final CompoundTrimPathContent trimPaths = new CompoundTrimPathContent();

   public RectangleContent(LottieDrawable var1, BaseLayer var2, RectangleShape var3) {
      this.roundedCornersAnimation = null;
      this.name = var3.getName();
      this.hidden = var3.isHidden();
      this.lottieDrawable = var1;
      BaseKeyframeAnimation var5 = var3.getPosition().createAnimation();
      this.positionAnimation = var5;
      BaseKeyframeAnimation var4 = var3.getSize().createAnimation();
      this.sizeAnimation = var4;
      BaseKeyframeAnimation var6 = var3.getCornerRadius().createAnimation();
      this.cornerRadiusAnimation = var6;
      var2.addAnimation(var5);
      var2.addAnimation(var4);
      var2.addAnimation(var6);
      var5.addUpdateListener(this);
      var4.addUpdateListener(this);
      var6.addUpdateListener(this);
   }

   private void invalidate() {
      this.isPathValid = false;
      this.lottieDrawable.invalidateSelf();
   }

   @Override
   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      if (var1 == LottieProperty.RECTANGLE_SIZE) {
         this.sizeAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.POSITION) {
         this.positionAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.CORNER_RADIUS) {
         this.cornerRadiusAnimation.setValueCallback(var2);
      }
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public Path getPath() {
      if (this.isPathValid) {
         return this.path;
      } else {
         this.path.reset();
         if (this.hidden) {
            this.isPathValid = true;
            return this.path;
         } else {
            PointF var9 = this.sizeAnimation.getValue();
            float var4 = var9.x / 2.0F;
            float var5 = var9.y / 2.0F;
            BaseKeyframeAnimation var21 = this.cornerRadiusAnimation;
            float var2;
            if (var21 == null) {
               var2 = 0.0F;
            } else {
               var2 = ((FloatKeyframeAnimation)var21).getFloatValue();
            }

            float var1 = var2;
            if (var2 == 0.0F) {
               BaseKeyframeAnimation var22 = this.roundedCornersAnimation;
               var1 = var2;
               if (var22 != null) {
                  var1 = Math.min((Float)var22.getValue(), Math.min(var4, var5));
               }
            }

            float var3 = Math.min(var4, var5);
            var2 = var1;
            if (var1 > var3) {
               var2 = var3;
            }

            var9 = this.positionAnimation.getValue();
            this.path.moveTo(var9.x + var4, var9.y - var5 + var2);
            this.path.lineTo(var9.x + var4, var9.y + var5 - var2);
            float var27;
            int var8 = (var27 = var2 - 0.0F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
            if (var8 > 0) {
               RectF var10 = this.rect;
               var3 = var9.x;
               var1 = var2 * 2.0F;
               var10.set(var3 + var4 - var1, var9.y + var5 - var1, var9.x + var4, var9.y + var5);
               this.path.arcTo(this.rect, 0.0F, 90.0F, false);
            }

            this.path.lineTo(var9.x - var4 + var2, var9.y + var5);
            if (var8 > 0) {
               RectF var24 = this.rect;
               var1 = var9.x;
               var3 = var9.y;
               float var6 = var2 * 2.0F;
               var24.set(var1 - var4, var3 + var5 - var6, var9.x - var4 + var6, var9.y + var5);
               this.path.arcTo(this.rect, 90.0F, 90.0F, false);
            }

            this.path.lineTo(var9.x - var4, var9.y - var5 + var2);
            if (var8 > 0) {
               RectF var25 = this.rect;
               var3 = var9.x;
               float var7 = var9.y;
               float var20 = var9.x;
               var1 = var2 * 2.0F;
               var25.set(var3 - var4, var7 - var5, var20 - var4 + var1, var9.y - var5 + var1);
               this.path.arcTo(this.rect, 180.0F, 90.0F, false);
            }

            this.path.lineTo(var9.x + var4 - var2, var9.y - var5);
            if (var8 > 0) {
               RectF var26 = this.rect;
               var1 = var9.x;
               var2 *= 2.0F;
               var26.set(var1 + var4 - var2, var9.y - var5, var9.x + var4, var9.y - var5 + var2);
               this.path.arcTo(this.rect, 270.0F, 90.0F, false);
            }

            this.path.close();
            this.trimPaths.apply(this.path);
            this.isPathValid = true;
            return this.path;
         }
      }
   }

   @Override
   public void onValueChanged() {
      this.invalidate();
   }

   @Override
   public void resolveKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
      MiscUtils.resolveKeyPath(var1, var2, var3, var4, this);
   }

   @Override
   public void setContents(List<Content> var1, List<Content> var2) {
      for (int var3 = 0; var3 < var1.size(); var3++) {
         Content var5 = (Content)var1.get(var3);
         if (var5 instanceof TrimPathContent) {
            TrimPathContent var4 = (TrimPathContent)var5;
            if (var4.getType() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
               this.trimPaths.addTrimPath(var4);
               var4.addListener(this);
               continue;
            }
         }

         if (var5 instanceof RoundedCornersContent) {
            this.roundedCornersAnimation = ((RoundedCornersContent)var5).getRoundedCorners();
         }
      }
   }
}
