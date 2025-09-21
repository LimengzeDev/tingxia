package okio

import java.io.IOException
import java.io.InterruptedIOException

class Throttler internal constructor(allocatedUntil: Long) {
   private final var allocatedUntil: Long
   private final var bytesPerSecond: Long
   private final var maxByteCount: Long
   private final var waitByteCount: Long

   public constructor() : this(System.nanoTime())
   init {
      this.allocatedUntil = var1;
      this.waitByteCount = 8192L;
      this.maxByteCount = 262144L;
   }

   private fun Long.bytesToNanos(): Long {
      return var1 * 1000000000L / this.bytesPerSecond;
   }

   private fun Long.nanosToBytes(): Long {
      return var1 * this.bytesPerSecond / 1000000000L;
   }

   private fun waitNanos(nanosToWait: Long) {
      this.wait(var1 / 1000000L, (int)(var1 - 1000000L * (var1 / 1000000L)));
   }

   internal fun byteCountOrWaitNanos(now: Long, byteCount: Long): Long {
      if (this.bytesPerSecond == 0L) {
         return var3;
      } else {
         var var5: Long = Math.max(this.allocatedUntil - var1, 0L);
         var var7: Long = this.maxByteCount - this.nanosToBytes(var5);
         if (var7 >= var3) {
            this.allocatedUntil = var1 + var5 + this.bytesToNanos(var3);
            return var3;
         } else if (var7 >= this.waitByteCount) {
            this.allocatedUntil = var1 + this.bytesToNanos(this.maxByteCount);
            return var7;
         } else {
            var3 = Math.min(this.waitByteCount, var3);
            var5 = var5 + this.bytesToNanos(var3 - this.maxByteCount);
            if (var5 == 0L) {
               this.allocatedUntil = var1 + this.bytesToNanos(this.maxByteCount);
               return var3;
            } else {
               return -var5;
            }
         }
      }
   }

   fun bytesPerSecond(var1: Long) {
      bytesPerSecond$default(this, var1, 0L, 0L, 6, null);
   }

   fun bytesPerSecond(var1: Long, var3: Long) {
      bytesPerSecond$default(this, var1, var3, 0L, 4, null);
   }

   public fun bytesPerSecond(bytesPerSecond: Long, waitByteCount: Long, maxByteCount: Long) {
      synchronized (this){} // $VF: monitorenter 
      var var7: Boolean;
      if (var1 >= 0L) {
         var7 = true;
      } else {
         var7 = false;
      }

      var var10000: java.lang.Throwable;
      if (var7) {
         if (var3 > 0L) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (var7) {
            if (var5 >= var3) {
               var7 = true;
            } else {
               var7 = false;
            }

            label40:
            if (var7) {
               try {
                  this.bytesPerSecond = var1;
                  this.waitByteCount = var3;
                  this.maxByteCount = var5;
                  this.notifyAll();
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label40;
               }

               // $VF: monitorexit
               return;
            } else {
               label39:
               try {
                  throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
               } catch (java.lang.Throwable var11) {
                  var10000 = var11;
                  break label39;
               }
            }
         } else {
            label43:
            try {
               throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label43;
            }
         }
      } else {
         label47:
         try {
            throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
         } catch (java.lang.Throwable var13) {
            var10000 = var13;
            break label47;
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   public fun sink(sink: Sink): Sink {
      return new ForwardingSink(this, var1, var1) {
         final Sink $sink;
         final Throttler this$0;

         {
            super(var3);
            this.this$0 = var1;
            this.$sink = var2;
         }

         @Override
         public void write(Buffer var1, long var2) throws IOException {
            while (var2 > 0L) {
               var var4: Long;
               try {
                  var4 = this.this$0.take$okio(var2);
                  super.write(var1, var4);
               } catch (InterruptedException var6) {
                  Thread.currentThread().interrupt();
                  throw (new InterruptedIOException("interrupted")) as java.lang.Throwable;
               }

               var2 -= var4;
            }
         }
      };
   }

   public fun source(source: Source): Source {
      return new ForwardingSource(this, var1, var1) {
         final Source $source;
         final Throttler this$0;

         {
            super(var3);
            this.this$0 = var1;
            this.$source = var2;
         }

         @Override
         public long read(Buffer var1, long var2) {
            try {
               return super.read(var1, this.this$0.take$okio(var2));
            } catch (InterruptedException var4) {
               Thread.currentThread().interrupt();
               throw (new InterruptedIOException("interrupted")) as java.lang.Throwable;
            }
         }
      };
   }

   internal fun take(byteCount: Long): Long {
      var var3: Boolean;
      if (var1 > 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         synchronized (this){} // $VF: monitorenter 

         while (true) {
            var var10000: java.lang.Throwable;
            label43: {
               var var4: Long;
               try {
                  var4 = this.byteCountOrWaitNanos$okio(System.nanoTime(), var1);
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label43;
               }

               if (var4 >= 0L) {
                  // $VF: monitorexit
                  return var4;
               }

               var4 = -var4;

               label28:
               try {
                  this.waitNanos(var4);
                  continue;
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label28;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }
      } else {
         throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
      }
   }
}
