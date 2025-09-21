package okio

import java.io.EOFException
import java.io.IOException
import java.util.Arrays
import java.util.zip.CRC32
import java.util.zip.Inflater

class GzipSource(source: Source) : Source {
   private final val crc: CRC32
   private final val inflater: Inflater
   private final val inflaterSource: InflaterSource
   private final var section: Byte
   private final val source: RealBufferedSource

   init {
      var var2: RealBufferedSource = new RealBufferedSource(var1);
      this.source = var2;
      var var3: Inflater = new Inflater(true);
      this.inflater = var3;
      this.inflaterSource = new InflaterSource(var2, var3);
      this.crc = new CRC32();
   }

   private fun checkEqual(name: String, expected: Int, actual: Int) {
      if (var3 != var2) {
         var1 = java.lang.String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{var1, var3, var2}, 3));
         throw (new IOException(var1)) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   private fun consumeHeader() {
      this.source.require(10L);
      var var4: Byte = this.source.bufferField.getByte(3L);
      var var1: Boolean;
      if ((var4 shr 1 and 1) == 1) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         this.updateCrc(this.source.bufferField, 0L, 10L);
      }

      this.checkEqual("ID1ID2", 8075, this.source.readShort());
      this.source.skip(8L);
      var var2: Boolean;
      if ((var4 shr 2 and 1) == 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         this.source.require(2L);
         if (var1) {
            this.updateCrc(this.source.bufferField, 0L, 2L);
         }

         var var5: Long = (long)this.source.bufferField.readShortLe();
         this.source.require(var5);
         if (var1) {
            this.updateCrc(this.source.bufferField, 0L, var5);
         }

         this.source.skip(var5);
      }

      if ((var4 shr 3 and 1) == 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var var9: Long = this.source.indexOf((byte)0);
         if (var9 == -1L) {
            throw (new EOFException()) as java.lang.Throwable;
         }

         if (var1) {
            this.updateCrc(this.source.bufferField, 0L, var9 + 1L);
         }

         this.source.skip(var9 + 1L);
      }

      if ((var4 shr 4 and 1) == 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var var10: Long = this.source.indexOf((byte)0);
         if (var10 == -1L) {
            throw (new EOFException()) as java.lang.Throwable;
         }

         if (var1) {
            this.updateCrc(this.source.bufferField, 0L, var10 + 1L);
         }

         this.source.skip(var10 + 1L);
      }

      if (var1) {
         this.checkEqual("FHCRC", this.source.readShortLe(), (short)((int)this.crc.getValue()));
         this.crc.reset();
      }
   }

   @Throws(java/io/IOException::class)
   private fun consumeTrailer() {
      this.checkEqual("CRC", this.source.readIntLe(), (int)this.crc.getValue());
      this.checkEqual("ISIZE", this.source.readIntLe(), (int)this.inflater.getBytesWritten());
   }

   private fun updateCrc(buffer: Buffer, offset: Long, byteCount: Long) {
      var var8: Segment = var1.head;

      while (var2 >= (long)(var8.limit - var8.pos)) {
         var2 -= (long)(var8.limit - var8.pos);
         var8 = var8.next;
      }

      while (var4 > 0L) {
         var var7: Int = (int)((long)var8.pos + var2);
         var var6: Int = (int)Math.min((long)(var8.limit - (int)((long)var8.pos + var2)), var4);
         this.crc.update(var8.data, var7, var6);
         var4 -= (long)var6;
         var8 = var8.next;
         var2 = 0L;
      }
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      this.inflaterSource.close();
   }

   @Throws(java/io/IOException::class)
   public override fun read(sink: Buffer, byteCount: Long): Long {
      var var10: Long;
      var var5: Byte = (byte)(if ((var10 = var2 - 0L) == 0L) 0 else (if (var10 < 0L) -1 else 1));
      var var4: Boolean;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (var5 == 0) {
            return 0L;
         } else {
            if (this.section == 0) {
               this.consumeHeader();
               this.section = 1;
            }

            if (this.section == 1) {
               var var6: Long = var1.size();
               var2 = this.inflaterSource.read(var1, var2);
               if (var2 != -1L) {
                  this.updateCrc(var1, var6, var2);
                  return var2;
               }

               this.section = 2;
            }

            if (this.section == 2) {
               this.consumeTrailer();
               this.section = 3;
               if (!this.source.exhausted()) {
                  throw (new IOException("gzip finished without exhausting source")) as java.lang.Throwable;
               }
            }

            return -1L;
         }
      } else {
         var var8: StringBuilder = new StringBuilder();
         var8.append("byteCount < 0: ");
         var8.append(var2);
         throw (new IllegalArgumentException(var8.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun timeout(): Timeout {
      return this.source.timeout();
   }
}
