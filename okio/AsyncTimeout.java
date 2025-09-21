package okio

import java.io.IOException
import java.io.InterruptedIOException
import java.util.concurrent.TimeUnit
import kotlin.jvm.internal.InlineMarker

open class AsyncTimeout : Timeout {
   @JvmStatic
   public AsyncTimeout.Companion Companion = new AsyncTimeout.Companion(null);
   @JvmStatic
   private long IDLE_TIMEOUT_MILLIS;
   @JvmStatic
   private long IDLE_TIMEOUT_NANOS;
   @JvmStatic
   private int TIMEOUT_WRITE_SIZE = 65536;
   @JvmStatic
   private AsyncTimeout head;

   private final var inQueue: Boolean
   private final var next: AsyncTimeout?
   private final var timeoutAt: Long

   @JvmStatic
   fun {
      var var0: Long = TimeUnit.SECONDS.toMillis(60L);
      IDLE_TIMEOUT_MILLIS = var0;
      IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(var0);
   }


   private fun remainingNanos(now: Long): Long {
      return this.timeoutAt - var1;
   }

   internal fun `access$newTimeoutException`(cause: IOException?): IOException {
      return this.newTimeoutException(var1);
   }

   public fun enter() {
      if (this.inQueue xor true) {
         var var1: Long = this.timeoutNanos();
         var var3: Boolean = this.hasDeadline();
         if (var1 != 0L || var3) {
            this.inQueue = true;
            AsyncTimeout.Companion.access$scheduleTimeout(Companion, this, var1, var3);
         }
      } else {
         throw (new IllegalStateException("Unbalanced enter/exit".toString())) as java.lang.Throwable;
      }
   }

   public fun exit(): Boolean {
      if (!this.inQueue) {
         return false;
      } else {
         this.inQueue = false;
         return AsyncTimeout.Companion.access$cancelScheduledTimeout(Companion, this);
      }
   }

   protected open fun newTimeoutException(cause: IOException?): IOException {
      var var2: InterruptedIOException = new InterruptedIOException("timeout");
      if (var1 != null) {
         var2.initCause(var1);
      }

      return var2;
   }

   public fun sink(sink: Sink): Sink {
      return new Sink(this, var1) {
         final Sink $sink;
         final AsyncTimeout this$0;

         {
            this.this$0 = var1;
            this.$sink = var2;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void close() {
            var var2: AsyncTimeout = this.this$0;
            this.this$0.enter();

            label52: {
               var var10000: java.lang.Throwable;
               label56: {
                  var var1: IOException;
                  try {
                     try {
                        this.$sink.close();
                        break label52;
                     } catch (IOException var7) {
                        var1 = var7;
                     }
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label56;
                  }

                  label57: {
                     try {
                        if (!var2.exit()) {
                           break label57;
                        }
                     } catch (java.lang.Throwable var6) {
                        var10000 = var6;
                        break label56;
                     }

                     try {
                        var1 = var2.access$newTimeoutException(var1);
                     } catch (java.lang.Throwable var5) {
                        var10000 = var5;
                        break label56;
                     }
                  }

                  try {
                     var1 = var1;
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break label56;
                  }

                  label34:
                  try {
                     throw var1;
                  } catch (java.lang.Throwable var3) {
                     var10000 = var3;
                     break label34;
                  }
               }

               var2.exit();
               throw var10000;
            }

            if (var2.exit()) {
               throw var2.access$newTimeoutException(null) as java.lang.Throwable;
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void flush() {
            var var2: AsyncTimeout = this.this$0;
            this.this$0.enter();

            label52: {
               var var10000: java.lang.Throwable;
               label56: {
                  var var1: IOException;
                  try {
                     try {
                        this.$sink.flush();
                        break label52;
                     } catch (IOException var7) {
                        var1 = var7;
                     }
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label56;
                  }

                  label57: {
                     try {
                        if (!var2.exit()) {
                           break label57;
                        }
                     } catch (java.lang.Throwable var6) {
                        var10000 = var6;
                        break label56;
                     }

                     try {
                        var1 = var2.access$newTimeoutException(var1);
                     } catch (java.lang.Throwable var5) {
                        var10000 = var5;
                        break label56;
                     }
                  }

                  try {
                     var1 = var1;
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break label56;
                  }

                  label34:
                  try {
                     throw var1;
                  } catch (java.lang.Throwable var3) {
                     var10000 = var3;
                     break label34;
                  }
               }

               var2.exit();
               throw var10000;
            }

            if (var2.exit()) {
               throw var2.access$newTimeoutException(null) as java.lang.Throwable;
            }
         }

         public AsyncTimeout timeout() {
            return this.this$0;
         }

         @Override
         public java.lang.String toString() {
            var var1: StringBuilder = new StringBuilder();
            var1.append("AsyncTimeout.sink(");
            var1.append(this.$sink);
            var1.append(')');
            return var1.toString();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void write(Buffer var1, long var2) {
            -Util.checkOffsetAndCount(var1.size(), 0L, var2);

            while (true) {
               var var4: Long = 0L;
               if (var2 <= 0L) {
                  return;
               }

               var var8: Segment = var1.head;

               var var6: Long;
               while (true) {
                  var6 = var4;
                  if (var4 >= (long)65536) {
                     break;
                  }

                  var4 += (long)(var8.limit - var8.pos);
                  if (var4 >= var2) {
                     var6 = var2;
                     break;
                  }

                  var8 = var8.next;
               }

               var var49: AsyncTimeout = this.this$0;
               this.this$0.enter();

               label71: {
                  var var10000: java.lang.Throwable;
                  label78: {
                     try {
                        try {
                           this.$sink.write(var1, var6);
                           break label71;
                        } catch (IOException var14) {
                           var46 = var14;
                        }
                     } catch (java.lang.Throwable var15) {
                        var10000 = var15;
                        break label78;
                     }

                     label79: {
                        try {
                           if (!var49.exit()) {
                              break label79;
                           }
                        } catch (java.lang.Throwable var13) {
                           var10000 = var13;
                           break label78;
                        }

                        try {
                           var46 = var49.access$newTimeoutException(var46);
                        } catch (java.lang.Throwable var12) {
                           var10000 = var12;
                           break label78;
                        }
                     }

                     try {
                        var47 = var46;
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break label78;
                     }

                     label53:
                     try {
                        throw var47;
                     } catch (java.lang.Throwable var10) {
                        var10000 = var10;
                        break label53;
                     }
                  }

                  var49.exit();
                  throw var10000;
               }

               if (var49.exit()) {
                  throw var49.access$newTimeoutException(null) as java.lang.Throwable;
               }

               var2 -= var6;
            }
         }
      };
   }

   public fun source(source: Source): Source {
      return new Source(this, var1) {
         final Source $source;
         final AsyncTimeout this$0;

         {
            this.this$0 = var1;
            this.$source = var2;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void close() {
            var var2: AsyncTimeout = this.this$0;
            this.this$0.enter();

            label52: {
               var var10000: java.lang.Throwable;
               label56: {
                  var var1: IOException;
                  try {
                     try {
                        this.$source.close();
                        break label52;
                     } catch (IOException var7) {
                        var1 = var7;
                     }
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label56;
                  }

                  label57: {
                     try {
                        if (!var2.exit()) {
                           break label57;
                        }
                     } catch (java.lang.Throwable var6) {
                        var10000 = var6;
                        break label56;
                     }

                     try {
                        var1 = var2.access$newTimeoutException(var1);
                     } catch (java.lang.Throwable var5) {
                        var10000 = var5;
                        break label56;
                     }
                  }

                  try {
                     var1 = var1;
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break label56;
                  }

                  label34:
                  try {
                     throw var1;
                  } catch (java.lang.Throwable var3) {
                     var10000 = var3;
                     break label34;
                  }
               }

               var2.exit();
               throw var10000;
            }

            if (var2.exit()) {
               throw var2.access$newTimeoutException(null) as java.lang.Throwable;
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public long read(Buffer var1, long var2) {
            var var4: AsyncTimeout = this.this$0;
            this.this$0.enter();

            label52: {
               var var10000: java.lang.Throwable;
               label56: {
                  try {
                     try {
                        var2 = this.$source.read(var1, var2);
                        break label52;
                     } catch (IOException var9) {
                        var41 = var9;
                     }
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break label56;
                  }

                  label57: {
                     try {
                        if (!var4.exit()) {
                           break label57;
                        }
                     } catch (java.lang.Throwable var8) {
                        var10000 = var8;
                        break label56;
                     }

                     try {
                        var41 = var4.access$newTimeoutException(var41);
                     } catch (java.lang.Throwable var7) {
                        var10000 = var7;
                        break label56;
                     }
                  }

                  try {
                     var42 = var41;
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break label56;
                  }

                  label34:
                  try {
                     throw var42;
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break label34;
                  }
               }

               var4.exit();
               throw var10000;
            }

            if (!var4.exit()) {
               return var2;
            } else {
               throw var4.access$newTimeoutException(null) as java.lang.Throwable;
            }
         }

         public AsyncTimeout timeout() {
            return this.this$0;
         }

         @Override
         public java.lang.String toString() {
            var var1: StringBuilder = new StringBuilder();
            var1.append("AsyncTimeout.source(");
            var1.append(this.$source);
            var1.append(')');
            return var1.toString();
         }
      };
   }

   protected open fun timedOut() {
   }

   public inline fun <T> withTimeout(block: () -> T): T {
      this.enter();

      label52: {
         var var10000: java.lang.Throwable;
         label56: {
            try {
               try {
                  var41 = var1.invoke();
                  break label52;
               } catch (IOException var6) {
                  var38 = var6;
               }
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label56;
            }

            label57: {
               try {
                  if (!this.exit()) {
                     break label57;
                  }
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label56;
               }

               try {
                  var38 = this.access$newTimeoutException(var38);
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break label56;
               }
            }

            try {
               var39 = var38;
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break label56;
            }

            label34:
            try {
               throw var39;
            } catch (java.lang.Throwable var2) {
               var10000 = var2;
               break label34;
            }
         }

         InlineMarker.finallyStart(1);
         this.exit();
         InlineMarker.finallyEnd(1);
         throw var10000;
      }

      InlineMarker.finallyStart(1);
      if (!this.exit()) {
         InlineMarker.finallyEnd(1);
         return (T)var41;
      } else {
         throw this.access$newTimeoutException(null) as java.lang.Throwable;
      }
   }

   companion object Companion private constructor() {
      private final val IDLE_TIMEOUT_MILLIS: Long
      private final val IDLE_TIMEOUT_NANOS: Long
      private const val TIMEOUT_WRITE_SIZE: Int
      private final var head: AsyncTimeout?


      private fun cancelScheduledTimeout(node: AsyncTimeout): Boolean {
         synchronized (AsyncTimeout::class.java){} // $VF: monitorenter 

         label36: {
            var var10000: java.lang.Throwable;
            label35: {
               var var2: AsyncTimeout;
               try {
                  var2 = AsyncTimeout.access$getHead$cp();
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label35;
               }

               while (true) {
                  if (var2 == null) {
                     // $VF: monitorexit
                     return true;
                  }

                  try {
                     if (AsyncTimeout.access$getNext$p(var2) === var1) {
                        AsyncTimeout.access$setNext$p(var2, AsyncTimeout.access$getNext$p(var1));
                        AsyncTimeout.access$setNext$p(var1, null as AsyncTimeout);
                        break label36;
                     }
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break;
                  }

                  try {
                     var2 = AsyncTimeout.access$getNext$p(var2);
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break;
                  }
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         return false;
      }

      private fun scheduleTimeout(node: AsyncTimeout, timeoutNanos: Long, hasDeadline: Boolean) {
         synchronized (AsyncTimeout::class.java){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label746: {
            try {
               if (AsyncTimeout.access$getHead$cp() == null) {
                  AsyncTimeout.access$setHead$cp(new AsyncTimeout());
                  new AsyncTimeout.Watchdog().start();
               }
            } catch (java.lang.Throwable var21) {
               var10000 = var21;
               break label746;
            }

            var var6: Long;
            try {
               var6 = System.nanoTime();
            } catch (java.lang.Throwable var20) {
               var10000 = var20;
               break label746;
            }

            var var159: Long;
            var var5: Boolean = (boolean)(if ((var159 = var2 - 0L) == 0L) 0 else (if (var159 < 0L) -1 else 1));
            if (var2 != 0L && var4) {
               try {
                  AsyncTimeout.access$setTimeoutAt$p(var1, Math.min(var2, var1.deadlineNanoTime() - var6) + var6);
               } catch (java.lang.Throwable var19) {
                  var10000 = var19;
                  break label746;
               }
            } else if (var5) {
               try {
                  AsyncTimeout.access$setTimeoutAt$p(var1, var2 + var6);
               } catch (java.lang.Throwable var18) {
                  var10000 = var18;
                  break label746;
               }
            } else {
               if (!var4) {
                  try {
                     throw (new AssertionError()) as java.lang.Throwable;
                  } catch (java.lang.Throwable var16) {
                     var10000 = var16;
                     break label746;
                  }
               }

               try {
                  AsyncTimeout.access$setTimeoutAt$p(var1, var1.deadlineNanoTime());
               } catch (java.lang.Throwable var17) {
                  var10000 = var17;
                  break label746;
               }
            }

            var var148: AsyncTimeout;
            try {
               var2 = AsyncTimeout.access$remainingNanos(var1, var6);
               var148 = AsyncTimeout.access$getHead$cp();
            } catch (java.lang.Throwable var14) {
               var10000 = var14;
               break label746;
            }

            while (true) {
               try {
                  if (AsyncTimeout.access$getNext$p(var148) == null) {
                     break;
                  }

                  var var10: AsyncTimeout = AsyncTimeout.access$getNext$p(var148);
                  if (var2 < AsyncTimeout.access$remainingNanos(var10, var6)) {
                     break;
                  }
               } catch (java.lang.Throwable var15) {
                  var10000 = var15;
                  break label746;
               }

               try {
                  var148 = AsyncTimeout.access$getNext$p(var148);
               } catch (java.lang.Throwable var13) {
                  var10000 = var13;
                  break label746;
               }
            }

            try {
               AsyncTimeout.access$setNext$p(var1, AsyncTimeout.access$getNext$p(var148));
               AsyncTimeout.access$setNext$p(var148, var1);
               if (var148 === AsyncTimeout.access$getHead$cp()) {
                  AsyncTimeout::class.java.notify();
               }
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label746;
            }

            try {
               ;
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label746;
            }

            // $VF: monitorexit
            return;
         }

         // $VF: monitorexit
         throw var10000;
      }

      @Throws(java/lang/InterruptedException::class)
      internal fun awaitTimeout(): AsyncTimeout? {
         var var5: AsyncTimeout = AsyncTimeout.access$getHead$cp();
         var5 = AsyncTimeout.access$getNext$p(var5);
         if (var5 == null) {
            var var8: Long = System.nanoTime();
            AsyncTimeout::class.java.wait(AsyncTimeout.access$getIDLE_TIMEOUT_MILLIS$cp());
            var var7: AsyncTimeout = AsyncTimeout.access$getHead$cp();
            var5 = null;
            if (AsyncTimeout.access$getNext$p(var7) == null) {
               var5 = null;
               if (System.nanoTime() - var8 >= AsyncTimeout.access$getIDLE_TIMEOUT_NANOS$cp()) {
                  var5 = AsyncTimeout.access$getHead$cp();
               }
            }

            return var5;
         } else {
            var var3: Long = AsyncTimeout.access$remainingNanos(var5, System.nanoTime());
            if (var3 > 0L) {
               AsyncTimeout::class.java.wait(var3 / 1000000L, (int)(var3 - 1000000L * (var3 / 1000000L)));
               return null;
            } else {
               var var11: AsyncTimeout = AsyncTimeout.access$getHead$cp();
               AsyncTimeout.access$setNext$p(var11, AsyncTimeout.access$getNext$p(var5));
               AsyncTimeout.access$setNext$p(var5, null as AsyncTimeout);
               return var5;
            }
         }
      }
   }

   private class Watchdog internal constructor() : Thread("Okio Watchdog") {
      init {
         this.setDaemon(true);
      }

      public override fun run() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 00: aconst_null
         // 01: checkcast okio/AsyncTimeout
         // 04: astore 1
         // 05: ldc okio/AsyncTimeout
         // 07: astore 1
         // 08: aload 1
         // 09: monitorenter
         // 0a: getstatic okio/AsyncTimeout.Companion Lokio/AsyncTimeout$Companion;
         // 0d: invokevirtual okio/AsyncTimeout$Companion.awaitTimeout$okio ()Lokio/AsyncTimeout;
         // 10: astore 2
         // 11: aload 2
         // 12: invokestatic okio/AsyncTimeout.access$getHead$cp ()Lokio/AsyncTimeout;
         // 15: if_acmpne 22
         // 18: aconst_null
         // 19: checkcast okio/AsyncTimeout
         // 1c: invokestatic okio/AsyncTimeout.access$setHead$cp (Lokio/AsyncTimeout;)V
         // 1f: aload 1
         // 20: monitorexit
         // 21: return
         // 22: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 25: astore 3
         // 26: aload 1
         // 27: monitorexit
         // 28: aload 2
         // 29: ifnull 00
         // 2c: aload 2
         // 2d: invokevirtual okio/AsyncTimeout.timedOut ()V
         // 30: goto 00
         // 33: astore 2
         // 34: aload 1
         // 35: monitorexit
         // 36: aload 2
         // 37: athrow
         // 38: astore 1
         // 39: goto 00
      }
   }
}
