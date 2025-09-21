package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;

public class FrameBodyMCDI extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyMCDI() {
      this.setObjectValue("Data", new byte[0]);
   }

   public FrameBodyMCDI(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyMCDI(FrameBodyMCDI var1) {
      super(var1);
   }

   public FrameBodyMCDI(byte[] var1) {
      this.setObjectValue("Data", var1);
   }

   @Override
   public String getIdentifier() {
      return "MCDI";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
