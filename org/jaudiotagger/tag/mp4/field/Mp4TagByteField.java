package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;

public class Mp4TagByteField extends Mp4TagTextField {
   public static String FALSE_VALUE;
   public static String TRUE_VALUE;
   private byte[] bytedata;
   private int realDataLength;

   public Mp4TagByteField(String var1, ByteBuffer var2) throws UnsupportedEncodingException {
      super(var1, var2);
   }

   public Mp4TagByteField(Mp4FieldKey var1, String var2) throws FieldDataInvalidException {
      this(var1, var2, 1);
   }

   public Mp4TagByteField(Mp4FieldKey var1, String var2, int var3) throws FieldDataInvalidException {
      super(var1.getFieldName(), var2);
      this.realDataLength = var3;

      try {
         Long.parseLong(var2);
      } catch (NumberFormatException var5) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Value of:");
         var4.append(var2);
         var4.append(" is invalid for field:");
         var4.append(var1);
         throw new FieldDataInvalidException(var4.toString());
      }
   }

   @Override
   protected void build(ByteBuffer var1) throws UnsupportedEncodingException {
      Mp4BoxHeader var2 = new Mp4BoxHeader(var1);
      Mp4DataBox var3 = new Mp4DataBox(var2, var1);
      this.dataSize = var2.getDataLength();
      this.realDataLength = this.dataSize - 8;
      this.bytedata = var3.getByteData();
      this.content = var3.getContent();
   }

   @Override
   protected byte[] getDataBytes() throws UnsupportedEncodingException {
      byte[] var2 = this.bytedata;
      if (var2 != null) {
         return var2;
      } else {
         int var1 = this.realDataLength;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 4) {
                  return Utils.getSizeBEInt32(new Integer(this.content));
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append(this.id);
                  var3.append(":");
                  var3.append(this.realDataLength);
                  var3.append(":");
                  var3.append("Dont know how to write byte fields of this length");
                  throw new RuntimeException(var3.toString());
               }
            } else {
               return Utils.getSizeBEInt16(new Short(this.content));
            }
         } else {
            return new byte[]{new Short(this.content).byteValue()};
         }
      }
   }

   @Override
   public Mp4FieldType getFieldType() {
      return Mp4FieldType.INTEGER;
   }
}
