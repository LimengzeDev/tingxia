package org.jaudiotagger.tag.datatype;

import java.util.Objects;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class BooleanByte extends AbstractDataType {
   int bitPosition = -1;

   public BooleanByte(String var1, AbstractTagFrameBody var2, int var3) {
      super(var1, var2);
      if (var3 >= 0 && var3 <= 7) {
         this.bitPosition = var3;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Bit position needs to be from 0 - 7 : ");
         var4.append(var3);
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   public BooleanByte(BooleanByte var1) {
      super(var1);
      this.bitPosition = var1.bitPosition;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof BooleanByte;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         BooleanByte var4 = (BooleanByte)var1;
         var2 = var3;
         if (this.bitPosition == var4.bitPosition) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public int getBitPosition() {
      return this.bitPosition;
   }

   @Override
   public int getSize() {
      return 1;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Objects.requireNonNull(var1, "Byte array is null");
      if (var2 >= 0 && var2 < var1.length) {
         byte var5 = (byte)(var1[var2] >> this.bitPosition);
         boolean var3 = true;
         if ((byte)(var5 & 1) != 1) {
            var3 = false;
         }

         this.value = var3;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Offset to byte array is out of bounds: offset = ");
         var4.append(var2);
         var4.append(", array.length = ");
         var4.append(var1.length);
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("");
      var1.append(this.value);
      return var1.toString();
   }

   @Override
   public byte[] writeByteArray() {
      byte[] var1 = new byte[1];
      if (this.value != null) {
         var1[0] = (byte)((Boolean)this.value).booleanValue();
         var1[0] = (byte)(var1[0] << this.bitPosition);
      }

      return var1;
   }
}
