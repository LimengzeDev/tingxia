package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyWORS extends AbstractFrameBodyUrlLink implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyWORS() {
   }

   public FrameBodyWORS(String var1) {
      super(var1);
   }

   public FrameBodyWORS(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyWORS(FrameBodyWORS var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "WORS";
   }
}
