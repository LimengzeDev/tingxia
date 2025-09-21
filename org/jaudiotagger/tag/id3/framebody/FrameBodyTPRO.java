package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTPRO extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
   public FrameBodyTPRO() {
   }

   public FrameBodyTPRO(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTPRO(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTPRO(FrameBodyTPRO var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TPRO";
   }
}
