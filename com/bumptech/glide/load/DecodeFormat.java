package com.bumptech.glide.load;

public enum DecodeFormat {
   PREFER_ARGB_8888,
   PREFER_RGB_565;
   private static final DecodeFormat[] $VALUES;
   public static final DecodeFormat DEFAULT;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      DecodeFormat var1 = new DecodeFormat();
      PREFER_ARGB_8888 = var1;
      DecodeFormat var0 = new DecodeFormat();
      PREFER_RGB_565 = var0;
      $VALUES = new DecodeFormat[]{var1, var0};
      DEFAULT = var1;
   }
}
