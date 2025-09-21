package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyWOAF extends AbstractFrameBodyUrlLink implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyWOAF() {
   }

   public FrameBodyWOAF(String var1) {
      super(var1);
   }

   public FrameBodyWOAF(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyWOAF(FrameBodyWOAF var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "WOAF";
   }
}
