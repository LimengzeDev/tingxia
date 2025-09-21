package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class PolystarContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
   private static final float POLYGON_MAGIC_NUMBER = 0.25F;
   private static final float POLYSTAR_MAGIC_NUMBER = 0.47829F;
   private final boolean hidden;
   private final BaseKeyframeAnimation<?, Float> innerRadiusAnimation;
   private final BaseKeyframeAnimation<?, Float> innerRoundednessAnimation;
   private boolean isPathValid;
   private final boolean isReversed;
   private final LottieDrawable lottieDrawable;
   private final String name;
   private final BaseKeyframeAnimation<?, Float> outerRadiusAnimation;
   private final BaseKeyframeAnimation<?, Float> outerRoundednessAnimation;
   private final Path path = new Path();
   private final BaseKeyframeAnimation<?, Float> pointsAnimation;
   private final BaseKeyframeAnimation<?, PointF> positionAnimation;
   private final BaseKeyframeAnimation<?, Float> rotationAnimation;
   private final CompoundTrimPathContent trimPaths = new CompoundTrimPathContent();
   private final PolystarShape.Type type;

   public PolystarContent(LottieDrawable var1, BaseLayer var2, PolystarShape var3) {
      this.lottieDrawable = var1;
      this.name = var3.getName();
      PolystarShape.Type var4 = var3.getType();
      this.type = var4;
      this.hidden = var3.isHidden();
      this.isReversed = var3.isReversed();
      BaseKeyframeAnimation var6 = var3.getPoints().createAnimation();
      this.pointsAnimation = var6;
      BaseKeyframeAnimation var5 = var3.getPosition().createAnimation();
      this.positionAnimation = var5;
      BaseKeyframeAnimation var8 = var3.getRotation().createAnimation();
      this.rotationAnimation = var8;
      BaseKeyframeAnimation var9 = var3.getOuterRadius().createAnimation();
      this.outerRadiusAnimation = var9;
      BaseKeyframeAnimation var7 = var3.getOuterRoundedness().createAnimation();
      this.outerRoundednessAnimation = var7;
      if (var4 == PolystarShape.Type.STAR) {
         this.innerRadiusAnimation = var3.getInnerRadius().createAnimation();
         this.innerRoundednessAnimation = var3.getInnerRoundedness().createAnimation();
      } else {
         this.innerRadiusAnimation = null;
         this.innerRoundednessAnimation = null;
      }

      var2.addAnimation(var6);
      var2.addAnimation(var5);
      var2.addAnimation(var8);
      var2.addAnimation(var9);
      var2.addAnimation(var7);
      if (var4 == PolystarShape.Type.STAR) {
         var2.addAnimation(this.innerRadiusAnimation);
         var2.addAnimation(this.innerRoundednessAnimation);
      }

      var6.addUpdateListener(this);
      var5.addUpdateListener(this);
      var8.addUpdateListener(this);
      var9.addUpdateListener(this);
      var7.addUpdateListener(this);
      if (var4 == PolystarShape.Type.STAR) {
         this.innerRadiusAnimation.addUpdateListener(this);
         this.innerRoundednessAnimation.addUpdateListener(this);
      }
   }

   private void createPolygonPath() {
      int var22 = (int)Math.floor((double)this.pointsAnimation.getValue().floatValue());
      BaseKeyframeAnimation var23 = this.rotationAnimation;
      double var1;
      if (var23 == null) {
         var1 = 0.0;
      } else {
         var1 = (double)((Float)var23.getValue()).floatValue();
      }

      double var7 = Math.toRadians(var1 - 90.0);
      double var5 = (double)var22;
      float var13 = (float)((Math.PI * 2) / var5);
      float var15 = this.outerRoundednessAnimation.getValue() / 100.0F;
      float var16 = this.outerRadiusAnimation.getValue();
      double var3 = (double)var16;
      float var12 = (float)(Math.cos(var7) * var3);
      float var11 = (float)(Math.sin(var7) * var3);
      this.path.moveTo(var12, var11);
      var1 = (double)var13;
      var7 += var1;
      var5 = Math.ceil(var5);
      var22 = 0;

      while ((double)var22 < var5) {
         var13 = (float)(Math.cos(var7) * var3);
         float var14 = (float)(var3 * Math.sin(var7));
         if (var15 != 0.0F) {
            double var9 = (double)((float)(Math.atan2((double)var11, (double)var12) - (Math.PI / 2)));
            float var19 = (float)Math.cos(var9);
            float var18 = (float)Math.sin(var9);
            var9 = (double)((float)(Math.atan2((double)var14, (double)var13) - (Math.PI / 2)));
            float var20 = (float)Math.cos(var9);
            float var17 = (float)Math.sin(var9);
            float var21 = var16 * var15 * 0.25F;
            this.path.cubicTo(var12 - var19 * var21, var11 - var18 * var21, var13 + var20 * var21, var14 + var21 * var17, var13, var14);
         } else {
            this.path.lineTo(var13, var14);
         }

         var7 += var1;
         var22++;
         var11 = var14;
         var12 = var13;
      }

      PointF var30 = this.positionAnimation.getValue();
      this.path.offset(var30.x, var30.y);
      this.path.close();
   }

   private void createStarPath() {
      float var10 = this.pointsAnimation.getValue();
      BaseKeyframeAnimation var34 = this.rotationAnimation;
      double var1;
      if (var34 == null) {
         var1 = 0.0;
      } else {
         var1 = (double)((Float)var34.getValue()).floatValue();
      }

      double var3 = Math.toRadians(var1 - 90.0);
      double var5 = (double)var10;
      float var9 = (float)((Math.PI * 2) / var5);
      float var15 = var9;
      if (this.isReversed) {
         var15 = var9 * -1.0F;
      }

      float var14 = var15 / 2.0F;
      float var29 = var10 - (float)((int)var10);
      float var63;
      int var32 = (var63 = var29 - 0.0F) == 0.0F ? 0 : (var63 < 0.0F ? -1 : 1);
      var1 = var3;
      if (var32) {
         var1 = var3 + (double)((1.0F - var29) * var14);
      }

      float var11 = this.outerRadiusAnimation.getValue();
      float var12 = this.innerRadiusAnimation.getValue();
      var34 = this.innerRoundednessAnimation;
      if (var34 != null) {
         var10 = (Float)var34.getValue() / 100.0F;
      } else {
         var10 = 0.0F;
      }

      var34 = this.outerRoundednessAnimation;
      if (var34 != null) {
         var9 = (Float)var34.getValue() / 100.0F;
      } else {
         var9 = 0.0F;
      }

      float var13;
      float var16;
      float var17;
      if (var32) {
         var13 = (var11 - var12) * var29 + var12;
         var3 = (double)var13;
         var16 = (float)(var3 * Math.cos(var1));
         var17 = (float)(var3 * Math.sin(var1));
         this.path.moveTo(var16, var17);
         var1 += (double)(var15 * var29 / 2.0F);
      } else {
         var3 = (double)var11;
         var16 = (float)(Math.cos(var1) * var3);
         var17 = (float)(var3 * Math.sin(var1));
         this.path.moveTo(var16, var17);
         var1 += (double)var14;
         var13 = 0.0F;
      }

      var3 = Math.ceil(var5) * 2.0;
      int var30 = 0;
      boolean var31 = false;
      float var18 = var17;
      var17 = var16;
      var16 = var15;

      while (true) {
         var5 = (double)var30;
         if (!(var5 < var3)) {
            PointF var62 = this.positionAnimation.getValue();
            this.path.offset(var62.x, var62.y);
            this.path.close();
            return;
         }

         if (var31) {
            var15 = var11;
         } else {
            var15 = var12;
         }

         float var64;
         int var33 = (var64 = var13 - 0.0F) == 0.0F ? 0 : (var64 < 0.0F ? -1 : 1);
         float var19;
         if (var33 && var5 == var3 - 2.0) {
            var19 = var16 * var29 / 2.0F;
         } else {
            var19 = var14;
         }

         if (var33 && var5 == var3 - 1.0) {
            var15 = var13;
         }

         double var7 = (double)var15;
         float var24 = (float)(var7 * Math.cos(var1));
         float var23 = (float)(var7 * Math.sin(var1));
         if (var10 == 0.0F && var9 == 0.0F) {
            this.path.lineTo(var24, var23);
         } else {
            var7 = (double)var18;
            var7 = (double)((float)(Math.atan2(var7, (double)var17) - (Math.PI / 2)));
            float var25 = (float)Math.cos(var7);
            float var26 = (float)Math.sin(var7);
            var7 = (double)((float)(Math.atan2((double)var23, (double)var24) - (Math.PI / 2)));
            float var27 = (float)Math.cos(var7);
            float var28 = (float)Math.sin(var7);
            float var20;
            if (var31) {
               var20 = var10;
            } else {
               var20 = var9;
            }

            if (var31) {
               var15 = var9;
            } else {
               var15 = var10;
            }

            float var22;
            if (var31) {
               var22 = var12;
            } else {
               var22 = var11;
            }

            float var21;
            if (var31) {
               var21 = var11;
            } else {
               var21 = var12;
            }

            var20 = var22 * var20 * 0.47829F;
            var25 *= var20;
            var26 = var20 * var26;
            var15 = var21 * var15 * 0.47829F;
            var27 *= var15;
            var28 = var15 * var28;
            var15 = var27;
            var20 = var26;
            var21 = var28;
            var22 = var25;
            if (var32) {
               if (var30 == 0) {
                  var22 = var25 * var29;
                  var20 = var26 * var29;
                  var15 = var27;
                  var21 = var28;
               } else {
                  var15 = var27;
                  var20 = var26;
                  var21 = var28;
                  var22 = var25;
                  if (var5 == var3 - 1.0) {
                     var15 = var27 * var29;
                     var21 = var28 * var29;
                     var22 = var25;
                     var20 = var26;
                  }
               }
            }

            this.path.cubicTo(var17 - var22, var18 - var20, var24 + var15, var23 + var21, var24, var23);
         }

         var1 += (double)var19;
         var31 ^= true;
         var30++;
         var17 = var24;
         var18 = var23;
      }
   }

   private void invalidate() {
      this.isPathValid = false;
      this.lottieDrawable.invalidateSelf();
   }

   @Override
   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      if (var1 == LottieProperty.POLYSTAR_POINTS) {
         this.pointsAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.POLYSTAR_ROTATION) {
         this.rotationAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.POSITION) {
         this.positionAnimation.setValueCallback(var2);
      } else {
         if (var1 == LottieProperty.POLYSTAR_INNER_RADIUS) {
            BaseKeyframeAnimation var3 = this.innerRadiusAnimation;
            if (var3 != null) {
               var3.setValueCallback(var2);
               return;
            }
         }

         if (var1 == LottieProperty.POLYSTAR_OUTER_RADIUS) {
            this.outerRadiusAnimation.setValueCallback(var2);
         } else {
            if (var1 == LottieProperty.POLYSTAR_INNER_ROUNDEDNESS) {
               BaseKeyframeAnimation var4 = this.innerRoundednessAnimation;
               if (var4 != null) {
                  var4.setValueCallback(var2);
                  return;
               }
            }

            if (var1 == LottieProperty.POLYSTAR_OUTER_ROUNDEDNESS) {
               this.outerRoundednessAnimation.setValueCallback(var2);
            }
         }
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
            int var1 = <unrepresentable>.$SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type[this.type.ordinal()];
            if (var1 != 1) {
               if (var1 == 2) {
                  this.createPolygonPath();
               }
            } else {
               this.createStarPath();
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
         Content var4 = (Content)var1.get(var3);
         if (var4 instanceof TrimPathContent) {
            TrimPathContent var5 = (TrimPathContent)var4;
            if (var5.getType() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
               this.trimPaths.addTrimPath(var5);
               var5.addListener(this);
            }
         }
      }
   }
}
