package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.NumberFixedLength;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

public class FrameBodyAENC extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyAENC() {
      this.setObjectValue("Owner", "");
      Short var1 = (short)0;
      this.setObjectValue("PreviewStart", var1);
      this.setObjectValue("PreviewLength", var1);
      this.setObjectValue("EncryptionInfo", new byte[0]);
   }

   public FrameBodyAENC(String var1, short var2, short var3, byte[] var4) {
      this.setObjectValue("Owner", var1);
      this.setObjectValue("PreviewStart", Short.valueOf(var2));
      this.setObjectValue("PreviewLength", Short.valueOf(var3));
      this.setObjectValue("EncryptionInfo", var4);
   }

   public FrameBodyAENC(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyAENC(FrameBodyAENC var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "AENC";
   }

   public String getOwner() {
      return (String)this.getObjectValue("Owner");
   }

   public void getOwner(String var1) {
      this.setObjectValue("Owner", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringNullTerminated("Owner", this));
      this.objectList.add(new NumberFixedLength("PreviewStart", this, 2));
      this.objectList.add(new NumberFixedLength("PreviewLength", this, 2));
      this.objectList.add(new ByteArraySizeTerminated("EncryptionInfo", this));
   }
}
