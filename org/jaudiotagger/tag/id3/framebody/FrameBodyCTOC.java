package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;

public class FrameBodyCTOC extends AbstractID3v2FrameBody implements ID3v2ChapterFrameBody {
   public FrameBodyCTOC() {
   }

   public FrameBodyCTOC(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyCTOC(FrameBodyCTOC var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "CTOC";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
