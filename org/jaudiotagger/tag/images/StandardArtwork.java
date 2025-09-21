package org.jaudiotagger.tag.images;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import javax.imageio.ImageIO;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;
import org.jaudiotagger.tag.reference.PictureTypes;

public class StandardArtwork implements Artwork {
   private byte[] binaryData;
   private String description;
   private int height;
   private String imageUrl;
   private boolean isLinked;
   private String mimeType = "";
   private int pictureType;
   private int width;

   public StandardArtwork() {
      this.description = "";
      this.isLinked = false;
      this.imageUrl = "";
      this.pictureType = -1;
   }

   public static StandardArtwork createArtworkFromFile(File var0) throws IOException {
      StandardArtwork var1 = new StandardArtwork();
      var1.setFromFile(var0);
      return var1;
   }

   public static StandardArtwork createArtworkFromMetadataBlockDataPicture(MetadataBlockDataPicture var0) {
      StandardArtwork var1 = new StandardArtwork();
      var1.setFromMetadataBlockDataPicture(var0);
      return var1;
   }

   public static StandardArtwork createLinkedArtworkFromURL(String var0) throws IOException {
      StandardArtwork var1 = new StandardArtwork();
      var1.setLinkedFromURL(var0);
      return var1;
   }

   @Override
   public byte[] getBinaryData() {
      return this.binaryData;
   }

   @Override
   public String getDescription() {
      return this.description;
   }

   @Override
   public int getHeight() {
      return this.height;
   }

   @Override
   public Object getImage() throws IOException {
      return ImageIO.read(ImageIO.createImageInputStream(new ByteArrayInputStream(this.getBinaryData())));
   }

   @Override
   public String getImageUrl() {
      return this.imageUrl;
   }

   @Override
   public String getMimeType() {
      return this.mimeType;
   }

   @Override
   public int getPictureType() {
      return this.pictureType;
   }

   @Override
   public int getWidth() {
      return this.width;
   }

   @Override
   public boolean isLinked() {
      return this.isLinked;
   }

   @Override
   public void setBinaryData(byte[] var1) {
      this.binaryData = var1;
   }

   @Override
   public void setDescription(String var1) {
      this.description = var1;
   }

   @Override
   public void setFromFile(File var1) throws IOException {
      RandomAccessFile var2 = new RandomAccessFile(var1, "r");
      byte[] var3 = new byte[(int)var2.length()];
      var2.read(var3);
      var2.close();
      this.setBinaryData(var3);
      this.setMimeType(ImageFormats.getMimeTypeForBinarySignature(var3));
      this.setDescription("");
      this.setPictureType(PictureTypes.DEFAULT_ID);
   }

   @Override
   public void setFromMetadataBlockDataPicture(MetadataBlockDataPicture var1) {
      this.setMimeType(var1.getMimeType());
      this.setDescription(var1.getDescription());
      this.setPictureType(var1.getPictureType());
      if (var1.isImageUrl()) {
         this.setLinked(var1.isImageUrl());
         this.setImageUrl(var1.getImageUrl());
      } else {
         this.setBinaryData(var1.getImageData());
      }

      this.setWidth(var1.getWidth());
      this.setHeight(var1.getHeight());
   }

   @Override
   public void setHeight(int var1) {
      this.height = var1;
   }

   @Override
   public boolean setImageFromData() {
      try {
         BufferedImage var1 = (BufferedImage)this.getImage();
         this.setWidth(var1.getWidth());
         this.setHeight(var1.getHeight());
         return true;
      } catch (IOException var2) {
         return false;
      }
   }

   @Override
   public void setImageUrl(String var1) {
      this.imageUrl = var1;
   }

   @Override
   public void setLinked(boolean var1) {
      this.isLinked = var1;
   }

   public void setLinkedFromURL(String var1) throws IOException {
      this.setLinked(true);
      this.setImageUrl(var1);
   }

   @Override
   public void setMimeType(String var1) {
      this.mimeType = var1;
   }

   @Override
   public void setPictureType(int var1) {
      this.pictureType = var1;
   }

   @Override
   public void setWidth(int var1) {
      this.width = var1;
   }
}
