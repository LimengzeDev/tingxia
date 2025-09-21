package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTDAT extends AbstractFrameBodyTextInfo implements ID3v23FrameBody {
   private boolean monthOnly;

   public FrameBodyTDAT() {
   }

   public FrameBodyTDAT(byte var1, String var2) {
      super(var1, var2);
   }

   public FrameBodyTDAT(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTDAT(FrameBodyTDAT var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TDAT";
   }

   public boolean isMonthOnly() {
      return this.monthOnly;
   }

   public void setMonthOnly(boolean var1) {
      this.monthOnly = var1;
   }
}
