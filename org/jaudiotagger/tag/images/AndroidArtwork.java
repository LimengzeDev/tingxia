package org.jaudiotagger.tag.images;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;
import org.jaudiotagger.tag.reference.PictureTypes;

public class AndroidArtwork implements Artwork {
   private byte[] binaryData;
   private String description;
   private int height;
   private String imageUrl;
   private boolean isLinked;
   private String mimeType = "";
   private int pictureType;
   private int width;

   public AndroidArtwork() {
      this.description = "";
      this.isLinked = false;
      this.imageUrl = "";
      this.pictureType = -1;
   }

   public static AndroidArtwork createArtworkFromFile(File var0) throws IOException {
      AndroidArtwork var1 = new AndroidArtwork();
      var1.setFromFile(var0);
      return var1;
   }

   public static AndroidArtwork createArtworkFromMetadataBlockDataPicture(MetadataBlockDataPicture var0) {
      AndroidArtwork var1 = new AndroidArtwork();
      var1.setFromMetadataBlockDataPicture(var0);
      return var1;
   }

   public static AndroidArtwork createLinkedArtworkFromURL(String var0) throws IOException {
      AndroidArtwork var1 = new AndroidArtwork();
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
      throw new UnsupportedOperationException();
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
      RandomAccessFile var3 = new RandomAccessFile(var1, "r");
      byte[] var2 = new byte[(int)var3.length()];
      var3.read(var2);
      var3.close();
      this.setBinaryData(var2);
      this.setMimeType(ImageFormats.getMimeTypeForBinarySignature(var2));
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
      throw new UnsupportedOperationException();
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
