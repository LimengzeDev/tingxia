package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringHashMap;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

public class FrameBodySYLT extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodySYLT() {
   }

   public FrameBodySYLT(int var1, String var2, int var3, int var4, String var5, byte[] var6) {
      this.setObjectValue("TextEncoding", Integer.valueOf(var1));
      this.setObjectValue("Language", var2);
      this.setObjectValue("TimeStampFormat", Integer.valueOf(var3));
      this.setObjectValue("contentType", Integer.valueOf(var4));
      this.setObjectValue("Description", var5);
      this.setObjectValue("Data", var6);
   }

   public FrameBodySYLT(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodySYLT(FrameBodySYLT var1) {
      super(var1);
   }

   public int getContentType() {
      return ((Number)this.getObjectValue("contentType")).intValue();
   }

   public String getDescription() {
      return (String)this.getObjectValue("Description");
   }

   @Override
   public String getIdentifier() {
      return "SYLT";
   }

   public String getLanguage() {
      return (String)this.getObjectValue("Language");
   }

   public byte[] getLyrics() {
      return (byte[])this.getObjectValue("Data");
   }

   public int getTimeStampFormat() {
      return ((Number)this.getObjectValue("TimeStampFormat")).intValue();
   }

   public void setLyrics(byte[] var1) {
      this.setObjectValue("Data", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new StringHashMap("Language", this, 3));
      this.objectList.add(new NumberHashMap("TimeStampFormat", this, 1));
      this.objectList.add(new NumberHashMap("contentType", this, 1));
      this.objectList.add(new StringNullTerminated("Description", this));
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
