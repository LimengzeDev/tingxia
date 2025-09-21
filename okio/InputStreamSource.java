package okio

import java.io.IOException
import java.io.InputStream

private class InputStreamSource(input: InputStream, timeout: Timeout) : Source {
   private final val input: InputStream
   private final val timeout: Timeout

   init {
      this.input = var1;
      this.timeout = var2;
   }

   public override fun close() {
      this.input.close();
   }

   public override fun read(sink: Buffer, byteCount: Long): Long {
      var var21: Long;
      var var4: Byte = (byte)(if ((var21 = var2 - 0L) == 0L) 0 else (if (var21 < 0L) -1 else 1));
      if (var2 == 0L) {
         return 0L;
      } else {
         var var15: Boolean;
         if (var4 >= 0) {
            var15 = 1;
         } else {
            var15 = 0;
         }

         if (var15) {
            var var10000: AssertionError;
            label49: {
               var var7: Segment;
               try {
                  this.timeout.throwIfReached();
                  var7 = var1.writableSegment$okio(1);
                  var15 = this.input.read(var7.data, var7.limit, (int)Math.min(var2, (long)(8192 - var7.limit)));
               } catch (AssertionError var11) {
                  var10000 = var11;
                  break label49;
               }

               if (var15 == -1) {
                  try {
                     if (var7.pos == var7.limit) {
                        var1.head = var7.pop();
                        SegmentPool.recycle(var7);
                     }

                     return -1L;
                  } catch (AssertionError var8) {
                     var10000 = var8;
                  }
               } else {
                  label58: {
                     var var5: Long;
                     try {
                        var7.limit += var15;
                        var5 = var1.size();
                     } catch (AssertionError var10) {
                        var10000 = var10;
                        break label58;
                     }

                     var2 = (long)var15;

                     try {
                        var1.setSize$okio(var5 + var2);
                        return var2;
                     } catch (AssertionError var9) {
                        var10000 = var9;
                     }
                  }
               }
            }

            if (Okio.isAndroidGetsocknameError(var10000)) {
               throw (new IOException(var10000)) as java.lang.Throwable;
            } else {
               throw var10000 as java.lang.Throwable;
            }
         } else {
            var var12: StringBuilder = new StringBuilder();
            var12.append("byteCount < 0: ");
            var12.append(var2);
            throw (new IllegalArgumentException(var12.toString().toString())) as java.lang.Throwable;
         }
      }
   }

   public override fun timeout(): Timeout {
      return this.timeout;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("source(");
      var1.append(this.input);
      var1.append(')');
      return var1.toString();
   }
}
