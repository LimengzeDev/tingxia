package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTDTG extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
   public FrameBodyTDTG() {
   }

   public FrameBodyTDTG(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTDTG(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTDTG(FrameBodyTDTG var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TDTG";
   }
}
