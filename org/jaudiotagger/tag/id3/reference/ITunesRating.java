package org.jaudiotagger.tag.id3.reference;

public class ITunesRating extends ID3Rating {
   private static ID3Rating rating;

   private ITunesRating() {
   }

   public static ID3Rating getInstance() {
      if (rating == null) {
         rating = new ITunesRating();
      }

      return rating;
   }

   @Override
   public int convertRatingFromFiveStarScale(int var1) {
      if (var1 >= 0 && var1 <= 5) {
         byte var2 = 0;
         byte var4;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     if (var1 != 5) {
                        var4 = var2;
                     } else {
                        var4 = 100;
                     }
                  } else {
                     var4 = 80;
                  }
               } else {
                  var4 = 60;
               }
            } else {
               var4 = 40;
            }
         } else {
            var4 = 20;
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
      byte var2 = 5;
      if (var1 <= 0) {
         var2 = 0;
      } else if (var1 <= 20) {
         var2 = 1;
      } else if (var1 <= 40) {
         var2 = 2;
      } else if (var1 <= 60) {
         var2 = 3;
      } else if (var1 <= 80) {
         var2 = 4;
      }

      return var2;
   }
}
