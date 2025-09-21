package okhttp3.internal.ws

import java.io.Closeable
import java.util.zip.Deflater
import okio.Buffer
import okio.ByteString
import okio.DeflaterSink

class MessageDeflater(noContextTakeover: Boolean) : Closeable {
   private final val deflatedBytes: Buffer
   private final val deflater: Deflater
   private final val deflaterSink: DeflaterSink
   private final val noContextTakeover: Boolean

   init {
      this.noContextTakeover = var1;
      var var2: Buffer = new Buffer();
      this.deflatedBytes = var2;
      var var3: Deflater = new Deflater(-1, true);
      this.deflater = var3;
      this.deflaterSink = new DeflaterSink(var2, var3);
   }

   private fun Buffer.endsWith(suffix: ByteString): Boolean {
      return var1.rangeEquals(var1.size() - (long)var2.size(), var2);
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      this.deflaterSink.close();
   }

   @Throws(java/io/IOException::class)
   public fun deflate(buffer: Buffer) {
      var var2: Boolean;
      if (this.deflatedBytes.size() == 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      label32:
      if (var2) {
         if (this.noContextTakeover) {
            this.deflater.reset();
         }

         this.deflaterSink.write(var1, var1.size());
         this.deflaterSink.flush();
         if (this.endsWith(this.deflatedBytes, MessageDeflaterKt.access$getEMPTY_DEFLATE_BLOCK$p())) {
            var var5: Long = this.deflatedBytes.size();
            var var3: Long = (long)4;
            var var7: Closeable = Buffer.readAndWriteUnsafe$default(this.deflatedBytes, null, 1, null);

            try {
               (var7 as Buffer.UnsafeCursor).resizeBuffer(var5 - var3);
            } catch (java.lang.Throwable var10) {
               var var16: java.lang.Throwable = var10;

               try {
                  throw var16;
               } catch (java.lang.Throwable var9) {
                  CloseableKt.closeFinally(var7, var10);
               }
            }

            CloseableKt.closeFinally(var7, null as java.lang.Throwable);
         } else {
            this.deflatedBytes.writeByte(0);
         }

         var1.write(this.deflatedBytes, this.deflatedBytes.size());
      } else {
         throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
      }
   }
}
