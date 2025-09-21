package com.google.android.material.shape;

import android.graphics.RectF;
import java.util.Arrays;

public final class AbsoluteCornerSize implements CornerSize {
   private final float size;

   public AbsoluteCornerSize(float var1) {
      this.size = var1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AbsoluteCornerSize)) {
         return false;
      } else {
         var1 = var1;
         if (this.size != var1.size) {
            var2 = false;
         }

         return var2;
      }
   }

   public float getCornerSize() {
      return this.size;
   }

   @Override
   public float getCornerSize(RectF var1) {
      return this.size;
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(new Object[]{this.size});
   }
}
