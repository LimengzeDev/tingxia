package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTDEN extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
   public FrameBodyTDEN() {
   }

   public FrameBodyTDEN(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTDEN(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTDEN(FrameBodyTDEN var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TDEN";
   }
}
