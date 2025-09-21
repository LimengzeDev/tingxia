package org.jaudiotagger.tag.images;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriter;

public class StandardImageHandler implements ImageHandler {
   private static StandardImageHandler instance;

   private StandardImageHandler() {
   }

   public static StandardImageHandler getInstanceOf() {
      if (instance == null) {
         instance = new StandardImageHandler();
      }

      return instance;
   }

   @Override
   public boolean isMimeTypeWritable(String var1) {
      return ImageIO.getImageWritersByMIMEType(var1).hasNext();
   }

   @Override
   public void makeSmaller(Artwork var1, int var2) throws IOException {
      Image var10 = (Image)var1.getImage();
      int var5 = var10.getWidth(null);
      int var6 = var10.getHeight(null);
      float var4 = (float)var2;
      float var3 = var4 / (float)var5;
      var4 /= (float)var6;
      BufferedImage var8 = new BufferedImage(var2, var2, 1);
      AffineTransform var7 = new AffineTransform();
      var7.scale((double)var3, (double)var4);
      Graphics2D var9 = var8.createGraphics();
      var9.drawImage(var10, var7, null);
      var9.dispose();
      if (var1.getMimeType() != null && this.isMimeTypeWritable(var1.getMimeType())) {
         var1.setBinaryData(this.writeImage(var8, var1.getMimeType()));
      } else {
         var1.setBinaryData(this.writeImageAsPng(var8));
      }
   }

   @Override
   public void reduceQuality(Artwork var1, int var2) throws IOException {
      while (var1.getBinaryData().length > var2) {
         this.makeSmaller(var1, ((Image)var1.getImage()).getWidth(null) / 2);
      }
   }

   @Override
   public void showReadFormats() {
      for (String var4 : ImageIO.getReaderMIMETypes()) {
         PrintStream var6 = System.out;
         StringBuilder var5 = new StringBuilder();
         var5.append("r");
         var5.append(var4);
         var6.println(var5.toString());
      }
   }

   @Override
   public void showWriteFormats() {
      for (String var4 : ImageIO.getWriterMIMETypes()) {
         System.out.println(var4);
      }
   }

   @Override
   public byte[] writeImage(BufferedImage var1, String var2) throws IOException {
      Iterator var4 = ImageIO.getImageWritersByMIMEType(var2);
      if (var4.hasNext()) {
         ImageWriter var5 = (ImageWriter)var4.next();
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         var5.setOutput(ImageIO.createImageOutputStream(var3));
         var5.write(var1);
         return var3.toByteArray();
      } else {
         throw new IOException("Cannot write to this mimetype");
      }
   }

   @Override
   public byte[] writeImageAsPng(BufferedImage var1) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      ImageIO.write(var1, "image/png", var2);
      return var2.toByteArray();
   }
}
