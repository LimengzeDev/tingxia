package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.reference.Languages;

public class FrameBodyTLAN extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTLAN() {
   }

   public FrameBodyTLAN(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTLAN(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTLAN(FrameBodyTLAN var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TLAN";
   }

   public boolean isValid() {
      boolean var1;
      if (Languages.getInstanceOf().getValueForId(this.getFirstTextValue()) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
