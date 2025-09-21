package kotlinx.coroutines

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlinx.coroutines.internal.DispatchedContinuation
import kotlinx.coroutines.internal.StackTraceRecoveryKt
import kotlinx.coroutines.internal.ThreadContextKt
import kotlinx.coroutines.scheduling.Task
import kotlinx.coroutines.scheduling.TaskContext

internal abstract class DispatchedTask<T> : Task {
   internal abstract val delegate: Continuation<Any>
   public final var resumeMode: Int
      private set

   open fun DispatchedTask(var1: Int) {
      this.resumeMode = var1;
   }

   internal open fun cancelCompletedResult(takenState: Any?, cause: Throwable) {
   }

   internal open fun getExceptionalResult(state: Any?): Throwable? {
      var var2: Boolean = var1 is CompletedExceptionally;
      var var3: java.lang.Throwable = null;
      if (var2) {
         var1 = var1;
      } else {
         var1 = null;
      }

      if (var1 != null) {
         var3 = var1.cause;
      }

      return var3;
   }

   internal open fun <T> getSuccessfulResult(state: Any?): T {
      return (T)var1;
   }

   internal fun handleFatalException(exception: Throwable?, finallyException: Throwable?) {
      if (var1 != null || var2 != null) {
         if (var1 != null && var2 != null) {
            kotlin.ExceptionsKt.addSuppressed(var1, var2);
         }

         var var3: java.lang.Throwable = var1;
         if (var1 == null) {
            var3 = var2;
         }

         var var4: StringBuilder = new StringBuilder();
         var4.append("Fatal exception in coroutines machinery for ");
         var4.append(this);
         var4.append(". Please read KDoc to 'handleFatalException' method and report this incident to maintainers");
         var var5: java.lang.String = var4.toString();
         CoroutineExceptionHandlerKt.handleCoroutineException(this.getDelegate$kotlinx_coroutines_core().getContext(), new CoroutinesInternalError(var5, var3));
      }
   }

   public override fun run() {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var1: Boolean;
         if (this.resumeMode != -1) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            throw new AssertionError();
         }
      }

      var var4: TaskContext = this.taskContext;

      label1890: {
         var var10000: java.lang.Throwable;
         label178: {
            var var5: CoroutineContext;
            var var6: Any;
            var var7: Continuation;
            var var318: UndispatchedCoroutine;
            label167: {
               try {
                  var var2: Continuation = this.getDelegate$kotlinx_coroutines_core();
                  var7 = (var2 as DispatchedContinuation).continuation;
                  var318 = (UndispatchedCoroutine)(var2 as DispatchedContinuation).countOrElement;
                  var5 = (var2 as DispatchedContinuation).continuation.getContext();
                  var6 = ThreadContextKt.updateThreadContext(var5, var318);
                  if (var6 != ThreadContextKt.NO_THREAD_ELEMENTS) {
                     var318 = CoroutineContextKt.updateUndispatchedCompletion(var7, var5, var6);
                     break label167;
                  }
               } catch (java.lang.Throwable var26) {
                  var10000 = var26;
                  break label178;
               }

               var318 = null;
            }

            label179: {
               label180: {
                  var var3: CoroutineContext;
                  var var8: Any;
                  var var9: java.lang.Throwable;
                  try {
                     var3 = var7.getContext();
                     var8 = this.takeState$kotlinx_coroutines_core();
                     var9 = this.getExceptionalResult$kotlinx_coroutines_core(var8);
                  } catch (java.lang.Throwable var25) {
                     var10000 = var25;
                     break label180;
                  }

                  label154: {
                     if (var9 == null) {
                        try {
                           if (DispatchedTaskKt.isCancellableMode(this.resumeMode)) {
                              var3 = var3.get(Job.Key);
                              break label154;
                           }
                        } catch (java.lang.Throwable var24) {
                           var10000 = var24;
                           break label180;
                        }
                     }

                     var3 = null;
                  }

                  label1885: {
                     label133:
                     if (var3 != null) {
                        label144: {
                           label1886: {
                              try {
                                 if (var3.isActive()) {
                                    break label133;
                                 }

                                 var326 = var3.getCancellationException();
                                 this.cancelCompletedResult$kotlinx_coroutines_core(var8, var326);
                                 var8 = Result.Companion;
                                 if (!DebugKt.getRECOVER_STACK_TRACES() || var7 !is CoroutineStackFrame) {
                                    break label1886;
                                 }
                              } catch (java.lang.Throwable var23) {
                                 var10000 = var23;
                                 break label180;
                              }

                              try {
                                 var327 = StackTraceRecoveryKt.access$recoverFromStackFrame(var326, var7 as CoroutineStackFrame);
                                 break label144;
                              } catch (java.lang.Throwable var22) {
                                 var10000 = var22;
                                 break label180;
                              }
                           }

                           try {
                              var327 = var326;
                           } catch (java.lang.Throwable var21) {
                              var10000 = var21;
                              break label180;
                           }
                        }

                        try {
                           var7.resumeWith(Result.constructor-impl(ResultKt.createFailure(var327)));
                           break label1885;
                        } catch (java.lang.Throwable var20) {
                           var10000 = var20;
                           break label180;
                        }
                     }

                     if (var9 != null) {
                        try {
                           var var328: Result.Companion = Result.Companion;
                           var7.resumeWith(Result.constructor-impl(ResultKt.createFailure(var9)));
                        } catch (java.lang.Throwable var19) {
                           var10000 = var19;
                           break label180;
                        }
                     } else {
                        try {
                           var var329: Result.Companion = Result.Companion;
                           var7.resumeWith(Result.constructor-impl(this.getSuccessfulResult$kotlinx_coroutines_core(var8)));
                        } catch (java.lang.Throwable var18) {
                           var10000 = var18;
                           break label180;
                        }
                     }
                  }

                  label119:
                  try {
                     break label179;
                  } catch (java.lang.Throwable var17) {
                     var10000 = var17;
                     break label119;
                  }
               }

               var var330: java.lang.Throwable;
               label108: {
                  var330 = var10000;
                  if (var318 != null) {
                     try {
                        if (!var318.clearThreadContext()) {
                           break label108;
                        }
                     } catch (java.lang.Throwable var14) {
                        var10000 = var14;
                        break label178;
                     }
                  }

                  try {
                     ThreadContextKt.restoreThreadContext(var5, var6);
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break label178;
                  }
               }

               try {
                  throw var330;
               } catch (java.lang.Throwable var12) {
                  var10000 = var12;
                  break label178;
               }
            }

            if (var318 != null) {
               try {
                  if (!var318.clearThreadContext()) {
                     break label1890;
                  }
               } catch (java.lang.Throwable var16) {
                  var10000 = var16;
                  break label178;
               }
            }

            label111:
            try {
               ThreadContextKt.restoreThreadContext(var5, var6);
               break label1890;
            } catch (java.lang.Throwable var15) {
               var10000 = var15;
               break label111;
            }
         }

         var var320: Any;
         label91:
         try {
            var320 = Result.Companion;
            var4.afterTask();
            var320 = Result.constructor-impl(Unit.INSTANCE);
         } catch (java.lang.Throwable var10) {
            var320 = Result.Companion;
            var320 = Result.constructor-impl(ResultKt.createFailure(var10));
            break label91;
         }

         this.handleFatalException$kotlinx_coroutines_core(var10000, Result.exceptionOrNull-impl(var320));
         return;
      }

      var var322: Any;
      label95:
      try {
         var322 = Result.Companion;
         var322 = this;
         var4.afterTask();
         var322 = Result.constructor-impl(Unit.INSTANCE);
      } catch (java.lang.Throwable var11) {
         var var333: Result.Companion = Result.Companion;
         var322 = Result.constructor-impl(ResultKt.createFailure(var11));
         break label95;
      }

      this.handleFatalException$kotlinx_coroutines_core(null, Result.exceptionOrNull-impl(var322));
   }

   internal abstract fun takeState(): Any? {
   }
}
