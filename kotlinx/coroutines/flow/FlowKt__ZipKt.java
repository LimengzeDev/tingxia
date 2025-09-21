package kotlinx.coroutines.flow

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.functions.Function5
import kotlin.jvm.functions.Function6
import kotlin.jvm.functions.Function7
import kotlin.jvm.internal.InlineMarker
import kotlinx.coroutines.flow.internal.CombineKt

@JvmSynthetic
// $VF: Class flags could not be determined
internal class FlowKt__ZipKt {
   @JvmStatic
   public fun <T1, T2, R> combine(flow: Flow<T1>, flow2: Flow<T2>, transform: (T1, T2, Continuation<R>) -> Any?): Flow<R> {
      return FlowKt.flowCombine(var0, var1, var2);
   }

   @JvmStatic
   public fun <T1, T2, T3, R> combine(flow: Flow<T1>, flow2: Flow<T2>, flow3: Flow<T3>, transform: (T1, T2, T3, Continuation<R>) -> Any?): Flow<R> {
      return new Flow<R>(new Flow[]{var0, var1, var2}, var3) {
         final Flow[] $flows$inlined;
         final Function4 $transform$inlined$1;

         {
            this.$flows$inlined = var1;
            this.$transform$inlined$1 = var2;
         }

         @Override
         public Object collect(FlowCollector var1, Continuation var2) {
            var var3: Any = CombineKt.combineInternal(
               var1,
               this.$flows$inlined,
               FlowKt__ZipKt.access$nullArrayFactory(),
               (new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this.$transform$inlined$1) {
                  final Function4 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(3, var1);
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  @Override
                  public final Object invokeSuspend(Object var1) {
                     var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var3: FlowCollector;
                     if (this.label != 0) {
                        if (this.label != 1) {
                           if (this.label != 2) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           ResultKt.throwOnFailure(var1);
                           return Unit.INSTANCE;
                        }

                        var3 = this.L$0 as FlowCollector;
                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var3 = this.L$0 as FlowCollector;
                        var var6: Array<Any> = this.L$1 as Object[];
                        var1 = this;
                        var var4: Function4 = this.$transform$inlined;
                        var1 = var6[0];
                        var var7: Any = var6[1];
                        var6 = (Object[])var6[2];
                        this.L$0 = var3;
                        this.label = 1;
                        InlineMarker.mark(6);
                        var var10: Any = var4.invoke(var1, var7, var6, this);
                        InlineMarker.mark(7);
                        var1 = var10;
                        if (var10 === var5) {
                           return var5;
                        }
                     }

                     var var11: Continuation = this;
                     this.L$0 = null;
                     this.label = 2;
                     return if (var3.emit(var1, var11) === var5) var5 else Unit.INSTANCE;
                  }
               }) as Function3,
               var2
            );
            return if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var3 else Unit.INSTANCE;
         }
      };
   }

   @JvmStatic
   public fun <T1, T2, T3, T4, R> combine(
      flow: Flow<T1>,
      flow2: Flow<T2>,
      flow3: Flow<T3>,
      flow4: Flow<T4>,
      transform: (T1, T2, T3, T4, Continuation<R>) -> Any?
   ): Flow<R> {
      return new Flow<R>(new Flow[]{var0, var1, var2, var3}, var4) {
         final Flow[] $flows$inlined;
         final Function5 $transform$inlined$1;

         {
            this.$flows$inlined = var1;
            this.$transform$inlined$1 = var2;
         }

         @Override
         public Object collect(FlowCollector var1, Continuation var2) {
            var var3: Any = CombineKt.combineInternal(
               var1,
               this.$flows$inlined,
               FlowKt__ZipKt.access$nullArrayFactory(),
               (new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this.$transform$inlined$1) {
                  final Function5 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(3, var1);
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  @Override
                  public final Object invokeSuspend(Object var1) {
                     var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var3: FlowCollector;
                     if (this.label != 0) {
                        if (this.label != 1) {
                           if (this.label != 2) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           ResultKt.throwOnFailure(var1);
                           return Unit.INSTANCE;
                        }

                        var3 = this.L$0 as FlowCollector;
                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var3 = this.L$0 as FlowCollector;
                        var var8: Array<Any> = this.L$1 as Object[];
                        var1 = this;
                        var var10: Function5 = this.$transform$inlined;
                        var var4: Any = var8[0];
                        var var6: Any = var8[1];
                        var var7: Any = var8[2];
                        var8 = (Object[])var8[3];
                        this.L$0 = var3;
                        this.label = 1;
                        InlineMarker.mark(6);
                        var4 = var10.invoke(var4, var6, var7, var8, this);
                        InlineMarker.mark(7);
                        var1 = (Continuation)var4;
                        if (var4 === var5) {
                           return var5;
                        }
                     }

                     var var12: Continuation = this;
                     this.L$0 = null;
                     this.label = 2;
                     return if (var3.emit(var1, var12) === var5) var5 else Unit.INSTANCE;
                  }
               }) as Function3,
               var2
            );
            return if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var3 else Unit.INSTANCE;
         }
      };
   }

   @JvmStatic
   public fun <T1, T2, T3, T4, T5, R> combine(
      flow: Flow<T1>,
      flow2: Flow<T2>,
      flow3: Flow<T3>,
      flow4: Flow<T4>,
      flow5: Flow<T5>,
      transform: (T1, T2, T3, T4, T5, Continuation<R>) -> Any?
   ): Flow<R> {
      return new Flow<R>(new Flow[]{var0, var1, var2, var3, var4}, var5) {
         final Flow[] $flows$inlined;
         final Function6 $transform$inlined$1;

         {
            this.$flows$inlined = var1;
            this.$transform$inlined$1 = var2;
         }

         @Override
         public Object collect(FlowCollector var1, Continuation var2) {
            var var3: Any = CombineKt.combineInternal(
               var1,
               this.$flows$inlined,
               FlowKt__ZipKt.access$nullArrayFactory(),
               (new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this.$transform$inlined$1) {
                  final Function6 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(3, var1);
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  @Override
                  public final Object invokeSuspend(Object var1) {
                     var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var3: FlowCollector;
                     if (this.label != 0) {
                        if (this.label != 1) {
                           if (this.label != 2) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           ResultKt.throwOnFailure(var1);
                           return Unit.INSTANCE;
                        }

                        var3 = this.L$0 as FlowCollector;
                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var3 = this.L$0 as FlowCollector;
                        var var6: Array<Any> = this.L$1 as Object[];
                        var1 = this;
                        var var4: Function6 = this.$transform$inlined;
                        var1 = var6[0];
                        var var8: Any = var6[1];
                        var var9: Any = var6[2];
                        var var7: Any = var6[3];
                        var6 = (Object[])var6[4];
                        this.L$0 = var3;
                        this.label = 1;
                        InlineMarker.mark(6);
                        var var12: Any = var4.invoke(var1, var8, var9, var7, var6, this);
                        InlineMarker.mark(7);
                        var1 = var12;
                        if (var12 === var5) {
                           return var5;
                        }
                     }

                     var var13: Continuation = this;
                     this.L$0 = null;
                     this.label = 2;
                     return if (var3.emit(var1, var13) === var5) var5 else Unit.INSTANCE;
                  }
               }) as Function3,
               var2
            );
            return if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var3 else Unit.INSTANCE;
         }
      };
   }

   @JvmStatic
   public fun <T1, T2, R> combineTransform(flow: Flow<T1>, flow2: Flow<T2>, transform: (FlowCollector<R>, T1, T2, Continuation<Unit>) -> Any?): Flow<R> {
      return FlowKt.flow((new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1}, null, var2) {
         final Flow[] $flows;
         final Function4 $transform$inlined;
         private Object L$0;
         int label;

         {
            super(2, var2);
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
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
               var var7: FlowCollector = this.L$0 as FlowCollector;
               var var5: Array<Flow> = this.$flows;
               var var4: Function0 = FlowKt__ZipKt.access$nullArrayFactory();
               var var6: Function3 = (new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this.$transform$inlined) {
                  final Function4 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(3, var1);
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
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
                        var1 = this.L$0 as FlowCollector;
                        var var5: Array<Any> = this.L$1 as Object[];
                        var var4: Continuation = this;
                        var var6: Function4 = this.$transform$inlined;
                        var4 = (Continuation)var5[0];
                        var5 = (Object[])var5[1];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var6.invoke(var1, var4, var5, this);
                        InlineMarker.mark(7);
                        if (var1 === var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }) as Function3;
               var1 = this;
               this.label = 1;
               if (CombineKt.combineInternal(var7, var5, var4, var6, var1) === var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <T1, T2, T3, R> combineTransform(
      flow: Flow<T1>,
      flow2: Flow<T2>,
      flow3: Flow<T3>,
      transform: (FlowCollector<R>, T1, T2, T3, Continuation<Unit>) -> Any?
   ): Flow<R> {
      return FlowKt.flow((new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1, var2}, null, var3) {
         final Flow[] $flows;
         final Function5 $transform$inlined;
         private Object L$0;
         int label;

         {
            super(2, var2);
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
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
               var var7: FlowCollector = this.L$0 as FlowCollector;
               var1 = this.$flows;
               var var5: Function0 = FlowKt__ZipKt.access$nullArrayFactory();
               var var4: Function3 = (new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this.$transform$inlined) {
                  final Function5 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(3, var1);
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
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
                        var1 = this.L$0 as FlowCollector;
                        var var6: Array<Any> = this.L$1 as Object[];
                        var var4: Continuation = this;
                        var var7: Function5 = this.$transform$inlined;
                        var var5: Any = var6[0];
                        var4 = (Continuation)var6[1];
                        var6 = (Object[])var6[2];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var7.invoke(var1, var5, var4, var6, this);
                        InlineMarker.mark(7);
                        if (var1 === var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }) as Function3;
               var var6: Continuation = this;
               this.label = 1;
               if (CombineKt.combineInternal(var7, var1, var5, var4, var6) === var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <T1, T2, T3, T4, R> combineTransform(
      flow: Flow<T1>,
      flow2: Flow<T2>,
      flow3: Flow<T3>,
      flow4: Flow<T4>,
      transform: (FlowCollector<R>, T1, T2, T3, T4, Continuation<Unit>) -> Any?
   ): Flow<R> {
      return FlowKt.flow((new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1, var2, var3}, null, var4) {
         final Flow[] $flows;
         final Function6 $transform$inlined;
         private Object L$0;
         int label;

         {
            super(2, var2);
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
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
               var var4: FlowCollector = this.L$0 as FlowCollector;
               var var5: Array<Flow> = this.$flows;
               var var6: Function0 = FlowKt__ZipKt.access$nullArrayFactory();
               var var7: Function3 = (new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this.$transform$inlined) {
                  final Function6 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(3, var1);
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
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
                        var1 = this.L$0 as FlowCollector;
                        var var5: Array<Any> = this.L$1 as Object[];
                        var var4: Continuation = this;
                        var var8: Function6 = this.$transform$inlined;
                        var var7: Any = var5[0];
                        var var6: Any = var5[1];
                        var4 = (Continuation)var5[2];
                        var5 = (Object[])var5[3];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var8.invoke(var1, var7, var6, var4, var5, this);
                        InlineMarker.mark(7);
                        if (var1 === var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }) as Function3;
               var1 = this;
               this.label = 1;
               if (CombineKt.combineInternal(var4, var5, var6, var7, var1) === var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <T1, T2, T3, T4, T5, R> combineTransform(
      flow: Flow<T1>,
      flow2: Flow<T2>,
      flow3: Flow<T3>,
      flow4: Flow<T4>,
      flow5: Flow<T5>,
      transform: (FlowCollector<R>, T1, T2, T3, T4, T5, Continuation<Unit>) -> Any?
   ): Flow<R> {
      return FlowKt.flow((new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1, var2, var3, var4}, null, var5) {
         final Flow[] $flows;
         final Function7 $transform$inlined;
         private Object L$0;
         int label;

         {
            super(2, var2);
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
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
               var var4: FlowCollector = this.L$0 as FlowCollector;
               var var5: Array<Flow> = this.$flows;
               var1 = FlowKt__ZipKt.access$nullArrayFactory();
               var var7: Function3 = (new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this.$transform$inlined) {
                  final Function7 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(3, var1);
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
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
                        var1 = this.L$0 as FlowCollector;
                        var var5: Array<Any> = this.L$1 as Object[];
                        var var4: Continuation = this;
                        var var9: Function7 = this.$transform$inlined;
                        var var8: Any = var5[0];
                        var4 = (Continuation)var5[1];
                        var var7: Any = var5[2];
                        var var6: Any = var5[3];
                        var5 = (Object[])var5[4];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var9.invoke(var1, var8, var4, var7, var6, var5, this);
                        InlineMarker.mark(7);
                        if (var1 === var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }) as Function3;
               var var6: Continuation = this;
               this.label = 1;
               if (CombineKt.combineInternal(var4, var5, var1, var7, var6) === var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <T1, T2, R> Flow<T1>.combine(flow: Flow<T2>, transform: (T1, T2, Continuation<R>) -> Any?): Flow<R> {
      return new Flow<R>(var0, var1, var2) {
         final Flow $flow$inlined;
         final Flow $this_combine$inlined;
         final Function3 $transform$inlined;

         {
            this.$this_combine$inlined = var1;
            this.$flow$inlined = var2;
            this.$transform$inlined = var3;
         }

         @Override
         public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            var var7: Any = CombineKt.combineInternal(
               var1,
               new Flow[]{this.$this_combine$inlined, this.$flow$inlined},
               FlowKt__ZipKt.access$nullArrayFactory(),
               (new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(this.$transform$inlined, null) {
                  final Function3<T1, T2, Continuation<? super R>, Object> $transform;
                  private Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(3, var2);
                     this.$transform = var1;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(this.$transform, var3);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  @Override
                  public final Object invokeSuspend(Object var1) {
                     var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var3: FlowCollector;
                     if (this.label != 0) {
                        if (this.label != 1) {
                           if (this.label != 2) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           ResultKt.throwOnFailure(var1);
                           return Unit.INSTANCE;
                        }

                        var3 = this.L$0 as FlowCollector;
                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var3 = this.L$0 as FlowCollector;
                        var var6: Array<Any> = this.L$1 as Object[];
                        var1 = this.$transform;
                        var var4: Any = var6[0];
                        var6 = (Object[])var6[1];
                        this.L$0 = var3;
                        this.label = 1;
                        var4 = var1.invoke(var4, var6, this);
                        var1 = (Function3)var4;
                        if (var4 === var5) {
                           return var5;
                        }
                     }

                     var var9: Continuation = this;
                     this.L$0 = null;
                     this.label = 2;
                     return if (var3.emit(var1, var9) === var5) var5 else Unit.INSTANCE;
                  }
               }) as Function3,
               var2
            );
            return if (var7 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var7 else Unit.INSTANCE;
         }
      };
   }

   @JvmStatic
   public fun <T1, T2, R> Flow<T1>.combineTransform(flow: Flow<T2>, transform: (FlowCollector<R>, T1, T2, Continuation<Unit>) -> Any?): Flow<R> {
      return FlowKt.flow((new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1}, null, var2) {
         final Flow[] $flows;
         final Function4 $transform$inlined;
         private Object L$0;
         int label;

         {
            super(2, var2);
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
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
               var var7: FlowCollector = this.L$0 as FlowCollector;
               var var4: Array<Flow> = this.$flows;
               var var6: Function0 = FlowKt__ZipKt.access$nullArrayFactory();
               var1 = (new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this.$transform$inlined) {
                  final Function4 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(3, var1);
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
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
                        var1 = this.L$0 as FlowCollector;
                        var var5: Array<Any> = this.L$1 as Object[];
                        var var4: Continuation = this;
                        var var9: Function4 = this.$transform$inlined;
                        var var6: Any = var5[0];
                        var5 = (Object[])var5[1];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var9.invoke(var1, var6, var5, this);
                        InlineMarker.mark(7);
                        if (var1 === var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }) as Function3;
               var var5: Continuation = this;
               this.label = 1;
               if (CombineKt.combineInternal(var7, var4, var6, var1, var5) === var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   private fun <T> nullArrayFactory(): () -> Array<T>? {
      return <unrepresentable>.INSTANCE;
   }

   @JvmStatic
   public fun <T1, T2, R> Flow<T1>.zip(other: Flow<T2>, transform: (T1, T2, Continuation<R>) -> Any?): Flow<R> {
      return CombineKt.zipImpl(var0, var1, var2);
   }
}
