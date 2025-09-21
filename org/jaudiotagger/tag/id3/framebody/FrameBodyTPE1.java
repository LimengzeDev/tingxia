package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTPE1 extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTPE1() {
   }

   public FrameBodyTPE1(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTPE1(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTPE1(FrameBodyTPE1 var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TPE1";
   }
}
