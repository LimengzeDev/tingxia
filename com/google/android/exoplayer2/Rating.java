package com.google.android.exoplayer2;

import android.os.Bundle;

public abstract class Rating implements Bundleable {
   public static final Bundleable.Creator<Rating> CREATOR = Rating$$ExternalSyntheticLambda0.INSTANCE;
   static final int FIELD_RATING_TYPE = 0;
   static final int RATING_TYPE_HEART = 0;
   static final int RATING_TYPE_PERCENTAGE = 1;
   static final int RATING_TYPE_STAR = 2;
   static final int RATING_TYPE_THUMB = 3;
   static final int RATING_TYPE_UNSET = -1;
   public static final float RATING_UNSET = -1.0F;

   Rating() {
   }

   private static Rating fromBundle(Bundle var0) {
      int var1 = var0.getInt(keyForField(0), -1);
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 3) {
                  return ThumbRating.CREATOR.fromBundle(var0);
               } else {
                  StringBuilder var2 = new StringBuilder(31);
                  var2.append("Unknown RatingType: ");
                  var2.append(var1);
                  throw new IllegalArgumentException(var2.toString());
               }
            } else {
               return StarRating.CREATOR.fromBundle(var0);
            }
         } else {
            return PercentageRating.CREATOR.fromBundle(var0);
         }
      } else {
         return HeartRating.CREATOR.fromBundle(var0);
      }
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   public abstract boolean isRated();
}
