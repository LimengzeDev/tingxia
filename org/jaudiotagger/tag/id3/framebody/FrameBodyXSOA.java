package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyXSOA extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
   public FrameBodyXSOA() {
   }

   public FrameBodyXSOA(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyXSOA(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyXSOA(FrameBodyXSOA var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "XSOA";
   }
}
