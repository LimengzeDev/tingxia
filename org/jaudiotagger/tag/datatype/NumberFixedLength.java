package org.jaudiotagger.tag.datatype;

import java.util.Objects;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.ID3Tags;

public class NumberFixedLength extends AbstractDataType {
   public NumberFixedLength(String var1, AbstractTagFrameBody var2, int var3) {
      super(var1, var2);
      if (var3 >= 0) {
         this.size = var3;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Length is less than zero: ");
         var4.append(var3);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public NumberFixedLength(NumberFixedLength var1) {
      super(var1);
      this.size = var1.size;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof NumberFixedLength;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         NumberFixedLength var4 = (NumberFixedLength)var1;
         var2 = var3;
         if (this.size == var4.size) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public int getSize() {
      return this.size;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Objects.requireNonNull(var1, "Byte array is null");
      if (var2 >= 0 && var2 < var1.length) {
         if (this.size + var2 > var1.length) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Offset plus size to byte array is out of bounds: offset = ");
            var9.append(var2);
            var9.append(", size = ");
            var9.append(this.size);
            var9.append(" + arr.length ");
            var9.append(var1.length);
            throw new InvalidDataTypeException(var9.toString());
         } else {
            long var4 = 0L;

            for (int var3 = var2; var3 < this.size + var2; var3++) {
               var4 = (var4 << 8) + (long)(var1[var3] & 255);
            }

            this.value = var4;
            Logger var7 = logger;
            StringBuilder var8 = new StringBuilder();
            var8.append("Read NumberFixedlength:");
            var8.append(this.value);
            var7.config(var8.toString());
         }
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("Offset to byte array is out of bounds: offset = ");
         var6.append(var2);
         var6.append(", array.length = ");
         var6.append(var1.length);
         throw new InvalidDataTypeException(var6.toString());
      }
   }

   public void setSize(int var1) {
      if (var1 > 0) {
         this.size = var1;
      }
   }

   @Override
   public void setValue(Object var1) {
      if (var1 instanceof Number) {
         super.setValue(var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid value type for NumberFixedLength:");
         var2.append(var1.getClass());
         throw new IllegalArgumentException(var2.toString());
      }
   }

   @Override
   public String toString() {
      return this.value == null ? "" : this.value.toString();
   }

   @Override
   public byte[] writeByteArray() {
      byte[] var4 = new byte[this.size];
      if (this.value != null) {
         long var2 = ID3Tags.getWholeNumber(this.value);

         for (int var1 = this.size - 1; var1 >= 0; var1--) {
            var4[var1] = (byte)((int)(255L & var2));
            var2 >>= 8;
         }
      }

      return var4;
   }
}
