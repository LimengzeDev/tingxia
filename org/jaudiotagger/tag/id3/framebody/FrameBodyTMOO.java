package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTMOO extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
   public FrameBodyTMOO() {
   }

   public FrameBodyTMOO(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTMOO(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTMOO(FrameBodyTMOO var1) {
      super(var1);
   }

   public FrameBodyTMOO(FrameBodyTXXX var1) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1.getTextEncoding()));
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", var1.getText());
   }

   @Override
   public String getIdentifier() {
      return "TMOO";
   }
}
