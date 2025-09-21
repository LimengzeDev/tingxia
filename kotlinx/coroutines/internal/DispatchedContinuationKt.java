package kotlinx.coroutines.internal

import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.InlineMarker
import kotlinx.coroutines.CompletionStateKt
import kotlinx.coroutines.CoroutineContextKt
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.DispatchedTask
import kotlinx.coroutines.EventLoop
import kotlinx.coroutines.Job
import kotlinx.coroutines.ThreadLocalEventLoop

internal final val REUSABLE_CLAIMED: Symbol = new Symbol("REUSABLE_CLAIMED")
private final val UNDEFINED: Symbol = new Symbol("UNDEFINED")

@JvmSynthetic
fun `access$getUNDEFINED$p`(): Symbol {
   return UNDEFINED;
}

private inline fun DispatchedContinuation<*>.executeUnconfined(contState: Any?, mode: Int, doYield: Boolean, block: () -> Unit): Boolean {
   if (DebugKt.getASSERTIONS_ENABLED()) {
      var var5: Boolean;
      if (var2 != -1) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (!var5) {
         throw new AssertionError();
      }
   }

   var var8: EventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
   if (var3 && var8.isUnconfinedQueueEmpty()) {
      return false;
   } else {
      label154: {
         if (var8.isUnconfinedLoopActive()) {
            var0._state = var1;
            var0.resumeMode = var2;
            var8.dispatchUnconfined(var0);
            var3 = true;
         } else {
            var var22: DispatchedTask = var0;
            var8.incrementUseCount(true);

            label60: {
               label49: {
                  try {
                     var4.invoke();
                  } catch (java.lang.Throwable var11) {
                     break label49;
                  }

                  while (true) {
                     try {
                        var3 = var8.processUnconfinedEvent();
                     } catch (java.lang.Throwable var10) {
                        break;
                     }

                     if (!var3) {
                        InlineMarker.finallyStart(1);
                        break label60;
                     }
                  }
               }

               try {
                  ;
               } catch (java.lang.Throwable var9) {
                  InlineMarker.finallyStart(1);
                  var8.decrementUseCount(true);
                  InlineMarker.finallyEnd(1);
               }

               InlineMarker.finallyStart(1);
            }

            var8.decrementUseCount(true);
            InlineMarker.finallyEnd(1);
            var3 = false;
         }

         return var3;
      }
   }
}

// $VF: Inserted dummy exception handlers to handle obfuscated exceptions
// $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
// Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
@JvmSynthetic
fun `executeUnconfined$default`(var0: DispatchedContinuation, var1: Any, var2: Int, var3: Boolean, var4: Function0, var5: Int, var6: Any): Boolean {
   if ((var5 and 4) != 0) {
      var3 = false;
   }

   if (DebugKt.getASSERTIONS_ENABLED()) {
      var var24: Boolean;
      if (var2 != -1) {
         var24 = true;
      } else {
         var24 = false;
      }

      if (!var24) {
         throw new AssertionError();
      }
   }

   var6 = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
   if (var3 && var6.isUnconfinedQueueEmpty()) {
      return false;
   } else {
      label164: {
         if (var6.isUnconfinedLoopActive()) {
            var0._state = var1;
            var0.resumeMode = var2;
            var6.dispatchUnconfined(var0);
            var3 = true;
         } else {
            var var21: DispatchedTask = var0;
            var6.incrementUseCount(true);

            label64: {
               label52: {
                  try {
                     var4.invoke();
                  } catch (java.lang.Throwable var10) {
                     break label52;
                  }

                  while (true) {
                     try {
                        var3 = var6.processUnconfinedEvent();
                     } catch (java.lang.Throwable var9) {
                        break;
                     }

                     if (!var3) {
                        InlineMarker.finallyStart(1);
                        break label64;
                     }
                  }
               }

               try {
                  ;
               } catch (java.lang.Throwable var8) {
                  InlineMarker.finallyStart(1);
                  var6.decrementUseCount(true);
                  InlineMarker.finallyEnd(1);
               }

               InlineMarker.finallyStart(1);
            }

            var6.decrementUseCount(true);
            InlineMarker.finallyEnd(1);
            var3 = false;
         }

         return var3;
      }
   }
}

public fun <T> Continuation<T>.resumeCancellableWith(result: Result<T>, onCancellation: ((Throwable) -> Unit)?) {
   label799: {
      if (var0 is DispatchedContinuation) {
         var var6: DispatchedContinuation = var0 as DispatchedContinuation;
         var var7: Any = CompletionStateKt.toState(var1, var2);
         if (var6.dispatcher.isDispatchNeeded(var6.getContext())) {
            var6._state = var7;
            var6.resumeMode = 1;
            var6.dispatcher.dispatch(var6.getContext(), var6);
         } else {
            DebugKt.getASSERTIONS_ENABLED();
            var var139: EventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
            if (var139.isUnconfinedLoopActive()) {
               var6._state = var7;
               var6.resumeMode = 1;
               var139.dispatchUnconfined(var6);
            } else {
               var var5: DispatchedTask = var6;
               var139.incrementUseCount(true);

               label122: {
                  var var10000: java.lang.Throwable;
                  label123: {
                     try {
                        var133 = var6.getContext().get(Job.Key);
                     } catch (java.lang.Throwable var19) {
                        var10000 = var19;
                        break label123;
                     }

                     var var3: Boolean;
                     label107: {
                        label106: {
                           if (var133 != null) {
                              try {
                                 if (!var133.isActive()) {
                                    var var134: CancellationException = var133.getCancellationException();
                                    var6.cancelCompletedResult$kotlinx_coroutines_core(var7, var134);
                                    var var8: Continuation = var6;
                                    var7 = Result.Companion;
                                    var8.resumeWith(Result.constructor-impl(ResultKt.createFailure(var134)));
                                    break label106;
                                 }
                              } catch (java.lang.Throwable var18) {
                                 var10000 = var18;
                                 break label123;
                              }
                           }

                           var3 = false;
                           break label107;
                        }

                        var3 = true;
                     }

                     label98:
                     if (!var3) {
                        var var143: Any;
                        label96: {
                           try {
                              var var135: Continuation = var6.continuation;
                              var143 = var6.countOrElement;
                              var7 = var6.continuation.getContext();
                              var143 = ThreadContextKt.updateThreadContext((CoroutineContext)var7, var143);
                              if (var143 != ThreadContextKt.NO_THREAD_ELEMENTS) {
                                 var0 = CoroutineContextKt.updateUndispatchedCompletion(var135, (CoroutineContext)var7, var143);
                                 break label96;
                              }
                           } catch (java.lang.Throwable var17) {
                              var10000 = var17;
                              break label123;
                           }

                           var0 = null;
                        }

                        try {
                           var6.continuation.resumeWith(var1);
                        } catch (java.lang.Throwable var15) {
                           label75: {
                              if (var0 != null) {
                                 try {
                                    if (!var0.clearThreadContext()) {
                                       break label75;
                                    }
                                 } catch (java.lang.Throwable var12) {
                                    var10000 = var12;
                                    break label123;
                                 }
                              }

                              try {
                                 ThreadContextKt.restoreThreadContext((CoroutineContext)var7, var143);
                              } catch (java.lang.Throwable var11) {
                                 var10000 = var11;
                                 break label123;
                              }
                           }

                           try {
                              ;
                           } catch (java.lang.Throwable var10) {
                              var10000 = var10;
                              break label123;
                           }
                        }

                        if (var0 != null) {
                           try {
                              if (!var0.clearThreadContext()) {
                                 break label98;
                              }
                           } catch (java.lang.Throwable var16) {
                              var10000 = var16;
                              break label123;
                           }
                        }

                        try {
                           ThreadContextKt.restoreThreadContext((CoroutineContext)var7, var143);
                        } catch (java.lang.Throwable var14) {
                           var10000 = var14;
                           break label123;
                        }
                     }

                     while (true) {
                        try {
                           ;
                        } catch (java.lang.Throwable var13) {
                           var10000 = var13;
                           break;
                        }

                        var var4: <unknown>;
                        if (var4 == false) {
                           break label122;
                        }
                     }
                  }

                  var var137: java.lang.Throwable = var10000;

                  try {
                     var5.handleFatalException$kotlinx_coroutines_core(var137, null);
                  } catch (java.lang.Throwable var9) {
                     var139.decrementUseCount(true);
                  }
               }

               var139.decrementUseCount(true);
            }
         }
      } else {
         var0.resumeWith(var1);
      }
   }
}

@JvmSynthetic
fun `resumeCancellableWith$default`(var0: Continuation, var1: Any, var2: Function1, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = null;
   }

   resumeCancellableWith(var0, var1, var2);
}

internal fun DispatchedContinuation<Unit>.yieldUndispatched(): Boolean {
   label40: {
      var var4: Unit = Unit.INSTANCE;
      DebugKt.getASSERTIONS_ENABLED();
      var var3: EventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
      var var2: Boolean = var3.isUnconfinedQueueEmpty();
      var var1: Boolean = false;
      if (!var2) {
         if (var3.isUnconfinedLoopActive()) {
            var0._state = var4;
            var0.resumeMode = 1;
            var3.dispatchUnconfined(var0);
            var1 = true;
         } else {
            var var19: DispatchedTask = var0;
            var3.incrementUseCount(true);

            label42: {
               var var10000: java.lang.Throwable;
               label34: {
                  try {
                     var0.run();
                  } catch (java.lang.Throwable var7) {
                     var10000 = var7;
                     break label34;
                  }

                  while (true) {
                     try {
                        var2 = var3.processUnconfinedEvent();
                     } catch (java.lang.Throwable var6) {
                        var10000 = var6;
                        break;
                     }

                     if (!var2) {
                        break label42;
                     }
                  }
               }

               var var17: java.lang.Throwable = var10000;

               try {
                  var19.handleFatalException$kotlinx_coroutines_core(var17, null);
               } catch (java.lang.Throwable var5) {
                  var3.decrementUseCount(true);
               }
            }

            var3.decrementUseCount(true);
         }
      }

      return var1;
   }
}

