package org.jaudiotagger.tag.id3.valuepair;

public enum ID3V2ExtendedGenreTypes {
   CR,
   RX;

   private static final ID3V2ExtendedGenreTypes[] $VALUES;
   private String description;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ID3V2ExtendedGenreTypes var1 = new ID3V2ExtendedGenreTypes("Remix");
      RX = var1;
      ID3V2ExtendedGenreTypes var0 = new ID3V2ExtendedGenreTypes("Cover");
      CR = var0;
      $VALUES = new ID3V2ExtendedGenreTypes[]{var1, var0};
   }

   private ID3V2ExtendedGenreTypes(String var3) {
      this.description = var3;
   }

   public String getDescription() {
      return this.description;
   }
}
