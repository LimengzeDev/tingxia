package com.airbnb.lottie.network;

public enum FileExtension {
   JSON,
   ZIP;

   private static final FileExtension[] $VALUES;
   public final String extension;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      FileExtension var1 = new FileExtension(".json");
      JSON = var1;
      FileExtension var0 = new FileExtension(".zip");
      ZIP = var0;
      $VALUES = new FileExtension[]{var1, var0};
   }

   private FileExtension(String var3) {
      this.extension = var3;
   }

   public String tempExtension() {
      StringBuilder var1 = new StringBuilder();
      var1.append(".temp");
      var1.append(this.extension);
      return var1.toString();
   }

   @Override
   public String toString() {
      return this.extension;
   }
}
