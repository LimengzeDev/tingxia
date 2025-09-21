package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;

public class FrameBodyRVAD extends AbstractID3v2FrameBody implements ID3v23FrameBody {
   public FrameBodyRVAD() {
   }

   public FrameBodyRVAD(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyRVAD(FrameBodyRVA2 var1) {
      this.setObjectValue("Data", var1.getObjectValue("Data"));
   }

   public FrameBodyRVAD(FrameBodyRVAD var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "RVAD";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
