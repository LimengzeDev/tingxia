package io.objectbox.kotlin

import io.objectbox.BoxStore
import io.objectbox.query.Query
import io.objectbox.reactive.DataSubscription
import io.objectbox.reactive.SubscriptionBuilder
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.channels.ChannelsKt
import kotlinx.coroutines.channels.ProduceKt
import kotlinx.coroutines.channels.ProducerScope
import kotlinx.coroutines.channels.SendChannel
import kotlinx.coroutines.flow.Flow

public fun <T> BoxStore.flow(forClass: Class<T>): Flow<Class<T>> {
   var var2: SubscriptionBuilder = var0.subscribe(var1);
   return toFlow(var2);
}

public fun <T> Query<T>.flow(): Flow<MutableList<T>> {
   var var1: SubscriptionBuilder = var0.subscribe();
   return toFlow(var1);
}

public fun <T> SubscriptionBuilder<T>.toFlow(): Flow<T> {
   return kotlinx.coroutines.flow.FlowKt.callbackFlow((new Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object>(var0, null) {
      final SubscriptionBuilder<T> $this_toFlow;
      private Object L$0;
      int label;

      {
         super(2, var2);
         this.$this_toFlow = var1;
      }

      private static final void invokeSuspend$lambda$0(ProducerScope var0, Object var1) {
         ChannelsKt.trySendBlocking(var0 as SendChannel, var1);
      }

      public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
         var var3: Function2 = new <anonymous constructor>(this.$this_toFlow, var2);
         var3.L$0 = var1;
         return var3 as Continuation<Unit>;
      }

      public final Object invoke(ProducerScope<? super T> var1, Continuation<? super Unit> var2) {
         return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }

      public final Object invokeSuspend(Object var1) {
         var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         if (this.label != 0) {
            if (this.label != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ResultKt.throwOnFailure(var1);
         } else {
            ResultKt.throwOnFailure(var1);
            var1 = this.L$0 as ProducerScope;
            var var5: Function0 = (new Function0<Unit>(this.$this_toFlow.observer(new FlowKt$toFlow$1$$ExternalSyntheticLambda0(this.L$0 as ProducerScope))) {
               final DataSubscription $subscription;

               {
                  super(0);
                  this.$subscription = var1;
               }

               public final void invoke() {
                  this.$subscription.cancel();
               }
            }) as Function0;
            var var4: Continuation = this as Continuation;
            this.label = 1;
            if (ProduceKt.awaitClose(var1, var5, var4) === var3) {
               return var3;
            }
         }

         return Unit.INSTANCE;
      }
   }) as Function2);
}

