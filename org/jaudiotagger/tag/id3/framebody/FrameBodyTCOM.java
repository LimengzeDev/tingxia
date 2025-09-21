package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTCOM extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTCOM() {
   }

   public FrameBodyTCOM(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTCOM(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTCOM(FrameBodyTCOM var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TCOM";
   }
}
