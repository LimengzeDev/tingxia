package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTDRL extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
   public FrameBodyTDRL() {
   }

   public FrameBodyTDRL(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTDRL(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTDRL(FrameBodyTDRL var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TDRL";
   }
}
