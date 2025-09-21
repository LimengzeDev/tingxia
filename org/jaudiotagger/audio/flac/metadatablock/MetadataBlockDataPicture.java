package org.jaudiotagger.audio.flac.metadatablock;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.reference.PictureTypes;

public class MetadataBlockDataPicture implements MetadataBlockData, TagField {
   public static final String IMAGE_IS_URL = "-->";
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.flac.MetadataBlockDataPicture");
   private int colourDepth;
   private String description;
   private int height;
   private byte[] imageData;
   private int indexedColouredCount;
   private String mimeType = "";
   private int pictureType;
   private int width;

   public MetadataBlockDataPicture(ByteBuffer var1) throws IOException, InvalidFrameException {
      this.initFromByteBuffer(var1);
   }

   public MetadataBlockDataPicture(MetadataBlockHeader var1, RandomAccessFile var2) throws IOException, InvalidFrameException {
      ByteBuffer var4 = ByteBuffer.allocate(var1.getDataLength());
      int var3 = var2.getChannel().read(var4);
      if (var3 >= var1.getDataLength()) {
         ((Buffer)var4).rewind();
         this.initFromByteBuffer(var4);
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Unable to read required number of databytes read:");
         var5.append(var3);
         var5.append(":required:");
         var5.append(var1.getDataLength());
         throw new IOException(var5.toString());
      }
   }

   public MetadataBlockDataPicture(byte[] var1, int var2, String var3, String var4, int var5, int var6, int var7, int var8) {
      this.pictureType = var2;
      if (var3 != null) {
         this.mimeType = var3;
      }

      this.description = var4;
      this.width = var5;
      this.height = var6;
      this.colourDepth = var7;
      this.indexedColouredCount = var8;
      this.imageData = var1;
   }

   private String getString(ByteBuffer var1, int var2, String var3) throws IOException {
      byte[] var4 = new byte[var2];
      var1.get(var4);
      return new String(var4, var3);
   }

   private void initFromByteBuffer(ByteBuffer var1) throws IOException, InvalidFrameException {
      int var2 = var1.getInt();
      this.pictureType = var2;
      if (var2 < PictureTypes.getInstanceOf().getSize()) {
         this.mimeType = this.getString(var1, var1.getInt(), "ISO-8859-1");
         this.description = this.getString(var1, var1.getInt(), "UTF-8");
         this.width = var1.getInt();
         this.height = var1.getInt();
         this.colourDepth = var1.getInt();
         this.indexedColouredCount = var1.getInt();
         byte[] var3 = new byte[var1.getInt()];
         this.imageData = var3;
         var1.get(var3);
         Logger var6 = logger;
         StringBuilder var5 = new StringBuilder();
         var5.append("Read image:");
         var5.append(this.toString());
         var6.config(var5.toString());
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("PictureType was:");
         var4.append(this.pictureType);
         var4.append("but the maximum allowed is ");
         var4.append(PictureTypes.getInstanceOf().getSize() - 1);
         throw new InvalidFrameException(var4.toString());
      }
   }

   @Override
   public void copyContent(TagField var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public byte[] getBytes() {
      try {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         var1.write(Utils.getSizeBEInt32(this.pictureType));
         var1.write(Utils.getSizeBEInt32(this.mimeType.length()));
         var1.write(this.mimeType.getBytes("ISO-8859-1"));
         var1.write(Utils.getSizeBEInt32(this.description.length()));
         var1.write(this.description.getBytes("UTF-8"));
         var1.write(Utils.getSizeBEInt32(this.width));
         var1.write(Utils.getSizeBEInt32(this.height));
         var1.write(Utils.getSizeBEInt32(this.colourDepth));
         var1.write(Utils.getSizeBEInt32(this.indexedColouredCount));
         var1.write(Utils.getSizeBEInt32(this.imageData.length));
         var1.write(this.imageData);
         return var1.toByteArray();
      } catch (IOException var2) {
         throw new RuntimeException(var2.getMessage());
      }
   }

   public int getColourDepth() {
      return this.colourDepth;
   }

   public String getDescription() {
      return this.description;
   }

   public int getHeight() {
      return this.height;
   }

   @Override
   public String getId() {
      return FieldKey.COVER_ART.name();
   }

   public byte[] getImageData() {
      return this.imageData;
   }

   public String getImageUrl() {
      return this.isImageUrl() ? Utils.getString(this.getImageData(), 0, this.getImageData().length, "ISO-8859-1") : "";
   }

   public int getIndexedColourCount() {
      return this.indexedColouredCount;
   }

   @Override
   public int getLength() {
      return this.getBytes().length;
   }

   public String getMimeType() {
      return this.mimeType;
   }

   public int getPictureType() {
      return this.pictureType;
   }

   @Override
   public byte[] getRawContent() throws UnsupportedEncodingException {
      return this.getBytes();
   }

   public int getWidth() {
      return this.width;
   }

   @Override
   public void isBinary(boolean var1) {
   }

   @Override
   public boolean isBinary() {
      return true;
   }

   @Override
   public boolean isCommon() {
      return true;
   }

   @Override
   public boolean isEmpty() {
      return false;
   }

   public boolean isImageUrl() {
      return this.getMimeType().equals("-->");
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(PictureTypes.getInstanceOf().getValueForId(this.pictureType));
      var1.append(":");
      var1.append(this.mimeType);
      var1.append(":");
      var1.append(this.description);
      var1.append(":");
      var1.append("width:");
      var1.append(this.width);
      var1.append(":height:");
      var1.append(this.height);
      var1.append(":colourdepth:");
      var1.append(this.colourDepth);
      var1.append(":indexedColourCount:");
      var1.append(this.indexedColouredCount);
      var1.append(":image size in bytes:");
      var1.append(this.imageData.length);
      return var1.toString();
   }
}
