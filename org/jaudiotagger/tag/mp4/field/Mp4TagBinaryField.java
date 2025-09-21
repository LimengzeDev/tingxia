package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.mp4.Mp4TagField;

public class Mp4TagBinaryField extends Mp4TagField {
   protected byte[] dataBytes;
   protected int dataSize;
   protected boolean isBinary = false;

   public Mp4TagBinaryField(String var1) {
      super(var1);
   }

   public Mp4TagBinaryField(String var1, ByteBuffer var2) throws UnsupportedEncodingException {
      super(var1, var2);
   }

   public Mp4TagBinaryField(String var1, byte[] var2) {
      super(var1);
      this.dataBytes = var2;
   }

   @Override
   protected void build(ByteBuffer var1) {
      this.dataSize = new Mp4BoxHeader(var1).getDataLength();
      ((Buffer)var1).position(var1.position() + 8);
      this.dataBytes = new byte[this.dataSize - 8];
      int var2 = 0;

      while (true) {
         byte[] var3 = this.dataBytes;
         if (var2 >= var3.length) {
            return;
         }

         var3[var2] = var1.get();
         var2++;
      }
   }

   @Override
   public void copyContent(TagField var1) {
      if (var1 instanceof Mp4TagBinaryField) {
         this.dataBytes = ((Mp4TagBinaryField)var1).getData();
         this.isBinary = var1.isBinary();
      }
   }

   public byte[] getData() {
      return this.dataBytes;
   }

   @Override
   protected byte[] getDataBytes() throws UnsupportedEncodingException {
      return this.dataBytes;
   }

   public int getDataSize() {
      return this.dataSize;
   }

   @Override
   public Mp4FieldType getFieldType() {
      return Mp4FieldType.IMPLICIT;
   }

   @Override
   public boolean isBinary() {
      return this.isBinary;
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.dataBytes.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setData(byte[] var1) {
      this.dataBytes = var1;
   }
}
