package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTSOP extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTSOP() {
   }

   public FrameBodyTSOP(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTSOP(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTSOP(FrameBodyTSOP var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TSOP";
   }
}
