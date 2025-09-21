package com.alibaba.fastjson;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

public abstract class JSONValidator implements Cloneable, Closeable {
   protected char ch;
   protected int count;
   protected boolean eof;
   protected int pos = -1;
   protected boolean supportMultiValue;
   protected JSONValidator.Type type;
   private Boolean validateResult;

   public JSONValidator() {
      this.count = 0;
      this.supportMultiValue = false;
   }

   private boolean any() {
      char var1 = this.ch;
      if (var1 == '"') {
         this.next();

         while (!this.eof) {
            var1 = this.ch;
            if (var1 == '\\') {
               this.next();
               if (this.ch == 'u') {
                  this.next();
                  this.next();
                  this.next();
                  this.next();
                  this.next();
               } else {
                  this.next();
               }
            } else {
               if (var1 == '"') {
                  this.next();
                  this.type = JSONValidator.Type.Value;
                  return true;
               }

               this.next();
            }
         }

         return false;
      } else {
         label210:
         if (var1 == '+' || var1 == '-') {
            if (var1 == '-' || var1 == '+') {
               this.next();
               this.skipWhiteSpace();
               var1 = this.ch;
               if (var1 < '0' || var1 > '9') {
                  return false;
               }
            }

            do {
               this.next();
               var1 = this.ch;
            } while (var1 >= '0' && var1 <= '9');

            if (var1 == '.') {
               this.next();
               var1 = this.ch;
               if (var1 < '0' || var1 > '9') {
                  return false;
               }

               while (true) {
                  var1 = this.ch;
                  if (var1 < '0' || var1 > '9') {
                     break;
                  }

                  this.next();
               }
            }

            var1 = this.ch;
            label228:
            if (var1 == 'e' || var1 == 'E') {
               this.next();
               var1 = this.ch;
               if (var1 == '-' || var1 == '+') {
                  this.next();
               }

               var1 = this.ch;
               if (var1 >= '0' && var1 <= '9') {
                  this.next();

                  while (true) {
                     var1 = this.ch;
                     if (var1 < '0' || var1 > '9') {
                        break label228;
                     }

                     this.next();
                  }
               }

               return false;
            }

            this.type = JSONValidator.Type.Value;
            return true;
         } else if (var1 == '[') {
            this.next();
            this.skipWhiteSpace();
            if (this.ch == ']') {
               this.next();
               this.type = JSONValidator.Type.Array;
               return true;
            } else {
               while (this.any()) {
                  this.skipWhiteSpace();
                  var1 = this.ch;
                  if (var1 != ',') {
                     if (var1 == ']') {
                        this.next();
                        this.type = JSONValidator.Type.Array;
                        return true;
                     }

                     return false;
                  }

                  this.next();
                  this.skipWhiteSpace();
               }

               return false;
            }
         } else if (var1 == 'f') {
            this.next();
            if (this.ch != 'a') {
               return false;
            } else {
               this.next();
               if (this.ch != 'l') {
                  return false;
               } else {
                  this.next();
                  if (this.ch != 's') {
                     return false;
                  } else {
                     this.next();
                     if (this.ch != 'e') {
                        return false;
                     } else {
                        this.next();
                        if (!isWhiteSpace(this.ch)) {
                           var1 = this.ch;
                           if (var1 != ',' && var1 != ']' && var1 != '}' && var1 != 0) {
                              return false;
                           }
                        }

                        this.type = JSONValidator.Type.Value;
                        return true;
                     }
                  }
               }
            }
         } else if (var1 == 'n') {
            this.next();
            if (this.ch != 'u') {
               return false;
            } else {
               this.next();
               if (this.ch != 'l') {
                  return false;
               } else {
                  this.next();
                  if (this.ch != 'l') {
                     return false;
                  } else {
                     this.next();
                     if (!isWhiteSpace(this.ch)) {
                        var1 = this.ch;
                        if (var1 != ',' && var1 != ']' && var1 != '}' && var1 != 0) {
                           return false;
                        }
                     }

                     this.type = JSONValidator.Type.Value;
                     return true;
                  }
               }
            }
         } else if (var1 == 't') {
            this.next();
            if (this.ch != 'r') {
               return false;
            } else {
               this.next();
               if (this.ch != 'u') {
                  return false;
               } else {
                  this.next();
                  if (this.ch != 'e') {
                     return false;
                  } else {
                     this.next();
                     if (!isWhiteSpace(this.ch)) {
                        var1 = this.ch;
                        if (var1 != ',' && var1 != ']' && var1 != '}' && var1 != 0) {
                           return false;
                        }
                     }

                     this.type = JSONValidator.Type.Value;
                     return true;
                  }
               }
            }
         } else if (var1 == '{') {
            this.next();

            while (isWhiteSpace(this.ch)) {
               this.next();
            }

            if (this.ch == '}') {
               this.next();
               this.type = JSONValidator.Type.Object;
               return true;
            } else {
               while (this.ch == '"') {
                  this.fieldName();
                  this.skipWhiteSpace();
                  if (this.ch != ':') {
                     break;
                  }

                  this.next();
                  this.skipWhiteSpace();
                  if (!this.any()) {
                     return false;
                  }

                  this.skipWhiteSpace();
                  var1 = this.ch;
                  if (var1 != ',') {
                     if (var1 == '}') {
                        this.next();
                        this.type = JSONValidator.Type.Object;
                        return true;
                     }
                     break;
                  }

                  this.next();
                  this.skipWhiteSpace();
               }

               return false;
            }
         } else {
            switch (var1) {
               case '0':
               case '1':
               case '2':
               case '3':
               case '4':
               case '5':
               case '6':
               case '7':
               case '8':
               case '9':
                  break label210;
               default:
                  return false;
            }
         }
      }
   }

   public static JSONValidator from(Reader var0) {
      return new JSONValidator.ReaderValidator(var0);
   }

   public static JSONValidator from(String var0) {
      return new JSONValidator.UTF16Validator(var0);
   }

   public static JSONValidator fromUtf8(InputStream var0) {
      return new JSONValidator.UTF8InputStreamValidator(var0);
   }

   public static JSONValidator fromUtf8(byte[] var0) {
      return new JSONValidator.UTF8Validator(var0);
   }

   static final boolean isWhiteSpace(char var0) {
      boolean var1;
      if (var0 != ' ' && var0 != '\t' && var0 != '\r' && var0 != '\n' && var0 != '\f' && var0 != '\b') {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public void close() throws IOException {
   }

   protected void fieldName() {
      this.next();

      while (true) {
         char var1 = this.ch;
         if (var1 == '\\') {
            this.next();
            if (this.ch == 'u') {
               this.next();
               this.next();
               this.next();
               this.next();
               this.next();
            } else {
               this.next();
            }
         } else {
            if (var1 == '"') {
               this.next();
               return;
            }

            this.next();
         }
      }
   }

   public JSONValidator.Type getType() {
      if (this.type == null) {
         this.validate();
      }

      return this.type;
   }

   public boolean isSupportMultiValue() {
      return this.supportMultiValue;
   }

   abstract void next();

   public JSONValidator setSupportMultiValue(boolean var1) {
      this.supportMultiValue = var1;
      return this;
   }

   void skipWhiteSpace() {
      while (isWhiteSpace(this.ch)) {
         this.next();
      }
   }

   protected boolean string() {
      this.next();

      while (!this.eof) {
         char var1 = this.ch;
         if (var1 == '\\') {
            this.next();
            if (this.ch == 'u') {
               this.next();
               this.next();
               this.next();
               this.next();
               this.next();
            } else {
               this.next();
            }
         } else {
            if (var1 == '"') {
               this.next();
               return true;
            }

            this.next();
         }
      }

      return false;
   }

   public boolean validate() {
      Boolean var1 = this.validateResult;
      if (var1 != null) {
         return var1;
      } else {
         while (this.any()) {
            this.skipWhiteSpace();
            this.count++;
            if (this.eof) {
               this.validateResult = true;
               return true;
            }

            if (!this.supportMultiValue) {
               this.validateResult = false;
               return false;
            }

            this.skipWhiteSpace();
            if (this.eof) {
               this.validateResult = true;
               return true;
            }
         }

         this.validateResult = false;
         return false;
      }
   }

   static class ReaderValidator extends JSONValidator {
      private static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
      private char[] buf;
      private int end = -1;
      final Reader r;
      private int readCount = 0;

      ReaderValidator(Reader var1) {
         this.r = var1;
         ThreadLocal var3 = bufLocal;
         char[] var2 = (char[])var3.get();
         this.buf = var2;
         if (var2 != null) {
            var3.set(null);
         } else {
            this.buf = new char[8192];
         }

         this.next();
         this.skipWhiteSpace();
      }

      @Override
      public void close() throws IOException {
         bufLocal.set(this.buf);
         this.r.close();
      }

      @Override
      void next() {
         if (this.pos < this.end) {
            char[] var2 = this.buf;
            int var1 = this.pos + 1;
            this.pos = var1;
            this.ch = var2[var1];
         } else if (!this.eof) {
            int var5;
            try {
               Reader var6 = this.r;
               char[] var3 = this.buf;
               var5 = var6.read(var3, 0, var3.length);
               this.readCount++;
            } catch (IOException var4) {
               throw new JSONException("read error");
            }

            if (var5 > 0) {
               this.ch = this.buf[0];
               this.pos = 0;
               this.end = var5 - 1;
            } else {
               if (var5 != -1) {
                  this.pos = 0;
                  this.end = 0;
                  this.buf = null;
                  this.ch = 0;
                  this.eof = true;
                  throw new JSONException("read error");
               }

               this.pos = 0;
               this.end = 0;
               this.buf = null;
               this.ch = 0;
               this.eof = true;
            }
         }
      }
   }

   public static enum Type {
      Array,
      Object,
      Value;
      private static final JSONValidator.Type[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         JSONValidator.Type var0 = new JSONValidator.Type();
         Object = var0;
         JSONValidator.Type var1 = new JSONValidator.Type();
         Array = var1;
         JSONValidator.Type var2 = new JSONValidator.Type();
         Value = var2;
         $VALUES = new JSONValidator.Type[]{var0, var1, var2};
      }
   }

   static class UTF16Validator extends JSONValidator {
      private final String str;

      public UTF16Validator(String var1) {
         this.str = var1;
         this.next();
         this.skipWhiteSpace();
      }

      @Override
      protected final void fieldName() {
         int var1 = this.pos;

         while (true) {
            int var2 = var1 + 1;
            if (var2 >= this.str.length()) {
               break;
            }

            char var3 = this.str.charAt(var2);
            if (var3 == '\\') {
               break;
            }

            var1 = var2;
            if (var3 == '"') {
               String var4 = this.str;
               var1 = var2 + 1;
               this.ch = var4.charAt(var1);
               this.pos = var1;
               return;
            }
         }

         this.next();

         while (true) {
            while (this.ch == '\\') {
               this.next();
               if (this.ch == 'u') {
                  this.next();
                  this.next();
                  this.next();
                  this.next();
                  this.next();
               } else {
                  this.next();
               }
            }

            if (this.ch == '"') {
               this.next();
               break;
            }

            if (this.eof) {
               break;
            }

            this.next();
         }
      }

      @Override
      void next() {
         this.pos++;
         if (this.pos >= this.str.length()) {
            this.ch = 0;
            this.eof = true;
         } else {
            this.ch = this.str.charAt(this.pos);
         }
      }
   }

   static class UTF8InputStreamValidator extends JSONValidator {
      private static final ThreadLocal<byte[]> bufLocal = new ThreadLocal<>();
      private byte[] buf;
      private int end = -1;
      private final InputStream is;
      private int readCount = 0;

      public UTF8InputStreamValidator(InputStream var1) {
         this.is = var1;
         ThreadLocal var3 = bufLocal;
         byte[] var2 = (byte[])var3.get();
         this.buf = var2;
         if (var2 != null) {
            var3.set(null);
         } else {
            this.buf = new byte[8192];
         }

         this.next();
         this.skipWhiteSpace();
      }

      @Override
      public void close() throws IOException {
         bufLocal.set(this.buf);
         this.is.close();
      }

      @Override
      void next() {
         if (this.pos < this.end) {
            byte[] var2 = this.buf;
            int var1 = this.pos + 1;
            this.pos = var1;
            this.ch = (char)var2[var1];
         } else if (!this.eof) {
            int var5;
            try {
               InputStream var3 = this.is;
               byte[] var6 = this.buf;
               var5 = var3.read(var6, 0, var6.length);
               this.readCount++;
            } catch (IOException var4) {
               throw new JSONException("read error");
            }

            if (var5 > 0) {
               this.ch = (char)this.buf[0];
               this.pos = 0;
               this.end = var5 - 1;
            } else {
               if (var5 != -1) {
                  this.pos = 0;
                  this.end = 0;
                  this.buf = null;
                  this.ch = 0;
                  this.eof = true;
                  throw new JSONException("read error");
               }

               this.pos = 0;
               this.end = 0;
               this.buf = null;
               this.ch = 0;
               this.eof = true;
            }
         }
      }
   }

   static class UTF8Validator extends JSONValidator {
      private final byte[] bytes;

      public UTF8Validator(byte[] var1) {
         this.bytes = var1;
         this.next();
         this.skipWhiteSpace();
      }

      @Override
      void next() {
         this.pos++;
         int var1 = this.pos;
         byte[] var2 = this.bytes;
         if (var1 >= var2.length) {
            this.ch = 0;
            this.eof = true;
         } else {
            this.ch = (char)var2[this.pos];
         }
      }
   }
}
