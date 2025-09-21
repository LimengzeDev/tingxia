package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTOLY extends AbstractFrameBodyTextInfo implements ID3v23FrameBody, ID3v24FrameBody {
   public FrameBodyTOLY() {
   }

   public FrameBodyTOLY(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTOLY(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTOLY(FrameBodyTOLY var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TOLY";
   }
}
