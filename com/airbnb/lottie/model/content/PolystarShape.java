package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.PolystarContent;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;

public class PolystarShape implements ContentModel {
   private final boolean hidden;
   private final AnimatableFloatValue innerRadius;
   private final AnimatableFloatValue innerRoundedness;
   private final boolean isReversed;
   private final String name;
   private final AnimatableFloatValue outerRadius;
   private final AnimatableFloatValue outerRoundedness;
   private final AnimatableFloatValue points;
   private final AnimatableValue<PointF, PointF> position;
   private final AnimatableFloatValue rotation;
   private final PolystarShape.Type type;

   public PolystarShape(
      String var1,
      PolystarShape.Type var2,
      AnimatableFloatValue var3,
      AnimatableValue<PointF, PointF> var4,
      AnimatableFloatValue var5,
      AnimatableFloatValue var6,
      AnimatableFloatValue var7,
      AnimatableFloatValue var8,
      AnimatableFloatValue var9,
      boolean var10,
      boolean var11
   ) {
      this.name = var1;
      this.type = var2;
      this.points = var3;
      this.position = var4;
      this.rotation = var5;
      this.innerRadius = var6;
      this.outerRadius = var7;
      this.innerRoundedness = var8;
      this.outerRoundedness = var9;
      this.hidden = var10;
      this.isReversed = var11;
   }

   public AnimatableFloatValue getInnerRadius() {
      return this.innerRadius;
   }

   public AnimatableFloatValue getInnerRoundedness() {
      return this.innerRoundedness;
   }

   public String getName() {
      return this.name;
   }

   public AnimatableFloatValue getOuterRadius() {
      return this.outerRadius;
   }

   public AnimatableFloatValue getOuterRoundedness() {
      return this.outerRoundedness;
   }

   public AnimatableFloatValue getPoints() {
      return this.points;
   }

   public AnimatableValue<PointF, PointF> getPosition() {
      return this.position;
   }

   public AnimatableFloatValue getRotation() {
      return this.rotation;
   }

   public PolystarShape.Type getType() {
      return this.type;
   }

   public boolean isHidden() {
      return this.hidden;
   }

   public boolean isReversed() {
      return this.isReversed;
   }

   @Override
   public Content toContent(LottieDrawable var1, BaseLayer var2) {
      return new PolystarContent(var1, var2, this);
   }

   public static enum Type {
      POLYGON,
      STAR;

      private static final PolystarShape.Type[] $VALUES;
      private final int value;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         PolystarShape.Type var0 = new PolystarShape.Type(1);
         STAR = var0;
         PolystarShape.Type var1 = new PolystarShape.Type(2);
         POLYGON = var1;
         $VALUES = new PolystarShape.Type[]{var0, var1};
      }

      private Type(int var3) {
         this.value = var3;
      }

      public static PolystarShape.Type forValue(int var0) {
         for (PolystarShape.Type var3 : values()) {
            if (var3.value == var0) {
               return var3;
            }
         }

         return null;
      }
   }
}
