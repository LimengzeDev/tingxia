package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;

public final class HeartRating extends Rating {
   public static final Bundleable.Creator<HeartRating> CREATOR = HeartRating$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FIELD_IS_HEART = 2;
   private static final int FIELD_RATED = 1;
   private static final int TYPE = 0;
   private final boolean isHeart;
   private final boolean rated;

   public HeartRating() {
      this.rated = false;
      this.isHeart = false;
   }

   public HeartRating(boolean var1) {
      this.rated = true;
      this.isHeart = var1;
   }

   private static HeartRating fromBundle(Bundle var0) {
      boolean var1;
      if (var0.getInt(keyForField(0), -1) == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkArgument(var1);
      HeartRating var2;
      if (var0.getBoolean(keyForField(1), false)) {
         var2 = new HeartRating(var0.getBoolean(keyForField(2), false));
      } else {
         var2 = new HeartRating();
      }

      return var2;
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof HeartRating;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (this.isHeart == var1.isHeart) {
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
      return Objects.hashCode(new Object[]{this.rated, this.isHeart});
   }

   public boolean isHeart() {
      return this.isHeart;
   }

   @Override
   public boolean isRated() {
      return this.rated;
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(0), 0);
      var1.putBoolean(keyForField(1), this.rated);
      var1.putBoolean(keyForField(2), this.isHeart);
      return var1;
   }
}
