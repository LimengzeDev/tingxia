package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyXSOT extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
   public FrameBodyXSOT() {
   }

   public FrameBodyXSOT(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyXSOT(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyXSOT(FrameBodyXSOT var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "XSOT";
   }
}
