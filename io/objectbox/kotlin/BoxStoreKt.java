package io.objectbox.kotlin

import io.objectbox.Box
import io.objectbox.BoxStore
import io.objectbox.TxCallback
import java.util.concurrent.Callable
import kotlin.Result.Companion
import kotlin.coroutines.Continuation
import kotlin.coroutines.SafeContinuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.KClass

public suspend fun <V : Any> BoxStore.awaitCallInTx(callable: Callable<V?>): V? {
   var var3: SafeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(var2));
   var0.callInTxAsync(var1, new TxCallback(var3 as Continuation) {
      final Continuation<V> $continuation;

      {
         this.$continuation = var1;
      }

      public final void txFinished(V var1, java.lang.Throwable var2) {
         if (var2 != null) {
            var1 = Result.Companion;
            this.$continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(var2)));
         } else {
            var var6: Companion = Result.Companion;
            this.$continuation.resumeWith(Result.constructor-impl(var1));
         }
      }
   });
   var var4: Any = var3.getOrThrow();
   if (var4 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
      DebugProbesKt.probeCoroutineSuspended(var2);
   }

   return var4;
}

@JvmSynthetic
public inline fun <reified T> BoxStore.boxFor(): Box<T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   var var1: Box = var0.boxFor(Object::class.java);
   return var1;
}

public inline fun <T : Any> BoxStore.boxFor(clazz: KClass<T>): Box<T> {
   var var2: Box = var0.boxFor(JvmClassMappingKt.getJavaClass(var1));
   return var2;
}

