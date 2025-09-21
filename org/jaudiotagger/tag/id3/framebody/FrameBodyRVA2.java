package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;

public class FrameBodyRVA2 extends AbstractID3v2FrameBody implements ID3v24FrameBody {
   public FrameBodyRVA2() {
   }

   public FrameBodyRVA2(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyRVA2(FrameBodyRVA2 var1) {
      super(var1);
   }

   public FrameBodyRVA2(FrameBodyRVAD var1) {
      this.setObjectValue("Data", var1.getObjectValue("Data"));
   }

   @Override
   public String getIdentifier() {
      return "RVA2";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
