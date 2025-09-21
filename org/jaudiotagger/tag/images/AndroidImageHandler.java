package org.jaudiotagger.tag.images;

import java.awt.image.BufferedImage;
import java.io.IOException;

public class AndroidImageHandler implements ImageHandler {
   private static AndroidImageHandler instance;

   private AndroidImageHandler() {
   }

   public static AndroidImageHandler getInstanceOf() {
      if (instance == null) {
         instance = new AndroidImageHandler();
      }

      return instance;
   }

   @Override
   public boolean isMimeTypeWritable(String var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void makeSmaller(Artwork var1, int var2) throws IOException {
      throw new UnsupportedOperationException();
   }

   @Override
   public void reduceQuality(Artwork var1, int var2) throws IOException {
      throw new UnsupportedOperationException();
   }

   @Override
   public void showReadFormats() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void showWriteFormats() {
      throw new UnsupportedOperationException();
   }

   @Override
   public byte[] writeImage(BufferedImage var1, String var2) throws IOException {
      throw new UnsupportedOperationException();
   }

   @Override
   public byte[] writeImageAsPng(BufferedImage var1) throws IOException {
      throw new UnsupportedOperationException();
   }
}
