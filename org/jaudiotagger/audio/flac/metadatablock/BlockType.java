package org.jaudiotagger.audio.flac.metadatablock;

public enum BlockType {
   APPLICATION,
   CUESHEET,
   PADDING,
   PICTURE,
   SEEKTABLE,
   STREAMINFO,
   VORBIS_COMMENT;

   private static final BlockType[] $VALUES;
   private int id;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      BlockType var0 = new BlockType(0);
      STREAMINFO = var0;
      BlockType var2 = new BlockType(1);
      PADDING = var2;
      BlockType var1 = new BlockType(2);
      APPLICATION = var1;
      BlockType var5 = new BlockType(3);
      SEEKTABLE = var5;
      BlockType var4 = new BlockType(4);
      VORBIS_COMMENT = var4;
      BlockType var3 = new BlockType(5);
      CUESHEET = var3;
      BlockType var6 = new BlockType(6);
      PICTURE = var6;
      $VALUES = new BlockType[]{var0, var2, var1, var5, var4, var3, var6};
   }

   private BlockType(int var3) {
      this.id = var3;
   }

   public int getId() {
      return this.id;
   }
}
