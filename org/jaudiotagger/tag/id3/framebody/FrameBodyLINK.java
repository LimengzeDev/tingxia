package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

public class FrameBodyLINK extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyLINK() {
   }

   public FrameBodyLINK(String var1, String var2, String var3) {
      this.setObjectValue("Description", var1);
      this.setObjectValue("URL", var2);
      this.setObjectValue("ID", var3);
   }

   public FrameBodyLINK(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyLINK(FrameBodyLINK var1) {
      super(var1);
   }

   public String getAdditionalData() {
      return (String)this.getObjectValue("ID");
   }

   public void getAdditionalData(String var1) {
      this.setObjectValue("ID", var1);
   }

   public String getFrameIdentifier() {
      return (String)this.getObjectValue("Description");
   }

   public void getFrameIdentifier(String var1) {
      this.setObjectValue("Description", var1);
   }

   @Override
   public String getIdentifier() {
      return "LINK";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringFixedLength("Description", this, 4));
      this.objectList.add(new StringNullTerminated("URL", this));
      this.objectList.add(new StringSizeTerminated("ID", this));
   }
}
