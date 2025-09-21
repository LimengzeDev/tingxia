package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTIME extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
   private boolean hoursOnly;

   public FrameBodyTIME() {
   }

   public FrameBodyTIME(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTIME(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTIME(FrameBodyTIME var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TIME";
   }

   public boolean isHoursOnly() {
      return this.hoursOnly;
   }

   public void setHoursOnly(boolean var1) {
      this.hoursOnly = var1;
   }
}
