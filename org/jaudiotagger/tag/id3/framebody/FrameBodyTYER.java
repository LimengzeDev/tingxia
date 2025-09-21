package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTYER extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
   public FrameBodyTYER() {
   }

   public FrameBodyTYER(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTYER(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTYER(FrameBodyTDRC var1) {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", var1.getText());
   }

   public FrameBodyTYER(FrameBodyTYER var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TYER";
   }
}
