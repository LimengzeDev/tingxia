package org.jaudiotagger.tag.mp4.field;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.List;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;

public class Mp4TagTextNumberField extends Mp4TagTextField {
   public static final int NUMBER_LENGTH = 2;
   protected List<Short> numbers;

   public Mp4TagTextNumberField(String var1, String var2) {
      super(var1, var2);
   }

   public Mp4TagTextNumberField(String var1, ByteBuffer var2) throws UnsupportedEncodingException {
      super(var1, var2);
   }

   @Override
   protected void build(ByteBuffer var1) throws UnsupportedEncodingException {
      Mp4BoxHeader var2 = new Mp4BoxHeader(var1);
      Mp4DataBox var3 = new Mp4DataBox(var2, var1);
      this.dataSize = var2.getDataLength();
      this.content = var3.getContent();
      this.numbers = var3.getNumbers();
   }

   @Override
   public void copyContent(TagField var1) {
      if (var1 instanceof Mp4TagTextNumberField) {
         Mp4TagTextNumberField var2 = (Mp4TagTextNumberField)var1;
         this.content = var2.getContent();
         this.numbers = var2.getNumbers();
      }
   }

   @Override
   protected byte[] getDataBytes() {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();

      for (Short var2 : this.numbers) {
         try {
            var3.write(Utils.getSizeBEInt16(var2));
         } catch (IOException var4) {
            throw new RuntimeException(var4);
         }
      }

      return var3.toByteArray();
   }

   @Override
   public Mp4FieldType getFieldType() {
      return Mp4FieldType.IMPLICIT;
   }

   public List<Short> getNumbers() {
      return this.numbers;
   }
}
