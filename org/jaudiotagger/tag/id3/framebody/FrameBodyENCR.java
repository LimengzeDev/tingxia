package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

public class FrameBodyENCR extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyENCR() {
      this.setObjectValue("Owner", "");
      this.setObjectValue("MethodSymbol", Byte.valueOf((byte)0));
      this.setObjectValue("EncryptionInfo", new byte[0]);
   }

   public FrameBodyENCR(String var1, byte var2, byte[] var3) {
      this.setObjectValue("Owner", var1);
      this.setObjectValue("MethodSymbol", Byte.valueOf(var2));
      this.setObjectValue("EncryptionInfo", var3);
   }

   public FrameBodyENCR(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyENCR(FrameBodyENCR var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "ENCR";
   }

   public String getOwner() {
      return (String)this.getObjectValue("Owner");
   }

   public void setOwner(String var1) {
      this.setObjectValue("Owner", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringNullTerminated("Owner", this));
      this.objectList.add(new NumberFixedLength("MethodSymbol", this, 1));
      this.objectList.add(new ByteArraySizeTerminated("EncryptionInfo", this));
   }
}
