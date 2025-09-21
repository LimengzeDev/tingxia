package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.RyuDouble;
import com.alibaba.fastjson.util.RyuFloat;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.List;

public final class SerializeWriter extends Writer {
   private static int BUFFER_THRESHOLD = 131072;
   private static final char[] VALUE_FALSE = ":false".toCharArray();
   private static final char[] VALUE_TRUE = ":true".toCharArray();
   private static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
   private static final ThreadLocal<byte[]> bytesBufLocal = new ThreadLocal<>();
   static final int nonDirectFeatures;
   protected boolean beanToArray;
   protected boolean browserSecure;
   protected char[] buf;
   protected int count;
   protected boolean disableCircularReferenceDetect;
   protected int features;
   protected char keySeperator;
   protected int maxBufSize = -1;
   protected boolean notWriteDefaultValue;
   protected boolean quoteFieldNames;
   protected long sepcialBits;
   protected boolean sortField;
   protected boolean useSingleQuotes;
   protected boolean writeDirect;
   protected boolean writeEnumUsingName;
   protected boolean writeEnumUsingToString;
   protected boolean writeNonStringValueAsString;
   private final Writer writer;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      label117: {
         String var1;
         try {
            var1 = IOUtils.getStringProperty("fastjson.serializer_buffer_threshold");
         } catch (Throwable var13) {
            boolean var10001 = false;
            break label117;
         }

         label102:
         if (var1 != null) {
            int var0;
            try {
               if (var1.length() <= 0) {
                  break label102;
               }

               var0 = Integer.parseInt(var1);
            } catch (Throwable var12) {
               boolean var14 = false;
               break label102;
            }

            if (var0 >= 64 && var0 <= 65536) {
               label104:
               try {
                  BUFFER_THRESHOLD = var0 * 1024;
               } catch (Throwable var11) {
                  boolean var15 = false;
                  break label104;
               }
            }
         }
      }

      nonDirectFeatures = SerializerFeature.UseSingleQuotes.mask
         | 0
         | SerializerFeature.BrowserCompatible.mask
         | SerializerFeature.PrettyFormat.mask
         | SerializerFeature.WriteEnumUsingToString.mask
         | SerializerFeature.WriteNonStringValueAsString.mask
         | SerializerFeature.WriteSlashAsSpecial.mask
         | SerializerFeature.IgnoreErrorGetter.mask
         | SerializerFeature.WriteClassName.mask
         | SerializerFeature.NotWriteDefaultValue.mask;
   }

   public SerializeWriter() {
      this((Writer)null);
   }

   public SerializeWriter(int var1) {
      this(null, var1);
   }

   public SerializeWriter(Writer var1) {
      this(var1, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
   }

   public SerializeWriter(Writer var1, int var2) {
      this.writer = var1;
      if (var2 > 0) {
         this.buf = new char[var2];
         this.computeFeatures();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Negative initial size: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public SerializeWriter(Writer var1, int var2, SerializerFeature... var3) {
      this.writer = var1;
      ThreadLocal var6 = bufLocal;
      char[] var7 = (char[])var6.get();
      this.buf = var7;
      if (var7 != null) {
         var6.set(null);
      } else {
         this.buf = new char[2048];
      }

      int var5 = var3.length;

      for (int var4 = 0; var4 < var5; var4++) {
         var2 |= var3[var4].getMask();
      }

      this.features = var2;
      this.computeFeatures();
   }

   public SerializeWriter(Writer var1, SerializerFeature... var2) {
      this(var1, 0, var2);
   }

   public SerializeWriter(SerializerFeature... var1) {
      this(null, var1);
   }

   private int encodeToUTF8(OutputStream var1) throws IOException {
      int var2 = (int)((double)this.count * 3.0);
      ThreadLocal var5 = bytesBufLocal;
      byte[] var4 = (byte[])var5.get();
      byte[] var3 = var4;
      if (var4 == null) {
         var3 = new byte[8192];
         var5.set(var3);
      }

      if (var3.length < var2) {
         var4 = new byte[var2];
      } else {
         var4 = var3;
      }

      var2 = IOUtils.encodeUTF8(this.buf, 0, this.count, var4);
      var1.write(var4, 0, var2);
      if (var4 != var3 && var4.length <= BUFFER_THRESHOLD) {
         var5.set(var4);
      }

      return var2;
   }

   private byte[] encodeToUTF8Bytes() {
      int var1 = (int)((double)this.count * 3.0);
      ThreadLocal var4 = bytesBufLocal;
      byte[] var3 = (byte[])var4.get();
      byte[] var2 = var3;
      if (var3 == null) {
         var2 = new byte[8192];
         var4.set(var2);
      }

      if (var2.length < var1) {
         var3 = new byte[var1];
      } else {
         var3 = var2;
      }

      var1 = IOUtils.encodeUTF8(this.buf, 0, this.count, var3);
      byte[] var5 = new byte[var1];
      System.arraycopy(var3, 0, var5, 0, var1);
      if (var3 != var2 && var3.length <= BUFFER_THRESHOLD) {
         var4.set(var3);
      }

      return var5;
   }

   private void writeEnumFieldValue(char var1, String var2, String var3) {
      if (this.useSingleQuotes) {
         this.writeFieldValue(var1, var2, var3);
      } else {
         this.writeFieldValueStringWithDoubleQuote(var1, var2, var3);
      }
   }

   private void writeKeyWithSingleQuoteIfHasSpecial(String var1) {
      byte[] var12 = IOUtils.specicalFlags_singleQuotes;
      int var5 = var1.length();
      int var2 = this.count;
      int var3 = 1;
      int var9 = var2 + var5 + 1;
      var2 = this.buf.length;
      int var4 = 0;
      if (var9 > var2) {
         if (this.writer != null) {
            if (var5 == 0) {
               this.write(39);
               this.write(39);
               this.write(58);
               return;
            }

            var2 = 0;

            while (true) {
               if (var2 >= var5) {
                  var25 = false;
                  break;
               }

               char var34 = var1.charAt(var2);
               if (var34 < var12.length && var12[var34] != 0) {
                  var25 = (boolean)var3;
                  break;
               }

               var2++;
            }

            var3 = var4;
            if (var25) {
               this.write(39);
               var3 = var4;
            }

            for (; var3 < var5; var3++) {
               char var32 = var1.charAt(var3);
               if (var32 < var12.length && var12[var32] != 0) {
                  this.write(92);
                  this.write(IOUtils.replaceChars[var32]);
               } else {
                  this.write(var32);
               }
            }

            if (var25) {
               this.write(39);
            }

            this.write(58);
            return;
         }

         this.expandCapacity(var9);
      }

      if (var5 == 0) {
         var2 = this.count;
         if (var2 + 3 > this.buf.length) {
            this.expandCapacity(var2 + 3);
         }

         char[] var19 = this.buf;
         var3 = this.count;
         var2 = var3 + 1;
         this.count = var2;
         var19[var3] = '\'';
         var3 = var2 + 1;
         this.count = var3;
         var19[var2] = '\'';
         this.count = var3 + 1;
         var19[var3] = ':';
      } else {
         int var10 = this.count;
         int var6 = var10 + var5;
         var1.getChars(0, var5, this.buf, var10);
         this.count = var9;
         var2 = var10;
         boolean var7 = false;

         while (var2 < var6) {
            char[] var13 = this.buf;
            char var11 = var13[var2];
            var5 = var2;
            boolean var8 = var7;
            var4 = var9;
            var3 = var6;
            if (var11 < var12.length) {
               var5 = var2;
               var8 = var7;
               var4 = var9;
               var3 = var6;
               if (var12[var11] != 0) {
                  if (!var7) {
                     var4 = var9 + 3;
                     if (var4 > var13.length) {
                        this.expandCapacity(var4);
                     }

                     this.count = var4;
                     char[] var14 = this.buf;
                     var3 = var2 + 1;
                     System.arraycopy(var14, var3, var14, var2 + 3, var6 - var2 - 1);
                     char[] var15 = this.buf;
                     System.arraycopy(var15, 0, var15, 1, var2);
                     char[] var16 = this.buf;
                     var16[var10] = '\'';
                     var16[var3] = '\\';
                     var5 = var3 + 1;
                     var16[var5] = IOUtils.replaceChars[var11];
                     var3 = var6 + 2;
                     this.buf[this.count - 2] = '\'';
                     var8 = true;
                  } else {
                     var4 = var9 + 1;
                     if (var4 > var13.length) {
                        this.expandCapacity(var4);
                     }

                     this.count = var4;
                     char[] var17 = this.buf;
                     var5 = var2 + 1;
                     System.arraycopy(var17, var5, var17, var2 + 2, var6 - var2);
                     char[] var18 = this.buf;
                     var18[var2] = '\\';
                     var18[var5] = IOUtils.replaceChars[var11];
                     var3 = var6 + 1;
                     var8 = var7;
                  }
               }
            }

            var2 = var5 + 1;
            var7 = var8;
            var9 = var4;
            var6 = var3;
         }

         this.buf[var9 - 1] = ':';
      }
   }

   public SerializeWriter append(char var1) {
      this.write(var1);
      return this;
   }

   public SerializeWriter append(CharSequence var1) {
      String var2;
      if (var1 == null) {
         var2 = "null";
      } else {
         var2 = var1.toString();
      }

      this.write(var2, 0, var2.length());
      return this;
   }

   public SerializeWriter append(CharSequence var1, int var2, int var3) {
      Object var4 = var1;
      if (var1 == null) {
         var4 = "null";
      }

      String var5 = var4.subSequence(var2, var3).toString();
      this.write(var5, 0, var5.length());
      return this;
   }

   @Override
   public void close() {
      if (this.writer != null && this.count > 0) {
         this.flush();
      }

      char[] var1 = this.buf;
      if (var1.length <= BUFFER_THRESHOLD) {
         bufLocal.set(var1);
      }

      this.buf = null;
   }

   protected void computeFeatures() {
      int var3 = this.features;
      int var2 = SerializerFeature.QuoteFieldNames.mask;
      boolean var5 = true;
      boolean var4;
      if ((var3 & var2) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.quoteFieldNames = var4;
      if ((this.features & SerializerFeature.UseSingleQuotes.mask) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.useSingleQuotes = var4;
      if ((this.features & SerializerFeature.SortField.mask) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.sortField = var4;
      if ((this.features & SerializerFeature.DisableCircularReferenceDetect.mask) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.disableCircularReferenceDetect = var4;
      if ((this.features & SerializerFeature.BeanToArray.mask) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.beanToArray = var4;
      if ((this.features & SerializerFeature.WriteNonStringValueAsString.mask) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.writeNonStringValueAsString = var4;
      if ((this.features & SerializerFeature.NotWriteDefaultValue.mask) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.notWriteDefaultValue = var4;
      if ((this.features & SerializerFeature.WriteEnumUsingName.mask) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.writeEnumUsingName = var4;
      if ((this.features & SerializerFeature.WriteEnumUsingToString.mask) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.writeEnumUsingToString = var4;
      if (!this.quoteFieldNames || (this.features & nonDirectFeatures) != 0 || !this.beanToArray && !this.writeEnumUsingName) {
         var4 = false;
      } else {
         var4 = true;
      }

      this.writeDirect = var4;
      byte var1;
      if (this.useSingleQuotes) {
         var1 = 39;
      } else {
         var1 = 34;
      }

      this.keySeperator = (char)var1;
      if ((this.features & SerializerFeature.BrowserSecure.mask) != 0) {
         var4 = var5;
      } else {
         var4 = false;
      }

      this.browserSecure = var4;
      long var6;
      if (var4) {
         var6 = 5764610843043954687L;
      } else if ((this.features & SerializerFeature.WriteSlashAsSpecial.mask) != 0) {
         var6 = 140758963191807L;
      } else {
         var6 = 21474836479L;
      }

      this.sepcialBits = var6;
   }

   public void config(SerializerFeature var1, boolean var2) {
      if (var2) {
         this.features = this.features | var1.getMask();
         if (var1 == SerializerFeature.WriteEnumUsingToString) {
            this.features = this.features & ~SerializerFeature.WriteEnumUsingName.getMask();
         } else if (var1 == SerializerFeature.WriteEnumUsingName) {
            this.features = this.features & ~SerializerFeature.WriteEnumUsingToString.getMask();
         }
      } else {
         int var3 = this.features;
         this.features = ~var1.getMask() & var3;
      }

      this.computeFeatures();
   }

   public void expandCapacity(int var1) {
      int var2 = this.maxBufSize;
      if (var2 != -1 && var1 >= var2) {
         StringBuilder var7 = new StringBuilder();
         var7.append("serialize exceeded MAX_OUTPUT_LENGTH=");
         var7.append(this.maxBufSize);
         var7.append(", minimumCapacity=");
         var7.append(var1);
         throw new JSONException(var7.toString());
      } else {
         char[] var4 = this.buf;
         var2 = var4.length + (var4.length >> 1) + 1;
         if (var2 >= var1) {
            var1 = var2;
         }

         char[] var3 = new char[var1];
         System.arraycopy(var4, 0, var3, 0, this.count);
         if (this.buf.length < BUFFER_THRESHOLD) {
            ThreadLocal var5 = bufLocal;
            var4 = (char[])var5.get();
            if (var4 == null || var4.length < this.buf.length) {
               var5.set(this.buf);
            }
         }

         this.buf = var3;
      }
   }

   @Override
   public void flush() {
      Writer var1 = this.writer;
      if (var1 != null) {
         try {
            var1.write(this.buf, 0, this.count);
            this.writer.flush();
         } catch (IOException var2) {
            throw new JSONException(var2.getMessage(), var2);
         }

         this.count = 0;
      }
   }

   public int getBufferLength() {
      return this.buf.length;
   }

   public int getMaxBufSize() {
      return this.maxBufSize;
   }

   public boolean isEnabled(int var1) {
      boolean var2;
      if ((var1 & this.features) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isEnabled(SerializerFeature var1) {
      int var2 = this.features;
      boolean var3;
      if ((var1.mask & var2) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean isNotWriteDefaultValue() {
      return this.notWriteDefaultValue;
   }

   public boolean isSortField() {
      return this.sortField;
   }

   public void reset() {
      this.count = 0;
   }

   public void setMaxBufSize(int var1) {
      if (var1 >= this.buf.length) {
         this.maxBufSize = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("must > ");
         var2.append(this.buf.length);
         throw new JSONException(var2.toString());
      }
   }

   public int size() {
      return this.count;
   }

   public byte[] toBytes(String var1) {
      Charset var2;
      if (var1 != null && !"UTF-8".equals(var1)) {
         var2 = Charset.forName(var1);
      } else {
         var2 = IOUtils.UTF8;
      }

      return this.toBytes(var2);
   }

   public byte[] toBytes(Charset var1) {
      if (this.writer == null) {
         return var1 == IOUtils.UTF8 ? this.encodeToUTF8Bytes() : new String(this.buf, 0, this.count).getBytes(var1);
      } else {
         throw new UnsupportedOperationException("writer not null");
      }
   }

   public char[] toCharArray() {
      if (this.writer == null) {
         int var1 = this.count;
         char[] var2 = new char[var1];
         System.arraycopy(this.buf, 0, var2, 0, var1);
         return var2;
      } else {
         throw new UnsupportedOperationException("writer not null");
      }
   }

   public char[] toCharArrayForSpringWebSocket() {
      if (this.writer == null) {
         int var1 = this.count;
         char[] var2 = new char[var1 - 2];
         System.arraycopy(this.buf, 1, var2, 0, var1 - 2);
         return var2;
      } else {
         throw new UnsupportedOperationException("writer not null");
      }
   }

   @Override
   public String toString() {
      return new String(this.buf, 0, this.count);
   }

   @Override
   public void write(int var1) {
      int var2;
      label14: {
         int var3 = this.count;
         var2 = 1;
         if (++var3 > this.buf.length) {
            if (this.writer != null) {
               this.flush();
               break label14;
            }

            this.expandCapacity(var3);
         }

         var2 = var3;
      }

      this.buf[this.count] = (char)var1;
      this.count = var2;
   }

   @Override
   public void write(String var1) {
      if (var1 == null) {
         this.writeNull();
      } else {
         this.write(var1, 0, var1.length());
      }
   }

   @Override
   public void write(String var1, int var2, int var3) {
      int var7 = this.count + var3;
      int var4 = var7;
      int var5 = var2;
      int var6 = var3;
      if (var7 > this.buf.length) {
         var4 = var2;
         var5 = var3;
         if (this.writer == null) {
            this.expandCapacity(var7);
            var4 = var7;
            var5 = var2;
            var6 = var3;
         } else {
            while (true) {
               char[] var8 = this.buf;
               var3 = var8.length;
               var2 = this.count;
               var6 = var3 - var2;
               var3 = var4 + var6;
               var1.getChars(var4, var3, var8, var2);
               this.count = this.buf.length;
               this.flush();
               var2 = var5 - var6;
               if (var2 <= this.buf.length) {
                  var4 = var2;
                  var5 = var3;
                  var6 = var2;
                  break;
               }

               var4 = var3;
               var5 = var2;
            }
         }
      }

      var1.getChars(var5, var6 + var5, this.buf, this.count);
      this.count = var4;
   }

   public void write(List<String> var1) {
      if (var1.isEmpty()) {
         this.write("[]");
      } else {
         int var6 = this.count;
         int var7 = var1.size();
         int var4 = var6;
         int var3 = 0;

         while (var3 < var7) {
            String var9 = (String)var1.get(var3);
            boolean var2;
            if (var9 == null) {
               var2 = 1;
            } else {
               int var8 = var9.length();
               int var5 = 0;

               for (var2 = 0; var5 < var8; var5++) {
                  var2 = var9.charAt(var5);
                  if (var2 >= ' ' && var2 <= '~' && var2 != '"' && var2 != '\\') {
                     var2 = 0;
                  } else {
                     var2 = 1;
                  }

                  if (var2) {
                     break;
                  }
               }
            }

            if (var2) {
               this.count = var6;
               this.write(91);

               for (int var15 = 0; var15 < var1.size(); var15++) {
                  var9 = (String)var1.get(var15);
                  if (var15 != 0) {
                     this.write(44);
                  }

                  if (var9 == null) {
                     this.write("null");
                  } else {
                     this.writeStringWithDoubleQuote(var9, '\u0000');
                  }
               }

               this.write(93);
               return;
            }

            int var17 = var9.length() + var4 + 3;
            var2 = var17;
            if (var3 == var1.size() - 1) {
               var2 = var17 + 1;
            }

            if (var2 > this.buf.length) {
               this.count = var4;
               this.expandCapacity(var2);
            }

            if (var3 == 0) {
               char[] var10 = this.buf;
               var2 = var4 + 1;
               var10[var4] = '[';
            } else {
               char[] var19 = this.buf;
               var2 = var4 + 1;
               var19[var4] = ',';
            }

            char[] var20 = this.buf;
            var4 = var2 + 1;
            var20[var2] = '"';
            var9.getChars(0, var9.length(), this.buf, var4);
            var2 = var4 + var9.length();
            this.buf[var2] = '"';
            var3++;
            var4 = var2 + 1;
         }

         this.buf[var4] = ']';
         this.count = var4 + 1;
      }
   }

   public void write(boolean var1) {
      if (var1) {
         this.write("true");
      } else {
         this.write("false");
      }
   }

   @Override
   public void write(char[] var1, int var2, int var3) {
      if (var2 >= 0 && var2 <= var1.length && var3 >= 0) {
         int var4 = var2 + var3;
         if (var4 <= var1.length && var4 >= 0) {
            if (var3 == 0) {
               return;
            }

            int var7 = this.count + var3;
            int var6 = var7;
            int var5 = var2;
            var4 = var3;
            if (var7 > this.buf.length) {
               var5 = var2;
               var4 = var3;
               if (this.writer == null) {
                  this.expandCapacity(var7);
                  var6 = var7;
                  var5 = var2;
                  var4 = var3;
               } else {
                  do {
                     char[] var8 = this.buf;
                     int var11 = var8.length;
                     int var9 = this.count;
                     int var12 = var11 - var9;
                     System.arraycopy(var1, var5, var8, var9, var12);
                     this.count = this.buf.length;
                     this.flush();
                     var2 = var4 - var12;
                     var3 = var5 + var12;
                     var5 = var3;
                     var4 = var2;
                  } while (var2 > this.buf.length);

                  var6 = var2;
                  var4 = var2;
                  var5 = var3;
               }
            }

            System.arraycopy(var1, var5, this.buf, this.count, var4);
            this.count = var6;
            return;
         }
      }

      throw new IndexOutOfBoundsException();
   }

   public void writeByteArray(byte[] var1) {
      if (this.isEnabled(SerializerFeature.WriteClassName.mask)) {
         this.writeHex(var1);
      } else {
         int var9 = var1.length;
         boolean var13 = this.useSingleQuotes;
         byte var2;
         if (var13) {
            var2 = 39;
         } else {
            var2 = 34;
         }

         if (var9 == 0) {
            String var17;
            if (var13) {
               var17 = "''";
            } else {
               var17 = "\"\"";
            }

            this.write(var17);
         } else {
            char[] var14 = IOUtils.CA;
            int var8 = var9 / 3 * 3;
            int var7 = var9 - 1;
            int var4 = var7 / 3;
            int var11 = this.count;
            int var10 = (var4 + 1 << 2) + var11 + 2;
            var4 = this.buf.length;
            int var6 = 0;
            int var5 = 0;
            if (var10 > var4) {
               if (this.writer != null) {
                  this.write(var2);

                  for (int var24 = 0; var24 < var8; var24++) {
                     var6 = var24 + 1;
                     byte var36 = var1[var24];
                     var24 = var6 + 1;
                     var6 = (var36 & 255) << 16 | (var1[var6] & 255) << 8 | var1[var24] & 255;
                     this.write(var14[var6 >>> 18 & 63]);
                     this.write(var14[var6 >>> 12 & 63]);
                     this.write(var14[var6 >>> 6 & 63]);
                     this.write(var14[var6 & 63]);
                  }

                  var6 = var9 - var8;
                  if (var6 > 0) {
                     byte var35 = var1[var8];
                     var4 = var5;
                     if (var6 == 2) {
                        var4 = (var1[var7] & 255) << 2;
                     }

                     var4 = (var35 & 255) << 10 | var4;
                     this.write(var14[var4 >> 12]);
                     this.write(var14[var4 >>> 6 & 63]);
                     char var27;
                     if (var6 == 2) {
                        var27 = var14[var4 & 63];
                     } else {
                        var27 = '=';
                     }

                     this.write(var27);
                     this.write(61);
                  }

                  this.write(var2);
                  return;
               }

               this.expandCapacity(var10);
            }

            this.count = var10;
            char[] var15 = this.buf;
            var4 = var11 + 1;
            var15[var11] = (char)var2;

            for (int var29 = 0; var29 < var8; var29++) {
               var11 = var29 + 1;
               int var12 = var1[var29];
               var29 = var11 + 1;
               var11 = (var12 & 0xFF) << 16 | (var1[var11] & 255) << 8 | var1[var29] & 255;
               var15 = this.buf;
               var12 = var4 + 1;
               var15[var4] = var14[var11 >>> 18 & 63];
               var4 = var12 + 1;
               var15[var12] = var14[var11 >>> 12 & 63];
               var12 = var4 + 1;
               var15[var4] = var14[var11 >>> 6 & 63];
               var4 = var12 + 1;
               var15[var12] = var14[var11 & 63];
            }

            var5 = var9 - var8;
            if (var5 > 0) {
               byte var34 = var1[var8];
               var4 = var6;
               if (var5 == 2) {
                  var4 = (var1[var7] & 255) << 2;
               }

               var4 = (var34 & 255) << 10 | var4;
               char[] var16 = this.buf;
               var16[var10 - 5] = var14[var4 >> 12];
               var16[var10 - 4] = var14[var4 >>> 6 & 63];
               char var3;
               if (var5 == 2) {
                  var3 = var14[var4 & 63];
               } else {
                  var3 = '=';
               }

               var16[var10 - 3] = var3;
               var16[var10 - 2] = '=';
            }

            this.buf[var10 - 1] = (char)var2;
         }
      }
   }

   public void writeDouble(double var1, boolean var3) {
      if (!Double.isNaN(var1) && !Double.isInfinite(var1)) {
         int var4 = this.count + 24;
         if (var4 > this.buf.length) {
            if (this.writer != null) {
               String var5 = RyuDouble.toString(var1);
               this.write(var5, 0, var5.length());
               if (var3 && this.isEnabled(SerializerFeature.WriteClassName)) {
                  this.write(68);
               }

               return;
            }

            this.expandCapacity(var4);
         }

         var4 = RyuDouble.toString(var1, this.buf, this.count);
         this.count += var4;
         if (var3 && this.isEnabled(SerializerFeature.WriteClassName)) {
            this.write(68);
         }
      } else {
         this.writeNull();
      }
   }

   public void writeEnum(Enum<?> var1) {
      if (var1 == null) {
         this.writeNull();
      } else {
         String var3 = null;
         if (this.writeEnumUsingName && !this.writeEnumUsingToString) {
            var3 = var1.name();
         } else if (this.writeEnumUsingToString) {
            var3 = var1.toString();
         }

         if (var3 != null) {
            byte var2;
            if (this.isEnabled(SerializerFeature.UseSingleQuotes)) {
               var2 = 39;
            } else {
               var2 = 34;
            }

            this.write(var2);
            this.write(var3);
            this.write(var2);
         } else {
            this.writeInt(var1.ordinal());
         }
      }
   }

   public void writeFieldName(String var1) {
      this.writeFieldName(var1, false);
   }

   public void writeFieldName(String var1, boolean var2) {
      if (var1 == null) {
         this.write("null:");
      } else {
         if (this.useSingleQuotes) {
            if (this.quoteFieldNames) {
               this.writeStringWithSingleQuote(var1);
               this.write(58);
            } else {
               this.writeKeyWithSingleQuoteIfHasSpecial(var1);
            }
         } else if (this.quoteFieldNames) {
            this.writeStringWithDoubleQuote(var1, ':');
         } else {
            int var3 = var1.length();
            boolean var6 = true;
            boolean var7;
            if (var3 == 0) {
               var7 = true;
            } else {
               var7 = false;
            }

            for (int var4 = 0; var4 < var1.length(); var4++) {
               char var5 = var1.charAt(var4);
               boolean var8;
               if ((var5 >= '@' || (this.sepcialBits & 1L << var5) == 0L) && var5 != '\\') {
                  var8 = false;
               } else {
                  var8 = true;
               }

               if (var8) {
                  var7 = var6;
                  break;
               }
            }

            if (var7) {
               this.writeStringWithDoubleQuote(var1, ':');
            } else {
               this.write(var1);
               this.write(58);
            }
         }
      }
   }

   public void writeFieldNameDirect(String var1) {
      int var2 = var1.length();
      int var4 = this.count + var2 + 3;
      if (var4 > this.buf.length) {
         this.expandCapacity(var4);
      }

      int var3 = this.count;
      char[] var5 = this.buf;
      var5[var3] = '"';
      var1.getChars(0, var2, var5, var3 + 1);
      this.count = var4;
      char[] var6 = this.buf;
      var6[var4 - 2] = '"';
      var6[var4 - 1] = ':';
   }

   public void writeFieldValue(char var1, String var2, char var3) {
      this.write(var1);
      this.writeFieldName(var2);
      if (var3 == 0) {
         this.writeString("\u0000");
      } else {
         this.writeString(Character.toString(var3));
      }
   }

   public void writeFieldValue(char var1, String var2, double var3) {
      this.write(var1);
      this.writeFieldName(var2);
      this.writeDouble(var3, false);
   }

   public void writeFieldValue(char var1, String var2, float var3) {
      this.write(var1);
      this.writeFieldName(var2);
      this.writeFloat(var3, false);
   }

   public void writeFieldValue(char var1, String var2, int var3) {
      if (var3 != Integer.MIN_VALUE && this.quoteFieldNames) {
         int var4;
         if (var3 < 0) {
            var4 = IOUtils.stringSize(-var3) + 1;
         } else {
            var4 = IOUtils.stringSize(var3);
         }

         int var5 = var2.length();
         int var6 = this.count + var5 + 4 + var4;
         if (var6 > this.buf.length) {
            if (this.writer != null) {
               this.write(var1);
               this.writeFieldName(var2);
               this.writeInt(var3);
               return;
            }

            this.expandCapacity(var6);
         }

         var4 = this.count;
         this.count = var6;
         char[] var7 = this.buf;
         var7[var4] = var1;
         var6 = var4 + var5 + 1;
         var7[var4 + 1] = this.keySeperator;
         var2.getChars(0, var5, var7, var4 + 2);
         char[] var8 = this.buf;
         var8[var6 + 1] = this.keySeperator;
         var8[var6 + 2] = ':';
         IOUtils.getChars(var3, this.count, var8);
      } else {
         this.write(var1);
         this.writeFieldName(var2);
         this.writeInt(var3);
      }
   }

   public void writeFieldValue(char var1, String var2, long var3) {
      if (var3 != Long.MIN_VALUE && this.quoteFieldNames && !this.isEnabled(SerializerFeature.BrowserCompatible.mask)) {
         int var5;
         if (var3 < 0L) {
            var5 = IOUtils.stringSize(-var3) + 1;
         } else {
            var5 = IOUtils.stringSize(var3);
         }

         int var6 = var2.length();
         int var7 = this.count + var6 + 4 + var5;
         if (var7 > this.buf.length) {
            if (this.writer != null) {
               this.write(var1);
               this.writeFieldName(var2);
               this.writeLong(var3);
               return;
            }

            this.expandCapacity(var7);
         }

         var5 = this.count;
         this.count = var7;
         char[] var8 = this.buf;
         var8[var5] = var1;
         var7 = var5 + var6 + 1;
         var8[var5 + 1] = this.keySeperator;
         var2.getChars(0, var6, var8, var5 + 2);
         char[] var9 = this.buf;
         var9[var7 + 1] = this.keySeperator;
         var9[var7 + 2] = ':';
         IOUtils.getChars(var3, this.count, var9);
      } else {
         this.write(var1);
         this.writeFieldName(var2);
         this.writeLong(var3);
      }
   }

   public void writeFieldValue(char var1, String var2, Enum<?> var3) {
      if (var3 == null) {
         this.write(var1);
         this.writeFieldName(var2);
         this.writeNull();
      } else {
         if (this.writeEnumUsingName && !this.writeEnumUsingToString) {
            this.writeEnumFieldValue(var1, var2, var3.name());
         } else if (this.writeEnumUsingToString) {
            this.writeEnumFieldValue(var1, var2, var3.toString());
         } else {
            this.writeFieldValue(var1, var2, var3.ordinal());
         }
      }
   }

   public void writeFieldValue(char var1, String var2, String var3) {
      if (this.quoteFieldNames) {
         if (this.useSingleQuotes) {
            this.write(var1);
            this.writeFieldName(var2);
            if (var3 == null) {
               this.writeNull();
            } else {
               this.writeString(var3);
            }
         } else if (this.isEnabled(SerializerFeature.BrowserCompatible)) {
            this.write(var1);
            this.writeStringWithDoubleQuote(var2, ':');
            this.writeStringWithDoubleQuote(var3, '\u0000');
         } else {
            this.writeFieldValueStringWithDoubleQuoteCheck(var1, var2, var3);
         }
      } else {
         this.write(var1);
         this.writeFieldName(var2);
         if (var3 == null) {
            this.writeNull();
         } else {
            this.writeString(var3);
         }
      }
   }

   public void writeFieldValue(char var1, String var2, BigDecimal var3) {
      this.write(var1);
      this.writeFieldName(var2);
      if (var3 == null) {
         this.writeNull();
      } else {
         var1 = var3.scale();
         if (this.isEnabled(SerializerFeature.WriteBigDecimalAsPlain) && var1 >= -100 && var1 < 100) {
            var2 = var3.toPlainString();
         } else {
            var2 = var3.toString();
         }

         this.write(var2);
      }
   }

   public void writeFieldValue(char var1, String var2, boolean var3) {
      if (!this.quoteFieldNames) {
         this.write(var1);
         this.writeFieldName(var2);
         this.write(var3);
      } else {
         byte var4;
         if (var3) {
            var4 = 4;
         } else {
            var4 = 5;
         }

         int var5 = var2.length();
         int var6 = this.count + var5 + 4 + var4;
         if (var6 > this.buf.length) {
            if (this.writer != null) {
               this.write(var1);
               this.writeString(var2);
               this.write(58);
               this.write(var3);
               return;
            }

            this.expandCapacity(var6);
         }

         var4 = this.count;
         this.count = var6;
         char[] var7 = this.buf;
         var7[var4] = var1;
         var6 = var4 + var5 + 1;
         var7[var4 + 1] = this.keySeperator;
         var2.getChars(0, var5, var7, var4 + 2);
         char[] var8 = this.buf;
         var8[var6 + 1] = this.keySeperator;
         if (var3) {
            System.arraycopy(VALUE_TRUE, 0, var8, var6 + 2, 5);
         } else {
            System.arraycopy(VALUE_FALSE, 0, var8, var6 + 2, 6);
         }
      }
   }

   public void writeFieldValueStringWithDoubleQuote(char var1, String var2, String var3) {
      int var5 = var2.length();
      int var6 = this.count;
      int var4 = var3.length();
      int var7 = var6 + var5 + var4 + 6;
      if (var7 > this.buf.length) {
         if (this.writer != null) {
            this.write(var1);
            this.writeStringWithDoubleQuote(var2, ':');
            this.writeStringWithDoubleQuote(var3, '\u0000');
            return;
         }

         this.expandCapacity(var7);
      }

      char[] var10 = this.buf;
      var6 = this.count;
      var10[var6] = var1;
      int var8 = var6 + 2;
      int var9 = var8 + var5;
      var10[var6 + 1] = '"';
      var2.getChars(0, var5, var10, var8);
      this.count = var7;
      char[] var11 = this.buf;
      var11[var9] = '"';
      var5 = var9 + 1;
      var6 = var5 + 1;
      var11[var5] = ':';
      var11[var6] = '"';
      var3.getChars(0, var4, var11, var6 + 1);
      this.buf[this.count - 1] = '"';
   }

   public void writeFieldValueStringWithDoubleQuoteCheck(char var1, String var2, String var3) {
      int var5 = var2.length();
      int var6 = this.count;
      int var4;
      int var7;
      if (var3 == null) {
         var7 = var6 + var5 + 8;
         var4 = 4;
      } else {
         var4 = var3.length();
         var7 = var6 + var5 + var4 + 6;
      }

      if (var7 > this.buf.length) {
         if (this.writer != null) {
            this.write(var1);
            this.writeStringWithDoubleQuote(var2, ':');
            this.writeStringWithDoubleQuote(var3, '\u0000');
            return;
         }

         this.expandCapacity(var7);
      }

      char[] var20 = this.buf;
      var6 = this.count;
      var20[var6] = var1;
      int var9 = var6 + 2;
      int var8 = var9 + var5;
      var20[var6 + 1] = '"';
      var2.getChars(0, var5, var20, var9);
      this.count = var7;
      char[] var22 = this.buf;
      var22[var8] = '"';
      var6 = var8 + 1;
      var5 = var6 + 1;
      var22[var6] = ':';
      if (var3 == null) {
         var4 = var5 + 1;
         var22[var5] = 'n';
         var5 = var4 + 1;
         var22[var4] = 'u';
         var22[var5] = 'l';
         var22[var5 + 1] = 'l';
      } else {
         int var17 = var5 + 1;
         var22[var5] = '"';
         int var19 = var17 + var4;
         var3.getChars(0, var4, var22, var17);
         int var83 = -1;
         var4 = var17;
         int var11 = 0;
         int var102 = 0;
         var5 = -1;
         int var10 = -1;

         while (var4 < var19) {
            int var12;
            int var13;
            char var14;
            int var15;
            int var16;
            label179: {
               char var18;
               label178: {
                  var18 = this.buf[var4];
                  byte var104;
                  if (var18 >= ']') {
                     var99 = (byte)var83;
                     var12 = var7;
                     var13 = var11;
                     var14 = (char)var102;
                     var15 = var5;
                     var16 = var10;
                     if (var18 < 127) {
                        break label179;
                     }

                     if (var18 != 8232 && var18 != 8233) {
                        var99 = (byte)var83;
                        var12 = var7;
                        var13 = var11;
                        var14 = (char)var102;
                        var15 = var5;
                        var16 = var10;
                        if (var18 >= 160) {
                           break label179;
                        }
                     }

                     var8 = var5;
                     if (var5 == var83) {
                        var8 = var4;
                     }

                     var5 = var11 + 1;
                     var102 = var7 + 4;
                     var7 = var8;
                     var8 = var5;
                     var104 = (byte)var83;
                  } else {
                     boolean var84;
                     if ((var18 >= '@' || (this.sepcialBits & 1L << var18) == 0L) && var18 != '\\') {
                        var84 = 0;
                     } else {
                        var84 = 1;
                     }

                     if (!var84) {
                        var99 = -1;
                        var16 = var10;
                        var15 = var5;
                        var14 = (char)var102;
                        var13 = var11;
                        var12 = var7;
                        break label179;
                     }

                     label166: {
                        var11++;
                        if (var18 != '(' && var18 != ')' && var18 != '<' && var18 != '>') {
                           var84 = var7;
                           if (var18 >= IOUtils.specicalFlags_doubleQuotes.length) {
                              break label166;
                           }

                           var84 = var7;
                           if (IOUtils.specicalFlags_doubleQuotes[var18] != 4) {
                              break label166;
                           }
                        }

                        var84 = var7 + 4;
                     }

                     byte var106 = -1;
                     var104 = var106;
                     var102 = var84;
                     var8 = var11;
                     var7 = var5;
                     if (var5 == -1) {
                        var5 = var4;
                        var99 = var106;
                        var102 = var84;
                        var83 = var11;
                        break label178;
                     }
                  }

                  var5 = var7;
                  var83 = var8;
                  var99 = var104;
               }

               var16 = var4;
               var14 = var18;
               var12 = var102;
               var13 = var83;
               var15 = var5;
            }

            var4++;
            var83 = var99;
            var7 = var12;
            var11 = var13;
            var102 = var14;
            var5 = var15;
            var10 = var16;
         }

         if (var11 > 0) {
            var4 = var7 + var11;
            if (var4 > this.buf.length) {
               this.expandCapacity(var4);
            }

            this.count = var4;
            if (var11 == 1) {
               if (var102 == 8232) {
                  var4 = var10 + 1;
                  char[] var23 = this.buf;
                  System.arraycopy(var23, var4, var23, var10 + 6, var19 - var10 - 1);
                  char[] var24 = this.buf;
                  var24[var10] = '\\';
                  var24[var4] = 'u';
                  var4++;
                  var24[var4] = '2';
                  var4++;
                  var24[var4] = '0';
                  var4++;
                  var24[var4] = '2';
                  var24[var4 + 1] = '8';
               } else if (var102 == 8233) {
                  var4 = var10 + 1;
                  char[] var25 = this.buf;
                  System.arraycopy(var25, var4, var25, var10 + 6, var19 - var10 - 1);
                  char[] var26 = this.buf;
                  var26[var10] = '\\';
                  var26[var4] = 'u';
                  var4++;
                  var26[var4] = '2';
                  var4++;
                  var26[var4] = '0';
                  var4++;
                  var26[var4] = '2';
                  var26[var4 + 1] = '9';
               } else if (var102 != 40 && var102 != 41 && var102 != 60 && var102 != 62) {
                  if (var102 < IOUtils.specicalFlags_doubleQuotes.length && IOUtils.specicalFlags_doubleQuotes[var102] == 4) {
                     var4 = var10 + 1;
                     char[] var32 = this.buf;
                     System.arraycopy(var32, var4, var32, var10 + 6, var19 - var10 - 1);
                     char[] var33 = this.buf;
                     var33[var10] = '\\';
                     var5 = var4 + 1;
                     var33[var4] = 'u';
                     var4 = var5 + 1;
                     var33[var5] = IOUtils.DIGITS[var102 >>> 12 & 15];
                     char[] var34 = this.buf;
                     var5 = var4 + 1;
                     var34[var4] = IOUtils.DIGITS[var102 >>> 8 & 15];
                     this.buf[var5] = IOUtils.DIGITS[var102 >>> 4 & 15];
                     this.buf[var5 + 1] = IOUtils.DIGITS[var102 & 15];
                  } else {
                     var4 = var10 + 1;
                     char[] var30 = this.buf;
                     System.arraycopy(var30, var4, var30, var10 + 2, var19 - var10 - 1);
                     char[] var31 = this.buf;
                     var31[var10] = '\\';
                     var31[var4] = IOUtils.replaceChars[var102];
                  }
               } else {
                  var4 = var10 + 1;
                  char[] var27 = this.buf;
                  System.arraycopy(var27, var4, var27, var10 + 6, var19 - var10 - 1);
                  char[] var28 = this.buf;
                  var28[var10] = '\\';
                  var5 = var4 + 1;
                  var28[var4] = 'u';
                  var4 = var5 + 1;
                  var28[var5] = IOUtils.DIGITS[var102 >>> 12 & 15];
                  char[] var29 = this.buf;
                  var5 = var4 + 1;
                  var29[var4] = IOUtils.DIGITS[var102 >>> 8 & 15];
                  this.buf[var5] = IOUtils.DIGITS[var102 >>> 4 & 15];
                  this.buf[var5 + 1] = IOUtils.DIGITS[var102 & 15];
               }
            } else if (var11 > 1) {
               var83 = var5 - var17;
               var4 = var5;

               for (int var79 = var83; var79 < var3.length(); var79++) {
                  var1 = var3.charAt(var79);
                  if (!this.browserSecure || var1 != '(' && var1 != ')' && var1 != '<' && var1 != '>') {
                     if ((var1 >= IOUtils.specicalFlags_doubleQuotes.length || IOUtils.specicalFlags_doubleQuotes[var1] == 0)
                        && (var1 != '/' || !this.isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        if (var1 != 8232 && var1 != 8233) {
                           this.buf[var4] = var1;
                           var4++;
                        } else {
                           char[] var45 = this.buf;
                           var7 = var4 + 1;
                           var45[var4] = '\\';
                           var83 = var7 + 1;
                           var45[var7] = 'u';
                           var4 = var83 + 1;
                           var45[var83] = IOUtils.DIGITS[var1 >>> '\f' & 15];
                           char[] var46 = this.buf;
                           var7 = var4 + 1;
                           var46[var4] = IOUtils.DIGITS[var1 >>> '\b' & 15];
                           char[] var47 = this.buf;
                           var83 = var7 + 1;
                           var47[var7] = IOUtils.DIGITS[var1 >>> 4 & 15];
                           char[] var48 = this.buf;
                           var4 = var83 + 1;
                           var48[var83] = IOUtils.DIGITS[var1 & 15];
                        }
                     } else {
                        char[] var39 = this.buf;
                        var83 = var4 + 1;
                        var39[var4] = '\\';
                        if (IOUtils.specicalFlags_doubleQuotes[var1] == 4) {
                           char[] var40 = this.buf;
                           var4 = var83 + 1;
                           var40[var83] = 'u';
                           var83 = var4 + 1;
                           var40[var4] = IOUtils.DIGITS[var1 >>> '\f' & 15];
                           char[] var41 = this.buf;
                           var4 = var83 + 1;
                           var41[var83] = IOUtils.DIGITS[var1 >>> '\b' & 15];
                           char[] var42 = this.buf;
                           var83 = var4 + 1;
                           var42[var4] = IOUtils.DIGITS[var1 >>> 4 & 15];
                           char[] var43 = this.buf;
                           var4 = var83 + 1;
                           var43[var83] = IOUtils.DIGITS[var1 & 15];
                        } else {
                           char[] var44 = this.buf;
                           var4 = var83 + 1;
                           var44[var83] = IOUtils.replaceChars[var1];
                        }
                     }
                  } else {
                     char[] var35 = this.buf;
                     var83 = var4 + 1;
                     var35[var4] = '\\';
                     var4 = var83 + 1;
                     var35[var83] = 'u';
                     var83 = var4 + 1;
                     var35[var4] = IOUtils.DIGITS[var1 >>> '\f' & 15];
                     char[] var36 = this.buf;
                     var4 = var83 + 1;
                     var36[var83] = IOUtils.DIGITS[var1 >>> '\b' & 15];
                     char[] var37 = this.buf;
                     var83 = var4 + 1;
                     var37[var4] = IOUtils.DIGITS[var1 >>> 4 & 15];
                     char[] var38 = this.buf;
                     var4 = var83 + 1;
                     var38[var83] = IOUtils.DIGITS[var1 & 15];
                  }
               }
            }
         }

         this.buf[this.count - 1] = '"';
      }
   }

   public void writeFloat(float var1, boolean var2) {
      if (var1 == var1 && var1 != Float.POSITIVE_INFINITY && var1 != Float.NEGATIVE_INFINITY) {
         int var3 = this.count + 15;
         if (var3 > this.buf.length) {
            if (this.writer != null) {
               String var4 = RyuFloat.toString(var1);
               this.write(var4, 0, var4.length());
               if (var2 && this.isEnabled(SerializerFeature.WriteClassName)) {
                  this.write(70);
               }

               return;
            }

            this.expandCapacity(var3);
         }

         var3 = RyuFloat.toString(var1, this.buf, this.count);
         this.count += var3;
         if (var2 && this.isEnabled(SerializerFeature.WriteClassName)) {
            this.write(70);
         }
      } else {
         this.writeNull();
      }
   }

   public void writeHex(byte[] var1) {
      int var2 = this.count + var1.length * 2 + 3;
      if (var2 > this.buf.length) {
         this.expandCapacity(var2);
      }

      char[] var9 = this.buf;
      int var3 = this.count;
      var2 = var3 + 1;
      this.count = var2;
      var9[var3] = 'x';
      this.count = var2 + 1;
      var9[var2] = '\'';

      for (int var12 = 0; var12 < var1.length; var12++) {
         var3 = var1[var12] & 255;
         int var7 = var3 >> 4;
         int var5 = var3 & 15;
         var9 = this.buf;
         int var8 = this.count;
         int var6 = var8 + 1;
         this.count = var6;
         byte var4 = 48;
         byte var15;
         if (var7 < 10) {
            var15 = 48;
         } else {
            var15 = 55;
         }

         var9[var8] = (char)(var7 + var15);
         this.count = var6 + 1;
         if (var5 < 10) {
            var15 = var4;
         } else {
            var15 = 55;
         }

         var9[var6] = (char)(var5 + var15);
      }

      char[] var10 = this.buf;
      var2 = this.count++;
      var10[var2] = '\'';
   }

   public void writeInt(int var1) {
      if (var1 == Integer.MIN_VALUE) {
         this.write("-2147483648");
      } else {
         int var2;
         if (var1 < 0) {
            var2 = IOUtils.stringSize(-var1) + 1;
         } else {
            var2 = IOUtils.stringSize(var1);
         }

         int var3 = this.count + var2;
         if (var3 > this.buf.length) {
            if (this.writer != null) {
               char[] var4 = new char[var2];
               IOUtils.getChars(var1, var2, var4);
               this.write(var4, 0, var2);
               return;
            }

            this.expandCapacity(var3);
         }

         IOUtils.getChars(var1, var3, this.buf);
         this.count = var3;
      }
   }

   public void writeLong(long var1) {
      boolean var3;
      if (!this.isEnabled(SerializerFeature.BrowserCompatible)
         || this.isEnabled(SerializerFeature.WriteClassName)
         || var1 <= 9007199254740991L && var1 >= -9007199254740991L) {
         var3 = 0;
      } else {
         var3 = 1;
      }

      if (var1 == Long.MIN_VALUE) {
         if (var3) {
            this.write("\"-9223372036854775808\"");
         } else {
            this.write("-9223372036854775808");
         }
      } else {
         int var4;
         if (var1 < 0L) {
            var4 = IOUtils.stringSize(-var1) + 1;
         } else {
            var4 = IOUtils.stringSize(var1);
         }

         int var6 = this.count + var4;
         int var5 = var6;
         if (var3) {
            var5 = var6 + 2;
         }

         if (var5 > this.buf.length) {
            if (this.writer != null) {
               char[] var9 = new char[var4];
               IOUtils.getChars(var1, var4, var9);
               if (var3) {
                  this.write(34);
                  this.write(var9, 0, var4);
                  this.write(34);
               } else {
                  this.write(var9, 0, var4);
               }

               return;
            }

            this.expandCapacity(var5);
         }

         if (var3) {
            char[] var7 = this.buf;
            var7[this.count] = '"';
            var3 = var5 - 1;
            IOUtils.getChars(var1, var3, var7);
            this.buf[var3] = '"';
         } else {
            IOUtils.getChars(var1, var5, this.buf);
         }

         this.count = var5;
      }
   }

   public void writeLongAndChar(long var1, char var3) throws IOException {
      this.writeLong(var1);
      this.write(var3);
   }

   public void writeNull() {
      this.write("null");
   }

   public void writeNull(int var1, int var2) {
      if ((var1 & var2) == 0 && (this.features & var2) == 0) {
         this.writeNull();
      } else if ((SerializerFeature.WriteMapNullValue.mask & var1) != 0
         && (var1 & ~SerializerFeature.WriteMapNullValue.mask & SerializerFeature.WRITE_MAP_NULL_FEATURES) == 0) {
         this.writeNull();
      } else {
         if (var2 == SerializerFeature.WriteNullListAsEmpty.mask) {
            this.write("[]");
         } else if (var2 == SerializerFeature.WriteNullStringAsEmpty.mask) {
            this.writeString("");
         } else if (var2 == SerializerFeature.WriteNullBooleanAsFalse.mask) {
            this.write("false");
         } else if (var2 == SerializerFeature.WriteNullNumberAsZero.mask) {
            this.write(48);
         } else {
            this.writeNull();
         }
      }
   }

   public void writeNull(SerializerFeature var1) {
      this.writeNull(0, var1.mask);
   }

   public void writeString(String var1) {
      if (this.useSingleQuotes) {
         this.writeStringWithSingleQuote(var1);
      } else {
         this.writeStringWithDoubleQuote(var1, '\u0000');
      }
   }

   public void writeString(String var1, char var2) {
      if (this.useSingleQuotes) {
         this.writeStringWithSingleQuote(var1);
         this.write(var2);
      } else {
         this.writeStringWithDoubleQuote(var1, var2);
      }
   }

   public void writeString(char[] var1) {
      if (this.useSingleQuotes) {
         this.writeStringWithSingleQuote(var1);
      } else {
         this.writeStringWithDoubleQuote(new String(var1), '\u0000');
      }
   }

   public void writeStringWithDoubleQuote(String var1, char var2) {
      if (var1 == null) {
         this.writeNull();
         if (var2 != 0) {
            this.write(var2);
         }
      } else {
         int var6 = var1.length();
         int var5 = this.count + var6 + 2;
         int var4 = var5;
         if (var2 != 0) {
            var4 = var5 + 1;
         }

         if (var4 > this.buf.length) {
            if (this.writer != null) {
               this.write(34);

               for (int var75 = 0; var75 < var1.length(); var75++) {
                  int var85 = var1.charAt(var75);
                  if (!this.isEnabled(SerializerFeature.BrowserSecure) || var85 != 40 && var85 != 41 && var85 != 60 && var85 != 62) {
                     if (this.isEnabled(SerializerFeature.BrowserCompatible)) {
                        if (var85 == 8 || var85 == 12 || var85 == 10 || var85 == 13 || var85 == 9 || var85 == 34 || var85 == 47 || var85 == 92) {
                           this.write(92);
                           this.write(IOUtils.replaceChars[var85]);
                           continue;
                        }

                        if (var85 < 32) {
                           this.write(92);
                           this.write(117);
                           this.write(48);
                           this.write(48);
                           char[] var128 = IOUtils.ASCII_CHARS;
                           var85 *= 2;
                           this.write(var128[var85]);
                           this.write(IOUtils.ASCII_CHARS[var85 + 1]);
                           continue;
                        }

                        if (var85 >= 127) {
                           this.write(92);
                           this.write(117);
                           this.write(IOUtils.DIGITS[var85 >>> 12 & 15]);
                           this.write(IOUtils.DIGITS[var85 >>> 8 & 15]);
                           this.write(IOUtils.DIGITS[var85 >>> 4 & 15]);
                           this.write(IOUtils.DIGITS[var85 & 15]);
                           continue;
                        }
                     } else if (var85 < IOUtils.specicalFlags_doubleQuotes.length && IOUtils.specicalFlags_doubleQuotes[var85] != 0
                        || var85 == 47 && this.isEnabled(SerializerFeature.WriteSlashAsSpecial)) {
                        this.write(92);
                        if (IOUtils.specicalFlags_doubleQuotes[var85] == 4) {
                           this.write(117);
                           this.write(IOUtils.DIGITS[var85 >>> 12 & 15]);
                           this.write(IOUtils.DIGITS[var85 >>> 8 & 15]);
                           this.write(IOUtils.DIGITS[var85 >>> 4 & 15]);
                           this.write(IOUtils.DIGITS[var85 & 15]);
                        } else {
                           this.write(IOUtils.replaceChars[var85]);
                        }
                        continue;
                     }

                     this.write(var85);
                  } else {
                     this.write(92);
                     this.write(117);
                     this.write(IOUtils.DIGITS[var85 >>> 12 & 15]);
                     this.write(IOUtils.DIGITS[var85 >>> 8 & 15]);
                     this.write(IOUtils.DIGITS[var85 >>> 4 & 15]);
                     this.write(IOUtils.DIGITS[var85 & 15]);
                  }
               }

               this.write(34);
               if (var2 != 0) {
                  this.write(var2);
               }

               return;
            }

            this.expandCapacity(var4);
         }

         var5 = this.count;
         int var11 = var5 + 1;
         int var18 = var11 + var6;
         char[] var21 = this.buf;
         var21[var5] = '"';
         var1.getChars(0, var6, var21, var11);
         this.count = var4;
         boolean var20 = this.isEnabled(SerializerFeature.BrowserCompatible);
         var5 = -1;
         if (var20) {
            var6 = var4;
            var4 = var11;

            while (var4 < var18) {
               int var106;
               int var107;
               label409: {
                  char var110 = this.buf[var4];
                  if (var110 != '"'
                     && var110 != '/'
                     && var110 != '\\'
                     && var110 != '\b'
                     && var110 != '\f'
                     && var110 != '\n'
                     && var110 != '\r'
                     && var110 != '\t') {
                     if (var110 >= ' ') {
                        var107 = var6;
                        var106 = var5;
                        if (var110 < 127) {
                           break label409;
                        }
                     }

                     var5 = var6 + 5;
                  } else {
                     var5 = var6 + 1;
                  }

                  var106 = var4;
                  var107 = var5;
               }

               var4++;
               var6 = var107;
               var5 = var106;
            }

            if (var6 > this.buf.length) {
               this.expandCapacity(var6);
            }

            this.count = var6;
            var6 = var18;

            while (var5 >= var11) {
               label408: {
                  char[] var36 = this.buf;
                  char var42 = var36[var5];
                  if (var42 != '\b' && var42 != '\f' && var42 != '\n' && var42 != '\r' && var42 != '\t') {
                     if (var42 != '"' && var42 != '/' && var42 != '\\') {
                        if (var42 < ' ') {
                           var4 = var5 + 1;
                           System.arraycopy(var36, var4, var36, var5 + 6, var6 - var5 - 1);
                           char[] var39 = this.buf;
                           var39[var5] = '\\';
                           var39[var4] = 'u';
                           var39[var5 + 2] = '0';
                           var39[var5 + 3] = '0';
                           var21 = IOUtils.ASCII_CHARS;
                           var4 = var42 * 2;
                           var39[var5 + 4] = var21[var4];
                           this.buf[var5 + 5] = IOUtils.ASCII_CHARS[var4 + 1];
                        } else {
                           var4 = var6;
                           if (var42 < 127) {
                              break label408;
                           }

                           var4 = var5 + 1;
                           System.arraycopy(var36, var4, var36, var5 + 6, var6 - var5 - 1);
                           char[] var40 = this.buf;
                           var40[var5] = '\\';
                           var40[var4] = 'u';
                           var40[var5 + 2] = IOUtils.DIGITS[var42 >>> '\f' & 15];
                           this.buf[var5 + 3] = IOUtils.DIGITS[var42 >>> '\b' & 15];
                           this.buf[var5 + 4] = IOUtils.DIGITS[var42 >>> 4 & 15];
                           this.buf[var5 + 5] = IOUtils.DIGITS[var42 & 15];
                        }

                        var4 = var6 + 5;
                        break label408;
                     }

                     var4 = var5 + 1;
                     System.arraycopy(var36, var4, var36, var5 + 2, var6 - var5 - 1);
                     char[] var38 = this.buf;
                     var38[var5] = '\\';
                     var38[var4] = var42;
                  } else {
                     var4 = var5 + 1;
                     System.arraycopy(var36, var4, var36, var5 + 2, var6 - var5 - 1);
                     char[] var37 = this.buf;
                     var37[var5] = '\\';
                     var37[var4] = IOUtils.replaceChars[var42];
                  }

                  var4 = var6 + 1;
               }

               var5--;
               var6 = var4;
            }

            if (var2 != 0) {
               char[] var41 = this.buf;
               var4 = this.count;
               var41[var4 - 2] = '"';
               var41[var4 - 1] = var2;
            } else {
               this.buf[this.count - 1] = '"';
            }
         } else {
            int var7 = -1;
            int var12 = 0;
            int var9 = 0;
            int var10 = -1;
            var6 = var5;
            var5 = var7;
            var7 = var4;
            var4 = var11;

            while (var4 < var18) {
               int var8;
               int var13;
               int var14;
               int var15;
               char var16;
               int var17;
               label377: {
                  char var19;
                  label376: {
                     var19 = this.buf[var4];
                     if (var19 >= ']') {
                        var13 = var7;
                        var14 = var5;
                        var8 = var6;
                        var15 = var12;
                        var16 = (char)var9;
                        var17 = var10;
                        if (var19 < 127) {
                           break label377;
                        }

                        if (var19 != 8232 && var19 != 8233) {
                           var13 = var7;
                           var14 = var5;
                           var8 = var6;
                           var15 = var12;
                           var16 = (char)var9;
                           var17 = var10;
                           if (var19 >= 160) {
                              break label377;
                           }
                        }

                        var9 = var5;
                        if (var5 == var6) {
                           var9 = var4;
                        }

                        var10 = var12 + 1;
                        var5 = var7 + 4;
                        var8 = var6;
                        var7 = var9;
                        var9 = var5;
                     } else {
                        boolean var88;
                        if ((var19 >= '@' || (this.sepcialBits & 1L << var19) == 0L) && var19 != '\\') {
                           var88 = false;
                        } else {
                           var88 = true;
                        }

                        if (!var88) {
                           var8 = -1;
                           var17 = var10;
                           var16 = (char)var9;
                           var15 = var12;
                           var14 = var5;
                           var13 = var7;
                           break label377;
                        }

                        label364: {
                           var12++;
                           if (var19 != '(' && var19 != ')' && var19 != '<' && var19 != '>') {
                              var6 = var7;
                              if (var19 >= IOUtils.specicalFlags_doubleQuotes.length) {
                                 break label364;
                              }

                              var6 = var7;
                              if (IOUtils.specicalFlags_doubleQuotes[var19] != 4) {
                                 break label364;
                              }
                           }

                           var6 = var7 + 4;
                        }

                        byte var113 = -1;
                        var9 = var6;
                        var7 = var5;
                        var8 = var113;
                        var10 = var12;
                        if (var5 == -1) {
                           var7 = var4;
                           var8 = var113;
                           var5 = var12;
                           break label376;
                        }
                     }

                     var5 = var10;
                     var6 = var9;
                  }

                  var17 = var4;
                  var16 = var19;
                  var13 = var6;
                  var14 = var7;
                  var15 = var5;
               }

               var4++;
               var7 = var13;
               var5 = var14;
               var6 = var8;
               var12 = var15;
               var9 = var16;
               var10 = var17;
            }

            if (var12 > 0) {
               var4 = var7 + var12;
               if (var4 > this.buf.length) {
                  this.expandCapacity(var4);
               }

               this.count = var4;
               if (var12 == 1) {
                  if (var9 == 8232) {
                     var4 = var10 + 1;
                     char[] var22 = this.buf;
                     System.arraycopy(var22, var4, var22, var10 + 6, var18 - var10 - 1);
                     char[] var23 = this.buf;
                     var23[var10] = '\\';
                     var23[var4] = 'u';
                     var4++;
                     var23[var4] = '2';
                     var4++;
                     var23[var4] = '0';
                     var4++;
                     var23[var4] = '2';
                     var23[var4 + 1] = '8';
                  } else if (var9 == 8233) {
                     var4 = var10 + 1;
                     char[] var24 = this.buf;
                     System.arraycopy(var24, var4, var24, var10 + 6, var18 - var10 - 1);
                     char[] var25 = this.buf;
                     var25[var10] = '\\';
                     var25[var4] = 'u';
                     var4++;
                     var25[var4] = '2';
                     var4++;
                     var25[var4] = '0';
                     var4++;
                     var25[var4] = '2';
                     var25[var4 + 1] = '9';
                  } else if (var9 != 40 && var9 != 41 && var9 != 60 && var9 != 62) {
                     if (var9 < IOUtils.specicalFlags_doubleQuotes.length && IOUtils.specicalFlags_doubleQuotes[var9] == 4) {
                        var4 = var10 + 1;
                        char[] var32 = this.buf;
                        System.arraycopy(var32, var4, var32, var10 + 6, var18 - var10 - 1);
                        char[] var33 = this.buf;
                        var33[var10] = '\\';
                        var5 = var4 + 1;
                        var33[var4] = 'u';
                        var4 = var5 + 1;
                        var33[var5] = IOUtils.DIGITS[var9 >>> 12 & 15];
                        char[] var34 = this.buf;
                        var5 = var4 + 1;
                        var34[var4] = IOUtils.DIGITS[var9 >>> 8 & 15];
                        this.buf[var5] = IOUtils.DIGITS[var9 >>> 4 & 15];
                        this.buf[var5 + 1] = IOUtils.DIGITS[var9 & 15];
                     } else {
                        var4 = var10 + 1;
                        char[] var30 = this.buf;
                        System.arraycopy(var30, var4, var30, var10 + 2, var18 - var10 - 1);
                        char[] var31 = this.buf;
                        var31[var10] = '\\';
                        var31[var4] = IOUtils.replaceChars[var9];
                     }
                  } else {
                     var4 = var10 + 1;
                     char[] var26 = this.buf;
                     System.arraycopy(var26, var4, var26, var10 + 6, var18 - var10 - 1);
                     char[] var27 = this.buf;
                     var27[var10] = '\\';
                     var27[var4] = 'u';
                     var4++;
                     var27[var4] = IOUtils.DIGITS[var9 >>> 12 & 15];
                     char[] var28 = this.buf;
                     var4++;
                     var28[var4] = IOUtils.DIGITS[var9 >>> 8 & 15];
                     char[] var29 = this.buf;
                     var4++;
                     var29[var4] = IOUtils.DIGITS[var9 >>> 4 & 15];
                     this.buf[var4 + 1] = IOUtils.DIGITS[var9 & 15];
                  }
               } else if (var12 > 1) {
                  var6 = var5 - var11;
                  var4 = var5;

                  for (int var83 = var6; var83 < var1.length(); var83++) {
                     char var3 = var1.charAt(var83);
                     if (!this.browserSecure || var3 != '(' && var3 != ')' && var3 != '<' && var3 != '>') {
                        if ((var3 >= IOUtils.specicalFlags_doubleQuotes.length || IOUtils.specicalFlags_doubleQuotes[var3] == 0)
                           && (var3 != '/' || !this.isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                           if (var3 != 8232 && var3 != 8233) {
                              var21 = this.buf;
                              var6 = var4 + 1;
                              var21[var4] = var3;
                              var4 = var6;
                           } else {
                              var21 = this.buf;
                              var6 = var4 + 1;
                              var21[var4] = '\\';
                              var4 = var6 + 1;
                              var21[var6] = 'u';
                              var6 = var4 + 1;
                              var21[var4] = IOUtils.DIGITS[var3 >>> '\f' & 15];
                              var21 = this.buf;
                              var4 = var6 + 1;
                              var21[var6] = IOUtils.DIGITS[var3 >>> '\b' & 15];
                              var21 = this.buf;
                              var6 = var4 + 1;
                              var21[var4] = IOUtils.DIGITS[var3 >>> 4 & 15];
                              this.buf[var6] = IOUtils.DIGITS[var3 & 15];
                              var4 = var6 + 1;
                           }
                        } else {
                           var21 = this.buf;
                           var6 = var4 + 1;
                           var21[var4] = '\\';
                           if (IOUtils.specicalFlags_doubleQuotes[var3] == 4) {
                              var21 = this.buf;
                              var7 = var6 + 1;
                              var21[var6] = 'u';
                              var4 = var7 + 1;
                              var21[var7] = IOUtils.DIGITS[var3 >>> '\f' & 15];
                              var21 = this.buf;
                              var6 = var4 + 1;
                              var21[var4] = IOUtils.DIGITS[var3 >>> '\b' & 15];
                              var21 = this.buf;
                              var7 = var6 + 1;
                              var21[var6] = IOUtils.DIGITS[var3 >>> 4 & 15];
                              var21 = this.buf;
                              var4 = var7 + 1;
                              var21[var7] = IOUtils.DIGITS[var3 & 15];
                           } else {
                              var21 = this.buf;
                              var4 = var6 + 1;
                              var21[var6] = IOUtils.replaceChars[var3];
                           }
                        }
                     } else {
                        var21 = this.buf;
                        var6 = var4 + 1;
                        var21[var4] = '\\';
                        var4 = var6 + 1;
                        var21[var6] = 'u';
                        var6 = var4 + 1;
                        var21[var4] = IOUtils.DIGITS[var3 >>> '\f' & 15];
                        var21 = this.buf;
                        var4 = var6 + 1;
                        var21[var6] = IOUtils.DIGITS[var3 >>> '\b' & 15];
                        var21 = this.buf;
                        var6 = var4 + 1;
                        var21[var4] = IOUtils.DIGITS[var3 >>> 4 & 15];
                        this.buf[var6] = IOUtils.DIGITS[var3 & 15];
                        var4 = var6 + 1;
                     }
                  }
               }
            }

            if (var2 != 0) {
               char[] var35 = this.buf;
               var4 = this.count;
               var35[var4 - 2] = '"';
               var35[var4 - 1] = var2;
            } else {
               this.buf[this.count - 1] = '"';
            }
         }
      }
   }

   public void writeStringWithDoubleQuote(char[] var1, char var2) {
      if (var1 == null) {
         this.writeNull();
         if (var2 != 0) {
            this.write(var2);
         }
      } else {
         int var5 = var1.length;
         int var4 = this.count + var5 + 2;
         int var6 = var4;
         if (var2 != 0) {
            var6 = var4 + 1;
         }

         if (var6 > this.buf.length) {
            if (this.writer != null) {
               this.write(34);

               for (int var69 = 0; var69 < var1.length; var69++) {
                  int var77 = var1[var69];
                  if (!this.isEnabled(SerializerFeature.BrowserSecure) || var77 != 40 && var77 != 41 && var77 != 60 && var77 != 62) {
                     if (this.isEnabled(SerializerFeature.BrowserCompatible)) {
                        if (var77 == 8 || var77 == 12 || var77 == 10 || var77 == 13 || var77 == 9 || var77 == 34 || var77 == 47 || var77 == 92) {
                           this.write(92);
                           this.write(IOUtils.replaceChars[var77]);
                           continue;
                        }

                        if (var77 < 32) {
                           this.write(92);
                           this.write(117);
                           this.write(48);
                           this.write(48);
                           char[] var110 = IOUtils.ASCII_CHARS;
                           var77 *= 2;
                           this.write(var110[var77]);
                           this.write(IOUtils.ASCII_CHARS[var77 + 1]);
                           continue;
                        }

                        if (var77 >= 127) {
                           this.write(92);
                           this.write(117);
                           this.write(IOUtils.DIGITS[var77 >>> 12 & 15]);
                           this.write(IOUtils.DIGITS[var77 >>> 8 & 15]);
                           this.write(IOUtils.DIGITS[var77 >>> 4 & 15]);
                           this.write(IOUtils.DIGITS[var77 & 15]);
                           continue;
                        }
                     } else if (var77 < IOUtils.specicalFlags_doubleQuotes.length && IOUtils.specicalFlags_doubleQuotes[var77] != 0
                        || var77 == 47 && this.isEnabled(SerializerFeature.WriteSlashAsSpecial)) {
                        this.write(92);
                        if (IOUtils.specicalFlags_doubleQuotes[var77] == 4) {
                           this.write(117);
                           this.write(IOUtils.DIGITS[var77 >>> 12 & 15]);
                           this.write(IOUtils.DIGITS[var77 >>> 8 & 15]);
                           this.write(IOUtils.DIGITS[var77 >>> 4 & 15]);
                           this.write(IOUtils.DIGITS[var77 & 15]);
                        } else {
                           this.write(IOUtils.replaceChars[var77]);
                        }
                        continue;
                     }

                     this.write(var77);
                  } else {
                     this.write(92);
                     this.write(117);
                     this.write(IOUtils.DIGITS[var77 >>> 12 & 15]);
                     this.write(IOUtils.DIGITS[var77 >>> 8 & 15]);
                     this.write(IOUtils.DIGITS[var77 >>> 4 & 15]);
                     this.write(IOUtils.DIGITS[var77 & 15]);
                  }
               }

               this.write(34);
               if (var2 != 0) {
                  this.write(var2);
               }

               return;
            }

            this.expandCapacity(var6);
         }

         var4 = this.count;
         int var10 = var4 + 1;
         int var13 = var5 + var10;
         char[] var15 = this.buf;
         var15[var4] = '"';
         System.arraycopy(var1, 0, var15, var10, var1.length);
         this.count = var6;
         boolean var14 = this.isEnabled(SerializerFeature.BrowserCompatible);
         var5 = -1;
         if (var14) {
            var4 = var10;
            int var93 = var6;

            while (var4 < var13) {
               int var94;
               label407: {
                  char var95 = this.buf[var4];
                  if (var95 != '"' && var95 != '/' && var95 != '\\' && var95 != '\b' && var95 != '\f' && var95 != '\n' && var95 != '\r' && var95 != '\t') {
                     if (var95 >= ' ') {
                        var94 = var93;
                        var6 = var5;
                        if (var95 < 127) {
                           break label407;
                        }
                     }

                     var5 = var93 + 5;
                  } else {
                     var5 = var93 + 1;
                  }

                  var6 = var4;
                  var94 = var5;
               }

               var4++;
               var93 = var94;
               var5 = var6;
            }

            if (var93 > this.buf.length) {
               this.expandCapacity(var93);
            }

            this.count = var93;
            var6 = var13;

            while (var5 >= var10) {
               label406: {
                  var1 = this.buf;
                  char var36 = var1[var5];
                  if (var36 != '\b' && var36 != '\f' && var36 != '\n' && var36 != '\r' && var36 != '\t') {
                     if (var36 != '"' && var36 != '/' && var36 != '\\') {
                        if (var36 < ' ') {
                           var4 = var5 + 1;
                           System.arraycopy(var1, var4, var1, var5 + 6, var6 - var5 - 1);
                           var15 = this.buf;
                           var15[var5] = '\\';
                           var15[var4] = 'u';
                           var15[var5 + 2] = '0';
                           var15[var5 + 3] = '0';
                           var1 = IOUtils.ASCII_CHARS;
                           var4 = var36 * 2;
                           var15[var5 + 4] = var1[var4];
                           this.buf[var5 + 5] = IOUtils.ASCII_CHARS[var4 + 1];
                        } else {
                           var4 = var6;
                           if (var36 < 127) {
                              break label406;
                           }

                           var4 = var5 + 1;
                           System.arraycopy(var1, var4, var1, var5 + 6, var6 - var5 - 1);
                           var1 = this.buf;
                           var1[var5] = '\\';
                           var1[var4] = 'u';
                           var1[var5 + 2] = IOUtils.DIGITS[var36 >>> '\f' & 15];
                           this.buf[var5 + 3] = IOUtils.DIGITS[var36 >>> '\b' & 15];
                           this.buf[var5 + 4] = IOUtils.DIGITS[var36 >>> 4 & 15];
                           this.buf[var5 + 5] = IOUtils.DIGITS[var36 & 15];
                        }

                        var4 = var6 + 5;
                        break label406;
                     }

                     var4 = var5 + 1;
                     System.arraycopy(var1, var4, var1, var5 + 2, var6 - var5 - 1);
                     var1 = this.buf;
                     var1[var5] = '\\';
                     var1[var4] = var36;
                  } else {
                     var4 = var5 + 1;
                     System.arraycopy(var1, var4, var1, var5 + 2, var6 - var5 - 1);
                     var1 = this.buf;
                     var1[var5] = '\\';
                     var1[var4] = IOUtils.replaceChars[var36];
                  }

                  var4 = var6 + 1;
               }

               var5--;
               var6 = var4;
            }

            if (var2 != 0) {
               var1 = this.buf;
               var4 = this.count;
               var1[var4 - 2] = '"';
               var1[var4 - 1] = var2;
            } else {
               this.buf[this.count - 1] = '"';
            }
         } else {
            var5 = var10;
            var4 = -1;
            int var9 = 0;
            int var7 = 0;

            int var8;
            for (var8 = -1; var5 < var13; var5++) {
               char var11 = this.buf[var5];
               if (var11 >= ']') {
                  if (var11 >= 127 && (var11 == 8232 || var11 == 8233 || var11 < 160)) {
                     var7 = var4;
                     if (var4 == -1) {
                        var7 = var5;
                     }

                     var9++;
                     var6 += 4;
                     var8 = var5;
                     var4 = var7;
                     var7 = var11;
                  }
               } else {
                  boolean var12;
                  if ((var11 >= '@' || (this.sepcialBits & 1L << var11) == 0L) && var11 != '\\') {
                     var12 = false;
                  } else {
                     var12 = true;
                  }

                  if (var12) {
                     label357: {
                        var9++;
                        if (var11 != '(' && var11 != ')' && var11 != '<' && var11 != '>') {
                           var7 = var6;
                           if (var11 >= IOUtils.specicalFlags_doubleQuotes.length) {
                              break label357;
                           }

                           var7 = var6;
                           if (IOUtils.specicalFlags_doubleQuotes[var11] != 4) {
                              break label357;
                           }
                        }

                        var7 = var6 + 4;
                     }

                     if (var4 == -1) {
                        var4 = var5;
                     }

                     var8 = var5;
                     var6 = var7;
                     var7 = var11;
                  }
               }
            }

            if (var9 > 0) {
               var5 = var6 + var9;
               if (var5 > this.buf.length) {
                  this.expandCapacity(var5);
               }

               this.count = var5;
               if (var9 == 1) {
                  if (var7 == 8232) {
                     var4 = var8 + 1;
                     var1 = this.buf;
                     System.arraycopy(var1, var4, var1, var8 + 6, var13 - var8 - 1);
                     var1 = this.buf;
                     var1[var8] = '\\';
                     var1[var4] = 'u';
                     var4++;
                     var1[var4] = '2';
                     var4++;
                     var1[var4] = '0';
                     var4++;
                     var1[var4] = '2';
                     var1[var4 + 1] = '8';
                  } else if (var7 == 8233) {
                     var4 = var8 + 1;
                     var1 = this.buf;
                     System.arraycopy(var1, var4, var1, var8 + 6, var13 - var8 - 1);
                     var1 = this.buf;
                     var1[var8] = '\\';
                     var1[var4] = 'u';
                     var4++;
                     var1[var4] = '2';
                     var4++;
                     var1[var4] = '0';
                     var4++;
                     var1[var4] = '2';
                     var1[var4 + 1] = '9';
                  } else if (var7 != 40 && var7 != 41 && var7 != 60 && var7 != 62) {
                     if (var7 < IOUtils.specicalFlags_doubleQuotes.length && IOUtils.specicalFlags_doubleQuotes[var7] == 4) {
                        var4 = var8 + 1;
                        var1 = this.buf;
                        System.arraycopy(var1, var4, var1, var8 + 6, var13 - var8 - 1);
                        var1 = this.buf;
                        var1[var8] = '\\';
                        var5 = var4 + 1;
                        var1[var4] = 'u';
                        var4 = var5 + 1;
                        var1[var5] = IOUtils.DIGITS[var7 >>> 12 & 15];
                        var1 = this.buf;
                        var5 = var4 + 1;
                        var1[var4] = IOUtils.DIGITS[var7 >>> 8 & 15];
                        this.buf[var5] = IOUtils.DIGITS[var7 >>> 4 & 15];
                        this.buf[var5 + 1] = IOUtils.DIGITS[var7 & 15];
                     } else {
                        var4 = var8 + 1;
                        var1 = this.buf;
                        System.arraycopy(var1, var4, var1, var8 + 2, var13 - var8 - 1);
                        var1 = this.buf;
                        var1[var8] = '\\';
                        var1[var4] = IOUtils.replaceChars[var7];
                     }
                  } else {
                     var4 = var8 + 1;
                     var1 = this.buf;
                     System.arraycopy(var1, var4, var1, var8 + 6, var13 - var8 - 1);
                     var1 = this.buf;
                     var1[var8] = '\\';
                     var1[var4] = 'u';
                     var4++;
                     var1[var4] = IOUtils.DIGITS[var7 >>> 12 & 15];
                     var1 = this.buf;
                     var4++;
                     var1[var4] = IOUtils.DIGITS[var7 >>> 8 & 15];
                     var1 = this.buf;
                     var4++;
                     var1[var4] = IOUtils.DIGITS[var7 >>> 4 & 15];
                     this.buf[var4 + 1] = IOUtils.DIGITS[var7 & 15];
                  }
               } else if (var9 > 1) {
                  for (int var75 = var4 - var10; var75 < var1.length; var75++) {
                     char var3 = var1[var75];
                     if (!this.browserSecure || var3 != '(' && var3 != ')' && var3 != '<' && var3 != '>') {
                        if ((var3 >= IOUtils.specicalFlags_doubleQuotes.length || IOUtils.specicalFlags_doubleQuotes[var3] == 0)
                           && (var3 != '/' || !this.isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                           if (var3 != 8232 && var3 != 8233) {
                              var15 = this.buf;
                              var6 = var4 + 1;
                              var15[var4] = var3;
                              var4 = var6;
                           } else {
                              var15 = this.buf;
                              var6 = var4 + 1;
                              var15[var4] = '\\';
                              var4 = var6 + 1;
                              var15[var6] = 'u';
                              var6 = var4 + 1;
                              var15[var4] = IOUtils.DIGITS[var3 >>> '\f' & 15];
                              var15 = this.buf;
                              var4 = var6 + 1;
                              var15[var6] = IOUtils.DIGITS[var3 >>> '\b' & 15];
                              var15 = this.buf;
                              var6 = var4 + 1;
                              var15[var4] = IOUtils.DIGITS[var3 >>> 4 & 15];
                              this.buf[var6] = IOUtils.DIGITS[var3 & 15];
                              var4 = var6 + 1;
                           }
                        } else {
                           var15 = this.buf;
                           var6 = var4 + 1;
                           var15[var4] = '\\';
                           if (IOUtils.specicalFlags_doubleQuotes[var3] == 4) {
                              var15 = this.buf;
                              var4 = var6 + 1;
                              var15[var6] = 'u';
                              var6 = var4 + 1;
                              var15[var4] = IOUtils.DIGITS[var3 >>> '\f' & 15];
                              var15 = this.buf;
                              var4 = var6 + 1;
                              var15[var6] = IOUtils.DIGITS[var3 >>> '\b' & 15];
                              var15 = this.buf;
                              var6 = var4 + 1;
                              var15[var4] = IOUtils.DIGITS[var3 >>> 4 & 15];
                              var15 = this.buf;
                              var4 = var6 + 1;
                              var15[var6] = IOUtils.DIGITS[var3 & 15];
                           } else {
                              var15 = this.buf;
                              var4 = var6 + 1;
                              var15[var6] = IOUtils.replaceChars[var3];
                           }
                        }
                     } else {
                        var15 = this.buf;
                        var6 = var4 + 1;
                        var15[var4] = '\\';
                        var7 = var6 + 1;
                        var15[var6] = 'u';
                        int var54 = var7 + 1;
                        var15[var7] = IOUtils.DIGITS[var3 >>> '\f' & 15];
                        var15 = this.buf;
                        var6 = var54 + 1;
                        var15[var54] = IOUtils.DIGITS[var3 >>> '\b' & 15];
                        var15 = this.buf;
                        var4 = var6 + 1;
                        var15[var6] = IOUtils.DIGITS[var3 >>> 4 & 15];
                        this.buf[var4] = IOUtils.DIGITS[var3 & 15];
                        var4++;
                     }
                  }
               }
            }

            if (var2 != 0) {
               var1 = this.buf;
               var4 = this.count;
               var1[var4 - 2] = '"';
               var1[var4 - 1] = var2;
            } else {
               this.buf[this.count - 1] = '"';
            }
         }
      }
   }

   protected void writeStringWithSingleQuote(String var1) {
      int var6 = 0;
      int var2 = 0;
      if (var1 == null) {
         var2 = this.count + 4;
         if (var2 > this.buf.length) {
            this.expandCapacity(var2);
         }

         "null".getChars(0, 4, this.buf, this.count);
         this.count = var2;
      } else {
         int var3 = var1.length();
         int var12 = this.count + var3 + 2;
         if (var12 > this.buf.length) {
            if (this.writer != null) {
               this.write(39);

               for (; var2 < var1.length(); var2++) {
                  char var28 = var1.charAt(var2);
                  if (var28 <= '\r' || var28 == '\\' || var28 == '\'' || var28 == '/' && this.isEnabled(SerializerFeature.WriteSlashAsSpecial)) {
                     this.write(92);
                     this.write(IOUtils.replaceChars[var28]);
                  } else {
                     this.write(var28);
                  }
               }

               this.write(39);
               return;
            }

            this.expandCapacity(var12);
         }

         var2 = this.count;
         int var9 = var2 + 1;
         int var11 = var9 + var3;
         char[] var13 = this.buf;
         var13[var2] = '\'';
         var1.getChars(0, var3, var13, var9);
         this.count = var12;
         var3 = -1;
         var2 = var9;
         int var4 = 0;

         while (var2 < var11) {
            int var5;
            char var7;
            int var8;
            label100: {
               char var10 = this.buf[var2];
               if (var10 > '\r' && var10 != '\\' && var10 != '\'') {
                  var8 = var6;
                  var7 = (char)var4;
                  var5 = var3;
                  if (var10 != '/') {
                     break label100;
                  }

                  var8 = var6;
                  var7 = (char)var4;
                  var5 = var3;
                  if (!this.isEnabled(SerializerFeature.WriteSlashAsSpecial)) {
                     break label100;
                  }
               }

               var8 = var6 + 1;
               var5 = var2;
               var7 = var10;
            }

            var2++;
            var6 = var8;
            var4 = var7;
            var3 = var5;
         }

         var2 = var12 + var6;
         if (var2 > this.buf.length) {
            this.expandCapacity(var2);
         }

         this.count = var2;
         if (var6 == 1) {
            char[] var14 = this.buf;
            var2 = var3 + 1;
            System.arraycopy(var14, var2, var14, var3 + 2, var11 - var3 - 1);
            char[] var15 = this.buf;
            var15[var3] = '\\';
            var15[var2] = IOUtils.replaceChars[var4];
         } else if (var6 > 1) {
            char[] var16 = this.buf;
            int var31 = var3 + 1;
            System.arraycopy(var16, var31, var16, var3 + 2, var11 - var3 - 1);
            char[] var17 = this.buf;
            var17[var3] = '\\';
            var17[var31] = IOUtils.replaceChars[var4];
            var2 = var11 + 1;
            var3 = var31 - 2;

            while (var3 >= var9) {
               label80: {
                  char var32 = this.buf[var3];
                  if (var32 > '\r' && var32 != '\\' && var32 != '\'') {
                     var4 = var2;
                     if (var32 != '/') {
                        break label80;
                     }

                     var4 = var2;
                     if (!this.isEnabled(SerializerFeature.WriteSlashAsSpecial)) {
                        break label80;
                     }
                  }

                  char[] var18 = this.buf;
                  var4 = var3 + 1;
                  System.arraycopy(var18, var4, var18, var3 + 2, var2 - var3 - 1);
                  char[] var19 = this.buf;
                  var19[var3] = '\\';
                  var19[var4] = IOUtils.replaceChars[var32];
                  var4 = var2 + 1;
               }

               var3--;
               var2 = var4;
            }
         }

         this.buf[this.count - 1] = '\'';
      }
   }

   protected void writeStringWithSingleQuote(char[] var1) {
      int var6 = 0;
      int var2 = 0;
      if (var1 == null) {
         var2 = this.count + 4;
         if (var2 > this.buf.length) {
            this.expandCapacity(var2);
         }

         "null".getChars(0, 4, this.buf, this.count);
         this.count = var2;
      } else {
         int var3 = var1.length;
         int var12 = this.count + var3 + 2;
         if (var12 > this.buf.length) {
            if (this.writer != null) {
               this.write(39);

               for (; var2 < var1.length; var2++) {
                  char var29 = var1[var2];
                  if (var29 <= '\r' || var29 == '\\' || var29 == '\'' || var29 == '/' && this.isEnabled(SerializerFeature.WriteSlashAsSpecial)) {
                     this.write(92);
                     this.write(IOUtils.replaceChars[var29]);
                  } else {
                     this.write(var29);
                  }
               }

               this.write(39);
               return;
            }

            this.expandCapacity(var12);
         }

         var2 = this.count;
         int var9 = var2 + 1;
         int var11 = var3 + var9;
         char[] var13 = this.buf;
         var13[var2] = '\'';
         System.arraycopy(var1, 0, var13, var9, var1.length);
         this.count = var12;
         var3 = -1;
         var2 = var9;
         int var4 = 0;

         while (var2 < var11) {
            int var5;
            char var7;
            int var8;
            label100: {
               char var10 = this.buf[var2];
               if (var10 > '\r' && var10 != '\\' && var10 != '\'') {
                  var8 = var6;
                  var7 = (char)var4;
                  var5 = var3;
                  if (var10 != '/') {
                     break label100;
                  }

                  var8 = var6;
                  var7 = (char)var4;
                  var5 = var3;
                  if (!this.isEnabled(SerializerFeature.WriteSlashAsSpecial)) {
                     break label100;
                  }
               }

               var8 = var6 + 1;
               var5 = var2;
               var7 = var10;
            }

            var2++;
            var6 = var8;
            var4 = var7;
            var3 = var5;
         }

         var2 = var12 + var6;
         if (var2 > this.buf.length) {
            this.expandCapacity(var2);
         }

         this.count = var2;
         if (var6 == 1) {
            var1 = this.buf;
            var2 = var3 + 1;
            System.arraycopy(var1, var2, var1, var3 + 2, var11 - var3 - 1);
            var1 = this.buf;
            var1[var3] = '\\';
            var1[var2] = IOUtils.replaceChars[var4];
         } else if (var6 > 1) {
            var1 = this.buf;
            var2 = var3 + 1;
            System.arraycopy(var1, var2, var1, var3 + 2, var11 - var3 - 1);
            var1 = this.buf;
            var1[var3] = '\\';
            var1[var2] = IOUtils.replaceChars[var4];
            var3 = var11 + 1;
            var2 -= 2;

            while (var2 >= var9) {
               label80: {
                  char var32 = this.buf[var2];
                  if (var32 > '\r' && var32 != '\\' && var32 != '\'') {
                     var4 = var3;
                     if (var32 != '/') {
                        break label80;
                     }

                     var4 = var3;
                     if (!this.isEnabled(SerializerFeature.WriteSlashAsSpecial)) {
                        break label80;
                     }
                  }

                  var1 = this.buf;
                  var4 = var2 + 1;
                  System.arraycopy(var1, var4, var1, var2 + 2, var3 - var2 - 1);
                  var1 = this.buf;
                  var1[var2] = '\\';
                  var1[var4] = IOUtils.replaceChars[var32];
                  var4 = var3 + 1;
               }

               var2--;
               var3 = var4;
            }
         }

         this.buf[this.count - 1] = '\'';
      }
   }

   public void writeTo(OutputStream var1, String var2) throws IOException {
      this.writeTo(var1, Charset.forName(var2));
   }

   public void writeTo(OutputStream var1, Charset var2) throws IOException {
      this.writeToEx(var1, var2);
   }

   public void writeTo(Writer var1) throws IOException {
      if (this.writer == null) {
         var1.write(this.buf, 0, this.count);
      } else {
         throw new UnsupportedOperationException("writer not null");
      }
   }

   public int writeToEx(OutputStream var1, Charset var2) throws IOException {
      if (this.writer == null) {
         if (var2 == IOUtils.UTF8) {
            return this.encodeToUTF8(var1);
         } else {
            byte[] var3 = new String(this.buf, 0, this.count).getBytes(var2);
            var1.write(var3);
            return var3.length;
         }
      } else {
         throw new UnsupportedOperationException("writer not null");
      }
   }
}
