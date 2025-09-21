package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTPE4 extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTPE4() {
   }

   public FrameBodyTPE4(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTPE4(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTPE4(FrameBodyTPE4 var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TPE4";
   }
}
