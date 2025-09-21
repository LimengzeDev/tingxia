package org.jaudiotagger.tag.id3.framebody;

import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;

public class FrameBodyMLLT extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyMLLT() {
   }

   public FrameBodyMLLT(FrameBodyMLLT var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "MLLT";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
