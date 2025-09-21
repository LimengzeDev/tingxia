package kotlinx.coroutines.intrinsics

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.TypeIntrinsics
import kotlinx.coroutines.CompletedExceptionally
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.JobSupportKt
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.internal.ScopeCoroutine
import kotlinx.coroutines.internal.StackTraceRecoveryKt
import kotlinx.coroutines.internal.ThreadContextKt

internal fun <T> ((Continuation<T>) -> Any?).startCoroutineUndispatched(completion: Continuation<T>) {
   label128: {
      var var2: Continuation = DebugProbesKt.probeCoroutineCreated(var1);

      label129: {
         var var10000: java.lang.Throwable;
         label41: {
            var var3: Any;
            try {
               var24 = var1.getContext();
               var3 = ThreadContextKt.updateThreadContext(var24, null);
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label41;
            }

            try {
               var22 = (TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 1) as Function1).invoke(var2);
            } catch (java.lang.Throwable var6) {
               try {
                  ThreadContextKt.restoreThreadContext(var24, var3);
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break label41;
               }
            }

            label29:
            try {
               ThreadContextKt.restoreThreadContext(var24, var3);
               break label129;
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label29;
            }
         }

         var var23: Result.Companion = Result.Companion;
         var2.resumeWith(Result.constructor-impl(ResultKt.createFailure(var10000)));
         return;
      }

      if (var22 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         var var26: Result.Companion = Result.Companion;
         var2.resumeWith(Result.constructor-impl(var22));
      }
   }
}

internal fun <R, T> ((R, Continuation<T>) -> Any?).startCoroutineUndispatched(receiver: R, completion: Continuation<T>) {
   label128: {
      var var3: Continuation = DebugProbesKt.probeCoroutineCreated(var2);

      label129: {
         var var10000: java.lang.Throwable;
         label41: {
            var var4: CoroutineContext;
            try {
               var4 = var2.getContext();
               var27 = ThreadContextKt.updateThreadContext(var4, null);
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label41;
            }

            try {
               var23 = (TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 2) as Function2).invoke(var1, var3);
            } catch (java.lang.Throwable var7) {
               try {
                  ThreadContextKt.restoreThreadContext(var4, var27);
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label41;
               }
            }

            label29:
            try {
               ThreadContextKt.restoreThreadContext(var4, var27);
               break label129;
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break label29;
            }
         }

         var var24: Result.Companion = Result.Companion;
         var3.resumeWith(Result.constructor-impl(ResultKt.createFailure(var10000)));
         return;
      }

      if (var23 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         var1 = Result.Companion;
         var3.resumeWith(Result.constructor-impl(var23));
      }
   }
}

internal fun <T> ((Continuation<T>) -> Any?).startCoroutineUnintercepted(completion: Continuation<T>) {
   var1 = DebugProbesKt.probeCoroutineCreated(var1);

   var var2: Any;
   try {
      var2 = (TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 1) as Function1).invoke(var1);
   } catch (java.lang.Throwable var3) {
      var var5: Result.Companion = Result.Companion;
      var1.resumeWith(Result.constructor-impl(ResultKt.createFailure(var3)));
      return;
   }

   if (var2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
      var var6: Result.Companion = Result.Companion;
      var1.resumeWith(Result.constructor-impl(var2));
   }
}

private inline fun <T> startDirect(completion: Continuation<T>, block: (Continuation<T>) -> Any?) {
   var0 = DebugProbesKt.probeCoroutineCreated(var0);

   var var2: Any;
   try {
      var2 = var1.invoke(var0);
   } catch (java.lang.Throwable var3) {
      var var6: Result.Companion = Result.Companion;
      var0.resumeWith(Result.constructor-impl(ResultKt.createFailure(var3)));
      return;
   }

   if (var2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
      var var7: Result.Companion = Result.Companion;
      var0.resumeWith(Result.constructor-impl(var2));
   }
}

internal fun <T, R> ScopeCoroutine<T>.startUndispatchedOrReturn(receiver: R, block: (R, Continuation<T>) -> Any?): Any? {
   label30:
   try {
      var1 = (TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 2) as Function2).invoke(var1, var0);
   } catch (java.lang.Throwable var3) {
      var1 = new CompletedExceptionally(var3, false, 2, null);
      break label30;
   }

   var var5: Any;
   if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
      var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   } else {
      var1 = var0.makeCompletingOnce$kotlinx_coroutines_core(var1);
      if (var1 === JobSupportKt.COMPLETING_WAITING_CHILDREN) {
         var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      } else {
         if (var1 is CompletedExceptionally) {
            var var9: CompletedExceptionally = var1 as CompletedExceptionally;
            var var11: java.lang.Throwable = (var1 as CompletedExceptionally).cause;
            var1 = (var1 as CompletedExceptionally).cause;
            var var12: Continuation = var0.uCont;
            var5 = var9.cause;
            if (DebugKt.getRECOVER_STACK_TRACES()) {
               if (var12 !is CoroutineStackFrame) {
                  var5 = var1;
               } else {
                  var5 = StackTraceRecoveryKt.access$recoverFromStackFrame(var1, var12 as CoroutineStackFrame);
               }
            }

            throw var5;
         }

         var5 = JobSupportKt.unboxState(var1);
      }
   }

   return var5;
}

internal fun <T, R> ScopeCoroutine<T>.startUndispatchedOrReturnIgnoreTimeout(receiver: R, block: (R, Continuation<T>) -> Any?): Any? {
   var var3: Boolean = false;

   label55:
   try {
      var1 = (TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 2) as Function2).invoke(var1, var0);
   } catch (java.lang.Throwable var5) {
      var1 = new CompletedExceptionally(var5, false, 2, null);
      break label55;
   }

   var var7: Any;
   if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
      var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   } else {
      var var13: CompletedExceptionally = (CompletedExceptionally)var0.makeCompletingOnce$kotlinx_coroutines_core(var1);
      if (var13 === JobSupportKt.COMPLETING_WAITING_CHILDREN) {
         var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      } else {
         if (var13 !is CompletedExceptionally) {
            var13 = JobSupportKt.unboxState(var13);
         } else {
            var13 = var13;
            if (var13.cause !is TimeoutCancellationException || (var13.cause as TimeoutCancellationException).coroutine != var0) {
               var3 = true;
            }

            if (var3) {
               var1 = var13.cause;
               var var17: Continuation = var0.uCont;
               var7 = var13.cause;
               if (DebugKt.getRECOVER_STACK_TRACES()) {
                  if (var17 !is CoroutineStackFrame) {
                     var7 = var1;
                  } else {
                     var7 = StackTraceRecoveryKt.access$recoverFromStackFrame(var1, var17 as CoroutineStackFrame);
                  }
               }

               throw var7;
            }

            var13 = var1;
            if (var1 is CompletedExceptionally) {
               var var11: java.lang.Throwable = (var1 as CompletedExceptionally).cause;
               var var16: Continuation = var0.uCont;
               var7 = (var1 as CompletedExceptionally).cause;
               if (DebugKt.getRECOVER_STACK_TRACES()) {
                  if (var16 !is CoroutineStackFrame) {
                     var7 = var11;
                  } else {
                     var7 = StackTraceRecoveryKt.access$recoverFromStackFrame(var11, var16 as CoroutineStackFrame);
                  }
               }

               throw var7;
            }
         }

         var7 = var13;
      }
   }

   return var7;
}

private inline fun <T> ScopeCoroutine<T>.undispatchedResult(shouldThrow: (Throwable) -> Boolean, startBlock: () -> Any?): Any? {
   label44:
   try {
      var11 = var2.invoke();
   } catch (java.lang.Throwable var4) {
      var11 = new CompletedExceptionally(var4, false, 2, null);
      break label44;
   }

   if (var11 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
      return IntrinsicsKt.getCOROUTINE_SUSPENDED();
   } else {
      var var3: CompletedExceptionally = (CompletedExceptionally)var0.makeCompletingOnce$kotlinx_coroutines_core(var11);
      if (var3 === JobSupportKt.COMPLETING_WAITING_CHILDREN) {
         return IntrinsicsKt.getCOROUTINE_SUSPENDED();
      } else {
         var var8: Any;
         if (var3 is CompletedExceptionally) {
            var3 = var3;
            if (var1.invoke(var3.cause) as java.lang.Boolean) {
               var8 = var3.cause;
               var var13: Continuation = var0.uCont;
               var var7: java.lang.Throwable = var3.cause;
               if (DebugKt.getRECOVER_STACK_TRACES()) {
                  if (var13 !is CoroutineStackFrame) {
                     var7 = (java.lang.Throwable)var8;
                  } else {
                     var7 = StackTraceRecoveryKt.access$recoverFromStackFrame((java.lang.Throwable)var8, var13 as CoroutineStackFrame);
                  }
               }

               throw var7;
            }

            var8 = var11;
            if (var11 is CompletedExceptionally) {
               var8 = (var11 as CompletedExceptionally).cause;
               var var12: Continuation = var0.uCont;
               var var6: java.lang.Throwable = (var11 as CompletedExceptionally).cause;
               if (DebugKt.getRECOVER_STACK_TRACES()) {
                  if (var12 !is CoroutineStackFrame) {
                     var6 = (java.lang.Throwable)var8;
                  } else {
                     var6 = StackTraceRecoveryKt.access$recoverFromStackFrame((java.lang.Throwable)var8, var12 as CoroutineStackFrame);
                  }
               }

               throw var6;
            }
         } else {
            var8 = JobSupportKt.unboxState(var3);
         }

         return var8;
      }
   }
}

