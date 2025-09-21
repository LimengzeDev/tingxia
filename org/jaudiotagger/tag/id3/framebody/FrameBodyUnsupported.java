package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;

public class FrameBodyUnsupported extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody, ID3v22FrameBody {
   private String identifier = "";

   public FrameBodyUnsupported() {
   }

   public FrameBodyUnsupported(String var1) {
      this.identifier = var1;
   }

   public FrameBodyUnsupported(String var1, byte[] var2) {
      this.identifier = var1;
      this.setObjectValue("Data", var2);
   }

   public FrameBodyUnsupported(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyUnsupported(FrameBodyUnsupported var1) {
      super(var1);
      this.identifier = var1.identifier;
   }

   public FrameBodyUnsupported(byte[] var1) {
      this.setObjectValue("Data", var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof FrameBodyUnsupported;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         FrameBodyUnsupported var4 = (FrameBodyUnsupported)var1;
         var2 = var3;
         if (this.identifier.equals(var4.identifier)) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public String getIdentifier() {
      return this.identifier;
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new ByteArraySizeTerminated("Data", this));
   }

   @Override
   public String toString() {
      return this.getIdentifier();
   }
}
