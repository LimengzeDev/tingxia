package kotlinx.coroutines.flow

import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlinx.coroutines.flow.internal.SafeCollector

abstract class AbstractFlow<T> : Flow<T>, CancellableFlow<T> {
   public override suspend fun collect(collector: FlowCollector<Any>) {
      label45: {
         if (var2 is <unrepresentable>) {
            var var4: <unrepresentable> = var2 as <unrepresentable>;
            if ((var2.label and Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var2 = var4;
               break label45;
            }
         }

         var2 = new ContinuationImpl(this, var2) {
            Object L$0;
            int label;
            Object result;
            final AbstractFlow<T> this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.collect(null, this);
            }
         };
      }

      label39: {
         var var5: Any = var2.result;
         var var17: SafeCollector = (SafeCollector)IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var13: java.lang.Throwable;
         if (var2.label != 0) {
            if (var2.label != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var1 = var2.L$0 as SafeCollector;

            label32:
            try {
               ResultKt.throwOnFailure(var5);
               break label39;
            } catch (java.lang.Throwable var6) {
               var17 = var2.L$0 as SafeCollector;
               var13 = var6;
               break label32;
            }
         } else {
            label49: {
               ResultKt.throwOnFailure(var5);
               var1 = new SafeCollector<>(var1, var2.getContext());

               try {
                  var5 = var1;
                  var2.L$0 = var1;
                  var2.label = 1;
                  var16 = this.collectSafely((FlowCollector<? super T>)var5, var2);
               } catch (java.lang.Throwable var7) {
                  var13 = var7;
                  var17 = var1;
                  break label49;
               }

               if (var16 === var17) {
                  return var17;
               }
               break label39;
            }
         }

         var17.releaseIntercepted();
         throw var13;
      }

      var1.releaseIntercepted();
      return Unit.INSTANCE;
   }

   public abstract suspend fun collectSafely(collector: FlowCollector<Any>) {
   }
}
