package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractString;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringNullTerminated;
import org.jaudiotagger.tag.datatype.TextEncodedStringNullTerminated;

public class FrameBodyGEOB extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyGEOB() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("MIMEType", "");
      this.setObjectValue("Filename", "");
      this.setObjectValue("Description", "");
      this.setObjectValue("Data", new byte[0]);
   }

   public FrameBodyGEOB(byte var1, String var2, String var3, String var4, byte[] var5) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("MIMEType", var2);
      this.setObjectValue("Filename", var3);
      this.setObjectValue("Description", var4);
      this.setObjectValue("Data", var5);
   }

   public FrameBodyGEOB(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyGEOB(FrameBodyGEOB var1) {
      super(var1);
   }

   public String getDescription() {
      return (String)this.getObjectValue("Description");
   }

   @Override
   public String getIdentifier() {
      return "GEOB";
   }

   public void setDescription(String var1) {
      this.setObjectValue("Description", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new StringNullTerminated("MIMEType", this));
      this.objectList.add(new TextEncodedStringNullTerminated("Filename", this));
      this.objectList.add(new TextEncodedStringNullTerminated("Description", this));
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      if (!((AbstractString)this.getObject("Filename")).canBeEncoded()) {
         this.setTextEncoding((byte)1);
      }

      if (!((AbstractString)this.getObject("Description")).canBeEncoded()) {
         this.setTextEncoding((byte)1);
      }

      super.write(var1);
   }
}
