package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;

public final class PercentageRating extends Rating {
   public static final Bundleable.Creator<PercentageRating> CREATOR = PercentageRating$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FIELD_PERCENT = 1;
   private static final int TYPE = 1;
   private final float percent;

   public PercentageRating() {
      this.percent = -1.0F;
   }

   public PercentageRating(float var1) {
      boolean var2;
      if (var1 >= 0.0F && var1 <= 100.0F) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2, "percent must be in the range of [0, 100]");
      this.percent = var1;
   }

   private static PercentageRating fromBundle(Bundle var0) {
      boolean var2 = false;
      if (var0.getInt(keyForField(0), -1) == 1) {
         var2 = true;
      }

      Assertions.checkArgument(var2);
      float var1 = var0.getFloat(keyForField(1), -1.0F);
      PercentageRating var3;
      if (var1 == -1.0F) {
         var3 = new PercentageRating();
      } else {
         var3 = new PercentageRating(var1);
      }

      return var3;
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof PercentageRating;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.percent == ((PercentageRating)var1).percent) {
            var2 = true;
         }

         return var2;
      }
   }

   public float getPercent() {
      return this.percent;
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(new Object[]{this.percent});
   }

   @Override
   public boolean isRated() {
      boolean var1;
      if (this.percent != -1.0F) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(0), 1);
      var1.putFloat(keyForField(1), this.percent);
      return var1;
   }
}
