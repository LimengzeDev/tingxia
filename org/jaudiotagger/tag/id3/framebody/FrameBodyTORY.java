package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTORY extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
   private static final int NUMBER_OF_DIGITS_IN_YEAR = 4;

   public FrameBodyTORY() {
   }

   public FrameBodyTORY(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTORY(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTORY(FrameBodyTDOR var1) {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      String var2 = var1.getText();
      if (var1.getText().length() > 4) {
         var2 = var1.getText().substring(0, 4);
      }

      this.setObjectValue("Text", var2);
   }

   public FrameBodyTORY(FrameBodyTORY var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TORY";
   }
}
