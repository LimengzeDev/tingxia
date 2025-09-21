package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTFLT extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTFLT() {
   }

   public FrameBodyTFLT(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTFLT(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTFLT(FrameBodyTFLT var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TFLT";
   }
}
