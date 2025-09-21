package org.jaudiotagger.audio;

public enum SupportedFileFormat {
   AIF,
   FLAC,
   M4A,
   M4B,
   M4P,
   MP3,
   MP4,
   OGG,
   RA,
   RM,
   WAV,
   WMA;

   private static final SupportedFileFormat[] $VALUES;
   private String filesuffix;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      SupportedFileFormat var6 = new SupportedFileFormat("ogg");
      OGG = var6;
      SupportedFileFormat var0 = new SupportedFileFormat("mp3");
      MP3 = var0;
      SupportedFileFormat var3 = new SupportedFileFormat("flac");
      FLAC = var3;
      SupportedFileFormat var9 = new SupportedFileFormat("mp4");
      MP4 = var9;
      SupportedFileFormat var4 = new SupportedFileFormat("m4a");
      M4A = var4;
      SupportedFileFormat var5 = new SupportedFileFormat("m4p");
      M4P = var5;
      SupportedFileFormat var8 = new SupportedFileFormat("wma");
      WMA = var8;
      SupportedFileFormat var10 = new SupportedFileFormat("wav");
      WAV = var10;
      SupportedFileFormat var2 = new SupportedFileFormat("ra");
      RA = var2;
      SupportedFileFormat var1 = new SupportedFileFormat("rm");
      RM = var1;
      SupportedFileFormat var7 = new SupportedFileFormat("m4b");
      M4B = var7;
      SupportedFileFormat var11 = new SupportedFileFormat("aif");
      AIF = var11;
      $VALUES = new SupportedFileFormat[]{var6, var0, var3, var9, var4, var5, var8, var10, var2, var1, var7, var11};
   }

   private SupportedFileFormat(String var3) {
      this.filesuffix = var3;
   }

   public String getFilesuffix() {
      return this.filesuffix;
   }
}
