package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.BooleanByte;
import org.jaudiotagger.tag.datatype.NumberFixedLength;

public class FrameBodyRBUF extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   private static int BUFFER_FIELD_SIZE;
   private static int EMBED_FLAG_BIT_POSITION;
   private static int OFFSET_FIELD_SIZE;

   public FrameBodyRBUF() {
      Byte var1 = (byte)0;
      this.setObjectValue("BufferSize", var1);
      this.setObjectValue("EmbedFlag", Boolean.FALSE);
      this.setObjectValue("Offset", var1);
   }

   public FrameBodyRBUF(byte var1, boolean var2, byte var3) {
      this.setObjectValue("BufferSize", Byte.valueOf(var1));
      this.setObjectValue("EmbedFlag", Boolean.valueOf(var2));
      this.setObjectValue("Offset", Byte.valueOf(var3));
   }

   public FrameBodyRBUF(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyRBUF(FrameBodyRBUF var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "RBUF";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberFixedLength("BufferSize", this, BUFFER_FIELD_SIZE));
      this.objectList.add(new BooleanByte("EmbedFlag", this, (byte)EMBED_FLAG_BIT_POSITION));
      this.objectList.add(new NumberFixedLength("Offset", this, OFFSET_FIELD_SIZE));
   }
}
