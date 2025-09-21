package org.jaudiotagger.tag.lyrics3;

import org.jaudiotagger.tag.datatype.AbstractStringStringValuePair;

public class Lyrics3v2Fields extends AbstractStringStringValuePair {
   public static final String CRLF;
   public static final String FIELD_V2_ADDITIONAL_MULTI_LINE_TEXT = "INF";
   public static final String FIELD_V2_ALBUM = "EAL";
   public static final String FIELD_V2_ARTIST = "EAR";
   public static final String FIELD_V2_AUTHOR = "AUT";
   public static final String FIELD_V2_IMAGE = "IMG";
   public static final String FIELD_V2_INDICATIONS = "IND";
   public static final String FIELD_V2_LYRICS_MULTI_LINE_TEXT = "LYR";
   public static final String FIELD_V2_TRACK = "ETT";
   private static final byte[] crlfByte;
   private static Lyrics3v2Fields lyrics3Fields;

   static {
      byte[] var0 = new byte[]{13, 10};
      crlfByte = var0;
      CRLF = new String(var0);
   }

   private Lyrics3v2Fields() {
      this.idToValue.put("IND", "Indications field");
      this.idToValue.put("LYR", "Lyrics multi line text");
      this.idToValue.put("INF", "Additional information multi line text");
      this.idToValue.put("AUT", "Lyrics/Music Author name");
      this.idToValue.put("EAL", "Extended Album name");
      this.idToValue.put("EAR", "Extended Artist name");
      this.idToValue.put("ETT", "Extended Track Title");
      this.idToValue.put("IMG", "Link to an image files");
      this.createMaps();
   }

   public static Lyrics3v2Fields getInstanceOf() {
      if (lyrics3Fields == null) {
         lyrics3Fields = new Lyrics3v2Fields();
      }

      return lyrics3Fields;
   }

   public static boolean isLyrics3v2FieldIdentifier(String var0) {
      int var1 = var0.length();
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 >= 3) {
         var2 = var3;
         if (getInstanceOf().getIdToValueMap().containsKey(var0.substring(0, 3))) {
            var2 = true;
         }
      }

      return var2;
   }
}
