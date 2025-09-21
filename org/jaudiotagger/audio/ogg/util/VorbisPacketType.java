package org.jaudiotagger.audio.ogg.util;

public enum VorbisPacketType {
   AUDIO,
   COMMENT_HEADER,
   IDENTIFICATION_HEADER,
   SETUP_HEADER;

   private static final VorbisPacketType[] $VALUES;
   int type;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      VorbisPacketType var0 = new VorbisPacketType(0);
      AUDIO = var0;
      VorbisPacketType var2 = new VorbisPacketType(1);
      IDENTIFICATION_HEADER = var2;
      VorbisPacketType var1 = new VorbisPacketType(3);
      COMMENT_HEADER = var1;
      VorbisPacketType var3 = new VorbisPacketType(5);
      SETUP_HEADER = var3;
      $VALUES = new VorbisPacketType[]{var0, var2, var1, var3};
   }

   private VorbisPacketType(int var3) {
      this.type = var3;
   }

   public int getType() {
      return this.type;
   }
}
