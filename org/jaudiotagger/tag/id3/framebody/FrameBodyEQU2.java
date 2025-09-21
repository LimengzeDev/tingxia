package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;

public class FrameBodyEQU2 extends AbstractID3v2FrameBody implements ID3v24FrameBody {
   public FrameBodyEQU2() {
   }

   public FrameBodyEQU2(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyEQU2(FrameBodyEQU2 var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "EQU2";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
