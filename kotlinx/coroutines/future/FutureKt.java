package kotlinx.coroutines.future

import java.util.concurrent.CancellationException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import java.util.concurrent.CompletionStage
import java.util.concurrent.ExecutionException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CompletableDeferredKt
import kotlinx.coroutines.CoroutineContextKt
import kotlinx.coroutines.CoroutineExceptionHandlerKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.ExceptionsKt
import kotlinx.coroutines.Job
import kotlinx.coroutines.JobKt

@JvmSynthetic
fun `$r8$lambda$cMgNW2d0OUgIe_VSg9ZnIbI9BYk`(var0: Function2, var1: Any, var2: java.lang.Throwable): Any {
   return asDeferred$lambda$4(var0, var1, var2);
}

@JvmSynthetic
fun `$r8$lambda$fyhs1ohzwEwbEqWUL9pjUeRyd8k`(var0: Job, var1: Any, var2: java.lang.Throwable): Unit {
   return setupCancellation$lambda$2(var0, var1, var2);
}

public fun <T> Deferred<T>.asCompletableFuture(): CompletableFuture<T> {
   var var1: CompletableFuture = new CompletableFuture();
   setupCancellation(var0, var1);
   var0.invokeOnCompletion(
      (
         new Function1<java.lang.Throwable, Unit>(var1, var0) {
            final CompletableFuture<T> $future;
            final Deferred<T> $this_asCompletableFuture;

            {
               super(1);
               this.$future = var1;
               this.$this_asCompletableFuture = var2;
            }

            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            public final void invoke(java.lang.Throwable var1) {
               try {
                  this.$future.complete(this.$this_asCompletableFuture.getCompleted());
               } catch (java.lang.Throwable var2) {
                  this.$future.completeExceptionally(var2);
                  return;
               }
            }
         }
      ) as Function1<? super java.lang.Throwable, Unit>
   );
   return var1;
}

public fun Job.asCompletableFuture(): CompletableFuture<Unit> {
   var var1: CompletableFuture = new CompletableFuture();
   setupCancellation(var0, var1);
   var0.invokeOnCompletion((new Function1<java.lang.Throwable, Unit>(var1) {
      final CompletableFuture<Unit> $future;

      {
         super(1);
         this.$future = var1;
      }

      public final void invoke(java.lang.Throwable var1) {
         if (var1 == null) {
            this.$future.complete(Unit.INSTANCE);
         } else {
            this.$future.completeExceptionally(var1);
         }
      }
   }) as Function1<? super java.lang.Throwable, Unit>);
   return var1;
}

public fun <T> CompletionStage<T>.asDeferred(): Deferred<T> {
   var var2: CompletableFuture = var0.toCompletableFuture();
   if (var2.isDone()) {
      try {
         var6 = CompletableDeferredKt.CompletableDeferred(var2.get());
      } catch (java.lang.Throwable var3) {
         var var8: ExecutionException;
         if (var3 is ExecutionException) {
            var8 = var3 as ExecutionException;
         } else {
            var8 = null;
         }

         var var7: java.lang.Throwable = var3;
         if (var8 != null) {
            var7 = var8.getCause();
            if (var7 == null) {
               var7 = var3;
            }
         }

         var var5: CompletableDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
         var5.completeExceptionally(var7);
         return var5;
      }

      return var6;
   } else {
      var var1: CompletableDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
      var0.handle(
         new FutureKt$$ExternalSyntheticLambda0(
            (
               new Function2<T, java.lang.Throwable, Object>(var1) {
                  final CompletableDeferred<T> $result;

                  {
                     super(2);
                     this.$result = var1;
                  }

                  // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  public final Object invoke(T var1, java.lang.Throwable var2) {
                     var var10000: java.lang.Throwable;
                     label209: {
                        var var3: Boolean;
                        if (var2 == null) {
                           try {
                              var3 = this.$result.complete(var1);
                           } catch (java.lang.Throwable var9) {
                              var10000 = var9;
                              break label209;
                           }
                        } else {
                           var var5: CompletableDeferred;
                           label51: {
                              try {
                                 var5 = this.$result;
                                 if (var2 is CompletionException) {
                                    var1 = var2 as CompletionException;
                                    break label51;
                                 }
                              } catch (java.lang.Throwable var10) {
                                 var10000 = var10;
                                 break label209;
                              }

                              var1 = null;
                           }

                           var var4: java.lang.Throwable = var2;
                           if (var1 != null) {
                              try {
                                 var4 = var1.getCause();
                              } catch (java.lang.Throwable var8) {
                                 var10000 = var8;
                                 break label209;
                              }

                              if (var4 == null) {
                                 var4 = var2;
                              }
                           }

                           try {
                              var3 = var5.completeExceptionally(var4);
                           } catch (java.lang.Throwable var7) {
                              var10000 = var7;
                              break label209;
                           }
                        }

                        label34:
                        try {
                           return var3;
                        } catch (java.lang.Throwable var6) {
                           var10000 = var6;
                           break label34;
                        }
                     }

                     CoroutineExceptionHandlerKt.handleCoroutineException(EmptyCoroutineContext.INSTANCE, var10000);
                     return Unit.INSTANCE;
                  }
               }
            ) as Function2
         )
      );
      JobKt.cancelFutureOnCompletion(var1, var2);
      return var1;
   }
}

fun `asDeferred$lambda$4`(var0: Function2, var1: Any, var2: java.lang.Throwable): Any {
   return var0.invoke(var1, var2);
}

public suspend fun <T> CompletionStage<T>.await(): T {
   var var4: CompletableFuture = var0.toCompletableFuture();
   if (var4.isDone()) {
      try {
         return var4.get();
      } catch (ExecutionException var6) {
         var var9: java.lang.Throwable = var6.getCause();
         var var8: java.lang.Throwable = var9;
         if (var9 == null) {
            var8 = var6;
         }

         throw var8;
      }
   } else {
      var var5: CancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
      var5.initCancellability();
      var var2: CancellableContinuation = var5;
      var var3: ContinuationHandler = new ContinuationHandler(var5);
      var0.handle(var3);
      var2.invokeOnCancellation((new Function1<java.lang.Throwable, Unit>(var4, var3) {
         final ContinuationHandler<T> $consumer;
         final CompletableFuture<T> $future;

         {
            super(1);
            this.$future = var1;
            this.$consumer = var2;
         }

         public final void invoke(java.lang.Throwable var1) {
            this.$future.cancel(false);
            this.$consumer.cont = null;
         }
      }) as Function1<? super java.lang.Throwable, Unit>);
      var var7: Any = var5.getResult();
      if (var7 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var7;
   }
}

public fun <T> CoroutineScope.future(context: CoroutineContext, start: CoroutineStart, block: (CoroutineScope, Continuation<T>) -> Any?): CompletableFuture<T> {
   if (var2.isLazy() xor true) {
      var1 = CoroutineContextKt.newCoroutineContext(var0, var1);
      var var5: CompletableFuture = new CompletableFuture();
      var var7: CompletableFutureCoroutine = new CompletableFutureCoroutine(var1, var5);
      var5.handle(var7);
      var7.start(var2, var7, var3);
      return var5;
   } else {
      var var4: StringBuilder = new StringBuilder();
      var4.append(var2);
      var4.append(" start is not supported");
      throw new IllegalArgumentException(var4.toString().toString());
   }
}

@JvmSynthetic
fun `future$default`(var0: CoroutineScope, var1: CoroutineContext, var2: CoroutineStart, var3: Function2, var4: Int, var5: Any): CompletableFuture {
   if ((var4 and 1) != 0) {
      var1 = EmptyCoroutineContext.INSTANCE;
   }

   if ((var4 and 2) != 0) {
      var2 = CoroutineStart.DEFAULT;
   }

   return future(var0, var1, var2, var3);
}

private fun Job.setupCancellation(future: CompletableFuture<*>) {
   var1.handle(new FutureKt$$ExternalSyntheticLambda1(var0));
}

fun `setupCancellation$lambda$2`(var0: Job, var1: Any, var2: java.lang.Throwable): Unit {
   var1 = null;
   var var3: CancellationException = null;
   if (var2 != null) {
      if (var2 is CancellationException) {
         var3 = var2 as CancellationException;
      }

      var1 = var3;
      if (var3 == null) {
         var1 = ExceptionsKt.CancellationException("CompletableFuture was completed exceptionally", var2);
      }
   }

   var0.cancel(var1);
   return Unit.INSTANCE;
}

