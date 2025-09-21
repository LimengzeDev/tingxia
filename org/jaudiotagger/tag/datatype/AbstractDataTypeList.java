package org.jaudiotagger.tag.datatype;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public abstract class AbstractDataTypeList<T extends AbstractDataType> extends AbstractDataType {
   public AbstractDataTypeList(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
      this.setValue(new ArrayList<>());
   }

   protected AbstractDataTypeList(AbstractDataTypeList<T> var1) {
      super(var1);
   }

   protected abstract T createListElement();

   @Override
   public int getSize() {
      Iterator var2 = this.getValue().iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((AbstractDataType)var2.next()).getSize();
      }

      return var1;
   }

   public List<T> getValue() {
      return (List<T>)super.getValue();
   }

   @Override
   public int hashCode() {
      int var1;
      if (this.getValue() != null) {
         var1 = this.getValue().hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Objects.requireNonNull(var1, "Byte array is null");
      if (var2 < 0) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Offset to byte array is out of bounds: offset = ");
         var5.append(var2);
         var5.append(", array.length = ");
         var5.append(var1.length);
         throw new IndexOutOfBoundsException(var5.toString());
      } else {
         int var3 = var2;
         if (var2 >= var1.length) {
            this.getValue().clear();
         } else {
            while (var3 < var1.length) {
               AbstractDataType var4 = this.createListElement();
               var4.readByteArray(var1, var3);
               var4.setBody(this.frameBody);
               this.getValue().add((T)var4);
               var3 += var4.getSize();
            }
         }
      }
   }

   public void setValue(List<T> var1) {
      ArrayList var2;
      if (var1 == null) {
         var2 = new ArrayList();
      } else {
         var2 = new ArrayList(var1);
      }

      super.setValue(var2);
   }

   @Override
   public String toString() {
      String var1;
      if (this.getValue() != null) {
         var1 = this.getValue().toString();
      } else {
         var1 = "{}";
      }

      return var1;
   }

   @Override
   public byte[] writeByteArray() {
      Logger var3 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("Writing DataTypeList ");
      var2.append(this.getIdentifier());
      var3.config(var2.toString());
      byte[] var4 = new byte[this.getSize()];
      Iterator var5 = this.getValue().iterator();
      int var1 = 0;

      while (var5.hasNext()) {
         byte[] var6 = ((AbstractDataType)var5.next()).writeByteArray();
         System.arraycopy(var6, 0, var4, var1, var6.length);
         var1 += var6.length;
      }

      return var4;
   }
}
