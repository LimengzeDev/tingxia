package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTSOT extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTSOT() {
   }

   public FrameBodyTSOT(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTSOT(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTSOT(FrameBodyTSOT var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TSOT";
   }
}
