package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;

public class FrameBodyEncrypted extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   private String identifier = null;

   public FrameBodyEncrypted(String var1) {
      this.identifier = var1;
   }

   public FrameBodyEncrypted(String var1, ByteBuffer var2, int var3) throws InvalidTagException {
      super(var2, var3);
      this.identifier = var1;
   }

   public FrameBodyEncrypted(FrameBodyEncrypted var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return this.identifier;
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }
}
