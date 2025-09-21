package kotlinx.coroutines.flow.internal

import java.util.concurrent.atomic.AtomicInteger
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CompletableJob
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.JobKt
import kotlinx.coroutines.YieldKt
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ChannelKt
import kotlinx.coroutines.channels.ChannelResult
import kotlinx.coroutines.channels.ProduceKt
import kotlinx.coroutines.channels.ProducerScope
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.channels.SendChannel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.internal.ThreadContextKt

internal suspend fun <R, T> FlowCollector<R>.combineInternal(
   flows: Array<out Flow<T>>,
   arrayFactory: () -> Array<T?>?,
   transform: (FlowCollector<R>, Array<T>, Continuation<Unit>) -> Any?
) {
   var var5: Any = FlowCoroutineKt.flowScope(
      (
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var2, var3, var0, null) {
            final Function0<T[]> $arrayFactory;
            final Flow<T>[] $flows;
            final FlowCollector<R> $this_combineInternal;
            final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
            int I$0;
            int I$1;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
               super(2, var5);
               this.$flows = var1;
               this.$arrayFactory = var2;
               this.$transform = var3;
               this.$this_combineInternal = var4;
            }

            @Override
            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(this.$flows, this.$arrayFactory, this.$transform, this.$this_combineInternal, var2);
               var3.L$0 = var1;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            @Override
            public final Object invokeSuspend(Object var1) {
               var var12: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var4: Byte = 2;
               var var6: Int;
               var var9: ByteArray;
               var var20: Int;
               var var27: Int;
               var var47: Array<Any>;
               var var50: Channel;
               if (this.label != 0) {
                  if (this.label != 1) {
                     var var8: Array<Any>;
                     var var14: Channel;
                     var var45: <unrepresentable>;
                     if (this.label != 2) {
                        if (this.label != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var27 = this.I$1;
                        var20 = this.I$0;
                        var9 = this.L$2 as byte[];
                        var var7: Channel = this.L$1 as Channel;
                        var8 = this.L$0 as Object[];
                        ResultKt.throwOnFailure(var1);
                        var14 = var7;
                        var45 = this;
                        var4 = 2;
                     } else {
                        var27 = this.I$1;
                        var20 = this.I$0;
                        var9 = this.L$2 as byte[];
                        var var46: Channel = this.L$1 as Channel;
                        var8 = this.L$0 as Object[];
                        ResultKt.throwOnFailure(var1);
                        var14 = var46;
                        var45 = this;
                     }

                     var var5: Byte = (byte)(var27 + 1);
                     var var10: Continuation = var45;
                     var45.L$0 = var8;
                     var45.L$1 = var14;
                     var45.L$2 = var9;
                     var45.I$0 = var20;
                     var45.I$1 = var5;
                     var45.label = 1;
                     var10 = (Continuation)var14.receiveCatching-JP2dKIU(var10);
                     if (var10 === var12) {
                        return var12;
                     }

                     var47 = var8;
                     var50 = var14;
                     var1 = var45;
                     var20 = var5;
                     var var76: IndexedValue = ChannelResult.getOrNull-impl(var10) as IndexedValue;
                     if (var76 == null) {
                        return Unit.INSTANCE;
                     }

                     var6 = var76.getIndex();
                     var var77: Any = var8[var6];
                     var8[var6] = var76.getValue();
                     var27 = var20;
                     if (var77 === NullSurrogateKt.UNINITIALIZED) {
                        var27 = var20 - 1;
                     }
                  } else {
                     var20 = this.I$1;
                     var27 = this.I$0;
                     var9 = this.L$2 as byte[];
                     var50 = this.L$1 as Channel;
                     var47 = this.L$0 as Object[];
                     ResultKt.throwOnFailure(var1);
                     var var56: Any = (var1 as ChannelResult).unbox-impl();
                     var1 = this;
                     var var78: IndexedValue = ChannelResult.getOrNull-impl(var56) as IndexedValue;
                     if (var78 == null) {
                        return Unit.INSTANCE;
                     }

                     var6 = var78.getIndex();
                     var var79: Any = var47[var6];
                     var47[var6] = var78.getValue();
                     var27 = var27;
                     if (var79 === NullSurrogateKt.UNINITIALIZED) {
                        var27--;
                     }
                  }
               } else {
                  ResultKt.throwOnFailure(var1);
                  var var48: CoroutineScope = this.L$0 as CoroutineScope;
                  var var37: Int = this.$flows.length;
                  if (this.$flows.length == 0) {
                     return Unit.INSTANCE;
                  }

                  var var51: Array<Any> = new Object[var37];
                  ArraysKt.fill$default(var51, NullSurrogateKt.UNINITIALIZED, 0, 0, 6, null);
                  var var53: Channel = ChannelKt.Channel$default(var37, null, null, 6, null);
                  var var16: AtomicInteger = new AtomicInteger(var37);

                  for (int var21 = 0; var21 < var37; var21++) {
                     BuildersKt.launch$default(
                        var48,
                        null,
                        null,
                        (
                           new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$flows, var21, var16, var53, null) {
                              final Flow<T>[] $flows;
                              final int $i;
                              final AtomicInteger $nonClosed;
                              final Channel<IndexedValue<Object>> $resultChannel;
                              int label;

                              {
                                 super(2, var5);
                                 this.$flows = var1;
                                 this.$i = var2;
                                 this.$nonClosed = var3;
                                 this.$resultChannel = var4;
                              }

                              @Override
                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 return new <anonymous constructor>(this.$flows, this.$i, this.$nonClosed, this.$resultChannel, var2);
                              }

                              public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                 return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }

                              // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                              // $VF: Could not inline inconsistent finally blocks
                              // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                              @Override
                              public final Object invokeSuspend(Object var1) {
                                 label53: {
                                    var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    var var10000: java.lang.Throwable;
                                    if (this.label != 0) {
                                       if (this.label != 1) {
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                       }

                                       label38:
                                       try {
                                          ResultKt.throwOnFailure(var1);
                                          break label53;
                                       } catch (java.lang.Throwable var6) {
                                          var10000 = var6;
                                          break label38;
                                       }
                                    } else {
                                       label54: {
                                          ResultKt.throwOnFailure(var1);

                                          var var22: Int;
                                          try {
                                             var1 = this.$flows;
                                             var22 = this.$i;
                                          } catch (java.lang.Throwable var8) {
                                             var10000 = var8;
                                             break label54;
                                          }

                                          var1 = var1[var22];

                                          try {
                                             var var5: FlowCollector = new FlowCollector(this.$resultChannel, var22) {
                                                final int $i;
                                                final Channel<IndexedValue<Object>> $resultChannel;

                                                {
                                                   this.$resultChannel = var1;
                                                   this.$i = var2;
                                                }

                                                @Override
                                                public final Object emit(T var1, Continuation<? super Unit> var2) {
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
                                                            return this.this$0.emit(null, this);
                                                         }
                                                      };
                                                   }

                                                   var var5: Any = var2.result;
                                                   var var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                   if (var2.label != 0) {
                                                      if (var2.label != 1) {
                                                         if (var2.label != 2) {
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                         }

                                                         ResultKt.throwOnFailure(var5);
                                                         return Unit.INSTANCE;
                                                      }

                                                      ResultKt.throwOnFailure(var5);
                                                   } else {
                                                      ResultKt.throwOnFailure(var5);
                                                      var5 = this.$resultChannel;
                                                      var1 = new IndexedValue<>(this.$i, var1);
                                                      var2.label = 1;
                                                      if (((Channel<IndexedValue>)var5).send(var1, var2) === var8) {
                                                         return var8;
                                                      }
                                                   }

                                                   var2.label = 2;
                                                   return if (YieldKt.yield(var2) === var8) var8 else Unit.INSTANCE;
                                                }
                                             };
                                             var var23: Continuation = this;
                                             this.label = 1;
                                             var1 = var1.collect(var5, var23);
                                          } catch (java.lang.Throwable var7) {
                                             var10000 = var7;
                                             break label54;
                                          }

                                          if (var1 === var3) {
                                             return var3;
                                          }
                                          break label53;
                                       }
                                    }

                                    if (this.$nonClosed.decrementAndGet() == 0) {
                                       SendChannel.DefaultImpls.close$default(this.$resultChannel, null, 1, null);
                                    }

                                    throw var10000;
                                 }

                                 if (this.$nonClosed.decrementAndGet() == 0) {
                                    SendChannel.DefaultImpls.close$default(this.$resultChannel, null, 1, null);
                                 }

                                 return Unit.INSTANCE;
                              }
                           }
                        ) as Function2,
                        3,
                        null
                     );
                  }

                  var var58: ByteArray = new byte[var37];
                  var9 = var58;
                  var var38: Byte = (byte)(0 + 1);
                  var var59: Continuation = this;
                  this.L$0 = var51;
                  this.L$1 = var53;
                  this.L$2 = var58;
                  this.I$0 = var37;
                  this.I$1 = var38;
                  this.label = 1;
                  var58 = (byte[])var53.receiveCatching-JP2dKIU(var59);
                  if (var58 === var12) {
                     return var12;
                  }

                  var47 = var51;
                  var50 = var53;
                  var1 = this;
                  var20 = var38;
                  var var80: IndexedValue = ChannelResult.getOrNull-impl(var58) as IndexedValue;
                  if (var80 == null) {
                     return Unit.INSTANCE;
                  }

                  var6 = var80.getIndex();
                  var var81: Any = var51[var6];
                  var51[var6] = var80.getValue();
                  var27 = var37;
                  if (var81 === NullSurrogateKt.UNINITIALIZED) {
                     var27 = var37 - 1;
                  }
               }

               while (true) {
                  var var18: Channel;
                  var var49: <unrepresentable>;
                  var var52: Array<Any>;
                  if (var9[var6] != var20) {
                     var9[var6] = (byte)var20;
                     var var82: IndexedValue = ChannelResult.getOrNull-impl(var50.tryReceive-PtdJZtk()) as IndexedValue;
                     var var40: Int = var27;
                     if (var82 != null) {
                        var6 = var82.getIndex();
                        var var86: Any = var47[var6];
                        var47[var6] = var82.getValue();
                        var27 = var27;
                        if (var86 === NullSurrogateKt.UNINITIALIZED) {
                           var27 = var40 - 1;
                        }
                        continue;
                     }

                     if (var27 == 0) {
                        var var13: Array<Any> = var1.$arrayFactory.invoke() as Object[];
                        if (var13 == null) {
                           var var83: Function3 = var1.$transform;
                           var var63: FlowCollector = var1.$this_combineInternal;
                           var1.L$0 = var47;
                           var1.L$1 = var50;
                           var1.L$2 = var9;
                           var1.I$0 = var27;
                           var1.I$1 = var20;
                           var1.label = var4;
                           if (var83.invoke(var63, var47, var1) === var12) {
                              return var12;
                           }

                           var52 = var47;
                           var27 = var20;
                           var18 = var50;
                           var49 = var1;
                           var20 = var27;
                        } else {
                           ArraysKt.copyInto$default(var47, var13, 0, 0, 0, 14, null);
                           var var65: Function3 = var1.$transform;
                           var var85: FlowCollector = var1.$this_combineInternal;
                           var1.L$0 = var47;
                           var1.L$1 = var50;
                           var1.L$2 = var9;
                           var1.I$0 = var27;
                           var1.I$1 = var20;
                           var1.label = 3;
                           if (var65.invoke(var85, var13, var1) === var12) {
                              return var12;
                           }

                           var49 = var1;
                           var27 = var20;
                           var18 = var50;
                           var20 = var27;
                           var52 = var47;
                           var4 = 2;
                        }
                     } else {
                        var49 = var1;
                        var27 = var20;
                        var18 = var50;
                        var20 = var27;
                        var52 = var47;
                        var4 = 2;
                     }
                  } else if (var27 == 0) {
                     var var93: Array<Any> = var1.$arrayFactory.invoke() as Object[];
                     if (var93 == null) {
                        var var87: Function3 = var1.$transform;
                        var var68: FlowCollector = var1.$this_combineInternal;
                        var1.L$0 = var47;
                        var1.L$1 = var50;
                        var1.L$2 = var9;
                        var1.I$0 = var27;
                        var1.I$1 = var20;
                        var1.label = var4;
                        if (var87.invoke(var68, var47, var1) === var12) {
                           return var12;
                        }

                        var52 = var47;
                        var27 = var20;
                        var18 = var50;
                        var49 = var1;
                        var20 = var27;
                     } else {
                        ArraysKt.copyInto$default(var47, var93, 0, 0, 0, 14, null);
                        var var70: Function3 = var1.$transform;
                        var var89: FlowCollector = var1.$this_combineInternal;
                        var1.L$0 = var47;
                        var1.L$1 = var50;
                        var1.L$2 = var9;
                        var1.I$0 = var27;
                        var1.I$1 = var20;
                        var1.label = 3;
                        if (var70.invoke(var89, var93, var1) === var12) {
                           return var12;
                        }

                        var49 = var1;
                        var27 = var20;
                        var18 = var50;
                        var20 = var27;
                        var52 = var47;
                        var4 = 2;
                     }
                  } else {
                     var49 = var1;
                     var27 = var20;
                     var18 = var50;
                     var20 = var27;
                     var52 = var47;
                     var4 = 2;
                  }

                  var var43: Byte = (byte)(var27 + 1);
                  var var73: Continuation = var49;
                  var49.L$0 = var52;
                  var49.L$1 = var18;
                  var49.L$2 = var9;
                  var49.I$0 = var20;
                  var49.I$1 = var43;
                  var49.label = 1;
                  var73 = (Continuation)var18.receiveCatching-JP2dKIU(var73);
                  if (var73 === var12) {
                     return var12;
                  }

                  var47 = var52;
                  var50 = var18;
                  var1 = var49;
                  var20 = var43;
                  var var91: IndexedValue = ChannelResult.getOrNull-impl(var73) as IndexedValue;
                  if (var91 == null) {
                     return Unit.INSTANCE;
                  }

                  var6 = var91.getIndex();
                  var var92: Any = var52[var6];
                  var52[var6] = var91.getValue();
                  var27 = var20;
                  if (var92 === NullSurrogateKt.UNINITIALIZED) {
                     var27 = var20 - 1;
                  }
               }
            }
         }
      ) as Function2,
      var4
   );
   return if (var5 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var5 else Unit.INSTANCE;
}

internal fun <T1, T2, R> zipImpl(flow: Flow<T1>, flow2: Flow<T2>, transform: (T1, T2, Continuation<R>) -> Any?): Flow<R> {
   return new Flow<R>(var1, var0, var2) {
      final Flow $flow$inlined;
      final Flow $flow2$inlined;
      final Function3 $transform$inlined;

      {
         this.$flow2$inlined = var1;
         this.$flow$inlined = var2;
         this.$transform$inlined = var3;
      }

      @Override
      public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
         var var3: Any = CoroutineScopeKt.coroutineScope(
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this.$flow2$inlined, this.$flow$inlined, this.$transform$inlined, null) {
                  final Flow<T1> $flow;
                  final Flow<T2> $flow2;
                  final FlowCollector<R> $this_unsafeFlow;
                  final Function3<T1, T2, Continuation<? super R>, Object> $transform;
                  private Object L$0;
                  int label;

                  {
                     super(2, var5);
                     this.$this_unsafeFlow = var1;
                     this.$flow2 = var2;
                     this.$flow = var3;
                     this.$transform = var4;
                  }

                  @Override
                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     var var3: Function2 = new <anonymous constructor>(this.$this_unsafeFlow, this.$flow2, this.$flow, this.$transform, var2);
                     var3.L$0 = var1;
                     return var3 as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }

                  // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  @Override
                  public final Object invokeSuspend(Object var1) {
                     label58: {
                        var var4: ReceiveChannel;
                        label57: {
                           var var31: ReceiveChannel;
                           label56: {
                              var var10000: java.lang.Throwable;
                              label61: {
                                 var31 = (ReceiveChannel)IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 var var5: AbortFlowException;
                                 if (this.label != 0) {
                                    if (this.label != 1) {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    var4 = this.L$0 as ReceiveChannel;
                                    var31 = this.L$0 as ReceiveChannel;

                                    try {
                                       try {
                                          ResultKt.throwOnFailure(var1);
                                          break label57;
                                       } catch (AbortFlowException var10) {
                                          var5 = var10;
                                       }
                                    } catch (java.lang.Throwable var13) {
                                       var10000 = var13;
                                       break label61;
                                    }

                                    var1 = var4;
                                 } else {
                                    label63: {
                                       ResultKt.throwOnFailure(var1);
                                       var var6: CoroutineScope = this.L$0 as CoroutineScope;
                                       var1 = ProduceKt.produce$default(
                                          this.L$0 as CoroutineScope,
                                          null,
                                          0,
                                          (new Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object>(this.$flow2, null) {
                                             final Flow<T2> $flow2;
                                             private Object L$0;
                                             int label;

                                             {
                                                super(2, var2);
                                                this.$flow2 = var1;
                                             }

                                             @Override
                                             public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                                var var3: Function2 = new <anonymous constructor>(this.$flow2, var2);
                                                var3.L$0 = var1;
                                                return var3 as Continuation<Unit>;
                                             }

                                             public final Object invoke(ProducerScope<Object> var1, Continuation<? super Unit> var2) {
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
                                                   var var4: ProducerScope = this.L$0 as ProducerScope;
                                                   var1 = this.$flow2;
                                                   var var7: FlowCollector = new FlowCollector(var4) {
                                                      final ProducerScope<Object> $$this$produce;

                                                      {
                                                         this.$$this$produce = var1;
                                                      }

                                                      @Override
                                                      public final Object emit(T2 var1, Continuation<? super Unit> var2) {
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

                                                         var var8: Any = var2.result;
                                                         var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                         if (var2.label != 0) {
                                                            if (var2.label != 1) {
                                                               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }

                                                            ResultKt.throwOnFailure(var8);
                                                         } else {
                                                            ResultKt.throwOnFailure(var8);
                                                            var var6: SendChannel = this.$$this$produce.getChannel();
                                                            var8 = var1;
                                                            if (var1 == null) {
                                                               var8 = NullSurrogateKt.NULL;
                                                            }

                                                            var2.label = 1;
                                                            if (var6.send(var8, var2) === var5) {
                                                               return var5;
                                                            }
                                                         }

                                                         return Unit.INSTANCE;
                                                      }
                                                   };
                                                   var var5: Continuation = this;
                                                   this.label = 1;
                                                   if (var1.collect(var7, var5) === var3) {
                                                      return var3;
                                                   }
                                                }

                                                return Unit.INSTANCE;
                                             }
                                          }) as Function2,
                                          3,
                                          null
                                       );
                                       var var36: CompletableJob = JobKt.Job$default(null, 1, null);
                                       (var1 as SendChannel).invokeOnClose((new Function1<java.lang.Throwable, Unit>(var36, this.$this_unsafeFlow) {
                                          final CompletableJob $collectJob;
                                          final FlowCollector<R> $this_unsafeFlow;

                                          {
                                             super(1);
                                             this.$collectJob = var1;
                                             this.$this_unsafeFlow = var2;
                                          }

                                          public final void invoke(java.lang.Throwable var1) {
                                             if (this.$collectJob.isActive()) {
                                                this.$collectJob.cancel(new AbortFlowException(this.$this_unsafeFlow));
                                             }
                                          }
                                       }) as Function1<? super java.lang.Throwable, Unit>);

                                       try {
                                          try {
                                             var var33: CoroutineContext = var6.getCoroutineContext();
                                             var var7: Any = ThreadContextKt.threadContextElements(var33);
                                             var var37: CoroutineContext = var6.getCoroutineContext().plus(var36);
                                             var var38: Unit = Unit.INSTANCE;
                                             var7 = (
                                                new Function2<Unit, Continuation<? super Unit>, Object>(
                                                   this.$flow, var33, var7, var1, this.$this_unsafeFlow, this.$transform, null
                                                ) {
                                                   final Object $cnt;
                                                   final Flow<T1> $flow;
                                                   final CoroutineContext $scopeContext;
                                                   final ReceiveChannel<Object> $second;
                                                   final FlowCollector<R> $this_unsafeFlow;
                                                   final Function3<T1, T2, Continuation<? super R>, Object> $transform;
                                                   int label;

                                                   {
                                                      super(2, var7);
                                                      this.$flow = var1;
                                                      this.$scopeContext = var2;
                                                      this.$cnt = var3;
                                                      this.$second = var4;
                                                      this.$this_unsafeFlow = var5;
                                                      this.$transform = var6;
                                                   }

                                                   @Override
                                                   public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                                      return new <anonymous constructor>(
                                                         this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, var2
                                                      );
                                                   }

                                                   public final Object invoke(Unit var1, Continuation<? super Unit> var2) {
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
                                                         var var4: Flow = this.$flow;
                                                         var1 = new FlowCollector(
                                                            this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform
                                                         ) {
                                                            final Object $cnt;
                                                            final CoroutineContext $scopeContext;
                                                            final ReceiveChannel<Object> $second;
                                                            final FlowCollector<R> $this_unsafeFlow;
                                                            final Function3<T1, T2, Continuation<? super R>, Object> $transform;

                                                            {
                                                               this.$scopeContext = var1;
                                                               this.$cnt = var2;
                                                               this.$second = var3;
                                                               this.$this_unsafeFlow = var4;
                                                               this.$transform = var5;
                                                            }

                                                            @Override
                                                            public final Object emit(T1 var1, Continuation<? super Unit> var2) {
                                                               label23: {
                                                                  if (var2 is <unrepresentable>) {
                                                                     var var4: <unrepresentable> = var2 as <unrepresentable>;
                                                                     if ((var2.label and Integer.MIN_VALUE) != 0) {
                                                                        var4.label += Integer.MIN_VALUE;
                                                                        var2 = var4;
                                                                        break label23;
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
                                                                        return this.this$0.emit(null, this);
                                                                     }
                                                                  };
                                                               }

                                                               var var5: Any = var2.result;
                                                               var var10: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                               if (var2.label != 0) {
                                                                  if (var2.label != 1) {
                                                                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                  }

                                                                  ResultKt.throwOnFailure(var5);
                                                               } else {
                                                                  ResultKt.throwOnFailure(var5);
                                                                  var5 = this.$scopeContext;
                                                                  var var6: Unit = Unit.INSTANCE;
                                                                  var var7: Any = this.$cnt;
                                                                  var1 = (
                                                                     new Function2<Unit, Continuation<? super Unit>, Object>(
                                                                        this.$second, this.$this_unsafeFlow, this.$transform, var1, null
                                                                     ) {
                                                                        final ReceiveChannel<Object> $second;
                                                                        final FlowCollector<R> $this_unsafeFlow;
                                                                        final Function3<T1, T2, Continuation<? super R>, Object> $transform;
                                                                        final T1 $value;
                                                                        Object L$0;
                                                                        int label;

                                                                        {
                                                                           super(2, var5);
                                                                           this.$second = var1;
                                                                           this.$this_unsafeFlow = var2;
                                                                           this.$transform = var3;
                                                                           this.$value = (T1)var4;
                                                                        }

                                                                        @Override
                                                                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                                                           return new <anonymous constructor>(
                                                                              this.$second, this.$this_unsafeFlow, this.$transform, this.$value, var2
                                                                           );
                                                                        }

                                                                        public final Object invoke(Unit var1, Continuation<? super Unit> var2) {
                                                                           return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                                        }

                                                                        @Override
                                                                        public final Object invokeSuspend(Object var1) {
                                                                           var var3: FlowCollector;
                                                                           var var6: Any;
                                                                           label46: {
                                                                              var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                              if (this.label != 0) {
                                                                                 if (this.label != 1) {
                                                                                    if (this.label != 2) {
                                                                                       if (this.label != 3) {
                                                                                          throw new IllegalStateException(
                                                                                             "call to 'resume' before 'invoke' with coroutine"
                                                                                          );
                                                                                       }

                                                                                       ResultKt.throwOnFailure(var1);
                                                                                       return Unit.INSTANCE;
                                                                                    }

                                                                                    var3 = this.L$0 as FlowCollector;
                                                                                    ResultKt.throwOnFailure(var1);
                                                                                    break label46;
                                                                                 }

                                                                                 ResultKt.throwOnFailure(var1);
                                                                                 var1 = (var1 as ChannelResult).unbox-impl();
                                                                              } else {
                                                                                 ResultKt.throwOnFailure(var1);
                                                                                 var var11: ReceiveChannel = this.$second;
                                                                                 var1 = this;
                                                                                 this.label = 1;
                                                                                 var3 = (FlowCollector)var11.receiveCatching-JP2dKIU(var1);
                                                                                 var1 = var3;
                                                                                 if (var3 === var6) {
                                                                                    return var6;
                                                                                 }
                                                                              }

                                                                              var var4: FlowCollector = this.$this_unsafeFlow;
                                                                              if (var1 is ChannelResult.Failed) {
                                                                                 var var14: java.lang.Throwable = ChannelResult.exceptionOrNull-impl(var1);
                                                                                 var var10: java.lang.Throwable = var14;
                                                                                 if (var14 == null) {
                                                                                    var10 = new AbortFlowException(var4);
                                                                                 }

                                                                                 throw var10;
                                                                              }

                                                                              var var7: Function3 = this.$transform;
                                                                              var var5: Any = this.$value;
                                                                              var3 = (FlowCollector)var1;
                                                                              if (var1 === NullSurrogateKt.NULL) {
                                                                                 var3 = null;
                                                                              }

                                                                              this.L$0 = this.$this_unsafeFlow;
                                                                              this.label = 2;
                                                                              var5 = var7.invoke(var5, var3, this);
                                                                              var3 = var4;
                                                                              var1 = (Continuation)var5;
                                                                              if (var5 === var6) {
                                                                                 return var6;
                                                                              }
                                                                           }

                                                                           var var15: Continuation = this;
                                                                           this.L$0 = null;
                                                                           this.label = 3;
                                                                           return if (var3.emit(var1, var15) === var6) var6 else Unit.INSTANCE;
                                                                        }
                                                                     }
                                                                  ) as Function2;
                                                                  var2.label = 1;
                                                                  if (ChannelFlowKt.withContextUndispatched((CoroutineContext)var5, var6, var7, var1, var2) === var10
                                                                     )
                                                                   {
                                                                     return var10;
                                                                  }
                                                               }

                                                               return Unit.INSTANCE;
                                                            }
                                                         };
                                                         var var5: Continuation = this;
                                                         this.label = 1;
                                                         if (var4.collect(var1, var5) === var3) {
                                                            return var3;
                                                         }
                                                      }

                                                      return Unit.INSTANCE;
                                                   }
                                                }
                                             ) as Function2;
                                             var var34: Continuation = this;
                                             this.L$0 = var1;
                                             this.label = 1;
                                             var4 = (ReceiveChannel)ChannelFlowKt.withContextUndispatched$default(
                                                var37, var38, null, (Function2)var7, var34, 4, null
                                             );
                                          } catch (AbortFlowException var11) {
                                             var5 = var11;
                                             break label63;
                                          }
                                       } catch (java.lang.Throwable var12) {
                                          var1 = var12;
                                          var31 = var1;
                                          break label56;
                                       }

                                       if (var4 === var31) {
                                          return var31;
                                       }
                                       break label58;
                                    }
                                 }

                                 var31 = var1;

                                 label39:
                                 try {
                                    FlowExceptions_commonKt.checkOwnership(var5, this.$this_unsafeFlow);
                                    break label58;
                                 } catch (java.lang.Throwable var9) {
                                    var10000 = var9;
                                    break label39;
                                 }
                              }

                              var1 = var10000;
                           }

                           ReceiveChannel.DefaultImpls.cancel$default(var31, null, 1, null);
                           throw var1;
                        }

                        var1 = var4;
                     }

                     ReceiveChannel.DefaultImpls.cancel$default(var1, null, 1, null);
                     return Unit.INSTANCE;
                  }
               }
            ) as Function2,
            var2
         );
         return if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var3 else Unit.INSTANCE;
      }
   };
}

