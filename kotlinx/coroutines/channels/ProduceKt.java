package kotlinx.coroutines.channels

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.CoroutineContextKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job

public suspend fun ProducerScope<*>.awaitClose(block: () -> Unit) {
   var var4: Any;
   label160: {
      if (var2 is <unrepresentable>) {
         var4 = var2 as <unrepresentable>;
         if (((var2 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            ((<unrepresentable>)var4).label += Integer.MIN_VALUE;
            break label160;
         }
      }

      var4 = new ContinuationImpl(var2) {
         Object L$0;
         Object L$1;
         int label;
         Object result;

         {
            super(var1);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            this.result = var1;
            this.label |= Integer.MIN_VALUE;
            return ProduceKt.awaitClose(null, null, this);
         }
      };
   }

   label154: {
      var var6: CancellableContinuationImpl = (CancellableContinuationImpl)((<unrepresentable>)var4).result;
      var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      var var252: Function0;
      var var10000: java.lang.Throwable;
      if (((<unrepresentable>)var4).label != 0) {
         if (((<unrepresentable>)var4).label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var249 = ((<unrepresentable>)var4).L$1 as Function0;
         var var251: ProducerScope = ((<unrepresentable>)var4).L$0 as ProducerScope;
         var252 = var249;

         label91:
         try {
            ResultKt.throwOnFailure(var6);
            break label154;
         } catch (java.lang.Throwable var9) {
            var10000 = var9;
            break label91;
         }
      } else {
         label164: {
            ResultKt.throwOnFailure(var6);
            var var253: Boolean;
            if (((Continuation)var4).getContext().get(Job.Key) === var0) {
               var253 = true;
            } else {
               var253 = false;
            }

            if (!var253) {
               throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
            }

            var252 = var1;

            try {
               ((<unrepresentable>)var4).L$0 = var0;
            } catch (java.lang.Throwable var23) {
               var10000 = var23;
               break label164;
            }

            var252 = var1;

            try {
               ((<unrepresentable>)var4).L$1 = var1;
            } catch (java.lang.Throwable var22) {
               var10000 = var22;
               break label164;
            }

            var252 = var1;

            try {
               ((<unrepresentable>)var4).label = 1;
            } catch (java.lang.Throwable var21) {
               var10000 = var21;
               break label164;
            }

            var252 = var1;

            var var7: Continuation;
            try {
               var7 = var4 as Continuation;
            } catch (java.lang.Throwable var20) {
               var10000 = var20;
               break label164;
            }

            var252 = var1;

            try {
               var6 = new CancellableContinuationImpl;
            } catch (java.lang.Throwable var19) {
               var10000 = var19;
               break label164;
            }

            var252 = var1;

            try {
               var6./* $VF: Unable to resugar constructor */<init>(IntrinsicsKt.intercepted(var7), 1);
            } catch (java.lang.Throwable var18) {
               var10000 = var18;
               break label164;
            }

            var252 = var1;

            try {
               var6.initCancellability();
            } catch (java.lang.Throwable var17) {
               var10000 = var17;
               break label164;
            }

            var252 = var1;

            try {
               var7 = var6;
            } catch (java.lang.Throwable var16) {
               var10000 = var16;
               break label164;
            }

            var252 = var1;

            var var8: Function1;
            try {
               var8 = new Function1<java.lang.Throwable, Unit>() {
                  final CancellableContinuation<Unit> $cont;

                  {
                     super(1);
                     this.$cont = var1;
                  }

                  public final void invoke(java.lang.Throwable var1) {
                     var var2: Continuation = this.$cont;
                     var var3: Result.Companion = Result.Companion;
                     var2.resumeWith(Result.constructor-impl(Unit.INSTANCE));
                  }
               };
            } catch (java.lang.Throwable var15) {
               var10000 = var15;
               break label164;
            }

            var252 = var1;

            try {
               var8./* $VF: Unable to resugar constructor */<init>(var7);
            } catch (java.lang.Throwable var14) {
               var10000 = var14;
               break label164;
            }

            var252 = var1;

            try {
               var0.invokeOnClose(var8);
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label164;
            }

            var252 = var1;

            try {
               var6 = (CancellableContinuationImpl)var6.getResult();
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label164;
            }

            var252 = var1;

            label165: {
               try {
                  if (var6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                     break label165;
                  }
               } catch (java.lang.Throwable var11) {
                  var10000 = var11;
                  break label164;
               }

               var252 = var1;

               try {
                  DebugProbesKt.probeCoroutineSuspended(var4 as Continuation<?>);
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label164;
               }
            }

            var249 = var1;
            if (var6 === var5) {
               return var5;
            }
            break label154;
         }
      }

      var252.invoke();
      throw var10000;
   }

   var249.invoke();
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `awaitClose$default`(var0: ProducerScope, var1: Function0, var2: Continuation, var3: Int, var4: Any): Any {
   if ((var3 and 1) != 0) {
      var1 = <unrepresentable>.INSTANCE;
   }

   return awaitClose(var0, var1, var2);
}

public fun <E> CoroutineScope.produce(context: CoroutineContext, capacity: Int, block: (ProducerScope<E>, Continuation<Unit>) -> Any?): ReceiveChannel<E> {
   return produce(var0, var1, var2, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, null, var3);
}

public fun <E> CoroutineScope.produce(
   context: CoroutineContext,
   capacity: Int,
   start: CoroutineStart,
   onCompletion: ((Throwable?) -> Unit)?,
   block: (ProducerScope<E>, Continuation<Unit>) -> Any?
): ReceiveChannel<E> {
   return produce(var0, var1, var2, BufferOverflow.SUSPEND, var3, var4, var5);
}

internal fun <E> CoroutineScope.produce(
   context: CoroutineContext,
   capacity: Int,
   onBufferOverflow: BufferOverflow,
   start: CoroutineStart,
   onCompletion: ((Throwable?) -> Unit)?,
   block: (ProducerScope<E>, Continuation<Unit>) -> Any?
): ReceiveChannel<E> {
   var var7: ProducerCoroutine = new ProducerCoroutine(CoroutineContextKt.newCoroutineContext(var0, var1), ChannelKt.Channel$default(var2, var3, null, 4, null));
   if (var5 != null) {
      var7.invokeOnCompletion(var5);
   }

   var7.start(var4, var7, var6);
   return var7;
}

@JvmSynthetic
fun `produce$default`(var0: CoroutineScope, var1: CoroutineContext, var2: Int, var3: Function2, var4: Int, var5: Any): ReceiveChannel {
   if ((var4 and 1) != 0) {
      var1 = EmptyCoroutineContext.INSTANCE;
   }

   if ((var4 and 2) != 0) {
      var2 = 0;
   }

   return produce(var0, var1, var2, var3);
}

@JvmSynthetic
fun `produce$default`(var0: CoroutineScope, var1: CoroutineContext, var2: Int, var3: CoroutineStart, var4: Function1, var5: Function2, var6: Int, var7: Any): ReceiveChannel {
   if ((var6 and 1) != 0) {
      var1 = EmptyCoroutineContext.INSTANCE;
   }

   if ((var6 and 2) != 0) {
      var2 = 0;
   }

   if ((var6 and 4) != 0) {
      var3 = CoroutineStart.DEFAULT;
   }

   if ((var6 and 8) != 0) {
      var4 = null;
   }

   return produce(var0, var1, var2, var3, var4, var5);
}

@JvmSynthetic
fun `produce$default`(
   var0: CoroutineScope, var1: CoroutineContext, var2: Int, var3: BufferOverflow, var4: CoroutineStart, var5: Function1, var6: Function2, var7: Int, var8: Any
): ReceiveChannel {
   if ((var7 and 1) != 0) {
      var1 = EmptyCoroutineContext.INSTANCE;
   }

   if ((var7 and 2) != 0) {
      var2 = 0;
   }

   if ((var7 and 4) != 0) {
      var3 = BufferOverflow.SUSPEND;
   }

   if ((var7 and 8) != 0) {
      var4 = CoroutineStart.DEFAULT;
   }

   if ((var7 and 16) != 0) {
      var5 = null;
   }

   return produce(var0, var1, var2, var3, var4, var5, var6);
}

