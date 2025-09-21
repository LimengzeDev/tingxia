package okio

import java.util.zip.Deflater

class DeflaterSink internal constructor(sink: BufferedSink, deflater: Deflater) : Sink {
   private final var closed: Boolean
   private final val deflater: Deflater
   private final val sink: BufferedSink

   init {
      this.sink = var1;
      this.deflater = var2;
   }

   public constructor(sink: Sink, deflater: Deflater) : this(Okio.buffer(var1), var2)
   private fun deflate(syncFlush: Boolean) {
      var var4: Buffer = this.sink.getBuffer();

      while (true) {
         var var3: Segment = var4.writableSegment$okio(1);
         var var2: Int;
         if (var1) {
            var2 = this.deflater.deflate(var3.data, var3.limit, 8192 - var3.limit, 2);
         } else {
            var2 = this.deflater.deflate(var3.data, var3.limit, 8192 - var3.limit);
         }

         if (var2 > 0) {
            var3.limit += var2;
            var4.setSize$okio(var4.size() + (long)var2);
            this.sink.emitCompleteSegments();
         } else if (this.deflater.needsInput()) {
            if (var3.pos == var3.limit) {
               var4.head = var3.pop();
               SegmentPool.recycle(var3);
            }

            return;
         }
      }
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      if (!this.closed) {
         label42:
         try {
            this.finishDeflate$okio();
         } catch (java.lang.Throwable var6) {
            break label42;
         }

         var var1: java.lang.Throwable;
         label39: {
            try {
               ;
            } catch (java.lang.Throwable var5) {
               var1 = null as java.lang.Throwable;
               if (null as java.lang.Throwable == null) {
                  var1 = var5;
               }
               break label39;
            }

            var1 = null as java.lang.Throwable;
         }

         var var16: java.lang.Throwable;
         label32: {
            try {
               this.sink.close();
            } catch (java.lang.Throwable var4) {
               var16 = var1;
               if (var1 == null) {
                  var16 = var4;
               }
               break label32;
            }

            var16 = var1;
         }

         this.closed = true;
         if (var16 != null) {
            throw var16;
         }
      }
   }

   internal fun finishDeflate() {
      this.deflater.finish();
      this.deflate(false);
   }

   @Throws(java/io/IOException::class)
   public override fun flush() {
      this.deflate(true);
      this.sink.flush();
   }

   public override fun timeout(): Timeout {
      return this.sink.timeout();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DeflaterSink(");
      var1.append(this.sink);
      var1.append(')');
      return var1.toString();
   }

   @Throws(java/io/IOException::class)
   public override fun write(source: Buffer, byteCount: Long) {
      -Util.checkOffsetAndCount(var1.size(), 0L, var2);

      while (var2 > 0L) {
         var var9: Segment = var1.head;
         var var4: Int = (int)Math.min(var2, (long)(var9.limit - var9.pos));
         this.deflater.setInput(var9.data, var9.pos, var4);
         this.deflate(false);
         var var7: Long = var1.size();
         var var5: Long = (long)var4;
         var1.setSize$okio(var7 - (long)var4);
         var9.pos += var4;
         if (var9.pos == var9.limit) {
            var1.head = var9.pop();
            SegmentPool.recycle(var9);
         }

         var2 -= var5;
      }
   }
}
