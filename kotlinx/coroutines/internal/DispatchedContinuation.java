package kotlinx.coroutines.internal

import java.util.concurrent.CancellationException
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlin.jvm.internal.InlineMarker
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.CompletedWithCancellation
import kotlinx.coroutines.CompletionStateKt
import kotlinx.coroutines.CoroutineContextKt
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.DebugStringsKt
import kotlinx.coroutines.DispatchedTask
import kotlinx.coroutines.EventLoop
import kotlinx.coroutines.Job
import kotlinx.coroutines.ThreadLocalEventLoop
import kotlinx.coroutines.UndispatchedCoroutine

internal class DispatchedContinuation<T>(dispatcher: CoroutineDispatcher, continuation: Continuation<Any>) : DispatchedTask(-1),
   CoroutineStackFrame,
   Continuation<T> {
   @JvmStatic
   private AtomicReferenceFieldUpdater _reusableCancellableContinuation$FU = AtomicReferenceFieldUpdater.newUpdater(
      DispatchedContinuation.class, Object.class, "_reusableCancellableContinuation"
   );
   @Volatile
   @Volatile
   private Object _reusableCancellableContinuation;

   private final val _reusableCancellableContinuation: AtomicRef<Any?>
   internal final var _state: Any?
      private set
   public open val callerFrame: CoroutineStackFrame?
      public open get() {
         var var2: CoroutineStackFrame;
         if (this.continuation is CoroutineStackFrame) {
            var2 = this.continuation as CoroutineStackFrame;
         } else {
            var2 = null;
         }

         return var2;
      }

   public open val context: CoroutineContext
   public final val continuation: Continuation<Any>
   internal final val countOrElement: Any
   internal open val delegate: Continuation<Any>
      internal open get() {
         return this;
      }

   internal final val dispatcher: CoroutineDispatcher
   private final val reusableCancellableContinuation: CancellableContinuationImpl<*>?
      private final get() {
         var var1: CancellableContinuationImpl = (CancellableContinuationImpl)_reusableCancellableContinuation$FU.get(this);
         if (var1 is CancellableContinuationImpl) {
            var1 = var1;
         } else {
            var1 = null;
         }

         return var1;
      }


   init {
      this.dispatcher = var1;
      this.continuation = var2;
      this._state = DispatchedContinuationKt.access$getUNDEFINED$p();
      this.countOrElement = ThreadContextKt.threadContextElements(this.getContext());
   }

   fun `loop$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   internal fun awaitReusability() {
      while (_reusableCancellableContinuation$FU.get(this) == DispatchedContinuationKt.REUSABLE_CLAIMED) {
      }
   }

   internal override fun cancelCompletedResult(takenState: Any?, cause: Throwable) {
      if (var1 is CompletedWithCancellation) {
         (var1 as CompletedWithCancellation).onCancellation.invoke(var2);
      }
   }

   internal fun claimReusableCancellableContinuation(): CancellableContinuationImpl<Any>? {
      var var2: AtomicReferenceFieldUpdater = _reusableCancellableContinuation$FU;

      while (true) {
         var var1: Any = var2.get(this);
         if (var1 == null) {
            _reusableCancellableContinuation$FU.set(this, DispatchedContinuationKt.REUSABLE_CLAIMED);
            return null;
         }

         if (var1 is CancellableContinuationImpl) {
            if (_reusableCancellableContinuation$FU.compareAndSet(this, var1, DispatchedContinuationKt.REUSABLE_CLAIMED)) {
               return var1 as CancellableContinuationImpl<T>;
            }
         } else if (var1 != DispatchedContinuationKt.REUSABLE_CLAIMED && var1 !is java.lang.Throwable) {
            var var3: StringBuilder = new StringBuilder();
            var3.append("Inconsistent state ");
            var3.append(var1);
            throw new IllegalStateException(var3.toString().toString());
         }
      }
   }

   internal fun dispatchYield(context: CoroutineContext, value: Any) {
      this._state = var2;
      this.resumeMode = 1;
      this.dispatcher.dispatchYield(var1, this);
   }

   public override fun getStackTraceElement(): StackTraceElement? {
      return null;
   }

   internal fun isReusable(): Boolean {
      var var1: Boolean;
      if (_reusableCancellableContinuation$FU.get(this) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   internal fun postponeCancellation(cause: Throwable): Boolean {
      var var2: AtomicReferenceFieldUpdater = _reusableCancellableContinuation$FU;

      while (true) {
         var var3: Any = var2.get(this);
         if (var3 == DispatchedContinuationKt.REUSABLE_CLAIMED) {
            if (_reusableCancellableContinuation$FU.compareAndSet(this, DispatchedContinuationKt.REUSABLE_CLAIMED, var1)) {
               return true;
            }
         } else {
            if (var3 is java.lang.Throwable) {
               return true;
            }

            if (_reusableCancellableContinuation$FU.compareAndSet(this, var3, null)) {
               return false;
            }
         }
      }
   }

   internal fun release() {
      this.awaitReusability$kotlinx_coroutines_core();
      var var1: CancellableContinuationImpl = this.getReusableCancellableContinuation();
      if (var1 != null) {
         var1.detachChild$kotlinx_coroutines_core();
      }
   }

   internal inline fun resumeCancellableWith(result: Result<Any>, noinline onCancellation: ((Throwable) -> Unit)?) {
      label1146: {
         var var7: Any = CompletionStateKt.toState(var1, var2);
         if (this.dispatcher.isDispatchNeeded(this.getContext())) {
            this._state = var7;
            this.resumeMode = 1;
            this.dispatcher.dispatch(this.getContext(), this);
         } else {
            DebugKt.getASSERTIONS_ENABLED();
            var var5: EventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
            if (var5.isUnconfinedLoopActive()) {
               this._state = var7;
               this.resumeMode = 1;
               var5.dispatchUnconfined(this);
            } else {
               var var6: DispatchedTask = this;
               var5.incrementUseCount(true);

               label138: {
                  label139: {
                     try {
                        var205 = this.getContext().get(Job.Key);
                     } catch (java.lang.Throwable var22) {
                        break label139;
                     }

                     var var3: Boolean;
                     label125: {
                        label124: {
                           if (var205 != null) {
                              try {
                                 if (!var205.isActive()) {
                                    var var206: CancellationException = var205.getCancellationException();
                                    this.cancelCompletedResult$kotlinx_coroutines_core(var7, var206);
                                    var var8: Continuation = this;
                                    var7 = Result.Companion;
                                    var8.resumeWith(Result.constructor-impl(ResultKt.createFailure(var206)));
                                    break label124;
                                 }
                              } catch (java.lang.Throwable var21) {
                                 break label139;
                              }
                           }

                           var3 = false;
                           break label125;
                        }

                        var3 = true;
                     }

                     if (!var3) {
                        var var212: Any;
                        label114: {
                           try {
                              var var207: Continuation = this.continuation;
                              var212 = this.countOrElement;
                              var7 = this.continuation.getContext();
                              var212 = ThreadContextKt.updateThreadContext((CoroutineContext)var7, var212);
                              if (var212 != ThreadContextKt.NO_THREAD_ELEMENTS) {
                                 var208 = CoroutineContextKt.updateUndispatchedCompletion(var207, (CoroutineContext)var7, var212);
                                 break label114;
                              }
                           } catch (java.lang.Throwable var20) {
                              break label139;
                           }

                           var208 = null;
                        }

                        try {
                           this.continuation.resumeWith(var1);
                        } catch (java.lang.Throwable var18) {
                           try {
                              InlineMarker.finallyStart(1);
                           } catch (java.lang.Throwable var13) {
                              break label139;
                           }

                           label85: {
                              if (var208 != null) {
                                 try {
                                    if (!var208.clearThreadContext()) {
                                       break label85;
                                    }
                                 } catch (java.lang.Throwable var12) {
                                    break label139;
                                 }
                              }

                              try {
                                 ThreadContextKt.restoreThreadContext((CoroutineContext)var7, var212);
                              } catch (java.lang.Throwable var11) {
                                 break label139;
                              }
                           }

                           try {
                              InlineMarker.finallyEnd(1);
                           } catch (java.lang.Throwable var10) {
                              break label139;
                           }
                        }

                        try {
                           InlineMarker.finallyStart(1);
                        } catch (java.lang.Throwable var17) {
                           break label139;
                        }

                        label106: {
                           if (var208 != null) {
                              try {
                                 if (!var208.clearThreadContext()) {
                                    break label106;
                                 }
                              } catch (java.lang.Throwable var19) {
                                 break label139;
                              }
                           }

                           try {
                              ThreadContextKt.restoreThreadContext((CoroutineContext)var7, var212);
                           } catch (java.lang.Throwable var16) {
                              break label139;
                           }
                        }

                        try {
                           InlineMarker.finallyEnd(1);
                        } catch (java.lang.Throwable var15) {
                           break label139;
                        }
                     }

                     while (true) {
                        var var4: Boolean;
                        try {
                           var4 = var5.processUnconfinedEvent();
                        } catch (java.lang.Throwable var14) {
                           break;
                        }

                        if (!var4) {
                           InlineMarker.finallyStart(1);
                           break label138;
                        }
                     }
                  }

                  try {
                     ;
                  } catch (java.lang.Throwable var9) {
                     InlineMarker.finallyStart(1);
                     var5.decrementUseCount(true);
                     InlineMarker.finallyEnd(1);
                  }

                  InlineMarker.finallyStart(1);
               }

               var5.decrementUseCount(true);
               InlineMarker.finallyEnd(1);
            }
         }
      }
   }

   internal inline fun resumeCancelled(state: Any?): Boolean {
      var var2: Job = this.getContext().get(Job.Key);
      if (var2 != null && !var2.isActive()) {
         var var5: java.lang.Throwable = var2.getCancellationException();
         this.cancelCompletedResult$kotlinx_coroutines_core(var1, var5);
         var1 = this;
         var var3: Result.Companion = Result.Companion;
         var1.resumeWith(Result.constructor-impl(ResultKt.createFailure(var5)));
         return true;
      } else {
         return false;
      }
   }

   internal inline fun resumeUndispatchedWith(result: Result<Any>) {
      label46: {
         var var2: Continuation = this.continuation;
         var var4: Any = this.countOrElement;
         var var3: CoroutineContext = this.continuation.getContext();
         var4 = ThreadContextKt.updateThreadContext(var3, var4);
         var var8: UndispatchedCoroutine;
         if (var4 != ThreadContextKt.NO_THREAD_ELEMENTS) {
            var8 = CoroutineContextKt.updateUndispatchedCompletion(var2, var3, var4);
         } else {
            var8 = null;
         }

         try {
            this.continuation.resumeWith(var1);
         } catch (java.lang.Throwable var5) {
            InlineMarker.finallyStart(1);
            if (var8 == null || var8.clearThreadContext()) {
               ThreadContextKt.restoreThreadContext(var3, var4);
            }

            InlineMarker.finallyEnd(1);
         }

         InlineMarker.finallyStart(1);
         if (var8 == null || var8.clearThreadContext()) {
            ThreadContextKt.restoreThreadContext(var3, var4);
         }

         InlineMarker.finallyEnd(1);
      }
   }

   public override fun resumeWith(result: Result<Any>) {
      label252: {
         var var2: CoroutineContext = this.continuation.getContext();
         var var3: DispatchedTask = (DispatchedTask)CompletionStateKt.toState$default(var1, null, 1, null);
         if (this.dispatcher.isDispatchNeeded(var2)) {
            this._state = var3;
            this.resumeMode = 0;
            this.dispatcher.dispatch(var2, this);
         } else {
            DebugKt.getASSERTIONS_ENABLED();
            var var48: EventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
            if (var48.isUnconfinedLoopActive()) {
               this._state = var3;
               this.resumeMode = 0;
               var48.dispatchUnconfined(this);
            } else {
               var3 = this;
               var48.incrementUseCount(true);

               label62: {
                  var var10000: java.lang.Throwable;
                  label63: {
                     var var4: CoroutineContext;
                     var var5: Any;
                     try {
                        var4 = this.getContext();
                        var5 = ThreadContextKt.updateThreadContext(var4, this.countOrElement);
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break label63;
                     }

                     try {
                        this.continuation.resumeWith(var1);
                     } catch (java.lang.Throwable var10) {
                        try {
                           ThreadContextKt.restoreThreadContext(var4, var5);
                        } catch (java.lang.Throwable var7) {
                           var10000 = var7;
                           break label63;
                        }
                     }

                     try {
                        ThreadContextKt.restoreThreadContext(var4, var5);
                     } catch (java.lang.Throwable var9) {
                        var10000 = var9;
                        break label63;
                     }

                     label44:
                     try {
                        while (true) {
                           if (!var48.processUnconfinedEvent()) {
                              break label62;
                           }
                        }
                     } catch (java.lang.Throwable var8) {
                        var10000 = var8;
                        break label44;
                     }
                  }

                  var1 = var10000;

                  try {
                     var3.handleFatalException$kotlinx_coroutines_core(var1, null);
                  } catch (java.lang.Throwable var6) {
                     var48.decrementUseCount(true);
                  }
               }

               var48.decrementUseCount(true);
            }
         }
      }
   }

   internal override fun takeState(): Any? {
      var var2: Any = this._state;
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var1: Boolean;
         if (var2 != DispatchedContinuationKt.access$getUNDEFINED$p()) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            throw new AssertionError();
         }
      }

      this._state = DispatchedContinuationKt.access$getUNDEFINED$p();
      return var2;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DispatchedContinuation[");
      var1.append(this.dispatcher);
      var1.append(", ");
      var1.append(DebugStringsKt.toDebugString(this.continuation));
      var1.append(']');
      return var1.toString();
   }

   internal fun tryReleaseClaimedContinuation(continuation: CancellableContinuation<*>): Throwable? {
      var var3: AtomicReferenceFieldUpdater = _reusableCancellableContinuation$FU;

      do {
         var var2: Any = var3.get(this);
         if (var2 != DispatchedContinuationKt.REUSABLE_CLAIMED) {
            if (var2 is java.lang.Throwable) {
               if (_reusableCancellableContinuation$FU.compareAndSet(this, var2, null)) {
                  return var2 as java.lang.Throwable;
               }

               throw new IllegalArgumentException("Failed requirement.".toString());
            }

            var var4: StringBuilder = new StringBuilder();
            var4.append("Inconsistent state ");
            var4.append(var2);
            throw new IllegalStateException(var4.toString().toString());
         }
      } while (!_reusableCancellableContinuation$FU.compareAndSet(this, DispatchedContinuationKt.REUSABLE_CLAIMED, var1));

      return null;
   }
}
