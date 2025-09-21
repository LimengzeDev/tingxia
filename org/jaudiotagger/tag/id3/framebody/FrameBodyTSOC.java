package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTSOC extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTSOC() {
   }

   public FrameBodyTSOC(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTSOC(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTSOC(FrameBodyTSOC var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TSOC";
   }
}
