package org.jaudiotagger.tag.id3;

public enum Id3FieldType {
   BINARY,
   TEXT,
   USER_DEFINED_TEXT;
   private static final Id3FieldType[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Id3FieldType var2 = new Id3FieldType();
      TEXT = var2;
      Id3FieldType var0 = new Id3FieldType();
      USER_DEFINED_TEXT = var0;
      Id3FieldType var1 = new Id3FieldType();
      BINARY = var1;
      $VALUES = new Id3FieldType[]{var2, var0, var1};
   }
}
