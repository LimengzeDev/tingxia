package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;
import org.jaudiotagger.tag.reference.GenreTypes;

public class Mp4GenreField extends Mp4TagTextNumberField {
   public Mp4GenreField(String var1) {
      super(Mp4FieldKey.GENRE.getFieldName(), var1);

      try {
         short var2 = Short.parseShort(var1);
         if (var2 <= GenreTypes.getMaxStandardGenreId()) {
            ArrayList var6 = new ArrayList();
            this.numbers = var6;
            this.numbers.add((short)(var2 + 1));
         } else {
            ArrayList var3 = new ArrayList();
            this.numbers = var3;
            this.numbers.add((short)1);
         }
      } catch (NumberFormatException var4) {
         Integer var5 = GenreTypes.getInstanceOf().getIdForValue(var1);
         if (var5 != null && var5 <= GenreTypes.getMaxStandardGenreId()) {
            this.numbers = new ArrayList<>();
            this.numbers.add((short)(var5 + 1));
         } else {
            this.numbers = new ArrayList<>();
            this.numbers.add((short)1);
         }
      }
   }

   public Mp4GenreField(String var1, ByteBuffer var2) throws UnsupportedEncodingException {
      super(var1, var2);
   }

   public static boolean isValidGenre(String var0) {
      label20: {
         int var1;
         short var2;
         try {
            var2 = Short.parseShort(var0);
            var1 = GenreTypes.getMaxStandardGenreId();
         } catch (NumberFormatException var4) {
            break label20;
         }

         if (var2 - 1 <= var1) {
            return true;
         }
      }

      Integer var5 = GenreTypes.getInstanceOf().getIdForValue(var0);
      return var5 != null && var5 <= GenreTypes.getMaxStandardGenreId();
   }

   @Override
   protected void build(ByteBuffer var1) throws UnsupportedEncodingException {
      Mp4BoxHeader var3 = new Mp4BoxHeader(var1);
      Mp4DataBox var4 = new Mp4DataBox(var3, var1);
      this.dataSize = var3.getDataLength();
      this.numbers = var4.getNumbers();
      if (this.numbers.size() > 0) {
         short var2 = this.numbers.get(0);
         this.content = GenreTypes.getInstanceOf().getValueForId(var2 - 1);
         if (this.content == null) {
            logger.warning(ErrorMessage.MP4_GENRE_OUT_OF_RANGE.getMsg(Integer.valueOf(var2)));
         }
      } else {
         logger.warning(ErrorMessage.MP4_NO_GENREID_FOR_GENRE.getMsg(var3.getDataLength()));
      }
   }
}
