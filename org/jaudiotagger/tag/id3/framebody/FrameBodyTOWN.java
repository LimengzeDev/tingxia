package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTOWN extends AbstractFrameBodyTextInfo implements ID3v23FrameBody, ID3v24FrameBody {
   public FrameBodyTOWN() {
   }

   public FrameBodyTOWN(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTOWN(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTOWN(FrameBodyTOWN var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TOWN";
   }
}
