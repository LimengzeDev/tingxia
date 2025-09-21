package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractString;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

public class FrameBodyPIC extends AbstractID3v2FrameBody implements ID3v22FrameBody {
   public static final String IMAGE_IS_URL = "-->";

   public FrameBodyPIC() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
   }

   public FrameBodyPIC(byte var1, String var2, byte var3, String var4, byte[] var5) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("ImageType", var2);
      this.setPictureType(var3);
      this.setDescription(var4);
      this.setImageData(var5);
   }

   public FrameBodyPIC(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyPIC(FrameBodyAPIC var1) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1.getTextEncoding()));
      this.setObjectValue("ImageType", ImageFormats.getFormatForMimeType((String)var1.getObjectValue("MIMEType")));
      this.setObjectValue("PictureData", var1.getObjectValue("PictureData"));
      this.setDescription(var1.getDescription());
      this.setImageData(var1.getImageData());
   }

   public FrameBodyPIC(FrameBodyPIC var1) {
      super(var1);
   }

   public String getDescription() {
      return (String)this.getObjectValue("Description");
   }

   public String getFormatType() {
      return (String)this.getObjectValue("ImageType");
   }

   @Override
   public String getIdentifier() {
      return "PIC";
   }

   public byte[] getImageData() {
      return (byte[])this.getObjectValue("PictureData");
   }

   public String getImageUrl() {
      return this.isImageUrl()
         ? Utils.getString((byte[])this.getObjectValue("PictureData"), 0, ((byte[])this.getObjectValue("PictureData")).length, "ISO-8859-1")
         : "";
   }

   public String getMimeType() {
      return (String)this.getObjectValue("MIMEType");
   }

   public int getPictureType() {
      return ((Long)this.getObjectValue("PictureType")).intValue();
   }

   public boolean isImageUrl() {
      boolean var1;
      if (this.getFormatType() != null && this.getFormatType().equals("-->")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setDescription(String var1) {
      this.setObjectValue("Description", var1);
   }

   public void setImageData(byte[] var1) {
      this.setObjectValue("PictureData", var1);
   }

   public void setPictureType(byte var1) {
      this.setObjectValue("PictureType", Byte.valueOf(var1));
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new StringFixedLength("ImageType", this, 3));
      this.objectList.add(new NumberHashMap("PictureType", this, 1));
      this.objectList.add(new StringNullTerminated("Description", this));
      this.objectList.add(new ByteArraySizeTerminated("PictureData", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      if (!((AbstractString)this.getObject("Description")).canBeEncoded()) {
         this.setTextEncoding((byte)1);
      }

      super.write(var1);
   }
}
