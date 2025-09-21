package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.Path.FillType;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ShapeKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

public class ShapeContent implements PathContent, BaseKeyframeAnimation.AnimationListener {
   private final boolean hidden;
   private boolean isPathValid;
   private final LottieDrawable lottieDrawable;
   private final String name;
   private final Path path = new Path();
   private final ShapeKeyframeAnimation shapeAnimation;
   private List<ShapeModifierContent> shapeModifierContents;
   private final CompoundTrimPathContent trimPaths = new CompoundTrimPathContent();

   public ShapeContent(LottieDrawable var1, BaseLayer var2, ShapePath var3) {
      this.name = var3.getName();
      this.hidden = var3.isHidden();
      this.lottieDrawable = var1;
      ShapeKeyframeAnimation var4 = var3.getShapePath().createAnimation();
      this.shapeAnimation = var4;
      var2.addAnimation(var4);
      var4.addUpdateListener(this);
   }

   private void invalidate() {
      this.isPathValid = false;
      this.lottieDrawable.invalidateSelf();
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
            Path var1 = this.shapeAnimation.getValue();
            if (var1 == null) {
               return this.path;
            } else {
               this.path.set(var1);
               this.path.setFillType(FillType.EVEN_ODD);
               this.trimPaths.apply(this.path);
               this.isPathValid = true;
               return this.path;
            }
         }
      }
   }

   @Override
   public void onValueChanged() {
      this.invalidate();
   }

   @Override
   public void setContents(List<Content> var1, List<Content> var2) {
      ArrayList var6 = null;
      int var3 = 0;

      while (var3 < var1.size()) {
         ArrayList var7;
         label23: {
            Content var5 = (Content)var1.get(var3);
            if (var5 instanceof TrimPathContent) {
               TrimPathContent var4 = (TrimPathContent)var5;
               if (var4.getType() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                  this.trimPaths.addTrimPath(var4);
                  var4.addListener(this);
                  var7 = var6;
                  break label23;
               }
            }

            var7 = var6;
            if (var5 instanceof ShapeModifierContent) {
               var7 = var6;
               if (var6 == null) {
                  var7 = new ArrayList();
               }

               var7.add((ShapeModifierContent)var5);
            }
         }

         var3++;
         var6 = var7;
      }

      this.shapeAnimation.setShapeModifiers(var6);
   }
}
