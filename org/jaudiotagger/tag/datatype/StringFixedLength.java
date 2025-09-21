package org.jaudiotagger.tag.datatype;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;

public class StringFixedLength extends AbstractString {
   public StringFixedLength(String var1, AbstractTagFrameBody var2, int var3) {
      super(var1, var2);
      if (var3 >= 0) {
         this.setSize(var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("size is less than zero: ");
         var4.append(var3);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public StringFixedLength(StringFixedLength var1) {
      super(var1);
      this.size = var1.size;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof StringFixedLength;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         StringFixedLength var4 = (StringFixedLength)var1;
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

   protected String getTextEncodingCharSet() {
      byte var1 = this.getBody().getTextEncoding();
      String var2 = TextEncoding.getInstanceOf().getValueForId(var1);
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("text encoding:");
      var4.append((int)var1);
      var4.append(" charset:");
      var4.append(var2);
      var3.finest(var4.toString());
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Reading from array from offset:");
      var4.append(var2);
      var3.config(var4.toString());

      label39: {
         CharacterCodingException var10000;
         label38: {
            label37: {
               try {
                  CharsetDecoder var15 = Charset.forName(this.getTextEncodingCharSet()).newDecoder();
                  Logger var5 = logger;
                  var4 = new StringBuilder();
                  var4.append("Array length is:");
                  var4.append(var1.length);
                  var4.append("offset is:");
                  var4.append(var2);
                  var4.append("Size is:");
                  var4.append(this.size);
                  var5.finest(var4.toString());
                  if (var1.length - var2 < this.size) {
                     break label37;
                  }

                  var10 = var15.decode(ByteBuffer.wrap(var1, var2, this.size)).toString();
               } catch (CharacterCodingException var9) {
                  var10000 = var9;
                  boolean var10001 = false;
                  break label38;
               }

               if (var10 != null) {
                  try {
                     this.value = var10;
                     break label39;
                  } catch (CharacterCodingException var8) {
                     var10000 = var8;
                     boolean var19 = false;
                     break label38;
                  }
               } else {
                  try {
                     NullPointerException var11 = new NullPointerException("String is null");
                     throw var11;
                  } catch (CharacterCodingException var6) {
                     var10000 = var6;
                     boolean var20 = false;
                     break label38;
                  }
               }
            }

            try {
               StringBuilder var17 = new StringBuilder();
               var17.append("byte array is to small to retrieve string of declared length:");
               var17.append(this.size);
               InvalidDataTypeException var14 = new InvalidDataTypeException(var17.toString());
               throw var14;
            } catch (CharacterCodingException var7) {
               var10000 = var7;
               boolean var21 = false;
            }
         }

         CharacterCodingException var12 = var10000;
         logger.severe(var12.getMessage());
         this.value = "";
      }

      Logger var13 = logger;
      StringBuilder var16 = new StringBuilder();
      var16.append("Read StringFixedLength:");
      var16.append(this.value);
      var13.config(var16.toString());
   }

   @Override
   public byte[] writeByteArray() {
      B var4 = (B)this.value;
      int var1 = 0;
      byte var3 = 0;
      byte var2 = 0;
      if (var4 == null) {
         logger.warning("Value of StringFixedlength Field is null using default value instead");
         var4 = new byte[this.size];

         for (int var10 = var2; var10 < this.size; var10++) {
            ((Object[])var4)[var10] = 32;
         }

         return (byte[])var4;
      } else {
         try {
            String var13 = this.getTextEncodingCharSet();
            if (var13.equals("UTF-16")) {
               CharsetEncoder var14 = Charset.forName("UTF-16LE").newEncoder();
               StringBuilder var5 = new StringBuilder();
               var5.append('\ufeff');
               var5.append((String)this.value);
               var15 = var14.encode(CharBuffer.wrap(var5.toString()));
            } else {
               var15 = Charset.forName(var13).newEncoder().encode(CharBuffer.wrap((String)this.value));
            }
         } catch (CharacterCodingException var7) {
            Logger var11 = logger;
            StringBuilder var6 = new StringBuilder();
            var6.append("There was a problem writing the following StringFixedlength Field:");
            var6.append(this.value);
            var6.append(":");
            var6.append(var7.getMessage());
            var6.append("using default value instead");
            var11.warning(var6.toString());
            byte[] var12 = new byte[this.size];

            for (int var8 = var3; var8 < this.size; var8++) {
               var12[var8] = 32;
            }

            return var12;
         }

         if (var15 != null) {
            if (var15.limit() == this.size) {
               byte[] var24 = new byte[var15.limit()];
               var15.get(var24, 0, var15.limit());
               return var24;
            } else if (var15.limit() > this.size) {
               Logger var26 = logger;
               StringBuilder var22 = new StringBuilder();
               var22.append("There was a problem writing the following StringFixedlength Field:");
               var22.append(this.value);
               var22.append(" when converted to bytes has length of:");
               var22.append(var15.limit());
               var22.append(" but field was defined with length of:");
               var22.append(this.size);
               var22.append(" too long so stripping extra length");
               var26.warning(var22.toString());
               byte[] var23 = new byte[this.size];
               var15.get(var23, 0, this.size);
               return var23;
            } else {
               Logger var25 = logger;
               StringBuilder var20 = new StringBuilder();
               var20.append("There was a problem writing the following StringFixedlength Field:");
               var20.append(this.value);
               var20.append(" when converted to bytes has length of:");
               var20.append(var15.limit());
               var20.append(" but field was defined with length of:");
               var20.append(this.size);
               var20.append(" too short so padding with spaces to make up extra length");
               var25.warning(var20.toString());
               byte[] var21 = new byte[this.size];
               var15.get(var21, 0, var15.limit());

               for (int var9 = var15.limit(); var9 < this.size; var9++) {
                  var21[var9] = 32;
               }

               return var21;
            }
         } else {
            Logger var19 = logger;
            StringBuilder var16 = new StringBuilder();
            var16.append("There was a serious problem writing the following StringFixedlength Field:");
            var16.append(this.value);
            var16.append(":");
            var16.append("using default value instead");
            var19.warning(var16.toString());

            for (var4 = new byte[this.size]; var1 < this.size; var1++) {
               ((Object[])var4)[var1] = 32;
            }

            return (byte[])var4;
         }
      }
   }
}
