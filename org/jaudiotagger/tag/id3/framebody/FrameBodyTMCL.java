package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTMCL extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
   public FrameBodyTMCL() {
   }

   public FrameBodyTMCL(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTMCL(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTMCL(FrameBodyTMCL var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TMCL";
   }
}
