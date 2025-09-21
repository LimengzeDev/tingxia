package org.jaudiotagger.tag.datatype;

import java.util.Objects;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class ByteArraySizeTerminated extends AbstractDataType {
   public ByteArraySizeTerminated(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public ByteArraySizeTerminated(ByteArraySizeTerminated var1) {
      super(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ByteArraySizeTerminated && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public int getSize() {
      int var1;
      if (this.value != null) {
         var1 = ((byte[])this.value).length;
      } else {
         var1 = 0;
      }

      return var1;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Objects.requireNonNull(var1, "Byte array is null");
      if (var2 >= 0) {
         if (var2 >= var1.length) {
            this.value = null;
         } else {
            int var3 = var1.length - var2;
            this.value = new byte[var3];
            System.arraycopy(var1, var2, this.value, 0, var3);
         }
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
      var1.append(this.getSize());
      var1.append(" bytes");
      return var1.toString();
   }

   @Override
   public byte[] writeByteArray() {
      Logger var2 = logger;
      StringBuilder var1 = new StringBuilder();
      var1.append("Writing byte array");
      var1.append(this.getIdentifier());
      var2.config(var1.toString());
      return (byte[])this.value;
   }
}
