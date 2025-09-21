package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTCMP extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   static String IS_COMPILATION;

   public FrameBodyTCMP() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", IS_COMPILATION);
   }

   public FrameBodyTCMP(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTCMP(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTCMP(FrameBodyTCMP var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TCMP";
   }

   public boolean isCompilation() {
      return this.getText().equals(IS_COMPILATION);
   }
}
