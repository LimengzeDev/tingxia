package kotlinx.coroutines.flow

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Ref

private class StartedLazily : SharingStarted {
   public override fun command(subscriptionCount: StateFlow<Int>): Flow<SharingCommand> {
      return FlowKt.flow((new Function2<FlowCollector<? super SharingCommand>, Continuation<? super Unit>, Object>(var1, null) {
         final StateFlow<Integer> $subscriptionCount;
         private Object L$0;
         int label;

         {
            super(2, var2);
            this.$subscriptionCount = var1;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$subscriptionCount, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(FlowCollector<? super SharingCommand> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
               if (this.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var var5: FlowCollector = this.L$0 as FlowCollector;
               var var4: Ref.BooleanRef = new Ref.BooleanRef();
               var1 = this.$subscriptionCount;
               var var7: FlowCollector = new FlowCollector(var4, var5) {
                  final FlowCollector<SharingCommand> $$this$flow;
                  final Ref.BooleanRef $started;

                  {
                     this.$started = var1;
                     this.$$this$flow = var2;
                  }

                  public final Object emit(int var1, Continuation<? super Unit> var2) {
                     label32: {
                        if (var2 is <unrepresentable>) {
                           var var4: <unrepresentable> = var2 as <unrepresentable>;
                           if ((var2.label and Integer.MIN_VALUE) != 0) {
                              var4.label += Integer.MIN_VALUE;
                              var2 = var4;
                              break label32;
                           }
                        }

                        var2 = new ContinuationImpl(this, var2) {
                           int label;
                           Object result;
                           final <unrepresentable><T> this$0;

                           {
                              super(var2);
                              this.this$0 = var1;
                           }

                           @Override
                           public final Object invokeSuspend(Object var1) {
                              this.result = var1;
                              this.label |= Integer.MIN_VALUE;
                              return this.this$0.emit(0, this);
                           }
                        };
                     }

                     var var5: Any = var2.result;
                     var var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (var2.label != 0) {
                        if (var2.label != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var5);
                     } else {
                        ResultKt.throwOnFailure(var5);
                        if (var1 <= 0 || this.$started.element) {
                           return Unit.INSTANCE;
                        }

                        this.$started.element = true;
                        var5 = this.$$this$flow;
                        var var6: SharingCommand = SharingCommand.START;
                        var2.label = 1;
                        if (((FlowCollector<SharingCommand>)var5).emit(var6, var2) === var8) {
                           return var8;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               };
               var var8: Continuation = this;
               this.label = 1;
               if (var1.collect(var7, var8) === var3) {
                  return var3;
               }
            }

            throw new KotlinNothingValueException();
         }
      }) as Function2<? super FlowCollector<? super SharingCommand>, ? super Continuation<? super Unit>, ? extends Object>);
   }

   public override fun toString(): String {
      return "SharingStarted.Lazily";
   }
}
