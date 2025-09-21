package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.NumberVariableLength;

public class FrameBodyPOSS extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyPOSS() {
   }

   public FrameBodyPOSS(byte var1, long var2) {
      this.setObjectValue("TimeStampFormat", Byte.valueOf(var1));
      this.setObjectValue("Position", Long.valueOf(var2));
   }

   public FrameBodyPOSS(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyPOSS(FrameBodyPOSS var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "POSS";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TimeStampFormat", this, 1));
      this.objectList.add(new NumberVariableLength("Position", this, 1));
   }
}
