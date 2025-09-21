package okio.internal

import java.io.EOFException
import okio.-Util
import okio.Buffer
import okio.BufferedSource
import okio.ByteString
import okio.Okio
import okio.Options
import okio.PeekSource
import okio.RealBufferedSource
import okio.Sink
import okio.Timeout

internal inline fun RealBufferedSource.commonClose() {
   if (!var0.closed) {
      var0.closed = true;
      var0.source.close();
      var0.bufferField.clear();
   }
}

internal inline fun RealBufferedSource.commonExhausted(): Boolean {
   var var1: Boolean = true;
   if (!(var0.closed xor true)) {
      throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
   } else {
      if (!var0.bufferField.exhausted() || var0.source.read(var0.bufferField, (long)8192) != -1L) {
         var1 = false;
      }

      return var1;
   }
}

internal inline fun RealBufferedSource.commonIndexOf(b: Byte, fromIndex: Long, toIndex: Long): Long {
   var var6: Boolean = true;
   if (!(var0.closed xor true)) {
      throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
   } else {
      if (0L > var2 || var4 < var2) {
         var6 = false;
      }

      if (!var6) {
         var var10: StringBuilder = new StringBuilder();
         var10.append("fromIndex=");
         var10.append(var2);
         var10.append(" toIndex=");
         var10.append(var4);
         throw (new IllegalArgumentException(var10.toString().toString())) as java.lang.Throwable;
      } else {
         while (var2 < var4) {
            var var7: Long = var0.bufferField.indexOf(var1, var2, var4);
            if (var7 != -1L) {
               return var7;
            }

            var7 = var0.bufferField.size();
            if (var7 >= var4 || var0.source.read(var0.bufferField, (long)8192) == -1L) {
               break;
            }

            var2 = Math.max(var2, var7);
         }

         return -1L;
      }
   }
}

internal inline fun RealBufferedSource.commonIndexOf(bytes: ByteString, fromIndex: Long): Long {
   if (!(var0.closed xor true)) {
      throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
   } else {
      while (true) {
         var var4: Long = var0.bufferField.indexOf(var1, var2);
         if (var4 != -1L) {
            return var4;
         }

         var4 = var0.bufferField.size();
         if (var0.source.read(var0.bufferField, (long)8192) == -1L) {
            return -1L;
         }

         var2 = Math.max(var2, var4 - (long)var1.size() + 1L);
      }
   }
}

internal inline fun RealBufferedSource.commonIndexOfElement(targetBytes: ByteString, fromIndex: Long): Long {
   if (!(var0.closed xor true)) {
      throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
   } else {
      while (true) {
         var var4: Long = var0.bufferField.indexOfElement(var1, var2);
         if (var4 != -1L) {
            return var4;
         }

         var4 = var0.bufferField.size();
         if (var0.source.read(var0.bufferField, (long)8192) == -1L) {
            return -1L;
         }

         var2 = Math.max(var2, var4);
      }
   }
}

internal inline fun RealBufferedSource.commonPeek(): BufferedSource {
   return Okio.buffer(new PeekSource(var0));
}

internal inline fun RealBufferedSource.commonRangeEquals(offset: Long, bytes: ByteString, bytesOffset: Int, byteCount: Int): Boolean {
   if (var0.closed xor true) {
      if (var1 >= 0L && var4 >= 0 && var5 >= 0 && var3.size() - var4 >= var5) {
         for (int var6 = 0; var6 < var5; var6++) {
            var var7: Long = (long)var6 + var1;
            if (!var0.request(1L + (long)var6 + var1)) {
               return false;
            }

            if (var0.bufferField.getByte(var7) != var3.getByte(var4 + var6)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   } else {
      throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
   }
}

internal inline fun RealBufferedSource.commonRead(sink: ByteArray, offset: Int, byteCount: Int): Int {
   var var6: Long = (long)var1.length;
   var var4: Long = (long)var2;
   var var8: Long = (long)var3;
   -Util.checkOffsetAndCount(var6, var4, (long)var3);
   return if (var0.bufferField.size() == 0L && var0.source.read(var0.bufferField, (long)8192) == -1L)
      -1
      else
      var0.bufferField.read(var1, var2, (int)Math.min(var8, var0.bufferField.size()));
}

internal inline fun RealBufferedSource.commonRead(sink: Buffer, byteCount: Long): Long {
   var var4: Boolean;
   if (var2 >= 0L) {
      var4 = true;
   } else {
      var4 = false;
   }

   if (var4) {
      label18:
      if (true xor var0.closed) {
         return if (var0.bufferField.size() == 0L && var0.source.read(var0.bufferField, (long)8192) == -1L)
            -1L
            else
            var0.bufferField.read(var1, Math.min(var2, var0.bufferField.size()));
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   } else {
      var var5: StringBuilder = new StringBuilder();
      var5.append("byteCount < 0: ");
      var5.append(var2);
      throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun RealBufferedSource.commonReadAll(sink: Sink): Long {
   var var2: Long = 0L;

   while (var0.source.read(var0.bufferField, (long)8192) != -1L) {
      var var4: Long = var0.bufferField.completeSegmentByteCount();
      if (var4 > 0L) {
         var2 += var4;
         var1.write(var0.bufferField, var4);
      }
   }

   var var6: Long = var2;
   if (var0.bufferField.size() > 0L) {
      var6 = var2 + var0.bufferField.size();
      var1.write(var0.bufferField, var0.bufferField.size());
   }

   return var6;
}

internal inline fun RealBufferedSource.commonReadByte(): Byte {
   var0.require(1L);
   return var0.bufferField.readByte();
}

internal inline fun RealBufferedSource.commonReadByteArray(): ByteArray {
   var0.bufferField.writeAll(var0.source);
   return var0.bufferField.readByteArray();
}

internal inline fun RealBufferedSource.commonReadByteArray(byteCount: Long): ByteArray {
   var0.require(var1);
   return var0.bufferField.readByteArray(var1);
}

internal inline fun RealBufferedSource.commonReadByteString(): ByteString {
   var0.bufferField.writeAll(var0.source);
   return var0.bufferField.readByteString();
}

internal inline fun RealBufferedSource.commonReadByteString(byteCount: Long): ByteString {
   var0.require(var1);
   return var0.bufferField.readByteString(var1);
}

internal inline fun RealBufferedSource.commonReadDecimalLong(): Long {
   var0.require(1L);
   var var3: Long = 0L;

   while (true) {
      var var5: Long = var3 + 1L;
      if (!var0.request(var3 + 1L)) {
         break;
      }

      var var1: Byte = var0.bufferField.getByte(var3);
      if (var1 < (byte)48 || var1 > (byte)57) {
         var var9: Long;
         var var2: Boolean = (boolean)(if ((var9 = var3 - 0L) == 0L) 0 else (if (var9 < 0L) -1 else 1));
         if (var3 != 0L || var1 != (byte)45) {
            if (!var2) {
               var var8: StringBuilder = new StringBuilder();
               var8.append("Expected leading [0-9] or '-' character but was 0x");
               var var7: java.lang.String = Integer.toString(var1, CharsKt.checkRadix(CharsKt.checkRadix(16)));
               var8.append(var7);
               throw (new NumberFormatException(var8.toString())) as java.lang.Throwable;
            }
            break;
         }
      }

      var3 = var5;
   }

   return var0.bufferField.readDecimalLong();
}

internal inline fun RealBufferedSource.commonReadFully(sink: Buffer, byteCount: Long) {
   try {
      var0.require(var2);
   } catch (EOFException var5) {
      var1.writeAll(var0.bufferField);
      throw var5 as java.lang.Throwable;
   }

   var0.bufferField.readFully(var1, var2);
}

internal inline fun RealBufferedSource.commonReadFully(sink: ByteArray) {
   try {
      var0.require((long)var1.length);
   } catch (EOFException var5) {
      var var2: Int = 0;

      while (var0.bufferField.size() > 0L) {
         var var3: Int = var0.bufferField.read(var1, var2, (int)var0.bufferField.size());
         if (var3 == -1) {
            throw (new AssertionError()) as java.lang.Throwable;
         }

         var2 += var3;
      }

      throw var5 as java.lang.Throwable;
   }

   var0.bufferField.readFully(var1);
}

internal inline fun RealBufferedSource.commonReadHexadecimalUnsignedLong(): Long {
   var0.require(1L);
   var var1: Int = 0;

   while (true) {
      var var2: Int = var1 + 1;
      if (!var0.request((long)(var1 + 1))) {
         break;
      }

      var var3: Byte = var0.bufferField.getByte((long)var1);
      if ((var3 < (byte)48 || var3 > (byte)57) && (var3 < (byte)97 || var3 > (byte)102) && (var3 < (byte)65 || var3 > (byte)70)) {
         if (var1 == 0) {
            var var4: StringBuilder = new StringBuilder();
            var4.append("Expected leading [0-9a-fA-F] character but was 0x");
            var var5: java.lang.String = Integer.toString(var3, CharsKt.checkRadix(CharsKt.checkRadix(16)));
            var4.append(var5);
            throw (new NumberFormatException(var4.toString())) as java.lang.Throwable;
         }
         break;
      }

      var1 = var2;
   }

   return var0.bufferField.readHexadecimalUnsignedLong();
}

internal inline fun RealBufferedSource.commonReadInt(): Int {
   var0.require(4L);
   return var0.bufferField.readInt();
}

internal inline fun RealBufferedSource.commonReadIntLe(): Int {
   var0.require(4L);
   return var0.bufferField.readIntLe();
}

internal inline fun RealBufferedSource.commonReadLong(): Long {
   var0.require(8L);
   return var0.bufferField.readLong();
}

internal inline fun RealBufferedSource.commonReadLongLe(): Long {
   var0.require(8L);
   return var0.bufferField.readLongLe();
}

internal inline fun RealBufferedSource.commonReadShort(): Short {
   var0.require(2L);
   return var0.bufferField.readShort();
}

internal inline fun RealBufferedSource.commonReadShortLe(): Short {
   var0.require(2L);
   return var0.bufferField.readShortLe();
}

internal inline fun RealBufferedSource.commonReadUtf8(): String {
   var0.bufferField.writeAll(var0.source);
   return var0.bufferField.readUtf8();
}

internal inline fun RealBufferedSource.commonReadUtf8(byteCount: Long): String {
   var0.require(var1);
   return var0.bufferField.readUtf8(var1);
}

internal inline fun RealBufferedSource.commonReadUtf8CodePoint(): Int {
   var0.require(1L);
   var var1: Byte = var0.bufferField.getByte(0L);
   if ((var1 and 224) == 192) {
      var0.require(2L);
   } else if ((var1 and 240) == 224) {
      var0.require(3L);
   } else if ((var1 and 248) == 240) {
      var0.require(4L);
   }

   return var0.bufferField.readUtf8CodePoint();
}

internal inline fun RealBufferedSource.commonReadUtf8Line(): String? {
   var var1: Long = var0.indexOf((byte)10);
   var var3: java.lang.String;
   if (var1 == -1L) {
      if (var0.bufferField.size() != 0L) {
         var3 = var0.readUtf8(var0.bufferField.size());
      } else {
         var3 = null;
      }
   } else {
      var3 = BufferKt.readUtf8Line(var0.bufferField, var1);
   }

   return var3;
}

internal inline fun RealBufferedSource.commonReadUtf8LineStrict(limit: Long): String {
   var var4: Boolean;
   if (var1 >= 0L) {
      var4 = true;
   } else {
      var4 = false;
   }

   if (var4) {
      var var5: Long;
      if (var1 == java.lang.Long.MAX_VALUE) {
         var5 = java.lang.Long.MAX_VALUE;
      } else {
         var5 = var1 + 1L;
      }

      var var3: Byte = (byte)10;
      var var7: Long = var0.indexOf((byte)10, 0L, var5);
      if (var7 != -1L) {
         return BufferKt.readUtf8Line(var0.bufferField, var7);
      } else if (var5 < java.lang.Long.MAX_VALUE
         && var0.request(var5)
         && var0.bufferField.getByte(var5 - 1L) == (byte)13
         && var0.request(1L + var5)
         && var0.bufferField.getByte(var5) == var3) {
         return BufferKt.readUtf8Line(var0.bufferField, var5);
      } else {
         var var9: Buffer = new Buffer();
         var0.bufferField.copyTo(var9, 0L, Math.min((long)32, var0.bufferField.size()));
         var var13: StringBuilder = new StringBuilder();
         var13.append("\\n not found: limit=");
         var13.append(Math.min(var0.bufferField.size(), var1));
         var13.append(" content=");
         var13.append(var9.readByteString().hex());
         var13.append("…");
         throw (new EOFException(var13.toString())) as java.lang.Throwable;
      }
   } else {
      var var11: StringBuilder = new StringBuilder();
      var11.append("limit < 0: ");
      var11.append(var1);
      throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun RealBufferedSource.commonRequest(byteCount: Long): Boolean {
   var var3: Boolean;
   if (var1 >= 0L) {
      var3 = true;
   } else {
      var3 = false;
   }

   if (var3) {
      if (var0.closed xor true) {
         while (var0.bufferField.size() < var1) {
            if (var0.source.read(var0.bufferField, (long)8192) == -1L) {
               return false;
            }
         }

         return true;
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   } else {
      var var4: StringBuilder = new StringBuilder();
      var4.append("byteCount < 0: ");
      var4.append(var1);
      throw (new IllegalArgumentException(var4.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun RealBufferedSource.commonRequire(byteCount: Long) {
   if (!var0.request(var1)) {
      throw (new EOFException()) as java.lang.Throwable;
   }
}

internal inline fun RealBufferedSource.commonSelect(options: Options): Int {
   if (!(var0.closed xor true)) {
      throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
   } else {
      do {
         var var2: Int = BufferKt.selectPrefix(var0.bufferField, var1, true);
         if (var2 != -2) {
            if (var2 != -1) {
               var0.bufferField.skip((long)var1.getByteStrings$okio()[var2].size());
               return var2;
            } else {
               return -1;
            }
         }
      } while (var0.source.read(var0.bufferField, (long)8192) != -1L);

      return -1;
   }
}

internal inline fun RealBufferedSource.commonSkip(byteCount: Long) {
   if (var0.closed xor true) {
      while (var1 > 0L) {
         if (var0.bufferField.size() == 0L && var0.source.read(var0.bufferField, (long)8192) == -1L) {
            throw (new EOFException()) as java.lang.Throwable;
         }

         var var3: Long = Math.min(var1, var0.bufferField.size());
         var0.bufferField.skip(var3);
         var1 -= var3;
      }
   } else {
      throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
   }
}

internal inline fun RealBufferedSource.commonTimeout(): Timeout {
   return var0.source.timeout();
}

internal inline fun RealBufferedSource.commonToString(): String {
   var var1: StringBuilder = new StringBuilder();
   var1.append("buffer(");
   var1.append(var0.source);
   var1.append(')');
   return var1.toString();
}

