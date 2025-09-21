package org.jaudiotagger.tag.datatype;

import java.util.Objects;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.ID3Tags;

public class NumberVariableLength extends AbstractDataType {
   private static final int MAXIMUM_NO_OF_DIGITS = 8;
   private static final int MINIMUM_NO_OF_DIGITS = 1;
   int minLength = 1;

   public NumberVariableLength(String var1, AbstractTagFrameBody var2, int var3) {
      super(var1, var2);
      this.minLength = var3;
   }

   public NumberVariableLength(NumberVariableLength var1) {
      super(var1);
      this.minLength = var1.minLength;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof NumberVariableLength;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         NumberVariableLength var4 = (NumberVariableLength)var1;
         var2 = var3;
         if (this.minLength == var4.minLength) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public int getMaximumLenth() {
      return 8;
   }

   public int getMinimumLength() {
      return this.minLength;
   }

   @Override
   public int getSize() {
      Object var6 = this.value;
      int var1 = 0;
      if (var6 == null) {
         return 0;
      } else {
         long var4 = ID3Tags.getWholeNumber(this.value);

         for (int var2 = 1; var2 <= 8; var2++) {
            if (((byte)((int)var4) & 255) != 0) {
               var1 = var2;
            }

            var4 >>= 8;
         }

         int var3 = this.minLength;
         int var7 = var1;
         if (var3 > var1) {
            var7 = var3;
         }

         return var7;
      }
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Objects.requireNonNull(var1, "Byte array is null");
      if (var2 < 0) {
         StringBuilder var8 = new StringBuilder();
         var8.append("negativer offset into an array offset:");
         var8.append(var2);
         throw new IllegalArgumentException(var8.toString());
      } else {
         int var4 = var1.length;
         long var5 = 0L;
         int var3 = var2;
         if (var2 >= var4) {
            if (this.minLength == 0) {
               this.value = 0L;
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("Offset to byte array is out of bounds: offset = ");
               var7.append(var2);
               var7.append(", array.length = ");
               var7.append(var1.length);
               throw new InvalidDataTypeException(var7.toString());
            }
         } else {
            while (var3 < var1.length) {
               var5 = (var5 << 8) + (long)(var1[var3] & 255);
               var3++;
            }

            this.value = var5;
         }
      }
   }

   public void setMinimumSize(int var1) {
      if (var1 > 0) {
         this.minLength = var1;
      }
   }

   @Override
   public String toString() {
      return this.value == null ? "" : this.value.toString();
   }

   @Override
   public byte[] writeByteArray() {
      int var1 = this.getSize();
      byte[] var4;
      if (var1 == 0) {
         var4 = new byte[0];
      } else {
         long var2 = ID3Tags.getWholeNumber(this.value);
         var4 = new byte[var1];
         var1--;

         while (var1 >= 0) {
            var4[var1] = (byte)((int)(255L & var2));
            var2 >>= 8;
            var1--;
         }
      }

      return var4;
   }
}
