package org.jaudiotagger.tag.id3.framebody;

import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;

public class FrameBodyEQUA extends AbstractID3v2FrameBody implements ID3v23FrameBody {
   public FrameBodyEQUA() {
   }

   public FrameBodyEQUA(FrameBodyEQUA var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "EQUA";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
