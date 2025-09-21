package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTDOR extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
   public FrameBodyTDOR() {
   }

   public FrameBodyTDOR(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTDOR(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTDOR(FrameBodyTDOR var1) {
      super(var1);
   }

   public FrameBodyTDOR(FrameBodyTORY var1) {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", var1.getText());
   }

   @Override
   public String getIdentifier() {
      return "TDOR";
   }
}
