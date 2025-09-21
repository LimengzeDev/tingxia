package org.jaudiotagger.tag.datatype;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class TCONString extends TextEncodedStringSizeTerminated {
   private boolean isNullSeperateMultipleValues = true;

   public TCONString(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public TCONString(TCONString var1) {
      super(var1);
   }

   public static List<String> splitV23(String var0) {
      List var1 = Arrays.asList(var0.replaceAll("(\\(\\d+\\)|\\(RX\\)|\\(CR\\)\\w*)", "$1\u0000").split("\u0000"));
      Object var2 = var1;
      if (var1.size() == 0) {
         var2 = new ArrayList(1);
         var2.add("");
      }

      return (List<String>)var2;
   }

   private ByteBuffer writeString(CharsetEncoder var1, String var2, int var3, int var4) throws CharacterCodingException {
      ByteBuffer var6;
      if (var3 + 1 == var4) {
         var6 = var1.encode(CharBuffer.wrap(var2));
      } else if (this.isNullSeperateMultipleValues()) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append('\u0000');
         var6 = var1.encode(CharBuffer.wrap(var5.toString()));
      } else {
         var6 = var1.encode(CharBuffer.wrap(var2));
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
      } else if (this.isNullSeperateMultipleValues()) {
         StringBuilder var7 = new StringBuilder();
         var7.append('\ufeff');
         var7.append(var1);
         var7.append('\u0000');
         var6 = var4.encode(CharBuffer.wrap(var7.toString()));
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append('\ufeff');
         var8.append(var1);
         var6 = var4.encode(CharBuffer.wrap(var8.toString()));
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
      } else if (this.isNullSeperateMultipleValues()) {
         StringBuilder var7 = new StringBuilder();
         var7.append('\ufeff');
         var7.append(var1);
         var7.append('\u0000');
         var6 = var4.encode(CharBuffer.wrap(var7.toString()));
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append('\ufeff');
         var8.append(var1);
         var6 = var4.encode(CharBuffer.wrap(var8.toString()));
      }

      ((Buffer)var6).rewind();
      return var6;
   }

   @Override
   public void addValue(String var1) {
      if (this.isNullSeperateMultipleValues()) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.value);
         var2.append("\u0000");
         var2.append(var1);
         this.setValue(var2.toString());
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.value);
         var3.append(var1);
         this.setValue(var3.toString());
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else {
         if (!(var1 instanceof TCONString) || !super.equals(var1)) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int getNumberOfValues() {
      return this.getValues().size();
   }

   @Override
   public String getValueAtIndex(int var1) {
      return this.getValues().get(var1);
   }

   @Override
   public String getValueWithoutTrailingNull() {
      List var3 = this.getValues();
      StringBuffer var2 = new StringBuffer();

      for (int var1 = 0; var1 < var3.size(); var1++) {
         if (var1 != 0) {
            var2.append("\u0000");
         }

         var2.append((String)var3.get(var1));
      }

      return var2.toString();
   }

   @Override
   public List<String> getValues() {
      return this.isNullSeperateMultipleValues() ? splitByNullSeperator((String)this.value) : splitV23((String)this.value);
   }

   public boolean isNullSeperateMultipleValues() {
      return this.isNullSeperateMultipleValues;
   }

   public void setNullSeperateMultipleValues(boolean var1) {
      this.isNullSeperateMultipleValues = var1;
   }
}
