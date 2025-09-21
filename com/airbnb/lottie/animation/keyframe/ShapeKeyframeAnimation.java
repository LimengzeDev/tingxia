package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.animation.content.ShapeModifierContent;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class ShapeKeyframeAnimation extends BaseKeyframeAnimation<ShapeData, Path> {
   private List<ShapeModifierContent> shapeModifiers;
   private final Path tempPath;
   private final ShapeData tempShapeData = new ShapeData();

   public ShapeKeyframeAnimation(List<Keyframe<ShapeData>> var1) {
      super(var1);
      this.tempPath = new Path();
   }

   public Path getValue(Keyframe<ShapeData> var1, float var2) {
      ShapeData var4 = (ShapeData)var1.startValue;
      ShapeData var6 = (ShapeData)var1.endValue;
      this.tempShapeData.interpolateBetween(var4, var6, var2);
      ShapeData var7 = this.tempShapeData;
      List var5 = this.shapeModifiers;
      var4 = var7;
      if (var5 != null) {
         int var3 = var5.size() - 1;

         while (true) {
            var4 = var7;
            if (var3 < 0) {
               break;
            }

            var7 = this.shapeModifiers.get(var3).modifyShape(var7);
            var3--;
         }
      }

      MiscUtils.getPathFromData(var4, this.tempPath);
      return this.tempPath;
   }

   public void setShapeModifiers(List<ShapeModifierContent> var1) {
      this.shapeModifiers = var1;
   }
}
