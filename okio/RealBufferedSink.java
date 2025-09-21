package okio

import java.io.EOFException
import java.io.IOException
import java.io.OutputStream
import java.nio.ByteBuffer
import java.nio.charset.Charset

internal class RealBufferedSink(sink: Sink) : BufferedSink {
   public open val buffer: Buffer
      public open inline get() {
         return this.bufferField;
      }

   public final val bufferField: Buffer
   public final var closed: Boolean
      private set
   public final val sink: Sink

   init {
      this.sink = var1;
      this.bufferField = new Buffer();
   }

   public override fun buffer(): Buffer {
      return this.bufferField;
   }

   public override fun close() {
      if (!this.closed) {
         var var1: Any = null as java.lang.Throwable;

         label31:
         try {
            if (this.bufferField.size() > 0L) {
               var1 = this.sink;
               this.sink.write(this.bufferField, this.bufferField.size());
            }
         } catch (java.lang.Throwable var5) {
            break label31;
         }

         var var10: Any;
         label26: {
            try {
               ;
            } catch (java.lang.Throwable var4) {
               var10 = var1;
               if (var1 == null) {
                  var10 = var4;
               }
               break label26;
            }

            var10 = var1;
         }

         this.closed = true;
         if (var10 != null) {
            throw var10;
         }
      }
   }

   public override fun emit(): BufferedSink {
      if (this.closed xor true) {
         var var1: Long = this.bufferField.size();
         if (var1 > 0L) {
            this.sink.write(this.bufferField, var1);
         }

         return this;
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun emitCompleteSegments(): BufferedSink {
      if (this.closed xor true) {
         var var1: Long = this.bufferField.completeSegmentByteCount();
         if (var1 > 0L) {
            this.sink.write(this.bufferField, var1);
         }

         return this;
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun flush() {
      if (this.closed xor true) {
         if (this.bufferField.size() > 0L) {
            this.sink.write(this.bufferField, this.bufferField.size());
         }

         this.sink.flush();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun isOpen(): Boolean {
      return this.closed xor true;
   }

   public override fun outputStream(): OutputStream {
      return new OutputStream(this) {
         final RealBufferedSink this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void close() {
            this.this$0.close();
         }

         @Override
         public void flush() {
            if (!this.this$0.closed) {
               this.this$0.flush();
            }
         }

         @Override
         public java.lang.String toString() {
            var var1: StringBuilder = new StringBuilder();
            var1.append(this.this$0);
            var1.append(".outputStream()");
            return var1.toString();
         }

         @Override
         public void write(int var1) {
            if (!this.this$0.closed) {
               this.this$0.bufferField.writeByte((byte)var1);
               this.this$0.emitCompleteSegments();
            } else {
               throw (new IOException("closed")) as java.lang.Throwable;
            }
         }

         @Override
         public void write(byte[] var1, int var2, int var3) {
            if (!this.this$0.closed) {
               this.this$0.bufferField.write(var1, var2, var3);
               this.this$0.emitCompleteSegments();
            } else {
               throw (new IOException("closed")) as java.lang.Throwable;
            }
         }
      };
   }

   public override fun timeout(): Timeout {
      return this.sink.timeout();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("buffer(");
      var1.append(this.sink);
      var1.append(')');
      return var1.toString();
   }

   public override fun write(source: ByteBuffer): Int {
      if (this.closed xor true) {
         var var2: Int = this.bufferField.write(var1);
         this.emitCompleteSegments();
         return var2;
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun write(byteString: ByteString): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.write(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun write(byteString: ByteString, offset: Int, byteCount: Int): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.write(var1, var2, var3);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun write(source: Source, byteCount: Long): BufferedSink {
      while (var2 > 0L) {
         var var4: Long = var1.read(this.bufferField, var2);
         if (var4 == -1L) {
            throw (new EOFException()) as java.lang.Throwable;
         }

         var2 -= var4;
         this.emitCompleteSegments();
      }

      return this;
   }

   public override fun write(source: ByteArray): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.write(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun write(source: ByteArray, offset: Int, byteCount: Int): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.write(var1, var2, var3);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun write(source: Buffer, byteCount: Long) {
      if (this.closed xor true) {
         this.bufferField.write(var1, var2);
         this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeAll(source: Source): Long {
      var var2: Long = 0L;

      while (true) {
         var var4: Long = var1.read(this.bufferField, (long)8192);
         if (var4 == -1L) {
            return var2;
         }

         var2 += var4;
         this.emitCompleteSegments();
      }
   }

   public override fun writeByte(b: Int): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeByte(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeDecimalLong(v: Long): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeDecimalLong(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeHexadecimalUnsignedLong(v: Long): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeHexadecimalUnsignedLong(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeInt(i: Int): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeInt(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeIntLe(i: Int): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeIntLe(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeLong(v: Long): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeLong(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeLongLe(v: Long): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeLongLe(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeShort(s: Int): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeShort(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeShortLe(s: Int): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeShortLe(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeString(string: String, beginIndex: Int, endIndex: Int, charset: Charset): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeString(var1, var2, var3, var4);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeString(string: String, charset: Charset): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeString(var1, var2);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeUtf8(string: String): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeUtf8(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeUtf8(string: String, beginIndex: Int, endIndex: Int): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeUtf8(var1, var2, var3);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   public override fun writeUtf8CodePoint(codePoint: Int): BufferedSink {
      if (this.closed xor true) {
         this.bufferField.writeUtf8CodePoint(var1);
         return this.emitCompleteSegments();
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }
}
