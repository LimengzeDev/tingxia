package kotlinx.coroutines

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlin.jvm.internal.InlineMarker
import kotlinx.coroutines.internal.DispatchedContinuation
import kotlinx.coroutines.internal.StackTraceRecoveryKt
import kotlinx.coroutines.internal.ThreadContextKt

internal const val MODE_ATOMIC: Int = 0
internal const val MODE_CANCELLABLE: Int = 1
internal const val MODE_CANCELLABLE_REUSABLE: Int = 2
internal const val MODE_UNDISPATCHED: Int = 4
internal const val MODE_UNINITIALIZED: Int = -1
internal final val isCancellableMode: Boolean
   internal final get() {
      var var1: Boolean = true;
      if (var0 != 1) {
         if (var0 == 2) {
            var1 = true;
         } else {
            var1 = false;
         }
      }

      return var1;
   }

internal final val isReusableMode: Boolean
   internal final get() {
      var var1: Boolean;
      if (var0 == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }


internal fun <T> DispatchedTask<T>.dispatch(mode: Int) {
   var var4: Boolean = DebugKt.getASSERTIONS_ENABLED();
   var var3: Boolean = true;
   if (var4) {
      var var2: Boolean;
      if (var1 != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2) {
         throw new AssertionError();
      }
   }

   var var6: Continuation = var0.getDelegate$kotlinx_coroutines_core();
   if (var1 != 4) {
      var3 = false;
   }

   if (!var3 && var6 is DispatchedContinuation && isCancellableMode(var1) == isCancellableMode(var0.resumeMode)) {
      var var5: CoroutineDispatcher = (var6 as DispatchedContinuation).dispatcher;
      var var7: CoroutineContext = var6.getContext();
      if (var5.isDispatchNeeded(var7)) {
         var5.dispatch(var7, var0);
      } else {
         resumeUnconfined(var0);
      }
   } else {
      resume(var0, var6, var3);
   }
}

@JvmSynthetic
fun `getMODE_CANCELLABLE$annotations`() {
}

internal fun <T> DispatchedTask<T>.resume(delegate: Continuation<T>, undispatched: Boolean) {
   var var4: Any = var0.takeState$kotlinx_coroutines_core();
   var var3: java.lang.Throwable = var0.getExceptionalResult$kotlinx_coroutines_core(var4);
   var var9: Any;
   if (var3 != null) {
      var9 = Result.Companion;
      var9 = ResultKt.createFailure(var3);
   } else {
      var var13: Result.Companion = Result.Companion;
      var9 = var0.getSuccessfulResult$kotlinx_coroutines_core(var4);
   }

   var4 = Result.constructor-impl(var9);
   label37:
   if (var2) {
      var var5: DispatchedContinuation = var1 as DispatchedContinuation;
      var9 = (var1 as DispatchedContinuation).continuation;
      var3 = (java.lang.Throwable)(var1 as DispatchedContinuation).countOrElement;
      var var12: CoroutineContext = (var1 as DispatchedContinuation).continuation.getContext();
      var3 = (java.lang.Throwable)ThreadContextKt.updateThreadContext(var12, var3);
      if (var3 != ThreadContextKt.NO_THREAD_ELEMENTS) {
         var9 = CoroutineContextKt.updateUndispatchedCompletion((Continuation<?>)var9, var12, var3);
      } else {
         var9 = null;
      }

      try {
         var5.continuation.resumeWith(var4);
      } catch (java.lang.Throwable var6) {
         if (var9 == null || ((UndispatchedCoroutine)var9).clearThreadContext()) {
            ThreadContextKt.restoreThreadContext(var12, var3);
         }
      }

      if (var9 == null || ((UndispatchedCoroutine)var9).clearThreadContext()) {
         ThreadContextKt.restoreThreadContext(var12, var3);
      }
   } else {
      var1.resumeWith(var4);
   }
}

private fun DispatchedTask<*>.resumeUnconfined() {
   label37: {
      var var2: EventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
      if (var2.isUnconfinedLoopActive()) {
         var2.dispatchUnconfined(var0);
      } else {
         var2.incrementUseCount(true);

         label39: {
            var var10000: java.lang.Throwable;
            label32: {
               try {
                  resume(var0, var0.getDelegate$kotlinx_coroutines_core(), true);
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label32;
               }

               while (true) {
                  var var1: Boolean;
                  try {
                     var1 = var2.processUnconfinedEvent();
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break;
                  }

                  if (!var1) {
                     break label39;
                  }
               }
            }

            var var3: java.lang.Throwable = var10000;

            try {
               var0.handleFatalException$kotlinx_coroutines_core(var3, null);
            } catch (java.lang.Throwable var4) {
               var2.decrementUseCount(true);
            }
         }

         var2.decrementUseCount(true);
      }
   }
}

internal inline fun Continuation<*>.resumeWithStackTrace(exception: Throwable) {
   var var2: Result.Companion = Result.Companion;
   var var3: java.lang.Throwable = var1;
   if (DebugKt.getRECOVER_STACK_TRACES()) {
      if (var0 !is CoroutineStackFrame) {
         var3 = var1;
      } else {
         var3 = StackTraceRecoveryKt.access$recoverFromStackFrame(var1, var0 as CoroutineStackFrame);
      }
   }

   var0.resumeWith(Result.constructor-impl(ResultKt.createFailure(var3)));
}

internal inline fun DispatchedTask<*>.runUnconfinedEventLoop(eventLoop: EventLoop, block: () -> Unit) {
   label35: {
      var1.incrementUseCount(true);

      label36: {
         label31: {
            try {
               var2.invoke();
            } catch (java.lang.Throwable var6) {
               break label31;
            }

            while (true) {
               var var3: Boolean;
               try {
                  var3 = var1.processUnconfinedEvent();
               } catch (java.lang.Throwable var5) {
                  break;
               }

               if (!var3) {
                  InlineMarker.finallyStart(1);
                  break label36;
               }
            }
         }

         try {
            ;
         } catch (java.lang.Throwable var4) {
            InlineMarker.finallyStart(1);
            var1.decrementUseCount(true);
            InlineMarker.finallyEnd(1);
         }

         InlineMarker.finallyStart(1);
      }

      var1.decrementUseCount(true);
      InlineMarker.finallyEnd(1);
   }
}

