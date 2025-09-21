package org.jaudiotagger.tag.mp4.field;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.mp4.Mp4TagField;

public class Mp4TagRawBinaryField extends Mp4TagField {
   protected byte[] dataBytes;
   protected int dataSize;

   public Mp4TagRawBinaryField(Mp4BoxHeader var1, ByteBuffer var2) throws UnsupportedEncodingException {
      super(var1.getId());
      this.dataSize = var1.getDataLength();
      this.build(var2);
   }

   @Override
   protected void build(ByteBuffer var1) {
      this.dataBytes = new byte[this.dataSize];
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
      throw new UnsupportedOperationException("not done");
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
   public byte[] getRawContent() throws UnsupportedEncodingException {
      Logger var2 = logger;
      StringBuilder var1 = new StringBuilder();
      var1.append("Getting Raw data for:");
      var1.append(this.getId());
      var2.fine(var1.toString());

      try {
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         var4.write(Utils.getSizeBEInt32(this.dataSize + 8));
         var4.write(Utils.getDefaultBytes(this.getId(), "ISO-8859-1"));
         var4.write(this.dataBytes);
         return var4.toByteArray();
      } catch (IOException var3) {
         throw new RuntimeException(var3);
      }
   }

   @Override
   public boolean isBinary() {
      return true;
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
