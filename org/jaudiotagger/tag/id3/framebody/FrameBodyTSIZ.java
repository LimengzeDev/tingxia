package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTSIZ extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
   public FrameBodyTSIZ() {
   }

   public FrameBodyTSIZ(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTSIZ(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTSIZ(FrameBodyTSIZ var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TSIZ";
   }
}
