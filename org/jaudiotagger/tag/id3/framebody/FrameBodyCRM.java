package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

public class FrameBodyCRM extends AbstractID3v2FrameBody implements ID3v22FrameBody {
   public FrameBodyCRM() {
   }

   public FrameBodyCRM(String var1, String var2, byte[] var3) {
      this.setObjectValue("Owner", var1);
      this.setObjectValue("Description", var2);
      this.setObjectValue("EncryptedDataBlock", var3);
   }

   public FrameBodyCRM(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyCRM(FrameBodyCRM var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "CRM";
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
      this.objectList.add(new StringNullTerminated("Description", this));
      this.objectList.add(new ByteArraySizeTerminated("EncryptedDataBlock", this));
   }
}
