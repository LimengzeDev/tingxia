package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

public class FrameBodyGRID extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyGRID() {
   }

   public FrameBodyGRID(String var1, byte var2, byte[] var3) {
      this.setObjectValue("Owner", var1);
      this.setObjectValue("GroupSymbol", Byte.valueOf(var2));
      this.setObjectValue("GroupData", var3);
   }

   public FrameBodyGRID(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyGRID(FrameBodyGRID var1) {
      super(var1);
   }

   public byte getGroupSymbol() {
      return this.getObjectValue("GroupSymbol") != null ? ((Long)this.getObjectValue("GroupSymbol")).byteValue() : 0;
   }

   @Override
   public String getIdentifier() {
      return "GRID";
   }

   public String getOwner() {
      return (String)this.getObjectValue("Owner");
   }

   public void setGroupSymbol(byte var1) {
      this.setObjectValue("GroupSymbol", Byte.valueOf(var1));
   }

   public void setOwner(String var1) {
      this.setObjectValue("Owner", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringNullTerminated("Owner", this));
      this.objectList.add(new NumberFixedLength("GroupSymbol", this, 1));
      this.objectList.add(new ByteArraySizeTerminated("GroupData", this));
   }
}
