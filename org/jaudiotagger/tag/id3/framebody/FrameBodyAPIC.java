package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.datatype.AbstractString;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringNullTerminated;
import org.jaudiotagger.tag.datatype.TextEncodedStringNullTerminated;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

public class FrameBodyAPIC extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public static final String IMAGE_IS_URL = "-->";

   public FrameBodyAPIC() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
   }

   public FrameBodyAPIC(byte var1, String var2, byte var3, String var4, byte[] var5) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setMimeType(var2);
      this.setPictureType(var3);
      this.setDescription(var4);
      this.setImageData(var5);
   }

   public FrameBodyAPIC(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyAPIC(FrameBodyAPIC var1) {
      super(var1);
   }

   public FrameBodyAPIC(FrameBodyPIC var1) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1.getTextEncoding()));
      this.setObjectValue("MIMEType", ImageFormats.getMimeTypeForFormat((String)var1.getObjectValue("ImageType")));
      this.setObjectValue("PictureType", var1.getObjectValue("PictureType"));
      this.setObjectValue("Description", var1.getDescription());
      this.setObjectValue("PictureData", var1.getObjectValue("PictureData"));
   }

   public String getDescription() {
      return (String)this.getObjectValue("Description");
   }

   @Override
   public String getIdentifier() {
      return "APIC";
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

   @Override
   public String getUserFriendlyValue() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getMimeType());
      var1.append(":");
      var1.append(this.getDescription());
      var1.append(":");
      var1.append(this.getImageData().length);
      return var1.toString();
   }

   public boolean isImageUrl() {
      boolean var1;
      if (this.getMimeType() != null && this.getMimeType().equals("-->")) {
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

   public void setMimeType(String var1) {
      this.setObjectValue("MIMEType", var1);
   }

   public void setPictureType(byte var1) {
      this.setObjectValue("PictureType", Byte.valueOf(var1));
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new StringNullTerminated("MIMEType", this));
      this.objectList.add(new NumberHashMap("PictureType", this, 1));
      this.objectList.add(new TextEncodedStringNullTerminated("Description", this));
      this.objectList.add(new ByteArraySizeTerminated("PictureData", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      if (TagOptionSingleton.getInstance().isAPICDescriptionITunesCompatible()) {
         this.setTextEncoding((byte)0);
         if (!((AbstractString)this.getObject("Description")).canBeEncoded()) {
            this.setDescription("");
         }
      } else if (!((AbstractString)this.getObject("Description")).canBeEncoded()) {
         this.setTextEncoding((byte)1);
      }

      super.write(var1);
   }
}
