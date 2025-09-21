package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

public class FrameBodyCHAP extends AbstractID3v2FrameBody implements ID3v2ChapterFrameBody {
   public FrameBodyCHAP() {
   }

   public FrameBodyCHAP(String var1, int var2, int var3, int var4, int var5) {
      this.setObjectValue("ElementID", var1);
      this.setObjectValue("StartTime", Integer.valueOf(var2));
      this.setObjectValue("EndTime", Integer.valueOf(var3));
      this.setObjectValue("StartOffset", Integer.valueOf(var4));
      this.setObjectValue("EndOffset", Integer.valueOf(var5));
   }

   public FrameBodyCHAP(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyCHAP(FrameBodyCHAP var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "CHAP";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringNullTerminated("ElementID", this));
      this.objectList.add(new NumberFixedLength("StartTime", this, 4));
      this.objectList.add(new NumberFixedLength("EndTime", this, 4));
      this.objectList.add(new NumberFixedLength("StartOffset", this, 4));
      this.objectList.add(new NumberFixedLength("EndOffset", this, 4));
   }
}
