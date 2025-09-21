package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberVariableLength;

public class FrameBodyPCNT extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   private static final int COUNTER_MINIMUM_FIELD_SIZE = 4;

   public FrameBodyPCNT() {
      this.setObjectValue("Number", Long.valueOf(0L));
   }

   public FrameBodyPCNT(long var1) {
      this.setObjectValue("Number", Long.valueOf(var1));
   }

   public FrameBodyPCNT(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyPCNT(FrameBodyPCNT var1) {
      super(var1);
   }

   public long getCounter() {
      return ((Number)this.getObjectValue("Number")).longValue();
   }

   @Override
   public String getIdentifier() {
      return "PCNT";
   }

   public void setCounter(long var1) {
      this.setObjectValue("Number", Long.valueOf(var1));
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberVariableLength("Number", this, 4));
   }
}
