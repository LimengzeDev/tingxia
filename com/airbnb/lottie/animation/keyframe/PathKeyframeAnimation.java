package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class PathKeyframeAnimation extends KeyframeAnimation<PointF> {
   private final PathMeasure pathMeasure;
   private PathKeyframe pathMeasureKeyframe;
   private final PointF point = new PointF();
   private final float[] pos = new float[2];

   public PathKeyframeAnimation(List<? extends Keyframe<PointF>> var1) {
      super(var1);
      this.pathMeasure = new PathMeasure();
   }

   public PointF getValue(Keyframe<PointF> var1, float var2) {
      PathKeyframe var4 = (PathKeyframe)var1;
      Path var3 = var4.getPath();
      if (var3 == null) {
         return (PointF)var1.startValue;
      } else {
         if (this.valueCallback != null) {
            PointF var5 = this.valueCallback
               .getValueInternal(
                  var4.startFrame, var4.endFrame, var4.startValue, var4.endValue, this.getLinearCurrentKeyframeProgress(), var2, this.getProgress()
               );
            if (var5 != null) {
               return var5;
            }
         }

         if (this.pathMeasureKeyframe != var4) {
            this.pathMeasure.setPath(var3, false);
            this.pathMeasureKeyframe = var4;
         }

         PathMeasure var6 = this.pathMeasure;
         var6.getPosTan(var2 * var6.getLength(), this.pos, null);
         PointF var8 = this.point;
         float[] var7 = this.pos;
         var8.set(var7[0], var7[1]);
         return this.point;
      }
   }
}
