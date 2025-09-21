package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.IOUtils;
import java.io.CharArrayReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.MathContext;

public final class JSONReaderScanner extends JSONLexerBase {
   private static final ThreadLocal<char[]> BUF_LOCAL = new ThreadLocal<>();
   private char[] buf;
   private int bufLength;
   private Reader reader;

   public JSONReaderScanner(Reader var1) {
      this(var1, JSON.DEFAULT_PARSER_FEATURE);
   }

   public JSONReaderScanner(Reader var1, int var2) {
      super(var2);
      this.reader = var1;
      ThreadLocal var3 = BUF_LOCAL;
      char[] var4 = (char[])var3.get();
      this.buf = var4;
      if (var4 != null) {
         var3.set(null);
      }

      if (this.buf == null) {
         this.buf = new char[16384];
      }

      try {
         this.bufLength = var1.read(this.buf);
      } catch (IOException var5) {
         throw new JSONException(var5.getMessage(), var5);
      }

      this.bp = -1;
      this.next();
      if (this.ch == '\ufeff') {
         this.next();
      }
   }

   public JSONReaderScanner(String var1) {
      this(var1, JSON.DEFAULT_PARSER_FEATURE);
   }

   public JSONReaderScanner(String var1, int var2) {
      this(new StringReader(var1), var2);
   }

   public JSONReaderScanner(char[] var1, int var2) {
      this(var1, var2, JSON.DEFAULT_PARSER_FEATURE);
   }

   public JSONReaderScanner(char[] var1, int var2, int var3) {
      this(new CharArrayReader(var1, 0, var2), var3);
   }

   @Override
   public final String addSymbol(int var1, int var2, int var3, SymbolTable var4) {
      return var4.addSymbol(this.buf, var1, var2, var3);
   }

   @Override
   protected final void arrayCopy(int var1, char[] var2, int var3, int var4) {
      System.arraycopy(this.buf, var1, var2, var3, var4);
   }

   @Override
   public byte[] bytesValue() {
      if (this.token != 26) {
         return IOUtils.decodeBase64(this.buf, this.np + 1, this.sp);
      } else {
         throw new JSONException("TODO");
      }
   }

   @Override
   public final boolean charArrayCompare(char[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (this.charAt(this.bp + var2) != var1[var2]) {
            return false;
         }
      }

      return true;
   }

   @Override
   public final char charAt(int var1) {
      int var3 = this.bufLength;
      int var2 = var1;
      if (var1 >= var3) {
         if (var3 == -1) {
            if (var1 < this.sp) {
               return this.buf[var1];
            }

            return '\u001a';
         }

         if (this.bp == 0) {
            char[] var4 = this.buf;
            var2 = var4.length * 3 / 2;
            char[] var5 = new char[var2];
            System.arraycopy(var4, this.bp, var5, 0, this.bufLength);
            var3 = this.bufLength;

            try {
               var2 = this.reader.read(var5, var3, var2 - var3);
               this.bufLength += var2;
               this.buf = var5;
            } catch (IOException var7) {
               throw new JSONException(var7.getMessage(), var7);
            }

            var2 = var1;
         } else {
            var2 = this.bufLength - this.bp;
            if (var2 > 0) {
               System.arraycopy(this.buf, this.bp, this.buf, 0, var2);
            }

            try {
               Reader var13 = this.reader;
               char[] var14 = this.buf;
               var3 = var13.read(var14, var2, var14.length - var2);
               this.bufLength = var3;
            } catch (IOException var6) {
               throw new JSONException(var6.getMessage(), var6);
            }

            if (var3 == 0) {
               throw new JSONException("illegal state, textLength is zero");
            }

            if (var3 == -1) {
               return '\u001a';
            }

            this.bufLength = var3 + var2;
            var2 = var1 - this.bp;
            this.np = this.np - this.bp;
            this.bp = 0;
         }
      }

      return this.buf[var2];
   }

   @Override
   public void close() {
      super.close();
      char[] var1 = this.buf;
      if (var1.length <= 65536) {
         BUF_LOCAL.set(var1);
      }

      this.buf = null;
      IOUtils.close(this.reader);
   }

   @Override
   protected final void copyTo(int var1, int var2, char[] var3) {
      System.arraycopy(this.buf, var1, var3, 0, var2);
   }

   @Override
   public final BigDecimal decimalValue() {
      int var2 = this.np;
      int var1 = var2;
      if (var2 == -1) {
         var1 = 0;
      }

      label24: {
         char var4 = this.charAt(this.sp + var1 - 1);
         int var3 = this.sp;
         if (var4 != 'L' && var4 != 'S' && var4 != 'B' && var4 != 'F') {
            var2 = var3;
            if (var4 != 'D') {
               break label24;
            }
         }

         var2 = var3 - 1;
      }

      if (var2 <= 65535) {
         return new BigDecimal(this.buf, var1, var2, MathContext.UNLIMITED);
      } else {
         throw new JSONException("decimal overflow");
      }
   }

   @Override
   public final int indexOf(char var1, int var2) {
      var2 -= this.bp;

      while (true) {
         char var3 = this.charAt(this.bp + var2);
         if (var1 == var3) {
            return var2 + this.bp;
         }

         if (var3 == 26) {
            return -1;
         }

         var2++;
      }
   }

   @Override
   public final boolean isBlankInput() {
      int var2 = 0;

      while (true) {
         char var1 = this.buf[var2];
         if (var1 == 26) {
            this.token = 20;
            return true;
         }

         if (!isWhitespace(var1)) {
            return false;
         }

         var2++;
      }
   }

   @Override
   public boolean isEOF() {
      int var1 = this.bufLength;
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != -1) {
         var2 = var3;
         if (this.bp != this.buf.length) {
            if (this.ch == 26 && this.bp + 1 >= this.buf.length) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final char next() {
      int var3 = this.bp + 1;
      this.bp = var3;
      int var4 = this.bufLength;
      int var2 = var3;
      if (var3 >= var4) {
         if (var4 == -1) {
            return '\u001a';
         }

         if (this.sp > 0) {
            var3 = this.bufLength - this.sp;
            var2 = var3;
            if (this.ch == '"') {
               var2 = var3;
               if (var3 > 0) {
                  var2 = var3 - 1;
               }
            }

            char[] var6 = this.buf;
            System.arraycopy(var6, var2, var6, 0, this.sp);
         }

         this.np = -1;
         var3 = this.sp;
         this.bp = var3;

         label53: {
            IOException var10000;
            label61: {
               int var5;
               char[] var7;
               try {
                  var5 = this.bp;
                  var7 = this.buf;
                  var4 = var7.length - var5;
               } catch (IOException var10) {
                  var10000 = var10;
                  boolean var10001 = false;
                  break label61;
               }

               var2 = var4;
               if (var4 == 0) {
                  try {
                     char[] var17 = new char[var7.length * 2];
                     System.arraycopy(var7, 0, var17, 0, var7.length);
                     this.buf = var17;
                     var2 = var17.length - var5;
                  } catch (IOException var9) {
                     var10000 = var9;
                     boolean var19 = false;
                     break label61;
                  }
               }

               try {
                  var2 = this.reader.read(this.buf, this.bp, var2);
                  this.bufLength = var2;
                  break label53;
               } catch (IOException var8) {
                  var10000 = var8;
                  boolean var20 = false;
               }
            }

            IOException var18 = var10000;
            throw new JSONException(var18.getMessage(), var18);
         }

         if (var2 == 0) {
            throw new JSONException("illegal stat, textLength is zero");
         }

         if (var2 == -1) {
            this.ch = 26;
            return '\u001a';
         }

         this.bufLength = var2 + this.bp;
         var2 = var3;
      }

      char var1 = this.buf[var2];
      this.ch = var1;
      return var1;
   }

   @Override
   public final String numberString() {
      int var2 = this.np;
      int var1 = var2;
      if (var2 == -1) {
         var1 = 0;
      }

      char var4 = this.charAt(this.sp + var1 - 1);
      int var3 = this.sp;
      if (var4 != 'L' && var4 != 'S' && var4 != 'B' && var4 != 'F' && var4 != 'D') {
         return new String(this.buf, var1, var3);
      } else {
         var2 = var3 - 1;
         return new String(this.buf, var1, var2);
      }
   }

   @Override
   public final String stringVal() {
      if (!this.hasSpecial) {
         int var1 = this.np + 1;
         if (var1 >= 0) {
            if (var1 <= this.buf.length - this.sp) {
               return new String(this.buf, var1, this.sp);
            } else {
               throw new IllegalStateException();
            }
         } else {
            throw new IllegalStateException();
         }
      } else {
         return new String(this.sbuf, 0, this.sp);
      }
   }

   @Override
   public final String subString(int var1, int var2) {
      if (var2 >= 0) {
         return new String(this.buf, var1, var2);
      } else {
         throw new StringIndexOutOfBoundsException(var2);
      }
   }

   @Override
   public final char[] sub_chars(int var1, int var2) {
      if (var2 >= 0) {
         if (var1 == 0) {
            return this.buf;
         } else {
            char[] var3 = new char[var2];
            System.arraycopy(this.buf, var1, var3, 0, var2);
            return var3;
         }
      } else {
         throw new StringIndexOutOfBoundsException(var2);
      }
   }
}
