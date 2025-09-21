package okio

import java.io.InterruptedIOException
import java.util.concurrent.TimeUnit
import kotlin.jvm.internal.InlineMarker

open class Timeout {
   @JvmStatic
   public Timeout.Companion Companion = new Timeout.Companion(null);
   @JvmStatic
   public Timeout NONE = new Timeout() {
      @Override
      public Timeout deadlineNanoTime(long var1) {
         return this;
      }

      @Override
      public void throwIfReached() {
      }

      @Override
      public Timeout timeout(long var1, TimeUnit var3) {
         return this;
      }
   };

   private final var deadlineNanoTime: Long
   private final var hasDeadline: Boolean
   private final var timeoutNanos: Long


   public open fun clearDeadline(): Timeout {
      this.hasDeadline = false;
      return this;
   }

   public open fun clearTimeout(): Timeout {
      this.timeoutNanos = 0L;
      return this;
   }

   public fun deadline(duration: Long, unit: TimeUnit): Timeout {
      var var4: Boolean;
      if (var1 > 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         return this.deadlineNanoTime(System.nanoTime() + var3.toNanos(var1));
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("duration <= 0: ");
         var5.append(var1);
         throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
      }
   }

   public open fun deadlineNanoTime(): Long {
      if (this.hasDeadline) {
         return this.deadlineNanoTime;
      } else {
         throw (new IllegalStateException("No deadline".toString())) as java.lang.Throwable;
      }
   }

   public open fun deadlineNanoTime(deadlineNanoTime: Long): Timeout {
      this.hasDeadline = true;
      this.deadlineNanoTime = var1;
      return this;
   }

   public open fun hasDeadline(): Boolean {
      return this.hasDeadline;
   }

   public inline fun intersectWith(other: Timeout, block: () -> Unit) {
      label48: {
         var var3: Long = this.timeoutNanos();
         this.timeout(Companion.minTimeout(var1.timeoutNanos(), this.timeoutNanos()), TimeUnit.NANOSECONDS);
         if (this.hasDeadline()) {
            var var5: Long = this.deadlineNanoTime();
            if (var1.hasDeadline()) {
               this.deadlineNanoTime(Math.min(this.deadlineNanoTime(), var1.deadlineNanoTime()));
            }

            try {
               var2.invoke();
            } catch (java.lang.Throwable var8) {
               InlineMarker.finallyStart(1);
               this.timeout(var3, TimeUnit.NANOSECONDS);
               if (var1.hasDeadline()) {
                  this.deadlineNanoTime(var5);
               }

               InlineMarker.finallyEnd(1);
            }

            InlineMarker.finallyStart(1);
            this.timeout(var3, TimeUnit.NANOSECONDS);
            if (var1.hasDeadline()) {
               this.deadlineNanoTime(var5);
            }

            InlineMarker.finallyEnd(1);
         } else {
            if (var1.hasDeadline()) {
               this.deadlineNanoTime(var1.deadlineNanoTime());
            }

            try {
               var2.invoke();
            } catch (java.lang.Throwable var7) {
               InlineMarker.finallyStart(1);
               this.timeout(var3, TimeUnit.NANOSECONDS);
               if (var1.hasDeadline()) {
                  this.clearDeadline();
               }

               InlineMarker.finallyEnd(1);
            }

            InlineMarker.finallyStart(1);
            this.timeout(var3, TimeUnit.NANOSECONDS);
            if (var1.hasDeadline()) {
               this.clearDeadline();
            }

            InlineMarker.finallyEnd(1);
         }
      }
   }

   @Throws(java/io/IOException::class)
   public open fun throwIfReached() {
      if (!Thread.interrupted()) {
         if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0L) {
            throw (new InterruptedIOException("deadline reached")) as java.lang.Throwable;
         }
      } else {
         Thread.currentThread().interrupt();
         throw (new InterruptedIOException("interrupted")) as java.lang.Throwable;
      }
   }

   public open fun timeout(timeout: Long, unit: TimeUnit): Timeout {
      var var4: Boolean;
      if (var1 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.timeoutNanos = var3.toNanos(var1);
         return this;
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("timeout < 0: ");
         var5.append(var1);
         throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
      }
   }

   public open fun timeoutNanos(): Long {
      return this.timeoutNanos;
   }

   @Throws(java/io/InterruptedIOException::class)
   public fun waitUntilNotified(monitor: Any) {
      label78: {
         var var3: Long;
         var var9: Boolean;
         try {
            var9 = this.hasDeadline();
            var3 = this.timeoutNanos();
         } catch (InterruptedException var17) {
            break label78;
         }

         var var5: Long = 0L;
         if (!var9 && var3 == 0L) {
            try {
               var1.wait();
               return;
            } catch (InterruptedException var10) {
            }
         } else {
            label81: {
               var var7: Long;
               try {
                  var7 = System.nanoTime();
               } catch (InterruptedException var16) {
                  break label81;
               }

               if (var9 && var3 != 0L) {
                  try {
                     var3 = Math.min(var3, this.deadlineNanoTime() - var7);
                  } catch (InterruptedException var15) {
                     break label81;
                  }
               } else if (var9) {
                  try {
                     var3 = this.deadlineNanoTime() - var7;
                  } catch (InterruptedException var14) {
                     break label81;
                  }
               }

               if (var3 > 0L) {
                  try {
                     var5 = var3 / 1000000L;
                  } catch (InterruptedException var13) {
                     break label81;
                  }

                  java.lang.Long.signum(var5);
                  var var2: Int = (int)(var3 - 1000000L * var5);

                  try {
                     var1.wait(var5, var2);
                     var5 = System.nanoTime() - var7;
                  } catch (InterruptedException var12) {
                     break label81;
                  }
               }

               if (var5 < var3) {
                  return;
               }

               try {
                  throw (new InterruptedIOException("timeout")) as java.lang.Throwable;
               } catch (InterruptedException var11) {
               }
            }
         }
      }

      Thread.currentThread().interrupt();
      throw (new InterruptedIOException("interrupted")) as java.lang.Throwable;
   }

   companion object Companion private constructor() {
      public final val NONE: Timeout


      public fun minTimeout(aNanos: Long, bNanos: Long): Long {
         if (var1 == 0L || var3 != 0L && var1 >= var3) {
            var1 = var3;
         }

         return var1;
      }
   }
}
