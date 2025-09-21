package org.jaudiotagger.tag.datatype;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class MultipleTextEncodedStringNullTerminated extends AbstractDataType {
   public MultipleTextEncodedStringNullTerminated(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
      this.value = new MultipleTextEncodedStringNullTerminated.Values();
   }

   public MultipleTextEncodedStringNullTerminated(MultipleTextEncodedStringNullTerminated var1) {
      super(var1);
   }

   public MultipleTextEncodedStringNullTerminated(TextEncodedStringSizeTerminated var1) {
      super(var1);
      this.value = new MultipleTextEncodedStringNullTerminated.Values();
   }

   public boolean canBeEncoded() {
      ListIterator var1 = ((MultipleTextEncodedStringNullTerminated.Values)this.value).getList().listIterator();

      while (var1.hasNext()) {
         if (!new TextEncodedStringNullTerminated(this.identifier, this.frameBody, (String)var1.next()).canBeEncoded()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof MultipleTextEncodedStringNullTerminated && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public int getSize() {
      return this.size;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Logger var4 = logger;
      StringBuilder var5 = new StringBuilder();
      var5.append("Reading MultipleTextEncodedStringNullTerminated from array from offset:");
      var5.append(var2);
      var4.finer(var5.toString());

      while (true) {
         int var3;
         try {
            TextEncodedStringNullTerminated var8 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody);
            var8.readByteArray(var1, var2);
            if (var8.getSize() == 0) {
               break;
            }

            ((MultipleTextEncodedStringNullTerminated.Values)this.value).add((String)var8.getValue());
            this.size = this.size + var8.getSize();
            var3 = var8.getSize();
         } catch (InvalidDataTypeException var6) {
            break;
         }

         var2 += var3;
         if (this.size == 0) {
            logger.warning("No null terminated Strings found");
            throw new InvalidDataTypeException("No null terminated Strings found");
         }
      }

      Logger var7 = logger;
      StringBuilder var9 = new StringBuilder();
      var9.append("Read  MultipleTextEncodedStringNullTerminated:");
      var9.append(this.value);
      var9.append(" size:");
      var9.append(this.size);
      var7.finer(var9.toString());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public byte[] writeByteArray() {
      logger.finer("Writing MultipleTextEncodedStringNullTerminated");
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();

      int var1;
      label28: {
         IOException var10000;
         label32: {
            ListIterator var3;
            try {
               var3 = ((MultipleTextEncodedStringNullTerminated.Values)this.value).getList().listIterator();
            } catch (IOException var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label32;
            }

            var1 = 0;

            while (true) {
               int var2;
               try {
                  if (!var3.hasNext()) {
                     break label28;
                  }

                  TextEncodedStringNullTerminated var5 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody, (String)var3.next());
                  var4.write(var5.writeByteArray());
                  var2 = var5.getSize();
               } catch (IOException var6) {
                  var10000 = var6;
                  boolean var9 = false;
                  break;
               }

               var1 += var2;
            }
         }

         IOException var8 = var10000;
         logger.log(Level.SEVERE, "IOException in MultipleTextEncodedStringNullTerminated when writing byte array", (Throwable)var8);
         throw new RuntimeException(var8);
      }

      this.size = var1;
      logger.finer("Written MultipleTextEncodedStringNullTerminated");
      return var4.toByteArray();
   }

   public static class Values {
      private List<String> valueList = new ArrayList<>();

      public void add(String var1) {
         this.valueList.add(var1);
      }

      public List<String> getList() {
         return this.valueList;
      }

      public int getNumberOfValues() {
         return this.valueList.size();
      }

      @Override
      public String toString() {
         StringBuffer var2 = new StringBuffer();
         ListIterator var1 = this.valueList.listIterator();

         while (var1.hasNext()) {
            var2.append((String)var1.next());
            if (var1.hasNext()) {
               var2.append(",");
            }
         }

         return var2.toString();
      }
   }
}
