package org.jaudiotagger.tag.images;

import java.awt.image.BufferedImage;
import java.io.IOException;

public interface ImageHandler {
   boolean isMimeTypeWritable(String var1);

   void makeSmaller(Artwork var1, int var2) throws IOException;

   void reduceQuality(Artwork var1, int var2) throws IOException;

   void showReadFormats();

   void showWriteFormats();

   byte[] writeImage(BufferedImage var1, String var2) throws IOException;

   byte[] writeImageAsPng(BufferedImage var1) throws IOException;
}
