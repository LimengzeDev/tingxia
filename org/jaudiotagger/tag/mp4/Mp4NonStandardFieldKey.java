package org.jaudiotagger.tag.mp4;

import org.jaudiotagger.tag.reference.Tagger;

public enum Mp4NonStandardFieldKey {
   AAPR,
   ADCP,
   ALFN,
   AMIM,
   APTY;

   private static final Mp4NonStandardFieldKey[] $VALUES;
   private String description;
   private String fieldName;
   private Tagger tagger;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Mp4NonStandardFieldKey var0 = new Mp4NonStandardFieldKey("AApr", "MM3 Album Art Attributes", Tagger.MEDIA_MONKEY);
      AAPR = var0;
      Mp4NonStandardFieldKey var1 = new Mp4NonStandardFieldKey("Alfn", "MM3 Album Art Unknown", Tagger.MEDIA_MONKEY);
      ALFN = var1;
      Mp4NonStandardFieldKey var2 = new Mp4NonStandardFieldKey("AMIM", "MM3 Album Art MimeType", Tagger.MEDIA_MONKEY);
      AMIM = var2;
      Mp4NonStandardFieldKey var3 = new Mp4NonStandardFieldKey("Adcp", "MM3 Album Art Description", Tagger.MEDIA_MONKEY);
      ADCP = var3;
      Mp4NonStandardFieldKey var4 = new Mp4NonStandardFieldKey("Apty", "MM3 Album Art ID3 Picture Type", Tagger.MEDIA_MONKEY);
      APTY = var4;
      $VALUES = new Mp4NonStandardFieldKey[]{var0, var1, var2, var3, var4};
   }

   private Mp4NonStandardFieldKey(String var3, String var4, Tagger var5) {
      this.fieldName = var3;
      this.description = var4;
      this.tagger = var5;
   }

   public Tagger geTagger() {
      return this.tagger;
   }

   public String getDescription() {
      return this.description;
   }

   public String getFieldName() {
      return this.fieldName;
   }
}
