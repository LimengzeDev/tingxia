package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class BooleanString extends AbstractDataType {
   public BooleanString(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public BooleanString(BooleanString var1) {
      super(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof BooleanString && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public int getSize() {
      return 1;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      boolean var3;
      if (var1[var2] != 48) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.value = var3;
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
      if (this.value == null) {
         var1[0] = 48;
      } else if ((Boolean)this.value) {
         var1[0] = 48;
      } else {
         var1[0] = 49;
      }

      return var1;
   }
}
