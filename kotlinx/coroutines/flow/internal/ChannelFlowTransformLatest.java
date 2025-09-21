package kotlinx.coroutines.flow.internal

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Ref
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector

internal class ChannelFlowTransformLatest<T, R>(transform: (FlowCollector<Any>, Any, Continuation<Unit>) -> Any?,
   flow: Flow<Any>,
   context: CoroutineContext,
   capacity: Int,
   onBufferOverflow: BufferOverflow
) : ChannelFlowOperator(var2, var3, var4, var5) {
   private final val transform: (FlowCollector<Any>, Any, Continuation<Unit>) -> Any?

   init {
      this.transform = var1;
   }

   protected override fun create(context: CoroutineContext, capacity: Int, onBufferOverflow: BufferOverflow): ChannelFlow<Any> {
      return (new ChannelFlowTransformLatest<>(this.transform, this.flow, var1, var2, var3)) as ChannelFlow<R>;
   }

   protected override suspend fun flowCollect(collector: FlowCollector<Any>) {
      if (DebugKt.getASSERTIONS_ENABLED() && var1 !is SendingCollector) {
         throw new AssertionError();
      } else {
         var var3: Any = CoroutineScopeKt.coroutineScope(
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, null) {
                  final FlowCollector<R> $collector;
                  private Object L$0;
                  int label;
                  final ChannelFlowTransformLatest<T, R> this$0;

                  {
                     super(2, var3);
                     this.this$0 = var1;
                     this.$collector = var2;
                  }

                  @Override
                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     var var3: Function2 = new <anonymous constructor>(this.this$0, this.$collector, var2);
                     var3.L$0 = var1;
                     return var3 as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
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
                        var var4: CoroutineScope = this.L$0 as CoroutineScope;
                        var var5: Ref.ObjectRef = new Ref.ObjectRef();
                        var1 = this.this$0.flow;
                        var var8: FlowCollector = new FlowCollector(var5, var4, this.this$0, this.$collector) {
                           final CoroutineScope $$this$coroutineScope;
                           final FlowCollector<R> $collector;
                           final Ref.ObjectRef<Job> $previousFlow;
                           final ChannelFlowTransformLatest<T, R> this$0;

                           {
                              this.$previousFlow = var1;
                              this.$$this$coroutineScope = var2;
                              this.this$0 = var3;
                              this.$collector = var4;
                           }

                           @Override
                           public final Object emit(T var1, Continuation<? super Unit> var2) {
                              label27: {
                                 if (var2 is <unrepresentable>) {
                                    var var4: <unrepresentable> = var2 as <unrepresentable>;
                                    if ((var2.label and Integer.MIN_VALUE) != 0) {
                                       var4.label += Integer.MIN_VALUE;
                                       var2 = var4;
                                       break label27;
                                    }
                                 }

                                 var2 = new ContinuationImpl(this, var2) {
                                    Object L$0;
                                    Object L$1;
                                    Object L$2;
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
                                       return this.this$0.emit(null, this);
                                    }
                                 };
                              }

                              var var9: Job = (Job)var2.result;
                              var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              var var8: <unrepresentable>;
                              if (var2.label != 0) {
                                 if (var2.label != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 var1 = var2.L$2 as Job;
                                 var1 = (Job)var2.L$1;
                                 var8 = var2.L$0 as <unrepresentable>;
                                 ResultKt.throwOnFailure(var9);
                              } else {
                                 ResultKt.throwOnFailure(var9);
                                 var9 = this.$previousFlow.element;
                                 if (this.$previousFlow.element != null) {
                                    var9.cancel(new ChildCancelledException());
                                    var2.L$0 = this;
                                    var2.L$1 = var1;
                                    var2.L$2 = var9;
                                    var2.label = 1;
                                    if (var9.join(var2) === var5) {
                                       return var5;
                                    }
                                 }

                                 var8 = this;
                              }

                              var8.$previousFlow.element = BuildersKt.launch$default(
                                 var8.$$this$coroutineScope,
                                 null,
                                 CoroutineStart.UNDISPATCHED,
                                 (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var8.this$0, var8.$collector, (T)var1, null) {
                                    final FlowCollector<R> $collector;
                                    final T $value;
                                    int label;
                                    final ChannelFlowTransformLatest<T, R> this$0;

                                    {
                                       super(2, var4);
                                       this.this$0 = var1;
                                       this.$collector = var2;
                                       this.$value = (T)var3;
                                    }

                                    @Override
                                    public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                       return new <anonymous constructor>(this.this$0, this.$collector, this.$value, var2);
                                    }

                                    public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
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
                                          var var5: Function3 = ChannelFlowTransformLatest.access$getTransform$p(this.this$0);
                                          var var4: FlowCollector = this.$collector;
                                          var1 = this.$value;
                                          this.label = 1;
                                          if (var5.invoke(var4, var1, this) === var3) {
                                             return var3;
                                          }
                                       }

                                       return Unit.INSTANCE;
                                    }
                                 }) as Function2,
                                 1,
                                 null
                              );
                              return Unit.INSTANCE;
                           }
                        };
                        var var7: Continuation = this;
                        this.label = 1;
                        if (var1.collect(var8, var7) === var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }
            ) as Function2<? super CoroutineScope, ? super Continuation<? super R>, ? extends Object>,
            var2
         );
         return if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var3 else Unit.INSTANCE;
      }
   }
}
