package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;

public final class StarRating extends Rating {
   public static final Bundleable.Creator<StarRating> CREATOR = StarRating$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FIELD_MAX_STARS = 1;
   private static final int FIELD_STAR_RATING = 2;
   private static final int MAX_STARS_DEFAULT = 5;
   private static final int TYPE = 2;
   private final int maxStars;
   private final float starRating;

   public StarRating(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2, "maxStars must be a positive integer");
      this.maxStars = var1;
      this.starRating = -1.0F;
   }

   public StarRating(int var1, float var2) {
      boolean var4 = true;
      boolean var3;
      if (var1 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3, "maxStars must be a positive integer");
      if (var2 >= 0.0F && var2 <= (float)var1) {
         var3 = var4;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3, "starRating is out of range [0, maxStars]");
      this.maxStars = var1;
      this.starRating = var2;
   }

   private static StarRating fromBundle(Bundle var0) {
      boolean var3 = false;
      if (var0.getInt(keyForField(0), -1) == 2) {
         var3 = true;
      }

      Assertions.checkArgument(var3);
      int var2 = var0.getInt(keyForField(1), 5);
      float var1 = var0.getFloat(keyForField(2), -1.0F);
      StarRating var4;
      if (var1 == -1.0F) {
         var4 = new StarRating(var2);
      } else {
         var4 = new StarRating(var2, var1);
      }

      return var4;
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof StarRating;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (this.maxStars == var1.maxStars) {
            var2 = var3;
            if (this.starRating == var1.starRating) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public int getMaxStars() {
      return this.maxStars;
   }

   public float getStarRating() {
      return this.starRating;
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(new Object[]{this.maxStars, this.starRating});
   }

   @Override
   public boolean isRated() {
      boolean var1;
      if (this.starRating != -1.0F) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(0), 2);
      var1.putInt(keyForField(1), this.maxStars);
      var1.putFloat(keyForField(2), this.starRating);
      return var1;
   }
}
