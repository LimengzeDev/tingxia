package okhttp3.internal.cache2

import java.nio.channels.FileChannel
import okio.Buffer

internal class FileOperator(fileChannel: FileChannel) {
   private final val fileChannel: FileChannel

   init {
      this.fileChannel = var1;
   }

   public fun read(pos: Long, sink: Buffer, byteCount: Long) {
      if (var4 < 0L) {
         throw (new IndexOutOfBoundsException()) as java.lang.Throwable;
      } else {
         while (var4 > 0L) {
            var var6: Long = this.fileChannel.transferTo(var1, var4, var3);
            var1 += var6;
            var4 -= var6;
         }
      }
   }

   @Throws(java/io/IOException::class)
   public fun write(pos: Long, source: Buffer, byteCount: Long) {
      if (var4 >= 0L && var4 <= var3.size()) {
         var var8: Long = var4;
         var4 = var1;

         while (var8 > 0L) {
            var var10: Long = this.fileChannel.transferFrom(var3, var4, var8);
            var4 += var10;
            var8 -= var10;
         }
      } else {
         throw (new IndexOutOfBoundsException()) as java.lang.Throwable;
      }
   }
}
