package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

public class RepeaterContent implements DrawingContent, PathContent, GreedyContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
   private ContentGroup contentGroup;
   private final BaseKeyframeAnimation<Float, Float> copies;
   private final boolean hidden;
   private final BaseLayer layer;
   private final LottieDrawable lottieDrawable;
   private final Matrix matrix = new Matrix();
   private final String name;
   private final BaseKeyframeAnimation<Float, Float> offset;
   private final Path path = new Path();
   private final TransformKeyframeAnimation transform;

   public RepeaterContent(LottieDrawable var1, BaseLayer var2, Repeater var3) {
      this.lottieDrawable = var1;
      this.layer = var2;
      this.name = var3.getName();
      this.hidden = var3.isHidden();
      BaseKeyframeAnimation var4 = var3.getCopies().createAnimation();
      this.copies = var4;
      var2.addAnimation(var4);
      var4.addUpdateListener(this);
      BaseKeyframeAnimation var5 = var3.getOffset().createAnimation();
      this.offset = var5;
      var2.addAnimation(var5);
      var5.addUpdateListener(this);
      TransformKeyframeAnimation var6 = var3.getTransform().createAnimation();
      this.transform = var6;
      var6.addAnimationsToLayer(var2);
      var6.addListener(this);
   }

   @Override
   public void absorbContent(ListIterator<Content> var1) {
      if (this.contentGroup == null) {
         while (var1.hasPrevious() && var1.previous() != this) {
         }

         ArrayList var2 = new ArrayList();

         while (var1.hasPrevious()) {
            var2.add((Content)var1.previous());
            var1.remove();
         }

         Collections.reverse(var2);
         this.contentGroup = new ContentGroup(this.lottieDrawable, this.layer, "Repeater", this.hidden, var2, null);
      }
   }

   @Override
   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      if (!this.transform.applyValueCallback(var1, var2)) {
         if (var1 == LottieProperty.REPEATER_COPIES) {
            this.copies.setValueCallback(var2);
         } else if (var1 == LottieProperty.REPEATER_OFFSET) {
            this.offset.setValueCallback(var2);
         }
      }
   }

   @Override
   public void draw(Canvas var1, Matrix var2, int var3) {
      float var4 = this.copies.getValue();
      float var7 = this.offset.getValue();
      float var5 = this.transform.getStartOpacity().getValue() / 100.0F;
      float var8 = this.transform.getEndOpacity().getValue() / 100.0F;

      for (int var10 = (int)var4 - 1; var10 >= 0; var10--) {
         this.matrix.set(var2);
         Matrix var12 = this.matrix;
         TransformKeyframeAnimation var11 = this.transform;
         float var9 = (float)var10;
         var12.preConcat(var11.getMatrixForRepeater(var9 + var7));
         float var6 = (float)var3;
         var9 = MiscUtils.lerp(var5, var8, var9 / var4);
         this.contentGroup.draw(var1, this.matrix, (int)(var6 * var9));
      }
   }

   @Override
   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      this.contentGroup.getBounds(var1, var2, var3);
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public Path getPath() {
      Path var4 = this.contentGroup.getPath();
      this.path.reset();
      float var1 = this.copies.getValue();
      float var2 = this.offset.getValue();

      for (int var3 = (int)var1 - 1; var3 >= 0; var3--) {
         this.matrix.set(this.transform.getMatrixForRepeater((float)var3 + var2));
         this.path.addPath(var4, this.matrix);
      }

      return this.path;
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
      this.contentGroup.setContents(var1, var2);
   }
}
