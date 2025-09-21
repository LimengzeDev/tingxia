package org.jaudiotagger.tag.id3.reference;

import org.jaudiotagger.tag.reference.Tagger;

public abstract class ID3Rating {
   public static ID3Rating getInstance(Tagger var0) {
      int var1 = <unrepresentable>.$SwitchMap$org$jaudiotagger$tag$reference$Tagger[var0.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            return var1 != 3 ? MediaPlayerRating.getInstance() : MediaPlayerRating.getInstance();
         } else {
            return MediaMonkeyPlayerRating.getInstance();
         }
      } else {
         return ITunesRating.getInstance();
      }
   }

   public abstract int convertRatingFromFiveStarScale(int var1);

   public abstract int convertRatingToFiveStarScale(int var1);
}
