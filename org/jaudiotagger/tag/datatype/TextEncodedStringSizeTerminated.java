package org.jaudiotagger.tag.datatype;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;

public class TextEncodedStringSizeTerminated extends AbstractString {
   public TextEncodedStringSizeTerminated(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public TextEncodedStringSizeTerminated(TextEncodedStringSizeTerminated var1) {
      super(var1);
   }

   private void checkTrailingNull(List<String> var1, String var2) {
      if (!TagOptionSingleton.getInstance().isRemoveTrailingTerminatorOnWrite() && var2.length() > 0 && var2.charAt(var2.length() - 1) == 0) {
         String var3 = (String)var1.get(var1.size() - 1);
         StringBuilder var4 = new StringBuilder();
         var4.append(var3);
         var4.append('\u0000');
         var2 = var4.toString();
         var1.set(var1.size() - 1, var2);
      }
   }

   public static List<String> splitByNullSeperator(String var0) {
      List var1 = Arrays.asList(var0.split("\\u0000"));
      Object var2 = var1;
      if (var1.size() == 0) {
         var2 = new ArrayList(1);
         var2.add("");
      }

      return (List<String>)var2;
   }

   private void stripTrailingNull() {
      if (TagOptionSingleton.getInstance().isRemoveTrailingTerminatorOnWrite()) {
         String var1 = (String)this.value;
         if (var1.length() > 0 && var1.charAt(var1.length() - 1) == 0) {
            this.value = var1.substring(0, var1.length() - 1);
         }
      }
   }

   private ByteBuffer writeString(CharsetEncoder var1, String var2, int var3, int var4) throws CharacterCodingException {
      ByteBuffer var6;
      if (var3 + 1 == var4) {
         var6 = var1.encode(CharBuffer.wrap(var2));
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append('\u0000');
         var6 = var1.encode(CharBuffer.wrap(var5.toString()));
      }

      ((Buffer)var6).rewind();
      return var6;
   }

   private ByteBuffer writeStringUTF16BEBOM(String var1, int var2, int var3) throws CharacterCodingException {
      CharsetEncoder var4 = Charset.forName("UTF-16BE").newEncoder();
      var4.onMalformedInput(CodingErrorAction.IGNORE);
      var4.onUnmappableCharacter(CodingErrorAction.IGNORE);
      ByteBuffer var6;
      if (var2 + 1 == var3) {
         StringBuilder var5 = new StringBuilder();
         var5.append('\ufeff');
         var5.append(var1);
         var6 = var4.encode(CharBuffer.wrap(var5.toString()));
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append('\ufeff');
         var7.append(var1);
         var7.append('\u0000');
         var6 = var4.encode(CharBuffer.wrap(var7.toString()));
      }

      ((Buffer)var6).rewind();
      return var6;
   }

   private ByteBuffer writeStringUTF16LEBOM(String var1, int var2, int var3) throws CharacterCodingException {
      CharsetEncoder var4 = Charset.forName("UTF-16LE").newEncoder();
      var4.onMalformedInput(CodingErrorAction.IGNORE);
      var4.onUnmappableCharacter(CodingErrorAction.IGNORE);
      ByteBuffer var6;
      if (var2 + 1 == var3) {
         StringBuilder var5 = new StringBuilder();
         var5.append('\ufeff');
         var5.append(var1);
         var6 = var4.encode(CharBuffer.wrap(var5.toString()));
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append('\ufeff');
         var7.append(var1);
         var7.append('\u0000');
         var6 = var4.encode(CharBuffer.wrap(var7.toString()));
      }

      ((Buffer)var6).rewind();
      return var6;
   }

   public void addValue(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.value);
      var2.append("\u0000");
      var2.append(var1);
      this.setValue(var2.toString());
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else {
         if (!(var1 instanceof TextEncodedStringSizeTerminated) || !super.equals(var1)) {
            var2 = false;
         }

         return var2;
      }
   }

   public int getNumberOfValues() {
      return splitByNullSeperator((String)this.value).size();
   }

   protected String getTextEncodingCharSet() {
      byte var1 = this.getBody().getTextEncoding();
      String var3 = TextEncoding.getInstanceOf().getValueForId(var1);
      Logger var4 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("text encoding:");
      var2.append((int)var1);
      var2.append(" charset:");
      var2.append(var3);
      var4.finest(var2.toString());
      return var3;
   }

   public String getValueAtIndex(int var1) {
      return splitByNullSeperator((String)this.value).get(var1);
   }

   public String getValueWithoutTrailingNull() {
      List var2 = splitByNullSeperator((String)this.value);
      StringBuffer var3 = new StringBuffer();

      for (int var1 = 0; var1 < var2.size(); var1++) {
         if (var1 != 0) {
            var3.append("\u0000");
         }

         var3.append((String)var2.get(var1));
      }

      return var3.toString();
   }

   public List<String> getValues() {
      return splitByNullSeperator((String)this.value);
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Logger var5 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Reading from array from offset:");
      var4.append(var2);
      var5.finest(var4.toString());
      String var6 = this.getTextEncodingCharSet();
      CharsetDecoder var15 = Charset.forName(var6).newDecoder();
      var15.reset();
      ByteBuffer var12;
      if (TagOptionSingleton.getInstance().isAndroid()) {
         int var3 = var1.length - var2;
         byte[] var11 = new byte[var3];
         System.arraycopy(var1, var2, var11, 0, var3);
         var12 = ByteBuffer.wrap(var11);
      } else {
         var12 = ByteBuffer.wrap(var1, var2, var1.length - var2).slice();
      }

      CharBuffer var7 = CharBuffer.allocate(var1.length - var2);
      CoderResult var13 = var15.decode(var12, var7, true);
      if (var13.isError()) {
         Logger var8 = logger;
         StringBuilder var9 = new StringBuilder();
         var9.append("Decoding error:");
         var9.append(var13.toString());
         var8.warning(var9.toString());
      }

      var15.flush(var7);
      ((Buffer)var7).flip();
      if (var6.equals("UTF-16")) {
         this.value = var7.toString().replace("\ufeff", "").replace("\ufffe", "");
      } else {
         this.value = var7.toString();
      }

      this.setSize(var1.length - var2);
      Logger var10 = logger;
      var4 = new StringBuilder();
      var4.append("Read SizeTerminatedString:");
      var4.append(this.value);
      var4.append(" size:");
      var4.append(this.size);
      var10.config(var4.toString());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public byte[] writeByteArray() {
      String var4 = this.getTextEncodingCharSet();

      CharacterCodingException var10000;
      label92: {
         String var5;
         try {
            this.stripTrailingNull();
            var5 = (String)this.value;
         } catch (CharacterCodingException var17) {
            var10000 = var17;
            boolean var10001 = false;
            break label92;
         }

         String var3 = null;

         boolean var2;
         try {
            var2 = var4.equals("UTF-16");
         } catch (CharacterCodingException var16) {
            var10000 = var16;
            boolean var24 = false;
            break label92;
         }

         label80:
         if (var2) {
            label78: {
               try {
                  if (TagOptionSingleton.getInstance().isEncodeUTF16BomAsLittleEndian()) {
                     break label78;
                  }
               } catch (CharacterCodingException var15) {
                  var10000 = var15;
                  boolean var25 = false;
                  break label92;
               }

               var3 = "UTF-16BE";
               break label80;
            }

            var3 = "UTF-16LE";
         }

         ByteBuffer var6;
         List var7;
         try {
            var6 = ByteBuffer.allocate((var5.length() + 3) * 3);
            var7 = splitByNullSeperator(var5);
            this.checkTrailingNull(var7, var5);
         } catch (CharacterCodingException var14) {
            var10000 = var14;
            boolean var26 = false;
            break label92;
         }

         int var1 = 0;

         while (true) {
            try {
               if (var1 >= var7.size()) {
                  break;
               }

               var5 = (String)var7.get(var1);
            } catch (CharacterCodingException var12) {
               var10000 = var12;
               boolean var27 = false;
               break label92;
            }

            label64:
            if (var3 != null) {
               try {
                  if (var3.equals("UTF-16LE")) {
                     var6.put(this.writeStringUTF16LEBOM(var5, var1, var7.size()));
                     break label64;
                  }
               } catch (CharacterCodingException var13) {
                  var10000 = var13;
                  boolean var28 = false;
                  break label92;
               }

               try {
                  if (var3.equals("UTF-16BE")) {
                     var6.put(this.writeStringUTF16BEBOM(var5, var1, var7.size()));
                  }
               } catch (CharacterCodingException var10) {
                  var10000 = var10;
                  boolean var29 = false;
                  break label92;
               }
            } else {
               try {
                  CharsetEncoder var8 = Charset.forName(var4).newEncoder();
                  var8.onMalformedInput(CodingErrorAction.IGNORE);
                  var8.onUnmappableCharacter(CodingErrorAction.IGNORE);
                  var6.put(this.writeString(var8, var5, var1, var7.size()));
               } catch (CharacterCodingException var11) {
                  var10000 = var11;
                  boolean var30 = false;
                  break label92;
               }
            }

            var1++;
         }

         try {
            ((Buffer)var6).flip();
            var1 = var6.limit();
            byte[] var20 = new byte[var1];
            ((Buffer)var6).rewind();
            var6.get(var20, 0, var6.limit());
            this.setSize(var1);
            return var20;
         } catch (CharacterCodingException var9) {
            var10000 = var9;
            boolean var31 = false;
         }
      }

      CharacterCodingException var19 = var10000;
      Logger var23 = logger;
      StringBuilder var22 = new StringBuilder();
      var22.append(var19.getMessage());
      var22.append(":");
      var22.append(var4);
      var22.append(":");
      var22.append(this.value);
      var23.severe(var22.toString());
      throw new RuntimeException(var19);
   }
}
