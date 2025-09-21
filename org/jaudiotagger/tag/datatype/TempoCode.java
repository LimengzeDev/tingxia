package org.jaudiotagger.tag.datatype;

import java.util.Objects;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.ID3Tags;

public class TempoCode extends AbstractDataType {
   private static final int MAXIMUM_NO_OF_DIGITS = 2;
   private static final int MINIMUM_NO_OF_DIGITS = 1;

   public TempoCode(String var1, AbstractTagFrameBody var2) {
      super(var1, var2, 0);
   }

   public TempoCode(String var1, AbstractTagFrameBody var2, Object var3) {
      super(var1, var2, var3);
   }

   public TempoCode(TempoCode var1) {
      super(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof TempoCode && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public int getSize() {
      if (this.value == null) {
         return 0;
      } else {
         byte var1;
         if (ID3Tags.getWholeNumber(this.value) < 255L) {
            var1 = 1;
         } else {
            var1 = 2;
         }

         return var1;
      }
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Objects.requireNonNull(var1, "Byte array is null");
      if (var2 >= 0) {
         if (var2 < var1.length) {
            long var5 = (long)(var1[var2] & 255) + 0L;
            long var3 = var5;
            if (var5 == 255L) {
               var3 = var5 + (long)(var1[var2 + 1] & 255);
            }

            this.value = var3;
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Offset to byte array is out of bounds: offset = ");
            var7.append(var2);
            var7.append(", array.length = ");
            var7.append(var1.length);
            throw new InvalidDataTypeException(var7.toString());
         }
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append("negative offset into an array offset:");
         var8.append(var2);
         throw new IllegalArgumentException(var8.toString());
      }
   }

   @Override
   public String toString() {
      String var1;
      if (this.value == null) {
         var1 = "";
      } else {
         var1 = this.value.toString();
      }

      return var1;
   }

   @Override
   public byte[] writeByteArray() {
      byte[] var6 = new byte[this.getSize()];
      long var4 = ID3Tags.getWholeNumber(this.value);
      byte var1 = 0;
      long var2 = var4;
      if (var4 >= 255L) {
         var6[0] = -1;
         var1 = 1;
         var2 = var4 - 255L;
      }

      var6[var1] = (byte)((int)(var2 & 255L));
      return var6;
   }
}
