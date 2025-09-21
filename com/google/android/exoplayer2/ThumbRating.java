package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;

public final class ThumbRating extends Rating {
   public static final Bundleable.Creator<ThumbRating> CREATOR = ThumbRating$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FIELD_IS_THUMBS_UP = 2;
   private static final int FIELD_RATED = 1;
   private static final int TYPE = 3;
   private final boolean isThumbsUp;
   private final boolean rated;

   public ThumbRating() {
      this.rated = false;
      this.isThumbsUp = false;
   }

   public ThumbRating(boolean var1) {
      this.rated = true;
      this.isThumbsUp = var1;
   }

   private static ThumbRating fromBundle(Bundle var0) {
      boolean var1;
      if (var0.getInt(keyForField(0), -1) == 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkArgument(var1);
      ThumbRating var2;
      if (var0.getBoolean(keyForField(1), false)) {
         var2 = new ThumbRating(var0.getBoolean(keyForField(2), false));
      } else {
         var2 = new ThumbRating();
      }

      return var2;
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof ThumbRating;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (this.isThumbsUp == var1.isThumbsUp) {
            var2 = var3;
            if (this.rated == var1.rated) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(new Object[]{this.rated, this.isThumbsUp});
   }

   @Override
   public boolean isRated() {
      return this.rated;
   }

   public boolean isThumbsUp() {
      return this.isThumbsUp;
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(0), 3);
      var1.putBoolean(keyForField(1), this.rated);
      var1.putBoolean(keyForField(2), this.isThumbsUp);
      return var1;
   }
}
