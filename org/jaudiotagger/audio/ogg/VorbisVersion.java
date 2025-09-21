package org.jaudiotagger.audio.ogg;

public enum VorbisVersion {
   VERSION_ONE;

   private static final VorbisVersion[] $VALUES;
   private String displayName;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      VorbisVersion var0 = new VorbisVersion("Ogg Vorbis v1");
      VERSION_ONE = var0;
      $VALUES = new VorbisVersion[]{var0};
   }

   private VorbisVersion(String var3) {
      this.displayName = var3;
   }

   @Override
   public String toString() {
      return this.displayName;
   }
}
