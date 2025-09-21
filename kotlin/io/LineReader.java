package kotlin.io

import java.io.InputStream
import java.nio.Buffer
import java.nio.ByteBuffer
import java.nio.CharBuffer
import java.nio.charset.Charset
import java.nio.charset.CharsetDecoder
import java.nio.charset.CoderResult
import kotlin.jvm.internal.Intrinsics

internal object LineReader private constructor() {
   @JvmStatic
   public LineReader INSTANCE = new LineReader();

   private const val BUFFER_SIZE: Int = 32
   private final val byteBuf: ByteBuffer
   private final val bytes: ByteArray
   private final val charBuf: CharBuffer
   private final val chars: CharArray
   private final lateinit var decoder: CharsetDecoder
   private final var directEOL: Boolean
   private final val sb: StringBuilder = new StringBuilder()

   @JvmStatic
   fun {
      var var1: ByteArray = new byte[32];
      bytes = var1;
      var var0: CharArray = new char[32];
      chars = var0;
      var var3: ByteBuffer = ByteBuffer.wrap(var1);
      byteBuf = var3;
      var var2: CharBuffer = CharBuffer.wrap(var0);
      charBuf = var2;
   }


   private fun compactBytes(): Int {
      var var2: ByteBuffer = byteBuf;
      byteBuf.compact();
      var var1: Int = var2.position();
      ((Buffer)var2).position(0);
      return var1;
   }

   private fun decode(endOfInput: Boolean): Int {
      while (true) {
         var var3: CharsetDecoder = decoder;
         if (decoder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
            var3 = null;
         }

         var var9: CharBuffer = charBuf;
         var var7: CoderResult = var3.decode(byteBuf, charBuf, var1);
         if (var7.isError()) {
            this.resetAll();
            var7.throwException();
         }

         var var2: Int = var9.position();
         if (!var7.isOverflow()) {
            return var2;
         }

         var var8: CharArray = chars;
         sb.append(chars, 0, --var2);
         ((Buffer)var9).position(0);
         ((Buffer)var9).limit(32);
         var9.put(var8[var2]);
      }
   }

   private fun decodeEndOfInput(nBytes: Int, nChars: Int): Int {
      var var5: ByteBuffer = byteBuf;
      ((Buffer)byteBuf).limit(var1);
      ((Buffer)charBuf).position(var2);
      var1 = this.decode(true);
      var var3: CharsetDecoder = decoder;
      if (decoder == null) {
         Intrinsics.throwUninitializedPropertyAccessException("decoder");
         var3 = null;
      }

      var3.reset();
      ((Buffer)var5).position(0);
      return var1;
   }

   private fun resetAll() {
      var var1: CharsetDecoder = decoder;
      if (decoder == null) {
         Intrinsics.throwUninitializedPropertyAccessException("decoder");
         var1 = null;
      }

      var1.reset();
      ((Buffer)byteBuf).position(0);
      sb.setLength(0);
   }

   private fun trimStringBuilder() {
      var var1: StringBuilder = sb;
      sb.setLength(32);
      var1.trimToSize();
   }

   private fun updateCharset(charset: Charset) {
      var var7: CharsetDecoder = var1.newDecoder();
      decoder = var7;
      var var5: ByteBuffer = byteBuf;
      ((Buffer)byteBuf).clear();
      var var6: CharBuffer = charBuf;
      ((Buffer)charBuf).clear();
      var5.put((byte)10);
      ((Buffer)var5).flip();
      var var8: CharsetDecoder = decoder;
      if (decoder == null) {
         Intrinsics.throwUninitializedPropertyAccessException("decoder");
         var8 = null;
      }

      var8.decode(var5, var6, false);
      var var2: Boolean = false;
      if (var6.position() == 1) {
         var2 = false;
         if (var6.get(0) == '\n') {
            var2 = true;
         }
      }

      directEOL = var2;
      this.resetAll();
   }

   public fun readLine(inputStream: InputStream, charset: Charset): String? {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label174: {
         var var9: CharsetDecoder;
         try {
            var9 = decoder;
         } catch (java.lang.Throwable var26) {
            var10000 = var26;
            break label174;
         }

         label166: {
            if (var9 != null) {
               var var8: CharsetDecoder = var9;
               if (var9 == null) {
                  try {
                     Intrinsics.throwUninitializedPropertyAccessException("decoder");
                  } catch (java.lang.Throwable var24) {
                     var10000 = var24;
                     break label174;
                  }

                  var8 = null;
               }

               try {
                  if (var8.charset() == var2) {
                     break label166;
                  }
               } catch (java.lang.Throwable var25) {
                  var10000 = var25;
                  break label174;
               }
            }

            try {
               this.updateCharset(var2);
            } catch (java.lang.Throwable var23) {
               var10000 = var23;
               break label174;
            }
         }

         var var3: Int = 0;
         var var4: Int = 0;

         while (true) {
            var var7: Int;
            try {
               var7 = var1.read();
            } catch (java.lang.Throwable var19) {
               var10000 = var19;
               break label174;
            }

            if (var7 == -1) {
               var var326: Int;
               try {
                  var326 = sb.length();
               } catch (java.lang.Throwable var16) {
                  var10000 = var16;
                  break label174;
               }

               var var327: Boolean;
               if (var326 == 0) {
                  var327 = true;
               } else {
                  var327 = false;
               }

               if (var327 && var3 == 0 && var4 == 0) {
                  // $VF: monitorexit
                  return null;
               }

               try {
                  var4 = this.decodeEndOfInput(var3, var4);
                  break;
               } catch (java.lang.Throwable var15) {
                  var10000 = var15;
                  break label174;
               }
            }

            try {
               var320 = bytes;
            } catch (java.lang.Throwable var18) {
               var10000 = var18;
               break label174;
            }

            var var5: Int;
            label177: {
               var5 = var3 + 1;
               var320[var3] = (byte)var7;
               if (var7 != 10 && var5 != 32) {
                  try {
                     if (directEOL) {
                        break label177;
                     }
                  } catch (java.lang.Throwable var22) {
                     var10000 = var22;
                     break label174;
                  }
               }

               try {
                  var321 = byteBuf;
                  ((Buffer)byteBuf).limit(var5);
                  ((Buffer)charBuf).position(var4);
                  var4 = this.decode(false);
               } catch (java.lang.Throwable var17) {
                  var10000 = var17;
                  break label174;
               }

               if (var4 > 0) {
                  try {
                     if (chars[var4 - 1] == '\n') {
                        ((Buffer)var321).position(0);
                        break;
                     }
                  } catch (java.lang.Throwable var21) {
                     var10000 = var21;
                     break label174;
                  }
               }

               try {
                  var3 = this.compactBytes();
                  continue;
               } catch (java.lang.Throwable var20) {
                  var10000 = var20;
                  break label174;
               }
            }

            var3 = var5;
         }

         var3 = var4;
         if (var4 > 0) {
            try {
               var316 = chars;
            } catch (java.lang.Throwable var14) {
               var10000 = var14;
               break label174;
            }

            var3 = var4;
            if (var316[var4 - 1] == '\n') {
               var3 = --var4;
               if (var4 > 0) {
                  var3 = var4;
                  if (var316[var4 - 1] == '\r') {
                     var3 = var4 - 1;
                  }
               }
            }
         }

         label115: {
            label114: {
               try {
                  var322 = sb;
                  if (sb.length() == 0) {
                     break label114;
                  }
               } catch (java.lang.Throwable var13) {
                  var10000 = var13;
                  break label174;
               }

               var325 = false;
               break label115;
            }

            var325 = true;
         }

         label108:
         if (var325) {
            try {
               var317 = new java.lang.String(chars, 0, var3);
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label108;
            }

            // $VF: monitorexit
            return var317;
         } else {
            label178: {
               try {
                  var322.append(chars, 0, var3);
                  var318 = var322.toString();
                  if (var322.length() > 32) {
                     this.trimStringBuilder();
                  }
               } catch (java.lang.Throwable var12) {
                  var10000 = var12;
                  break label178;
               }

               try {
                  var322.setLength(0);
               } catch (java.lang.Throwable var11) {
                  var10000 = var11;
                  break label178;
               }

               // $VF: monitorexit
               return var318;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }
}
