package kotlinx.coroutines

import java.util.concurrent.RejectedExecutionException
import java.util.concurrent.TimeUnit
import java.util.concurrent.locks.LockSupport
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.EventLoopImplBase.DelayedTask

internal object DefaultExecutor private constructor() : EventLoopImplBase, Runnable {
   @JvmStatic
   public DefaultExecutor INSTANCE;

   private const val ACTIVE: Int = 1
   private const val DEFAULT_KEEP_ALIVE_MS: Long = 1000L
   private const val FRESH: Int = 0
   private final val KEEP_ALIVE_NANOS: Long
   private const val SHUTDOWN: Int = 4
   private const val SHUTDOWN_ACK: Int = 3
   private const val SHUTDOWN_REQ: Int = 2
   public const val THREAD_NAME: String = "kotlinx.coroutines.DefaultExecutor"
   private final var _thread: Thread?
   private final var debugStatus: Int
   private final val isShutDown: Boolean
      private final get() {
         var var1: Boolean;
         if (debugStatus == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   private final val isShutdownRequested: Boolean
      private final get() {
         var var2: Boolean;
         if (debugStatus != 2 && debugStatus != 3) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

   internal final val isThreadPresent: Boolean
      internal final get() {
         var var1: Boolean;
         if (_thread != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   protected open val thread: Thread
      protected open get() {
         var var1: Thread = _thread;
         if (_thread == null) {
            var1 = this.createThreadSync();
         }

         return var1;
      }


   @JvmStatic
   fun {
      var var0: DefaultExecutor = new DefaultExecutor();
      INSTANCE = var0;
      EventLoop.incrementUseCount$default(var0, false, 1, null);
      var var1: TimeUnit = TimeUnit.MILLISECONDS;

      try {
         var3 = java.lang.Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
      } catch (SecurityException var2) {
         var3 = 1000L;
      }

      KEEP_ALIVE_NANOS = var1.toNanos(var3);
   }


   private fun acknowledgeShutdownIfNeeded() {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label28: {
         var var1: Boolean;
         try {
            var1 = this.isShutdownRequested();
         } catch (java.lang.Throwable var4) {
            var10000 = var4;
            break label28;
         }

         if (!var1) {
            // $VF: monitorexit
            return;
         }

         try {
            debugStatus = 3;
            this.resetAll();
            this.notifyAll();
         } catch (java.lang.Throwable var3) {
            var10000 = var3;
            break label28;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
      throw var10000;
   }

   private fun createThreadSync(): Thread {
      synchronized (this){} // $VF: monitorenter 

      var var1: Thread;
      label23: {
         var var10000: java.lang.Throwable;
         label27: {
            var var2: Thread;
            try {
               var2 = _thread;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label27;
            }

            var1 = var2;
            if (var2 != null) {
               break label23;
            }

            label18:
            try {
               var1 = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
               _thread = var1;
               var1.setDaemon(true);
               var1.start();
               break label23;
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break label18;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      return var1;
   }

   private fun notifyStartup(): Boolean {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label28: {
         var var1: Boolean;
         try {
            var1 = this.isShutdownRequested();
         } catch (java.lang.Throwable var4) {
            var10000 = var4;
            break label28;
         }

         if (var1) {
            // $VF: monitorexit
            return false;
         }

         try {
            debugStatus = 1;
            this.notifyAll();
         } catch (java.lang.Throwable var3) {
            var10000 = var3;
            break label28;
         }

         // $VF: monitorexit
         return true;
      }

      // $VF: monitorexit
      throw var10000;
   }

   private fun shutdownError() {
      throw new RejectedExecutionException(
         "DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details"
      );
   }

   public override fun enqueue(task: Runnable) {
      if (this.isShutDown()) {
         this.shutdownError();
      }

      super.enqueue(var1);
   }

   internal fun ensureStarted() {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label96: {
         var var3: Boolean;
         try {
            var3 = DebugKt.getASSERTIONS_ENABLED();
         } catch (java.lang.Throwable var12) {
            var10000 = var12;
            break label96;
         }

         if (var3) {
            var var1: Boolean;
            label86: {
               label85: {
                  try {
                     if (_thread == null) {
                        break label85;
                     }
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label96;
                  }

                  var1 = false;
                  break label86;
               }

               var1 = true;
            }

            if (!var1) {
               try {
                  throw new AssertionError();
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label96;
               }
            }
         }

         label97: {
            try {
               if (!DebugKt.getASSERTIONS_ENABLED()) {
                  break label97;
               }
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label96;
            }

            var var77: Boolean = true;

            label71: {
               label70: {
                  try {
                     if (debugStatus == 0) {
                        break label71;
                     }

                     if (debugStatus == 3) {
                        break label70;
                     }
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break label96;
                  }

                  var77 = false;
                  break label71;
               }

               var77 = true;
            }

            if (!var77) {
               try {
                  throw new AssertionError();
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label96;
               }
            }
         }

         try {
            debugStatus = 0;
            this.createThreadSync();
         } catch (java.lang.Throwable var8) {
            var10000 = var8;
            break label96;
         }

         while (true) {
            try {
               if (debugStatus == 0) {
                  this.wait();
                  continue;
               }
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break;
            }

            // $VF: monitorexit
            return;
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   public override fun invokeOnTimeout(timeMillis: Long, block: Runnable, context: CoroutineContext): DisposableHandle {
      return this.scheduleInvokeOnTimeout(var1, var3);
   }

   protected override fun reschedule(now: Long, delayedTask: DelayedTask) {
      this.shutdownError();
   }

   public override fun run() {
      ThreadLocalEventLoop.INSTANCE.setEventLoop$kotlinx_coroutines_core(this);
      var var10: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
      if (var10 != null) {
         var10.registerTimeLoopThread();
      }

      var var10000: java.lang.Throwable;
      label138: {
         var var9: Boolean;
         try {
            var9 = this.notifyStartup();
         } catch (java.lang.Throwable var22) {
            var10000 = var22;
            break label138;
         }

         if (!var9) {
            _thread = null;
            this.acknowledgeShutdownIfNeeded();
            var10 = AbstractTimeSourceKt.getTimeSource();
            if (var10 != null) {
               var10.unregisterTimeLoopThread();
            }

            if (!this.isEmpty()) {
               this.getThread();
            }

            return;
         }

         var var1: Long = java.lang.Long.MAX_VALUE;

         while (true) {
            var var7: Long;
            try {
               Thread.interrupted();
               var7 = this.processNextEvent();
            } catch (java.lang.Throwable var21) {
               var10000 = var21;
               break;
            }

            var var3: Long;
            var var146: Long;
            if (var7 == java.lang.Long.MAX_VALUE) {
               try {
                  var10 = AbstractTimeSourceKt.getTimeSource();
               } catch (java.lang.Throwable var20) {
                  var10000 = var20;
                  break;
               }

               if (var10 != null) {
                  try {
                     var146 = var10.nanoTime();
                  } catch (java.lang.Throwable var19) {
                     var10000 = var19;
                     break;
                  }
               } else {
                  try {
                     var146 = System.nanoTime();
                  } catch (java.lang.Throwable var18) {
                     var10000 = var18;
                     break;
                  }
               }

               var3 = var1;
               if (var1 == java.lang.Long.MAX_VALUE) {
                  try {
                     var1 = KEEP_ALIVE_NANOS;
                  } catch (java.lang.Throwable var17) {
                     var10000 = var17;
                     break;
                  }

                  var3 = var1 + var146;
               }

               var1 = var3 - var146;
               if (var3 - var146 <= 0L) {
                  _thread = null;
                  this.acknowledgeShutdownIfNeeded();
                  var10 = AbstractTimeSourceKt.getTimeSource();
                  if (var10 != null) {
                     var10.unregisterTimeLoopThread();
                  }

                  if (!this.isEmpty()) {
                     this.getThread();
                  }

                  return;
               }

               try {
                  var146 = RangesKt.coerceAtMost(var7, var1);
               } catch (java.lang.Throwable var16) {
                  var10000 = var16;
                  break;
               }
            } else {
               var3 = java.lang.Long.MAX_VALUE;
               var146 = var7;
            }

            var1 = var3;
            if (var146 > 0L) {
               try {
                  var9 = this.isShutdownRequested();
               } catch (java.lang.Throwable var15) {
                  var10000 = var15;
                  break;
               }

               if (var9) {
                  _thread = null;
                  this.acknowledgeShutdownIfNeeded();
                  var10 = AbstractTimeSourceKt.getTimeSource();
                  if (var10 != null) {
                     var10.unregisterTimeLoopThread();
                  }

                  if (!this.isEmpty()) {
                     this.getThread();
                  }

                  return;
               }

               try {
                  var10 = AbstractTimeSourceKt.getTimeSource();
               } catch (java.lang.Throwable var14) {
                  var10000 = var14;
                  break;
               }

               var var151: Unit;
               if (var10 != null) {
                  try {
                     var10.parkNanos(this, var146);
                     var151 = Unit.INSTANCE;
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break;
                  }
               } else {
                  var151 = null;
               }

               var1 = var3;
               if (var151 == null) {
                  try {
                     LockSupport.parkNanos(this, var146);
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break;
                  }

                  var1 = var3;
               }
            }
         }
      }

      _thread = null;
      this.acknowledgeShutdownIfNeeded();
      var10 = AbstractTimeSourceKt.getTimeSource();
      if (var10 != null) {
         var10.unregisterTimeLoopThread();
      }

      if (!this.isEmpty()) {
         this.getThread();
      }

      throw var10000;
   }

   public override fun shutdown() {
      debugStatus = 4;
      super.shutdown();
   }

   public fun shutdownForTests(timeout: Long) {
      synchronized (this){} // $VF: monitorenter 

      label69: {
         var var10000: java.lang.Throwable;
         label68: {
            var var3: Long;
            try {
               var3 = System.currentTimeMillis();
               if (!this.isShutdownRequested()) {
                  debugStatus = 2;
               }
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label68;
            }

            while (true) {
               label73: {
                  var var6: Thread;
                  try {
                     if (debugStatus == 3 || _thread == null) {
                        break label73;
                     }

                     var6 = _thread;
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break;
                  }

                  if (var6 != null) {
                     var var5: AbstractTimeSource;
                     try {
                        var5 = AbstractTimeSourceKt.getTimeSource();
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break;
                     }

                     var var63: Unit;
                     if (var5 != null) {
                        try {
                           var5.unpark(var6);
                           var63 = Unit.INSTANCE;
                        } catch (java.lang.Throwable var10) {
                           var10000 = var10;
                           break;
                        }
                     } else {
                        var63 = null;
                     }

                     if (var63 == null) {
                        try {
                           LockSupport.unpark(var6);
                        } catch (java.lang.Throwable var9) {
                           var10000 = var9;
                           break;
                        }
                     }
                  }

                  try {
                     if (var3 + var1 - System.currentTimeMillis() > 0L) {
                        this.wait(var1);
                        continue;
                     }
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break;
                  }
               }

               try {
                  debugStatus = 0;
                  break label69;
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }
}
