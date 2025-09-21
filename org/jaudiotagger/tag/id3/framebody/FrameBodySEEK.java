package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberFixedLength;

public class FrameBodySEEK extends AbstractID3v2FrameBody implements ID3v24FrameBody {
   public FrameBodySEEK() {
   }

   public FrameBodySEEK(int var1) {
      this.setObjectValue("Offset", Integer.valueOf(var1));
   }

   public FrameBodySEEK(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodySEEK(FrameBodySEEK var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "ASPI";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberFixedLength("Offset", this, 4));
   }
}
