package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTSOA extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTSOA() {
   }

   public FrameBodyTSOA(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTSOA(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTSOA(FrameBodyTSOA var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TSOA";
   }
}
