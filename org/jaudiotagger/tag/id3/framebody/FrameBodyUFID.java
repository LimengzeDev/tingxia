package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.StringNullTerminated;

public class FrameBodyUFID extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public static final String UFID_ID3TEST = "http://www.id3.org/dummy/ufid.html";
   public static final String UFID_MUSICBRAINZ = "http://musicbrainz.org";

   public FrameBodyUFID() {
      this.setOwner("");
      this.setUniqueIdentifier(new byte[0]);
   }

   public FrameBodyUFID(String var1, byte[] var2) {
      this.setOwner(var1);
      this.setUniqueIdentifier(var2);
   }

   public FrameBodyUFID(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyUFID(FrameBodyUFID var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "UFID";
   }

   public String getOwner() {
      return (String)this.getObjectValue("Owner");
   }

   public byte[] getUniqueIdentifier() {
      return (byte[])this.getObjectValue("Data");
   }

   public void setOwner(String var1) {
      this.setObjectValue("Owner", var1);
   }

   public void setUniqueIdentifier(byte[] var1) {
      this.setObjectValue("Data", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringNullTerminated("Owner", this));
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
