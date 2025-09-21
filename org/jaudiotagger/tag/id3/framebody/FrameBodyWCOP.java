package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyWCOP extends AbstractFrameBodyUrlLink implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyWCOP() {
   }

   public FrameBodyWCOP(String var1) {
      super(var1);
   }

   public FrameBodyWCOP(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyWCOP(FrameBodyWCOP var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "WCOP";
   }
}
