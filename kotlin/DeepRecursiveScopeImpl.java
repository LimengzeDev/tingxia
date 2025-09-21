package kotlin

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.TypeIntrinsics

private class DeepRecursiveScopeImpl<T, R>(block: (DeepRecursiveScope<Any, Any>, Any, Continuation<Any>) -> Any?, value: Any) : DeepRecursiveScope(),
   Continuation<R> {
   private Object result;

   private final var cont: Continuation<Any?>?
   public open val context: CoroutineContext
      public open get() {
         return EmptyCoroutineContext.INSTANCE;
      }

   private final var function: (DeepRecursiveScope<*, *>, Any?, Continuation<Any?>) -> Any?
   private final var result: Result<Any?>
   private final var value: Any?

   init {
      this.function = var1;
      this.value = var2;
      this.cont = this as Continuation<Object>;
      this.result = DeepRecursiveKt.access$getUNDEFINED_RESULT$p();
   }

   private fun crossFunctionCompletion(currentFunction: (DeepRecursiveScope<*, *>, Any?, Continuation<Any?>) -> Any?, cont: Continuation<Any?>): Continuation<
         Any?
      > {
      return new Continuation<Object>(EmptyCoroutineContext.INSTANCE, this, var1, var2) {
         final Continuation $cont$inlined;
         final CoroutineContext $context;
         final Function3 $currentFunction$inlined;
         final DeepRecursiveScopeImpl this$0;

         {
            this.$context = var1;
            this.this$0 = var2;
            this.$currentFunction$inlined = var3;
            this.$cont$inlined = var4;
         }

         @Override
         public CoroutineContext getContext() {
            return this.$context;
         }

         @Override
         public void resumeWith(Object var1) {
            DeepRecursiveScopeImpl.access$setFunction$p(this.this$0, this.$currentFunction$inlined);
            DeepRecursiveScopeImpl.access$setCont$p(this.this$0, this.$cont$inlined);
            DeepRecursiveScopeImpl.access$setResult$p(this.this$0, var1);
         }
      };
   }

   public override suspend fun callRecursive(value: Any): Any {
      this.cont = var2;
      this.value = var1;
      var1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var2);
      }

      return var1;
   }

   public override suspend fun <U, S> DeepRecursiveFunction<U, S>.callRecursive(value: U): S {
      var var4: Function3 = var1.getBlock$kotlin_stdlib();
      var var6: DeepRecursiveScopeImpl = this;
      var var5: Function3 = this.function;
      if (var4 != this.function) {
         var6.function = var4;
         var6.cont = var6.crossFunctionCompletion(var5, var3);
      } else {
         var6.cont = var3;
      }

      var6.value = var2;
      var var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      if (var7 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var3);
      }

      return var7;
   }

   public override fun resumeWith(result: Result<Any>) {
      this.cont = null;
      this.result = var1;
   }

   public fun runCallLoop(): Any {
      while (true) {
         var var2: Any = this.result;
         var var1: Continuation = this.cont;
         if (this.cont == null) {
            ResultKt.throwOnFailure(this.result);
            return (R)var2;
         }

         if (Result.equals-impl0(DeepRecursiveKt.access$getUNDEFINED_RESULT$p(), var2)) {
            var var9: Any;
            try {
               var2 = this.function;
               var9 = this.value;
               var9 = (TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 3) as Function3).invoke(this, var9, var1);
            } catch (java.lang.Throwable var4) {
               var9 = Result.Companion;
               var1.resumeWith(Result.constructor-impl(ResultKt.createFailure(var4)));
               continue;
            }

            if (var9 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               var2 = Result.Companion;
               var1.resumeWith(Result.constructor-impl(var9));
            }
         } else {
            this.result = DeepRecursiveKt.access$getUNDEFINED_RESULT$p();
            var1.resumeWith(var2);
         }
      }
   }
}
