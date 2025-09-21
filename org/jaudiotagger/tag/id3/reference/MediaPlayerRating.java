package org.jaudiotagger.tag.id3.reference;

public class MediaPlayerRating extends ID3Rating {
   private static ID3Rating rating;

   private MediaPlayerRating() {
   }

   public static ID3Rating getInstance() {
      if (rating == null) {
         rating = new MediaPlayerRating();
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
      byte var2 = 1;
      byte var3;
      if (var1 <= 0) {
         var3 = 0;
      } else if (var1 <= 1) {
         var3 = var2;
      } else if (var1 <= 64) {
         var3 = 2;
      } else if (var1 <= 128) {
         var3 = 3;
      } else if (var1 <= 196) {
         var3 = 4;
      } else {
         var3 = 5;
      }

      return var3;
   }
}
