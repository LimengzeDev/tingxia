package okio

import java.util.zip.CRC32
import java.util.zip.Deflater

class GzipSink(sink: Sink) : Sink {
   private final var closed: Boolean
   private final val crc: CRC32
   public final val deflater: Deflater
      public final get() {
         return this.deflater;
      }

   private final val deflaterSink: DeflaterSink
   private final val sink: RealBufferedSink

   init {
      var var2: RealBufferedSink = new RealBufferedSink(var1);
      this.sink = var2;
      var var3: Deflater = new Deflater(-1, true);
      this.deflater = var3;
      this.deflaterSink = new DeflaterSink(var2, var3);
      this.crc = new CRC32();
      var var4: Buffer = var2.bufferField;
      var2.bufferField.writeShort(8075);
      var4.writeByte(8);
      var4.writeByte(0);
      var4.writeInt(0);
      var4.writeByte(0);
      var4.writeByte(0);
   }

   private fun updateCrc(buffer: Buffer, byteCount: Long) {
      var var5: Segment = var1.head;

      while (var2 > 0L) {
         var var4: Int = (int)Math.min(var2, (long)(var5.limit - var5.pos));
         this.crc.update(var5.data, var5.pos, var4);
         var2 -= (long)var4;
         var5 = var5.next;
      }
   }

   private fun writeFooter() {
      this.sink.writeIntLe((int)this.crc.getValue());
      this.sink.writeIntLe((int)this.deflater.getBytesRead());
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "deflater", imports = []))
   public fun deflater(): Deflater {
      return this.deflater;
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      if (!this.closed) {
         label42:
         try {
            this.deflaterSink.finishDeflate$okio();
            this.writeFooter();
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

   @Throws(java/io/IOException::class)
   public override fun flush() {
      this.deflaterSink.flush();
   }

   public override fun timeout(): Timeout {
      return this.sink.timeout();
   }

   @Throws(java/io/IOException::class)
   public override fun write(source: Buffer, byteCount: Long) {
      var var7: Long;
      var var5: Byte = (byte)(if ((var7 = var2 - 0L) == 0L) 0 else (if (var7 < 0L) -1 else 1));
      var var4: Boolean;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (var5 != 0) {
            this.updateCrc(var1, var2);
            this.deflaterSink.write(var1, var2);
         }
      } else {
         var var6: StringBuilder = new StringBuilder();
         var6.append("byteCount < 0: ");
         var6.append(var2);
         throw (new IllegalArgumentException(var6.toString().toString())) as java.lang.Throwable;
      }
   }
}
