package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTOAL extends AbstractFrameBodyTextInfo implements ID3v23FrameBody, ID3v24FrameBody {
   public FrameBodyTOAL() {
   }

   public FrameBodyTOAL(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTOAL(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTOAL(FrameBodyTOAL var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TOAL";
   }
}
