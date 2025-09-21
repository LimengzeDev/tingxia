package org.jaudiotagger.tag.id3.reference;

public class MediaMonkeyPlayerRating extends ID3Rating {
   private static ID3Rating rating;

   private MediaMonkeyPlayerRating() {
   }

   public static ID3Rating getInstance() {
      if (rating == null) {
         rating = new MediaMonkeyPlayerRating();
      }

      return rating;
   }

   @Override
   public int convertRatingFromFiveStarScale(int var1) {
      if (var1 >= 0 && var1 <= 5) {
         byte var2 = 0;
         short var4;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     if (var1 != 5) {
                        var4 = var2;
                     } else {
                        var4 = 255;
                     }
                  } else {
                     var4 = 196;
                  }
               } else {
                  var4 = 128;
               }
            } else {
               var4 = 64;
            }
         } else {
            var4 = 1;
         }

         return var4;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("convert Ratings from Five Star Scale accepts values from 0 to 5 not:");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   @Override
   public int convertRatingToFiveStarScale(int var1) {
      byte var2 = 2;
      if (var1 > 0) {
         if (var1 > 1) {
            if (var1 <= 8) {
               return 0;
            }

            if (var1 > 18 && var1 > 28 && var1 > 28 && var1 > 28 && var1 > 28) {
               if (var1 <= 29) {
                  return var2;
               }

               if (var1 > 39 && var1 > 49) {
                  if (var1 > 113) {
                     if (var1 <= 167) {
                        return 3;
                     } else {
                        byte var4;
                        if (var1 <= 218) {
                           var4 = 4;
                        } else {
                           var4 = 5;
                        }

                        return var4;
                     }
                  }

                  return var2;
               }
            }
         }

         return 1;
      } else {
         return 0;
      }
   }
}
