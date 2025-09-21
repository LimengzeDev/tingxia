package org.jaudiotagger.tag.mp4;

public enum Mp4TagFieldSubType {
   ARTWORK,
   BYTE,
   DISC_NO,
   GENRE,
   NUMBER,
   REVERSE_DNS,
   TEXT,
   TRACK_NO,
   UNKNOWN;
   private static final Mp4TagFieldSubType[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Mp4TagFieldSubType var2 = new Mp4TagFieldSubType();
      TEXT = var2;
      Mp4TagFieldSubType var5 = new Mp4TagFieldSubType();
      BYTE = var5;
      Mp4TagFieldSubType var0 = new Mp4TagFieldSubType();
      NUMBER = var0;
      Mp4TagFieldSubType var7 = new Mp4TagFieldSubType();
      REVERSE_DNS = var7;
      Mp4TagFieldSubType var3 = new Mp4TagFieldSubType();
      GENRE = var3;
      Mp4TagFieldSubType var4 = new Mp4TagFieldSubType();
      DISC_NO = var4;
      Mp4TagFieldSubType var6 = new Mp4TagFieldSubType();
      TRACK_NO = var6;
      Mp4TagFieldSubType var8 = new Mp4TagFieldSubType();
      ARTWORK = var8;
      Mp4TagFieldSubType var1 = new Mp4TagFieldSubType();
      UNKNOWN = var1;
      $VALUES = new Mp4TagFieldSubType[]{var2, var5, var0, var7, var3, var4, var6, var8, var1};
   }
}
