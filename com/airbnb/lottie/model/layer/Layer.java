package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;
import java.util.Locale;

public class Layer {
   private final BlurEffect blurEffect;
   private final LottieComposition composition;
   private final DropShadowEffect dropShadowEffect;
   private final boolean hidden;
   private final List<Keyframe<Float>> inOutKeyframes;
   private final long layerId;
   private final String layerName;
   private final Layer.LayerType layerType;
   private final List<Mask> masks;
   private final Layer.MatteType matteType;
   private final long parentId;
   private final int preCompHeight;
   private final int preCompWidth;
   private final String refId;
   private final List<ContentModel> shapes;
   private final int solidColor;
   private final int solidHeight;
   private final int solidWidth;
   private final float startFrame;
   private final AnimatableTextFrame text;
   private final AnimatableTextProperties textProperties;
   private final AnimatableFloatValue timeRemapping;
   private final float timeStretch;
   private final AnimatableTransform transform;

   public Layer(
      List<ContentModel> var1,
      LottieComposition var2,
      String var3,
      long var4,
      Layer.LayerType var6,
      long var7,
      String var9,
      List<Mask> var10,
      AnimatableTransform var11,
      int var12,
      int var13,
      int var14,
      float var15,
      float var16,
      int var17,
      int var18,
      AnimatableTextFrame var19,
      AnimatableTextProperties var20,
      List<Keyframe<Float>> var21,
      Layer.MatteType var22,
      AnimatableFloatValue var23,
      boolean var24,
      BlurEffect var25,
      DropShadowEffect var26
   ) {
      this.shapes = var1;
      this.composition = var2;
      this.layerName = var3;
      this.layerId = var4;
      this.layerType = var6;
      this.parentId = var7;
      this.refId = var9;
      this.masks = var10;
      this.transform = var11;
      this.solidWidth = var12;
      this.solidHeight = var13;
      this.solidColor = var14;
      this.timeStretch = var15;
      this.startFrame = var16;
      this.preCompWidth = var17;
      this.preCompHeight = var18;
      this.text = var19;
      this.textProperties = var20;
      this.inOutKeyframes = var21;
      this.matteType = var22;
      this.timeRemapping = var23;
      this.hidden = var24;
      this.blurEffect = var25;
      this.dropShadowEffect = var26;
   }

   public BlurEffect getBlurEffect() {
      return this.blurEffect;
   }

   LottieComposition getComposition() {
      return this.composition;
   }

   public DropShadowEffect getDropShadowEffect() {
      return this.dropShadowEffect;
   }

   public long getId() {
      return this.layerId;
   }

   List<Keyframe<Float>> getInOutKeyframes() {
      return this.inOutKeyframes;
   }

   public Layer.LayerType getLayerType() {
      return this.layerType;
   }

   List<Mask> getMasks() {
      return this.masks;
   }

   Layer.MatteType getMatteType() {
      return this.matteType;
   }

   String getName() {
      return this.layerName;
   }

   long getParentId() {
      return this.parentId;
   }

   int getPreCompHeight() {
      return this.preCompHeight;
   }

   int getPreCompWidth() {
      return this.preCompWidth;
   }

   String getRefId() {
      return this.refId;
   }

   List<ContentModel> getShapes() {
      return this.shapes;
   }

   int getSolidColor() {
      return this.solidColor;
   }

   int getSolidHeight() {
      return this.solidHeight;
   }

   int getSolidWidth() {
      return this.solidWidth;
   }

   float getStartProgress() {
      return this.startFrame / this.composition.getDurationFrames();
   }

   AnimatableTextFrame getText() {
      return this.text;
   }

   AnimatableTextProperties getTextProperties() {
      return this.textProperties;
   }

   AnimatableFloatValue getTimeRemapping() {
      return this.timeRemapping;
   }

   float getTimeStretch() {
      return this.timeStretch;
   }

   AnimatableTransform getTransform() {
      return this.transform;
   }

   public boolean isHidden() {
      return this.hidden;
   }

   @Override
   public String toString() {
      return this.toString("");
   }

   public String toString(String var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(this.getName());
      var3.append("\n");
      Layer var2 = this.composition.layerModelForId(this.getParentId());
      if (var2 != null) {
         var3.append("\t\tParents: ");
         var3.append(var2.getName());

         for (Layer var5 = this.composition.layerModelForId(var2.getParentId()); var5 != null; var5 = this.composition.layerModelForId(var5.getParentId())) {
            var3.append("->");
            var3.append(var5.getName());
         }

         var3.append(var1);
         var3.append("\n");
      }

      if (!this.getMasks().isEmpty()) {
         var3.append(var1);
         var3.append("\tMasks: ");
         var3.append(this.getMasks().size());
         var3.append("\n");
      }

      if (this.getSolidWidth() != 0 && this.getSolidHeight() != 0) {
         var3.append(var1);
         var3.append("\tBackground: ");
         var3.append(String.format(Locale.US, "%dx%d %X\n", this.getSolidWidth(), this.getSolidHeight(), this.getSolidColor()));
      }

      if (!this.shapes.isEmpty()) {
         var3.append(var1);
         var3.append("\tShapes:\n");

         for (Object var6 : this.shapes) {
            var3.append(var1);
            var3.append("\t\t");
            var3.append(var6);
            var3.append("\n");
         }
      }

      return var3.toString();
   }

   public static enum LayerType {
      IMAGE,
      NULL,
      PRE_COMP,
      SHAPE,
      SOLID,
      TEXT,
      UNKNOWN;
      private static final Layer.LayerType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Layer.LayerType var5 = new Layer.LayerType();
         PRE_COMP = var5;
         Layer.LayerType var0 = new Layer.LayerType();
         SOLID = var0;
         Layer.LayerType var2 = new Layer.LayerType();
         IMAGE = var2;
         Layer.LayerType var6 = new Layer.LayerType();
         NULL = var6;
         Layer.LayerType var1 = new Layer.LayerType();
         SHAPE = var1;
         Layer.LayerType var3 = new Layer.LayerType();
         TEXT = var3;
         Layer.LayerType var4 = new Layer.LayerType();
         UNKNOWN = var4;
         $VALUES = new Layer.LayerType[]{var5, var0, var2, var6, var1, var3, var4};
      }
   }

   public static enum MatteType {
      ADD,
      INVERT,
      LUMA,
      LUMA_INVERTED,
      NONE,
      UNKNOWN;
      private static final Layer.MatteType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Layer.MatteType var3 = new Layer.MatteType();
         NONE = var3;
         Layer.MatteType var0 = new Layer.MatteType();
         ADD = var0;
         Layer.MatteType var1 = new Layer.MatteType();
         INVERT = var1;
         Layer.MatteType var2 = new Layer.MatteType();
         LUMA = var2;
         Layer.MatteType var5 = new Layer.MatteType();
         LUMA_INVERTED = var5;
         Layer.MatteType var4 = new Layer.MatteType();
         UNKNOWN = var4;
         $VALUES = new Layer.MatteType[]{var3, var0, var1, var2, var5, var4};
      }
   }
}
