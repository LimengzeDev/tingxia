package com.luck.picture.lib.photoview;

import android.widget.ImageView;
import android.widget.ImageView.ScaleType;

class Util {
   static void checkZoomLevels(float var0, float var1, float var2) {
      if (!(var0 >= var1)) {
         if (var1 >= var2) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
         }
      } else {
         throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
      }
   }

   static int getPointerIndex(int var0) {
      return (var0 & 0xFF00) >> 8;
   }

   static boolean hasDrawable(ImageView var0) {
      boolean var1;
      if (var0.getDrawable() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static boolean isSupportedScaleType(ScaleType var0) {
      if (var0 == null) {
         return false;
      } else if (<unrepresentable>.$SwitchMap$android$widget$ImageView$ScaleType[var0.ordinal()] != 1) {
         return true;
      } else {
         throw new IllegalStateException("Matrix scale type is not supported");
      }
   }
}
