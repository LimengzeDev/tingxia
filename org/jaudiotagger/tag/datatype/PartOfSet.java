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
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;
import org.jaudiotagger.tag.options.PadNumberOption;
import org.jaudiotagger.utils.EqualsUtil;

public class PartOfSet extends AbstractString {
   public PartOfSet(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public PartOfSet(PartOfSet var1) {
      super(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof PartOfSet)) {
         return false;
      } else {
         var1 = var1;
         return EqualsUtil.areEqual(this.value, var1.value);
      }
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

   public PartOfSet.PartOfSetValue getValue() {
      return (PartOfSet.PartOfSetValue)this.value;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Logger var4 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Reading from array from offset:");
      var3.append(var2);
      var4.finest(var3.toString());
      CharsetDecoder var11 = Charset.forName(this.getTextEncodingCharSet()).newDecoder();
      ByteBuffer var5 = ByteBuffer.wrap(var1, var2, var1.length - var2).slice();
      CharBuffer var9 = CharBuffer.allocate(var1.length - var2);
      var11.reset();
      CoderResult var7 = var11.decode(var5, var9, true);
      if (var7.isError()) {
         Logger var12 = logger;
         StringBuilder var6 = new StringBuilder();
         var6.append("Decoding error:");
         var6.append(var7.toString());
         var12.warning(var6.toString());
      }

      var11.flush(var9);
      ((Buffer)var9).flip();
      this.value = new PartOfSet.PartOfSetValue(var9.toString());
      this.setSize(var1.length - var2);
      Logger var10 = logger;
      StringBuilder var8 = new StringBuilder();
      var8.append("Read SizeTerminatedString:");
      var8.append(this.value);
      var8.append(" size:");
      var8.append(this.size);
      var10.config(var8.toString());
   }

   @Override
   public String toString() {
      return this.value.toString();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public byte[] writeByteArray() {
      String var2 = this.getValue().toString();
      String var1 = var2;

      label51: {
         CharacterCodingException var10000;
         label55: {
            label56: {
               try {
                  if (!TagOptionSingleton.getInstance().isRemoveTrailingTerminatorOnWrite()) {
                     break label56;
                  }
               } catch (CharacterCodingException var8) {
                  var10000 = var8;
                  boolean var10001 = false;
                  break label55;
               }

               var1 = var2;

               try {
                  if (var2.length() <= 0) {
                     break label56;
                  }
               } catch (CharacterCodingException var7) {
                  var10000 = var7;
                  boolean var16 = false;
                  break label55;
               }

               var1 = var2;

               try {
                  if (var2.charAt(var2.length() - 1) == 0) {
                     var1 = var2.substring(0, var2.length() - 1);
                  }
               } catch (CharacterCodingException var5) {
                  var10000 = var5;
                  boolean var17 = false;
                  break label55;
               }
            }

            try {
               var2 = this.getTextEncodingCharSet();
               if (var2.equals("UTF-16")) {
                  CharsetEncoder var13 = Charset.forName("UTF-16LE").newEncoder();
                  var13.onMalformedInput(CodingErrorAction.IGNORE);
                  var13.onUnmappableCharacter(CodingErrorAction.IGNORE);
                  StringBuilder var15 = new StringBuilder();
                  var15.append('\ufeff');
                  var15.append(var1);
                  ByteBuffer var14 = var13.encode(CharBuffer.wrap(var15.toString()));
                  var10 = new byte[var14.limit()];
                  var14.get(var10, 0, var14.limit());
                  break label51;
               }
            } catch (CharacterCodingException var6) {
               var10000 = var6;
               boolean var18 = false;
               break label55;
            }

            try {
               CharsetEncoder var12 = Charset.forName(var2).newEncoder();
               ByteBuffer var3 = var12.encode(CharBuffer.wrap(var1));
               var12.onMalformedInput(CodingErrorAction.IGNORE);
               var12.onUnmappableCharacter(CodingErrorAction.IGNORE);
               var10 = new byte[var3.limit()];
               var3.get(var10, 0, var3.limit());
               break label51;
            } catch (CharacterCodingException var4) {
               var10000 = var4;
               boolean var19 = false;
            }
         }

         CharacterCodingException var9 = var10000;
         logger.severe(var9.getMessage());
         throw new RuntimeException(var9);
      }

      this.setSize(var10.length);
      return var10;
   }

   public static class PartOfSetValue {
      private static final String SEPARATOR = "/";
      private static final Pattern trackNoPattern = Pattern.compile("([0-9]+)(.*)", 2);
      private static final Pattern trackNoPatternWithTotalCount = Pattern.compile("([0-9]+)/([0-9]+)(.*)", 2);
      private Integer count;
      private String extra;
      private String rawCount;
      private String rawText;
      private String rawTotal;
      private Integer total;

      public PartOfSetValue() {
         this.rawText = "";
      }

      public PartOfSetValue(Integer var1, Integer var2) {
         this.count = var1;
         this.rawCount = var1.toString();
         this.total = var2;
         this.rawTotal = var2.toString();
         this.resetValueFromCounts();
      }

      public PartOfSetValue(String var1) {
         this.rawText = var1;
         this.initFromValue(var1);
      }

      private void initFromValue(String var1) {
         try {
            Matcher var2 = trackNoPatternWithTotalCount.matcher(var1);
            if (var2.matches()) {
               this.extra = var2.group(3);
               this.count = Integer.parseInt(var2.group(1));
               this.rawCount = var2.group(1);
               this.total = Integer.parseInt(var2.group(2));
               this.rawTotal = var2.group(2);
               return;
            }

            Matcher var4 = trackNoPattern.matcher(var1);
            if (var4.matches()) {
               this.extra = var4.group(2);
               this.count = Integer.parseInt(var4.group(1));
               this.rawCount = var4.group(1);
            }
         } catch (NumberFormatException var3) {
            this.count = 0;
         }
      }

      private void padNumber(StringBuffer var1, Integer var2, PadNumberOption var3) {
         if (var2 != null) {
            if (var3 == PadNumberOption.PAD_ONE_ZERO) {
               if (var2 > 0 && var2 < 10) {
                  var1.append("0");
                  var1.append(var2);
               } else {
                  var1.append(var2.intValue());
               }
            } else if (var3 == PadNumberOption.PAD_TWO_ZERO) {
               if (var2 > 0 && var2 < 10) {
                  var1.append("00");
                  var1.append(var2);
               } else if (var2 > 9 && var2 < 100) {
                  var1.append("0");
                  var1.append(var2);
               } else {
                  var1.append(var2.intValue());
               }
            } else if (var3 == PadNumberOption.PAD_THREE_ZERO) {
               if (var2 > 0 && var2 < 10) {
                  var1.append("000");
                  var1.append(var2);
               } else if (var2 > 9 && var2 < 100) {
                  var1.append("00");
                  var1.append(var2);
               } else if (var2 > 99 && var2 < 1000) {
                  var1.append("0");
                  var1.append(var2);
               } else {
                  var1.append(var2.intValue());
               }
            }
         }
      }

      private void resetValueFromCounts() {
         StringBuffer var1 = new StringBuffer();
         String var2 = this.rawCount;
         if (var2 != null) {
            var1.append(var2);
         } else {
            var1.append("0");
         }

         if (this.rawTotal != null) {
            StringBuilder var3 = new StringBuilder();
            var3.append("/");
            var3.append(this.rawTotal);
            var1.append(var3.toString());
         }

         var2 = this.extra;
         if (var2 != null) {
            var1.append(var2);
         }

         this.rawText = var1.toString();
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof PartOfSet.PartOfSetValue)) {
            return false;
         } else {
            var1 = var1;
            if (!EqualsUtil.areEqual(this.getCount(), var1.getCount()) || !EqualsUtil.areEqual(this.getTotal(), var1.getTotal())) {
               var2 = false;
            }

            return var2;
         }
      }

      public Integer getCount() {
         return this.count;
      }

      public String getCountAsText() {
         StringBuffer var1 = new StringBuffer();
         if (!TagOptionSingleton.getInstance().isPadNumbers()) {
            return this.rawCount;
         } else {
            this.padNumber(var1, this.count, TagOptionSingleton.getInstance().getPadNumberTotalLength());
            return var1.toString();
         }
      }

      public String getRawValue() {
         return this.rawText;
      }

      public Integer getTotal() {
         return this.total;
      }

      public String getTotalAsText() {
         StringBuffer var1 = new StringBuffer();
         if (!TagOptionSingleton.getInstance().isPadNumbers()) {
            return this.rawTotal;
         } else {
            this.padNumber(var1, this.total, TagOptionSingleton.getInstance().getPadNumberTotalLength());
            return var1.toString();
         }
      }

      public void setCount(Integer var1) {
         this.count = var1;
         this.rawCount = var1.toString();
         this.resetValueFromCounts();
      }

      public void setCount(String var1) {
         try {
            this.count = Integer.parseInt(var1);
            this.rawCount = var1;
            this.resetValueFromCounts();
         } catch (NumberFormatException var2) {
         }
      }

      public void setRawValue(String var1) {
         this.rawText = var1;
         this.initFromValue(var1);
      }

      public void setTotal(Integer var1) {
         this.total = var1;
         this.rawTotal = var1.toString();
         this.resetValueFromCounts();
      }

      public void setTotal(String var1) {
         try {
            this.total = Integer.parseInt(var1);
            this.rawTotal = var1;
            this.resetValueFromCounts();
         } catch (NumberFormatException var2) {
         }
      }

      @Override
      public String toString() {
         StringBuffer var1 = new StringBuffer();
         if (!TagOptionSingleton.getInstance().isPadNumbers()) {
            return this.rawText;
         } else {
            Integer var2 = this.count;
            if (var2 != null) {
               this.padNumber(var1, var2, TagOptionSingleton.getInstance().getPadNumberTotalLength());
            } else if (this.total != null) {
               this.padNumber(var1, 0, TagOptionSingleton.getInstance().getPadNumberTotalLength());
            }

            if (this.total != null) {
               var1.append("/");
               this.padNumber(var1, this.total, TagOptionSingleton.getInstance().getPadNumberTotalLength());
            }

            String var3 = this.extra;
            if (var3 != null) {
               var1.append(var3);
            }

            return var1.toString();
         }
      }
   }
}
