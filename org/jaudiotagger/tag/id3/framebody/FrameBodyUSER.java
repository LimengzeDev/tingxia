package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractString;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringHashMap;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

public class FrameBodyUSER extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyUSER() {
   }

   public FrameBodyUSER(byte var1, String var2, String var3) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Language", var2);
      this.setObjectValue("Text", var3);
   }

   public FrameBodyUSER(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyUSER(FrameBodyUSER var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "USER";
   }

   public String getLanguage() {
      return (String)this.getObjectValue("Language");
   }

   public void setOwner(String var1) {
      this.setObjectValue("Language", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new StringHashMap("Language", this, 3));
      this.objectList.add(new StringSizeTerminated("Text", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      if (!((AbstractString)this.getObject("Text")).canBeEncoded()) {
         this.setTextEncoding((byte)1);
      }

      super.write(var1);
   }
}
