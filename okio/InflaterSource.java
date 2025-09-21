package okio

import java.io.EOFException
import java.io.IOException
import java.util.zip.DataFormatException
import java.util.zip.Inflater

class InflaterSource internal constructor(source: BufferedSource, inflater: Inflater) : Source {
   private final var bufferBytesHeldByInflater: Int
   private final var closed: Boolean
   private final val inflater: Inflater
   private final val source: BufferedSource

   init {
      this.source = var1;
      this.inflater = var2;
   }

   public constructor(source: Source, inflater: Inflater) : this(Okio.buffer(var1), var2)
   private fun releaseBytesAfterInflate() {
      if (this.bufferBytesHeldByInflater != 0) {
         var var2: Int = this.bufferBytesHeldByInflater - this.inflater.getRemaining();
         this.bufferBytesHeldByInflater -= var2;
         this.source.skip((long)var2);
      }
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      if (!this.closed) {
         this.inflater.end();
         this.closed = true;
         this.source.close();
      }
   }

   @Throws(java/io/IOException::class)
   public override fun read(sink: Buffer, byteCount: Long): Long {
      do {
         var var4: Long = this.readOrInflate(var1, var2);
         if (var4 > 0L) {
            return var4;
         }

         if (this.inflater.finished() || this.inflater.needsDictionary()) {
            return -1L;
         }
      } while (!this.source.exhausted());

      throw (new EOFException("source exhausted prematurely")) as java.lang.Throwable;
   }

   @Throws(java/io/IOException::class)
   public fun readOrInflate(sink: Buffer, byteCount: Long): Long {
      var var21: Long;
      var var5: Byte = (byte)(if ((var21 = var2 - 0L) == 0L) 0 else (if (var21 < 0L) -1 else 1));
      var var4: Boolean;
      if (var2 >= 0L) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      if (var4) {
         if (!(this.closed xor true)) {
            throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
         } else if (var5 == 0) {
            return 0L;
         } else {
            var var10000: DataFormatException;
            label48: {
               var var8: Segment;
               try {
                  var8 = var1.writableSegment$okio(1);
                  var4 = (int)Math.min(var2, (long)(8192 - var8.limit));
                  this.refill();
                  var4 = this.inflater.inflate(var8.data, var8.limit, var4);
                  this.releaseBytesAfterInflate();
               } catch (DataFormatException var12) {
                  var10000 = var12;
                  break label48;
               }

               label45:
               if (var4 > 0) {
                  try {
                     var8.limit += var4;
                     var2 = var1.size();
                  } catch (DataFormatException var10) {
                     var10000 = var10;
                     break label45;
                  }

                  var var6: Long = (long)var4;

                  try {
                     var1.setSize$okio(var2 + var6);
                     return var6;
                  } catch (DataFormatException var9) {
                     var10000 = var9;
                  }
               } else {
                  try {
                     if (var8.pos == var8.limit) {
                        var1.head = var8.pop();
                        SegmentPool.recycle(var8);
                     }

                     return 0L;
                  } catch (DataFormatException var11) {
                     var10000 = var11;
                  }
               }
            }

            throw (new IOException(var10000)) as java.lang.Throwable;
         }
      } else {
         var var13: StringBuilder = new StringBuilder();
         var13.append("byteCount < 0: ");
         var13.append(var2);
         throw (new IllegalArgumentException(var13.toString().toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public fun refill(): Boolean {
      if (!this.inflater.needsInput()) {
         return false;
      } else if (this.source.exhausted()) {
         return true;
      } else {
         var var1: Segment = this.source.getBuffer().head;
         this.bufferBytesHeldByInflater = var1.limit - var1.pos;
         this.inflater.setInput(var1.data, var1.pos, this.bufferBytesHeldByInflater);
         return false;
      }
   }

   public override fun timeout(): Timeout {
      return this.source.timeout();
   }
}
