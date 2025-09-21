package org.jaudiotagger.audio.mp4;

public enum EncoderType {
   AAC,
   APPLE_LOSSLESS,
   DRM_AAC;

   private static final EncoderType[] $VALUES;
   private String description;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      EncoderType var0 = new EncoderType("AAC");
      AAC = var0;
      EncoderType var2 = new EncoderType("DRM AAC");
      DRM_AAC = var2;
      EncoderType var1 = new EncoderType("Apple Lossless");
      APPLE_LOSSLESS = var1;
      $VALUES = new EncoderType[]{var0, var2, var1};
   }

   private EncoderType(String var3) {
      this.description = var3;
   }

   public String getDescription() {
      return this.description;
   }
}
