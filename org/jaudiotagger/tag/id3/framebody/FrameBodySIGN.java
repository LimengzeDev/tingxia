package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.NumberFixedLength;

public class FrameBodySIGN extends AbstractID3v2FrameBody implements ID3v24FrameBody {
   public FrameBodySIGN() {
   }

   public FrameBodySIGN(byte var1, byte[] var2) {
      this.setObjectValue("GroupSymbol", Byte.valueOf(var1));
      this.setObjectValue("Signature", var2);
   }

   public FrameBodySIGN(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodySIGN(FrameBodySIGN var1) {
      super(var1);
   }

   public byte getGroupSymbol() {
      return this.getObjectValue("GroupSymbol") != null ? (Byte)this.getObjectValue("GroupSymbol") : 0;
   }

   @Override
   public String getIdentifier() {
      return "SIGN";
   }

   public byte[] getSignature() {
      return (byte[])this.getObjectValue("Signature");
   }

   public void setGroupSymbol(byte var1) {
      this.setObjectValue("GroupSymbol", Byte.valueOf(var1));
   }

   public void setSignature(byte[] var1) {
      this.setObjectValue("Signature", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberFixedLength("GroupSymbol", this, 1));
      this.objectList.add(new ByteArraySizeTerminated("Signature", this));
   }
}
