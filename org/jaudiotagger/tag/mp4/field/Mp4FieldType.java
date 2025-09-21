package org.jaudiotagger.tag.mp4.field;

import java.util.EnumSet;
import java.util.HashMap;

public enum Mp4FieldType {
   COVERART_BMP,
   COVERART_GIF,
   COVERART_JPEG,
   COVERART_PNG,
   DATETIME,
   DURATION,
   GENRES,
   GUID,
   HTML,
   IMPLICIT,
   INTEGER,
   ISRC,
   MI3P,
   RIAAPA,
   TEXT,
   TEXT_JAPANESE,
   TEXT_UTF16BE,
   UPC,
   URL,
   XML;

   private static final Mp4FieldType[] $VALUES;
   private static EnumSet<Mp4FieldType> coverArtTypes;
   private static final HashMap<Integer, Mp4FieldType> fileClassIdFiedTypeMap = new HashMap<>(values().length);
   private int fileClassId;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Mp4FieldType var9 = new Mp4FieldType(0);
      IMPLICIT = var9;
      Mp4FieldType var10 = new Mp4FieldType(1);
      TEXT = var10;
      Mp4FieldType var6 = new Mp4FieldType(2);
      TEXT_UTF16BE = var6;
      Mp4FieldType var14 = new Mp4FieldType(3);
      TEXT_JAPANESE = var14;
      Mp4FieldType var11 = new Mp4FieldType(6);
      HTML = var11;
      Mp4FieldType var4 = new Mp4FieldType(7);
      XML = var4;
      Mp4FieldType var15 = new Mp4FieldType(8);
      GUID = var15;
      Mp4FieldType var19 = new Mp4FieldType(9);
      ISRC = var19;
      Mp4FieldType var17 = new Mp4FieldType(10);
      MI3P = var17;
      Mp4FieldType var12 = new Mp4FieldType(12);
      COVERART_GIF = var12;
      Mp4FieldType var3 = new Mp4FieldType(13);
      COVERART_JPEG = var3;
      Mp4FieldType var2 = new Mp4FieldType(14);
      COVERART_PNG = var2;
      Mp4FieldType var8 = new Mp4FieldType(15);
      URL = var8;
      Mp4FieldType var7 = new Mp4FieldType(16);
      DURATION = var7;
      Mp4FieldType var18 = new Mp4FieldType(17);
      DATETIME = var18;
      Mp4FieldType var13 = new Mp4FieldType(18);
      GENRES = var13;
      Mp4FieldType var21 = new Mp4FieldType(21);
      INTEGER = var21;
      Mp4FieldType var5 = new Mp4FieldType(24);
      RIAAPA = var5;
      Mp4FieldType var20 = new Mp4FieldType(25);
      UPC = var20;
      Mp4FieldType var16 = new Mp4FieldType(27);
      COVERART_BMP = var16;
      $VALUES = new Mp4FieldType[]{
         var9, var10, var6, var14, var11, var4, var15, var19, var17, var12, var3, var2, var8, var7, var18, var13, var21, var5, var20, var16
      };

      for (Mp4FieldType var23 : values()) {
         fileClassIdFiedTypeMap.put(var23.fileClassId, var23);
      }

      coverArtTypes = EnumSet.of(COVERART_GIF, COVERART_JPEG, COVERART_PNG, COVERART_BMP);
   }

   private Mp4FieldType(int var3) {
      this.fileClassId = var3;
   }

   public static Mp4FieldType getFieldType(int var0) {
      return fileClassIdFiedTypeMap.get(var0);
   }

   public static boolean isCoverArtType(Mp4FieldType var0) {
      return coverArtTypes.contains(var0);
   }

   public int getFileClassId() {
      return this.fileClassId;
   }
}
