package kotlinx.coroutines.flow

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.flow.internal.SafeCollector

internal class SubscribedFlowCollector<T>(collector: FlowCollector<Any>, action: (FlowCollector<Any>, Continuation<Unit>) -> Any?) : FlowCollector<T> {
   private final val action: (FlowCollector<Any>, Continuation<Unit>) -> Any?
   private final val collector: FlowCollector<Any>

   init {
      this.collector = var1;
      this.action = var2;
   }

   public override suspend fun emit(value: Any) {
      return this.collector.emit((T)var1, var2);
   }

   public suspend fun onSubscription() {
      label84: {
         if (var1 is <unrepresentable>) {
            var var3: <unrepresentable> = var1 as <unrepresentable>;
            if ((var1.label and Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var1 = var3;
               break label84;
            }
         }

         var1 = new ContinuationImpl(this, var1) {
            Object L$0;
            Object L$1;
            int label;
            Object result;
            final SubscribedFlowCollector<T> this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.onSubscription(this);
            }
         };
      }

      var var52: SafeCollector;
      var var10000: java.lang.Throwable;
      label365: {
         var var7: Any = var1.result;
         var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var4: SafeCollector;
         var var53: SubscribedFlowCollector;
         if (var1.label != 0) {
            if (var1.label != 1) {
               if (var1.label != 2) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var7);
               return Unit.INSTANCE;
            }

            var4 = var1.L$1 as SafeCollector;
            var var5: SubscribedFlowCollector = var1.L$0 as SubscribedFlowCollector;
            var52 = var4;

            try {
               ResultKt.throwOnFailure(var7);
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label365;
            }

            var53 = var5;
         } else {
            ResultKt.throwOnFailure(var7);
            var4 = new SafeCollector<>(this.collector, var1.getContext());
            var52 = var4;

            var var56: Function2;
            try {
               var56 = this.action;
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label365;
            }

            var52 = var4;

            try {
               var1.L$0 = this;
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label365;
            }

            var52 = var4;

            try {
               var1.L$1 = var4;
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label365;
            }

            var52 = var4;

            try {
               var1.label = 1;
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label365;
            }

            var52 = var4;

            try {
               var57 = var56.invoke(var4, var1);
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label365;
            }

            if (var57 === var6) {
               return var6;
            }

            var53 = this;
         }

         var4.releaseIntercepted();
         if (var53.collector !is SubscribedFlowCollector) {
            return Unit.INSTANCE;
         }

         var var55: SubscribedFlowCollector = var53.collector as SubscribedFlowCollector;
         var1.L$0 = null;
         var1.L$1 = null;
         var1.label = 2;
         if (var55.onSubscription(var1) === var6) {
            return var6;
         }

         return Unit.INSTANCE;
      }

      var52.releaseIntercepted();
      throw var10000;
   }
}
