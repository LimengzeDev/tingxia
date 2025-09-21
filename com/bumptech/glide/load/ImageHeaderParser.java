package com.bumptech.glide.load;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public interface ImageHeaderParser {
   int UNKNOWN_ORIENTATION = -1;

   int getOrientation(InputStream var1, ArrayPool var2) throws IOException;

   int getOrientation(ByteBuffer var1, ArrayPool var2) throws IOException;

   ImageHeaderParser.ImageType getType(InputStream var1) throws IOException;

   ImageHeaderParser.ImageType getType(ByteBuffer var1) throws IOException;

   public static enum ImageType {
      GIF,
      JPEG,
      PNG,
      PNG_A,
      RAW,
      UNKNOWN,
      WEBP,
      WEBP_A;

      private static final ImageHeaderParser.ImageType[] $VALUES;
      private final boolean hasAlpha;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ImageHeaderParser.ImageType var3 = new ImageHeaderParser.ImageType(true);
         GIF = var3;
         ImageHeaderParser.ImageType var7 = new ImageHeaderParser.ImageType(false);
         JPEG = var7;
         ImageHeaderParser.ImageType var5 = new ImageHeaderParser.ImageType(false);
         RAW = var5;
         ImageHeaderParser.ImageType var2 = new ImageHeaderParser.ImageType(true);
         PNG_A = var2;
         ImageHeaderParser.ImageType var6 = new ImageHeaderParser.ImageType(false);
         PNG = var6;
         ImageHeaderParser.ImageType var4 = new ImageHeaderParser.ImageType(true);
         WEBP_A = var4;
         ImageHeaderParser.ImageType var1 = new ImageHeaderParser.ImageType(false);
         WEBP = var1;
         ImageHeaderParser.ImageType var0 = new ImageHeaderParser.ImageType(false);
         UNKNOWN = var0;
         $VALUES = new ImageHeaderParser.ImageType[]{var3, var7, var5, var2, var6, var4, var1, var0};
      }

      private ImageType(boolean var3) {
         this.hasAlpha = var3;
      }

      public boolean hasAlpha() {
         return this.hasAlpha;
      }
   }
}
