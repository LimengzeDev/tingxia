package kotlinx.coroutines

import java.util.concurrent.locks.LockSupport
import kotlin.coroutines.CoroutineContext

private class BlockingCoroutine<T>(parentContext: CoroutineContext, blockedThread: Thread, eventLoop: EventLoop?) : AbstractCoroutine(var1, true, true) {
   private final val blockedThread: Thread
   private final val eventLoop: EventLoop?
   protected open val isScopedCoroutine: Boolean
      protected open get() {
         return true;
      }


   init {
      this.blockedThread = var2;
      this.eventLoop = var3;
   }

   protected override fun afterCompletion(state: Any?) {
      if (!(Thread.currentThread() == this.blockedThread)) {
         var var2: Thread = this.blockedThread;
         var1 = AbstractTimeSourceKt.getTimeSource();
         var var4: Unit;
         if (var1 != null) {
            var1.unpark(var2);
            var4 = Unit.INSTANCE;
         } else {
            var4 = null;
         }

         if (var4 == null) {
            LockSupport.unpark(var2);
         }
      }
   }

   public fun joinBlocking(): Any {
      var var3: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
      if (var3 != null) {
         var3.registerTimeLoopThread();
      }

      var var10000: java.lang.Throwable;
      label139: {
         try {
            var188 = this.eventLoop;
         } catch (java.lang.Throwable var18) {
            var10000 = var18;
            break label139;
         }

         if (var188 != null) {
            try {
               EventLoop.incrementUseCount$default(var188, false, 1, null);
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label139;
            }
         }

         label129: {
            while (true) {
               try {
                  if (Thread.interrupted()) {
                     break;
                  }

                  var189 = this.eventLoop;
               } catch (java.lang.Throwable var17) {
                  var10000 = var17;
                  break label129;
               }

               var var1: Long;
               if (var189 != null) {
                  try {
                     var1 = var189.processNextEvent();
                  } catch (java.lang.Throwable var15) {
                     var10000 = var15;
                     break label129;
                  }
               } else {
                  var1 = java.lang.Long.MAX_VALUE;
               }

               label141: {
                  try {
                     if (this.isCompleted()) {
                        break label141;
                     }

                     var3 = AbstractTimeSourceKt.getTimeSource();
                  } catch (java.lang.Throwable var16) {
                     var10000 = var16;
                     break label129;
                  }

                  var var191: Unit;
                  if (var3 != null) {
                     try {
                        var3.parkNanos(this, var1);
                        var191 = Unit.INSTANCE;
                     } catch (java.lang.Throwable var14) {
                        var10000 = var14;
                        break label129;
                     }
                  } else {
                     var191 = null;
                  }

                  if (var191 == null) {
                     try {
                        LockSupport.parkNanos(this, var1);
                     } catch (java.lang.Throwable var13) {
                        var10000 = var13;
                        break label129;
                     }
                  }
                  continue;
               }

               try {
                  var192 = this.eventLoop;
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label139;
               }

               if (var192 != null) {
                  try {
                     EventLoop.decrementUseCount$default(var192, false, 1, null);
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break label139;
                  }
               }

               var3 = AbstractTimeSourceKt.getTimeSource();
               if (var3 != null) {
                  var3.unregisterTimeLoopThread();
               }

               var var5: Any = JobSupportKt.unboxState(this.getState$kotlinx_coroutines_core());
               var var194: CompletedExceptionally = null;
               if (var5 is CompletedExceptionally) {
                  var194 = var5 as CompletedExceptionally;
               }

               if (var194 == null) {
                  return (T)var5;
               }

               throw var194.cause;
            }

            label97:
            try {
               var var197: InterruptedException = new InterruptedException();
               this.cancelCoroutine(var197);
               throw var197 as java.lang.Throwable;
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label97;
            }
         }

         var var198: java.lang.Throwable = var10000;

         try {
            var195 = this.eventLoop;
         } catch (java.lang.Throwable var8) {
            var10000 = var8;
            break label139;
         }

         if (var195 != null) {
            try {
               EventLoop.decrementUseCount$default(var195, false, 1, null);
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label139;
            }
         }

         label80:
         try {
            throw var198;
         } catch (java.lang.Throwable var6) {
            var10000 = var6;
            break label80;
         }
      }

      var3 = AbstractTimeSourceKt.getTimeSource();
      if (var3 != null) {
         var3.unregisterTimeLoopThread();
      }

      throw var10000;
   }
}
