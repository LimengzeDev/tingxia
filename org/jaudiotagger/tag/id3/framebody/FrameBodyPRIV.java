package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

public class FrameBodyPRIV extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyPRIV() {
      this.setObjectValue("Owner", "");
      this.setObjectValue("Data", new byte[0]);
   }

   public FrameBodyPRIV(String var1, byte[] var2) {
      this.setObjectValue("Owner", var1);
      this.setObjectValue("Data", var2);
   }

   public FrameBodyPRIV(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyPRIV(FrameBodyPRIV var1) {
      super(var1);
   }

   public byte[] getData() {
      return (byte[])this.getObjectValue("Data");
   }

   @Override
   public String getIdentifier() {
      return "PRIV";
   }

   public String getOwner() {
      return (String)this.getObjectValue("Owner");
   }

   public void setData(byte[] var1) {
      this.setObjectValue("Data", var1);
   }

   public void setOwner(String var1) {
      this.setObjectValue("Owner", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringNullTerminated("Owner", this));
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
