package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.reference.MusicalKey;

public class FrameBodyTKEY extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyTKEY() {
   }

   public FrameBodyTKEY(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTKEY(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTKEY(FrameBodyTKEY var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TKEY";
   }

   public boolean isValid() {
      return MusicalKey.isValid(this.getFirstTextValue());
   }
}
