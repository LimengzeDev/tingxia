package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTRDA extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
   public FrameBodyTRDA() {
   }

   public FrameBodyTRDA(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTRDA(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTRDA(FrameBodyTRDA var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TRDA";
   }
}
