package com.google.android.exoplayer2.video;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Bundleable.Creator;

public final class VideoSize implements Bundleable {
   public static final Creator<VideoSize> CREATOR = VideoSize$$ExternalSyntheticLambda0.INSTANCE;
   private static final int DEFAULT_HEIGHT = 0;
   private static final float DEFAULT_PIXEL_WIDTH_HEIGHT_RATIO = 1.0F;
   private static final int DEFAULT_UNAPPLIED_ROTATION_DEGREES = 0;
   private static final int DEFAULT_WIDTH = 0;
   private static final int FIELD_HEIGHT = 1;
   private static final int FIELD_PIXEL_WIDTH_HEIGHT_RATIO = 3;
   private static final int FIELD_UNAPPLIED_ROTATION_DEGREES = 2;
   private static final int FIELD_WIDTH = 0;
   public static final VideoSize UNKNOWN = new VideoSize(0, 0);
   public final int height;
   public final float pixelWidthHeightRatio;
   public final int unappliedRotationDegrees;
   public final int width;

   public VideoSize(int var1, int var2) {
      this(var1, var2, 0, 1.0F);
   }

   public VideoSize(int var1, int var2, int var3, float var4) {
      this.width = var1;
      this.height = var2;
      this.unappliedRotationDegrees = var3;
      this.pixelWidthHeightRatio = var4;
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof VideoSize)) {
         return false;
      } else {
         var1 = var1;
         if (this.width != var1.width
            || this.height != var1.height
            || this.unappliedRotationDegrees != var1.unappliedRotationDegrees
            || this.pixelWidthHeightRatio != var1.pixelWidthHeightRatio) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return (((217 + this.width) * 31 + this.height) * 31 + this.unappliedRotationDegrees) * 31 + Float.floatToRawIntBits(this.pixelWidthHeightRatio);
   }

   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(0), this.width);
      var1.putInt(keyForField(1), this.height);
      var1.putInt(keyForField(2), this.unappliedRotationDegrees);
      var1.putFloat(keyForField(3), this.pixelWidthHeightRatio);
      return var1;
   }
}
