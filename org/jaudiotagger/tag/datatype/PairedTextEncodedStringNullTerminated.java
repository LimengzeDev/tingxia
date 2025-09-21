package org.jaudiotagger.tag.datatype;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.utils.EqualsUtil;

public class PairedTextEncodedStringNullTerminated extends AbstractDataType {
   public PairedTextEncodedStringNullTerminated(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
      this.value = new PairedTextEncodedStringNullTerminated.ValuePairs();
   }

   public PairedTextEncodedStringNullTerminated(PairedTextEncodedStringNullTerminated var1) {
      super(var1);
   }

   public PairedTextEncodedStringNullTerminated(TextEncodedStringSizeTerminated var1) {
      super(var1);
      this.value = new PairedTextEncodedStringNullTerminated.ValuePairs();
   }

   public boolean canBeEncoded() {
      for (Pair var1 : ((PairedTextEncodedStringNullTerminated.ValuePairs)this.value).mapping) {
         if (!new TextEncodedStringNullTerminated(this.identifier, this.frameBody, var1.getValue()).canBeEncoded()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof PairedTextEncodedStringNullTerminated)) {
         return false;
      } else {
         var1 = var1;
         return EqualsUtil.areEqual(this.value, var1.value);
      }
   }

   @Override
   public int getSize() {
      return this.size;
   }

   public PairedTextEncodedStringNullTerminated.ValuePairs getValue() {
      return (PairedTextEncodedStringNullTerminated.ValuePairs)this.value;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Logger var5 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Reading PairTextEncodedStringNullTerminated from array from offset:");
      var4.append(var2);
      var5.finer(var4.toString());

      while (true) {
         int var20;
         label116: {
            try {
               var21 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody);
               var21.readByteArray(var1, var2);
               this.size = this.size + var21.getSize();
               var20 = var2 + var21.getSize();
               var2 = var21.getSize();
            } catch (InvalidDataTypeException var16) {
               boolean var10001 = false;
               break;
            }

            if (var2 == 0) {
               break;
            }

            var2 = var20;

            label115: {
               try {
                  var23 = new TextEncodedStringNullTerminated;
               } catch (InvalidDataTypeException var15) {
                  boolean var25 = false;
                  break label115;
               }

               var2 = var20;

               try {
                  var23./* $VF: Unable to resugar constructor */<init>(this.identifier, this.frameBody);
               } catch (InvalidDataTypeException var14) {
                  boolean var26 = false;
                  break label115;
               }

               var2 = var20;

               try {
                  var23.readByteArray(var1, var20);
               } catch (InvalidDataTypeException var13) {
                  boolean var27 = false;
                  break label115;
               }

               var2 = var20;

               try {
                  this.size = this.size + var23.getSize();
               } catch (InvalidDataTypeException var12) {
                  boolean var28 = false;
                  break label115;
               }

               var2 = var20;

               try {
                  var20 += var23.getSize();
               } catch (InvalidDataTypeException var11) {
                  boolean var29 = false;
                  break label115;
               }

               var2 = var20;

               try {
                  if (var23.getSize() == 0) {
                     break;
                  }
               } catch (InvalidDataTypeException var10) {
                  boolean var30 = false;
                  break label115;
               }

               var2 = var20;

               try {
                  ((PairedTextEncodedStringNullTerminated.ValuePairs)this.value).add((String)var21.getValue(), (String)var23.getValue());
                  break label116;
               } catch (InvalidDataTypeException var9) {
                  boolean var31 = false;
               }
            }

            try {
               if (var2 >= var1.length) {
                  break;
               }
            } catch (InvalidDataTypeException var8) {
               boolean var32 = false;
               break;
            }

            try {
               var24 = new TextEncodedStringSizeTerminated(this.identifier, this.frameBody);
               var24.readByteArray(var1, var2);
               this.size = this.size + var24.getSize();
               var24.getSize();
               if (var24.getSize() == 0) {
                  break;
               }
            } catch (InvalidDataTypeException var7) {
               boolean var33 = false;
               break;
            }

            try {
               ((PairedTextEncodedStringNullTerminated.ValuePairs)this.value).add((String)var21.getValue(), (String)var24.getValue());
            } catch (InvalidDataTypeException var6) {
               boolean var34 = false;
            }
            break;
         }

         if (this.size == 0) {
            logger.warning("No null terminated Strings found");
            throw new InvalidDataTypeException("No null terminated Strings found");
         }

         var2 = var20;
      }

      Logger var22 = logger;
      StringBuilder var17 = new StringBuilder();
      var17.append("Read  PairTextEncodedStringNullTerminated:");
      var17.append(this.value);
      var17.append(" size:");
      var17.append(this.size);
      var22.finer(var17.toString());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public byte[] writeByteArray() {
      logger.finer("Writing PairTextEncodedStringNullTerminated");
      ByteArrayOutputStream var5 = new ByteArrayOutputStream();

      int var1;
      label28: {
         IOException var10000;
         label32: {
            Iterator var4;
            try {
               var4 = ((PairedTextEncodedStringNullTerminated.ValuePairs)this.value).mapping.iterator();
            } catch (IOException var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label32;
            }

            var1 = 0;

            while (true) {
               int var2;
               int var3;
               try {
                  if (!var4.hasNext()) {
                     break label28;
                  }

                  Pair var6 = (Pair)var4.next();
                  TextEncodedStringNullTerminated var7 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody, var6.getKey());
                  var5.write(var7.writeByteArray());
                  var3 = var7.getSize();
                  var7 = new TextEncodedStringNullTerminated(this.identifier, this.frameBody, var6.getValue());
                  var5.write(var7.writeByteArray());
                  var2 = var7.getSize();
               } catch (IOException var8) {
                  var10000 = var8;
                  boolean var12 = false;
                  break;
               }

               var1 = var1 + var3 + var2;
            }
         }

         IOException var10 = var10000;
         logger.log(Level.SEVERE, "IOException in MultipleTextEncodedStringNullTerminated when writing byte array", (Throwable)var10);
         throw new RuntimeException(var10);
      }

      this.size = var1;
      logger.finer("Written PairTextEncodedStringNullTerminated");
      return var5.toByteArray();
   }

   public static class ValuePairs {
      private List<Pair> mapping = new ArrayList<>();

      public void add(String var1, String var2) {
         this.mapping.add(new Pair(var1, var2));
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof PairedTextEncodedStringNullTerminated.ValuePairs)) {
            return false;
         } else {
            var1 = var1;
            return EqualsUtil.areEqual((long)this.getNumberOfValues(), (long)var1.getNumberOfValues());
         }
      }

      public List<Pair> getMapping() {
         return this.mapping;
      }

      public int getNumberOfPairs() {
         return this.mapping.size();
      }

      public int getNumberOfValues() {
         return this.mapping.size();
      }

      @Override
      public String toString() {
         StringBuffer var3 = new StringBuffer();

         for (Pair var4 : this.mapping) {
            StringBuilder var1 = new StringBuilder();
            var1.append(var4.getKey());
            var1.append(':');
            var1.append(var4.getValue());
            var1.append(',');
            var3.append(var1.toString());
         }

         return var3.toString();
      }
   }
}
