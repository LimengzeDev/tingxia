package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;

public class PathKeyframe extends Keyframe<PointF> {
   private Path path;
   private final Keyframe<PointF> pointKeyFrame;

   public PathKeyframe(LottieComposition var1, Keyframe<PointF> var2) {
      super(var1, (PointF)var2.startValue, (PointF)var2.endValue, var2.interpolator, var2.xInterpolator, var2.yInterpolator, var2.startFrame, var2.endFrame);
      this.pointKeyFrame = var2;
      this.createPath();
   }

   public void createPath() {
      boolean var1;
      if (this.endValue != null && this.startValue != null && this.startValue.equals(this.endValue.x, this.endValue.y)) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (this.startValue != null && this.endValue != null && !var1) {
         this.path = Utils.createPath(this.startValue, this.endValue, this.pointKeyFrame.pathCp1, this.pointKeyFrame.pathCp2);
      }
   }

   Path getPath() {
      return this.path;
   }
}
