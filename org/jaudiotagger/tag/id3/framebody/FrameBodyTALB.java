package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTALB extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTALB() {
   }

   public FrameBodyTALB(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTALB(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTALB(FrameBodyTALB var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TALB";
   }
}
