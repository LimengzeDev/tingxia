package kotlinx.coroutines.flow

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Ref
import kotlin.time.Duration
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.channels.ChannelResult
import kotlinx.coroutines.channels.ProduceKt
import kotlinx.coroutines.channels.ProducerScope
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.channels.SendChannel
import kotlinx.coroutines.flow.internal.ChildCancelledException
import kotlinx.coroutines.flow.internal.FlowCoroutineKt
import kotlinx.coroutines.flow.internal.NullSurrogateKt
import kotlinx.coroutines.selects.OnTimeoutKt
import kotlinx.coroutines.selects.SelectBuilder
import kotlinx.coroutines.selects.SelectImplementation

@JvmSynthetic
// $VF: Class flags could not be determined
internal class FlowKt__DelayKt {
   @JvmStatic
   public fun <T> Flow<T>.debounce(timeoutMillis: Long): Flow<T> {
      var var5: Long;
      var var4: Byte = (byte)(if ((var5 = var1 - 0L) == 0L) 0 else (if (var5 < 0L) -1 else 1));
      var var3: Boolean;
      if (var1 >= 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         return if (var4 == 0) var0 else debounceInternal$FlowKt__DelayKt(var0, (new Function1<T, java.lang.Long>(var1) {
            final long $timeoutMillis;

            {
               super(1);
               this.$timeoutMillis = var1;
            }

            public final java.lang.Long invoke(T var1) {
               return this.$timeoutMillis;
            }
         }) as Function1);
      } else {
         throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
      }
   }

   @JvmStatic
   public fun <T> Flow<T>.debounce(timeoutMillis: (T) -> Long): Flow<T> {
      return debounceInternal$FlowKt__DelayKt(var0, var1);
   }

   @JvmStatic
   public fun <T> Flow<T>.debounce(timeout: Duration): Flow<T> {
      return FlowKt.debounce(var0, DelayKt.toDelayMillis-LRDsOJo(var1));
   }

   @JvmStatic
   public fun <T> Flow<T>.debounce(timeout: (T) -> Duration): Flow<T> {
      return debounceInternal$FlowKt__DelayKt(var0, (new Function1<T, java.lang.Long>(var1) {
         final Function1<T, Duration> $timeout;

         {
            super(1);
            this.$timeout = var1;
         }

         public final java.lang.Long invoke(T var1) {
            return DelayKt.toDelayMillis-LRDsOJo(this.$timeout.invoke(var1).unbox-impl());
         }
      }) as Function1);
   }

   @JvmStatic
   private fun <T> Flow<T>.debounceInternal(timeoutMillisSelector: (T) -> Long): Flow<T> {
      return FlowCoroutineKt.scopedFlow(
         (
            new Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object>(var1, var0, null) {
               final Flow<T> $this_debounceInternal;
               final Function1<T, java.lang.Long> $timeoutMillisSelector;
               private Object L$0;
               Object L$1;
               Object L$2;
               Object L$3;
               int label;

               {
                  super(3, var3);
                  this.$timeoutMillisSelector = var1;
                  this.$this_debounceInternal = var2;
               }

               public final Object invoke(CoroutineScope var1, FlowCollector<? super T> var2, Continuation<? super Unit> var3) {
                  var var4: Function3 = new <anonymous constructor>(this.$timeoutMillisSelector, this.$this_debounceInternal, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               @Override
               public final Object invokeSuspend(Object var1) {
                  var var12: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var3: ReceiveChannel;
                  var var4: Ref.ObjectRef;
                  var var24: <unrepresentable>;
                  if (this.label != 0) {
                     if (this.label != 1) {
                        if (this.label != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var4 = this.L$2 as Ref.ObjectRef;
                        var3 = this.L$1 as ReceiveChannel;
                        var var5: FlowCollector = this.L$0 as FlowCollector;
                        ResultKt.throwOnFailure(var1);
                        var1 = var5;
                        var24 = this;
                     } else {
                        var var6: Ref.LongRef = this.L$3 as Ref.LongRef;
                        var4 = this.L$2 as Ref.ObjectRef;
                        var3 = this.L$1 as ReceiveChannel;
                        var var7: FlowCollector = this.L$0 as FlowCollector;
                        ResultKt.throwOnFailure(var1);
                        var4.element = null;
                        if (DebugKt.getASSERTIONS_ENABLED()) {
                           var var16: Boolean;
                           if (var4.element != null) {
                              if (var6.element > 0L) {
                                 var16 = true;
                              } else {
                                 var16 = false;
                              }
                           } else {
                              var16 = true;
                           }

                           if (!var16) {
                              throw new AssertionError();
                           }
                        }

                        var var20: SelectImplementation = new SelectImplementation(this.getContext());
                        var var14: SelectBuilder = var20;
                        if (var4.element != null) {
                           OnTimeoutKt.onTimeout(var14, var6.element, (new Function1<Continuation<? super Unit>, Object>(var7, var4, null) {
                              final FlowCollector<T> $downstream;
                              final Ref.ObjectRef<Object> $lastValue;
                              int label;

                              {
                                 super(1, var3);
                                 this.$downstream = var1;
                                 this.$lastValue = var2;
                              }

                              @Override
                              public final Continuation<Unit> create(Continuation<?> var1) {
                                 return new <anonymous constructor>(this.$downstream, this.$lastValue, var1);
                              }

                              public final Object invoke(Continuation<? super Unit> var1) {
                                 return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }

                              @Override
                              public final Object invokeSuspend(Object var1) {
                                 var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 if (this.label != 0) {
                                    if (this.label != 1) {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    ResultKt.throwOnFailure(var1);
                                 } else {
                                    ResultKt.throwOnFailure(var1);
                                    var var5: FlowCollector = this.$downstream;
                                    var1 = this.$lastValue.element;
                                    if (this.$lastValue.element === NullSurrogateKt.NULL) {
                                       var1 = null;
                                    }

                                    var var8: Continuation = this;
                                    this.label = 1;
                                    if (var5.emit(var1, var8) === var4) {
                                       return var4;
                                    }
                                 }

                                 this.$lastValue.element = null;
                                 return Unit.INSTANCE;
                              }
                           }) as Function1);
                        }

                        var14.invoke(
                           var3.getOnReceiveCatching(), (new Function2<ChannelResult<? extends Object>, Continuation<? super Unit>, Object>(var4, var7, null) {
                              final FlowCollector<T> $downstream;
                              final Ref.ObjectRef<Object> $lastValue;
                              Object L$0;
                              Object L$1;
                              int label;

                              {
                                 super(2, var3);
                                 this.$lastValue = var1;
                                 this.$downstream = var2;
                              }

                              @Override
                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 var var3: Function2 = new <anonymous constructor>(this.$lastValue, this.$downstream, var2);
                                 var3.L$0 = var1;
                                 return var3 as Continuation<Unit>;
                              }

                              public final Object invoke_WpGqRn0/* $VF was: invoke-WpGqRn0*/(Object var1, Continuation<? super Unit> var2) {
                                 return (this.create(ChannelResult.box-impl(var1), var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }

                              @Override
                              public final Object invokeSuspend(Object var1) {
                                 var var13: Ref.ObjectRef;
                                 label37: {
                                    var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    if (this.label != 0) {
                                       if (this.label != 1) {
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                       }

                                       var13 = this.L$1 as Ref.ObjectRef;
                                       ResultKt.throwOnFailure(var1);
                                       var1 = var13;
                                    } else {
                                       ResultKt.throwOnFailure(var1);
                                       var var7: Any = (this.L$0 as ChannelResult).unbox-impl();
                                       var var3: Boolean = var7 is ChannelResult.Failed;
                                       if (var7 !is ChannelResult.Failed) {
                                          this.$lastValue.element = var7;
                                       }

                                       var1 = this.$lastValue;
                                       var var8: FlowCollector = this.$downstream;
                                       if (!var3) {
                                          return Unit.INSTANCE;
                                       }

                                       var var12: java.lang.Throwable = ChannelResult.exceptionOrNull-impl(var7);
                                       if (var12 != null) {
                                          throw var12;
                                       }

                                       var13 = var1;
                                       if (var1.element == null) {
                                          break label37;
                                       }

                                       var var14: Any = var1.element;
                                       if (var1.element === NullSurrogateKt.NULL) {
                                          var14 = null;
                                       }

                                       this.L$0 = var7;
                                       this.L$1 = var1;
                                       this.label = 1;
                                       if (var8.emit(var14, this) === var6) {
                                          return var6;
                                       }
                                    }

                                    var13 = var1;
                                 }

                                 var13.element = (T)NullSurrogateKt.DONE;
                                 return Unit.INSTANCE;
                              }
                           }) as Function2
                        );
                        this.L$0 = var7;
                        this.L$1 = var3;
                        this.L$2 = var4;
                        this.L$3 = null;
                        this.label = 2;
                        if (var20.doSelect(this) === var12) {
                           return var12;
                        }

                        var4 = var4;
                        var24 = this;
                        var1 = var7;
                        var3 = var3;
                     }
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var var21: CoroutineScope = this.L$0 as CoroutineScope;
                     var1 = this.L$1 as FlowCollector;
                     var3 = ProduceKt.produce$default(
                        var21, null, 0, (new Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object>(this.$this_debounceInternal, null) {
                           final Flow<T> $this_debounceInternal;
                           private Object L$0;
                           int label;

                           {
                              super(2, var2);
                              this.$this_debounceInternal = var1;
                           }

                           @Override
                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              var var3: Function2 = new <anonymous constructor>(this.$this_debounceInternal, var2);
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
                                 var1 = this.$this_debounceInternal;
                                 var var7: FlowCollector = new FlowCollector(var4) {
                                    final ProducerScope<Object> $$this$produce;

                                    {
                                       this.$$this$produce = var1;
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
                                          var var6: ProducerScope = this.$$this$produce;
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
                        }) as Function2, 3, null
                     );
                     var4 = new Ref.ObjectRef();
                     var24 = this;
                  }

                  while (var4.element != NullSurrogateKt.DONE) {
                     var var10: Ref.LongRef = new Ref.LongRef();
                     var var8: <unrepresentable> = var24;
                     var var9: Ref.ObjectRef = var4;
                     var var26: ReceiveChannel = var3;
                     var var29: FlowCollector = var1;
                     var var36: Ref.LongRef = var10;
                     if (var4.element != null) {
                        var26 = var4.element;
                        if (var4.element === NullSurrogateKt.NULL) {
                           var26 = null;
                        }

                        var10.element = var24.$timeoutMillisSelector.invoke(var26).longValue();
                        var var17: Boolean;
                        if (var10.element >= 0L) {
                           var17 = true;
                        } else {
                           var17 = false;
                        }

                        if (!var17) {
                           throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
                        }

                        var8 = var24;
                        var9 = var4;
                        var26 = var3;
                        var29 = var1;
                        var36 = var10;
                        if (var10.element == 0L) {
                           var var33: Any = var4.element;
                           if (var4.element === NullSurrogateKt.NULL) {
                              var33 = null;
                           }

                           var var35: Continuation = var24;
                           var24.L$0 = var1;
                           var24.L$1 = var3;
                           var24.L$2 = var4;
                           var24.L$3 = var10;
                           var24.label = 1;
                           var29 = var1;
                           if (var1.emit(var33, var35) === var12) {
                              return var12;
                           }

                           var4.element = null;
                           var36 = var10;
                           var26 = var3;
                           var9 = var4;
                           var8 = var24;
                        }
                     }

                     if (DebugKt.getASSERTIONS_ENABLED()) {
                        var var18: Boolean;
                        if (var9.element != null) {
                           if (var36.element > 0L) {
                              var18 = true;
                           } else {
                              var18 = false;
                           }
                        } else {
                           var18 = true;
                        }

                        if (!var18) {
                           throw new AssertionError();
                        }
                     }

                     var var22: SelectImplementation = new SelectImplementation(var8.getContext());
                     var var15: SelectBuilder = var22;
                     if (var9.element != null) {
                        OnTimeoutKt.onTimeout(var15, var36.element, (new Function1<Continuation<? super Unit>, Object>(var29, var9, null) {
                           final FlowCollector<T> $downstream;
                           final Ref.ObjectRef<Object> $lastValue;
                           int label;

                           {
                              super(1, var3);
                              this.$downstream = var1;
                              this.$lastValue = var2;
                           }

                           @Override
                           public final Continuation<Unit> create(Continuation<?> var1) {
                              return (new <anonymous constructor>(this.$downstream, this.$lastValue, var1)) as Continuation<Unit>;
                           }

                           public final Object invoke(Continuation<? super Unit> var1) {
                              return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                           }

                           @Override
                           public final Object invokeSuspend(Object var1) {
                              var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              if (this.label != 0) {
                                 if (this.label != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 ResultKt.throwOnFailure(var1);
                              } else {
                                 ResultKt.throwOnFailure(var1);
                                 var var5: FlowCollector = this.$downstream;
                                 var1 = this.$lastValue.element;
                                 if (this.$lastValue.element === NullSurrogateKt.NULL) {
                                    var1 = null;
                                 }

                                 var var8: Continuation = this;
                                 this.label = 1;
                                 if (var5.emit(var1, var8) === var4) {
                                    return var4;
                                 }
                              }

                              this.$lastValue.element = null;
                              return Unit.INSTANCE;
                           }
                        }) as Function1);
                     }

                     var15.invoke(
                        var26.getOnReceiveCatching(), (new Function2<ChannelResult<? extends Object>, Continuation<? super Unit>, Object>(var9, var29, null) {
                           final FlowCollector<T> $downstream;
                           final Ref.ObjectRef<Object> $lastValue;
                           Object L$0;
                           Object L$1;
                           int label;

                           {
                              super(2, var3);
                              this.$lastValue = var1;
                              this.$downstream = var2;
                           }

                           @Override
                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              var var3: Function2 = new <anonymous constructor>(this.$lastValue, this.$downstream, var2);
                              var3.L$0 = var1;
                              return var3 as Continuation<Unit>;
                           }

                           public final Object invoke_WpGqRn0/* $VF was: invoke-WpGqRn0*/(Object var1, Continuation<? super Unit> var2) {
                              return (this.create(ChannelResult.box-impl(var1), var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                           }

                           @Override
                           public final Object invokeSuspend(Object var1) {
                              var var13: Ref.ObjectRef;
                              label37: {
                                 var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 if (this.label != 0) {
                                    if (this.label != 1) {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    var13 = this.L$1 as Ref.ObjectRef;
                                    ResultKt.throwOnFailure(var1);
                                    var1 = var13;
                                 } else {
                                    ResultKt.throwOnFailure(var1);
                                    var var7: Any = (this.L$0 as ChannelResult).unbox-impl();
                                    var var3: Boolean = var7 is ChannelResult.Failed;
                                    if (var7 !is ChannelResult.Failed) {
                                       this.$lastValue.element = var7;
                                    }

                                    var1 = this.$lastValue;
                                    var var8: FlowCollector = this.$downstream;
                                    if (!var3) {
                                       return Unit.INSTANCE;
                                    }

                                    var var12: java.lang.Throwable = ChannelResult.exceptionOrNull-impl(var7);
                                    if (var12 != null) {
                                       throw var12;
                                    }

                                    var13 = var1;
                                    if (var1.element == null) {
                                       break label37;
                                    }

                                    var var14: Any = var1.element;
                                    if (var1.element === NullSurrogateKt.NULL) {
                                       var14 = null;
                                    }

                                    this.L$0 = var7;
                                    this.L$1 = var1;
                                    this.label = 1;
                                    if (var8.emit(var14, this) === var6) {
                                       return var6;
                                    }
                                 }

                                 var13 = var1;
                              }

                              var13.element = (T)NullSurrogateKt.DONE;
                              return Unit.INSTANCE;
                           }
                        }) as Function2
                     );
                     var8.L$0 = var29;
                     var8.L$1 = var26;
                     var8.L$2 = var9;
                     var8.L$3 = null;
                     var8.label = 2;
                     if (var22.doSelect(var8) === var12) {
                        return var12;
                     }

                     var4 = var9;
                     var24 = var8;
                     var1 = var29;
                     var3 = var26;
                  }

                  return Unit.INSTANCE;
               }
            }
         ) as Function3
      );
   }

   @JvmStatic
   internal fun CoroutineScope.fixedPeriodTicker(delayMillis: Long, initialDelayMillis: Long): ReceiveChannel<Unit> {
      var var5: Boolean;
      if (var1 >= 0L) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         if (var3 >= 0L) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            return ProduceKt.produce$default(var0, null, 0, (new Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object>(var3, var1, null) {
               final long $delayMillis;
               final long $initialDelayMillis;
               private Object L$0;
               int label;

               {
                  super(2, var5);
                  this.$initialDelayMillis = var1;
                  this.$delayMillis = var3;
               }

               @Override
               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$initialDelayMillis, this.$delayMillis, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(ProducerScope<? super Unit> var1, Continuation<? super Unit> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               @Override
               public final Object invokeSuspend(Object var1) {
                  var var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var13: <unrepresentable>;
                  if (this.label != 0) {
                     if (this.label != 1) {
                        if (this.label != 2) {
                           if (this.label != 3) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           var var5: ProducerScope = this.L$0 as ProducerScope;
                           ResultKt.throwOnFailure(var1);
                           var1 = var5;
                           var13 = this;
                        } else {
                           var var6: ProducerScope = this.L$0 as ProducerScope;
                           ResultKt.throwOnFailure(var1);
                           var13 = this;
                           var1 = var6;
                           var var3: Long = this.$delayMillis;
                           var var16: Continuation = this;
                           this.L$0 = var6;
                           this.label = 3;
                           if (DelayKt.delay(var3, var16) === var7) {
                              return var7;
                           }
                        }
                     } else {
                        var var14: ProducerScope = this.L$0 as ProducerScope;
                        ResultKt.throwOnFailure(var1);
                        var1 = var14;
                        var13 = this;
                     }
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var1 = this.L$0 as ProducerScope;
                     var var11: Long = this.$initialDelayMillis;
                     var var15: Continuation = this;
                     this.L$0 = var1;
                     this.label = 1;
                     if (DelayKt.delay(var11, var15) === var7) {
                        return var7;
                     }

                     var13 = this;
                  }

                  var var12: Long;
                  var var18: Continuation;
                  do {
                     var var17: SendChannel = var1.getChannel();
                     var var9: Unit = Unit.INSTANCE;
                     var var8: Continuation = var13;
                     var13.L$0 = var1;
                     var13.label = 2;
                     if (var17.send(var9, var8) === var7) {
                        return var7;
                     }

                     var12 = var13.$delayMillis;
                     var18 = var13;
                     var13.L$0 = var1;
                     var13.label = 3;
                  } while (DelayKt.delay(var12, var18) != var7);

                  return var7;
               }
            }) as Function2, 1, null);
         } else {
            var var8: StringBuilder = new StringBuilder();
            var8.append("Expected non-negative initial delay, but has ");
            var8.append(var3);
            var8.append(" ms");
            throw new IllegalArgumentException(var8.toString().toString());
         }
      } else {
         var var7: StringBuilder = new StringBuilder();
         var7.append("Expected non-negative delay, but has ");
         var7.append(var1);
         var7.append(" ms");
         throw new IllegalArgumentException(var7.toString().toString());
      }
   }

   @JvmStatic
   public fun <T> Flow<T>.sample(periodMillis: Long): Flow<T> {
      var var3: Boolean;
      if (var1 > 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         return FlowCoroutineKt.scopedFlow(
            (
               new Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object>(var1, var0, null) {
                  final long $periodMillis;
                  final Flow<T> $this_sample;
                  private Object L$0;
                  Object L$1;
                  Object L$2;
                  Object L$3;
                  int label;

                  {
                     super(3, var4);
                     this.$periodMillis = var1;
                     this.$this_sample = var3;
                  }

                  public final Object invoke(CoroutineScope var1, FlowCollector<? super T> var2, Continuation<? super Unit> var3) {
                     var var4: Function3 = new <anonymous constructor>(this.$periodMillis, this.$this_sample, var3);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  @Override
                  public final Object invokeSuspend(Object var1) {
                     var var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var3: ReceiveChannel;
                     var var4: FlowCollector;
                     var var5: Ref.ObjectRef;
                     if (this.label != 0) {
                        if (this.label != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var3 = this.L$3 as ReceiveChannel;
                        var5 = this.L$2 as Ref.ObjectRef;
                        var var6: ReceiveChannel = this.L$1 as ReceiveChannel;
                        var4 = this.L$0 as FlowCollector;
                        ResultKt.throwOnFailure(var1);
                        var1 = var6;
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var var10: CoroutineScope = this.L$0 as CoroutineScope;
                        var4 = this.L$1 as FlowCollector;
                        var1 = ProduceKt.produce$default(
                           var10, null, -1, (new Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object>(this.$this_sample, null) {
                              final Flow<T> $this_sample;
                              private Object L$0;
                              int label;

                              {
                                 super(2, var2);
                                 this.$this_sample = var1;
                              }

                              @Override
                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 var var3: Function2 = new <anonymous constructor>(this.$this_sample, var2);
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
                                    var1 = this.$this_sample;
                                    var var7: FlowCollector = new FlowCollector(var4) {
                                       final ProducerScope<Object> $$this$produce;

                                       {
                                          this.$$this$produce = var1;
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
                                             var var6: ProducerScope = this.$$this$produce;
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
                           }) as Function2, 1, null
                        );
                        var5 = new Ref.ObjectRef();
                        var3 = FlowKt.fixedPeriodTicker$default(var10, this.$periodMillis, 0L, 2, null);
                     }

                     while (var5.element != NullSurrogateKt.DONE) {
                        var var8: SelectImplementation = new SelectImplementation(this.getContext());
                        var var11: SelectBuilder = var8;
                        var8.invoke(
                           var1.getOnReceiveCatching(), (new Function2<ChannelResult<? extends Object>, Continuation<? super Unit>, Object>(var5, var3, null) {
                              final Ref.ObjectRef<Object> $lastValue;
                              final ReceiveChannel<Unit> $ticker;
                              Object L$0;
                              int label;

                              {
                                 super(2, var3);
                                 this.$lastValue = var1;
                                 this.$ticker = var2;
                              }

                              @Override
                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 var var3: Function2 = new <anonymous constructor>(this.$lastValue, this.$ticker, var2);
                                 var3.L$0 = var1;
                                 return var3 as Continuation<Unit>;
                              }

                              public final Object invoke_WpGqRn0/* $VF was: invoke-WpGqRn0*/(Object var1, Continuation<? super Unit> var2) {
                                 return (this.create(ChannelResult.box-impl(var1), var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }

                              @Override
                              public final Object invokeSuspend(Object var1) {
                                 IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 if (this.label == 0) {
                                    ResultKt.throwOnFailure(var1);
                                    var var3: Any = (this.L$0 as ChannelResult).unbox-impl();
                                    var var2: Boolean = var3 is ChannelResult.Failed;
                                    if (var3 !is ChannelResult.Failed) {
                                       this.$lastValue.element = var3;
                                    }

                                    var var4: ReceiveChannel = this.$ticker;
                                    var1 = this.$lastValue;
                                    if (var2) {
                                       var3 = ChannelResult.exceptionOrNull-impl(var3);
                                       if (var3 != null) {
                                          throw var3;
                                       }

                                       var4.cancel(new ChildCancelledException());
                                       var1.element = (T)NullSurrogateKt.DONE;
                                    }

                                    return Unit.INSTANCE;
                                 } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }
                              }
                           }) as Function2
                        );
                        var11.invoke(var3.getOnReceive(), (new Function2<Unit, Continuation<? super Unit>, Object>(var5, var4, null) {
                           final FlowCollector<T> $downstream;
                           final Ref.ObjectRef<Object> $lastValue;
                           int label;

                           {
                              super(2, var3);
                              this.$lastValue = var1;
                              this.$downstream = var2;
                           }

                           @Override
                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              return new <anonymous constructor>(this.$lastValue, this.$downstream, var2);
                           }

                           public final Object invoke(Unit var1, Continuation<? super Unit> var2) {
                              return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                           }

                           @Override
                           public final Object invokeSuspend(Object var1) {
                              var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              if (this.label != 0) {
                                 if (this.label != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 ResultKt.throwOnFailure(var1);
                              } else {
                                 ResultKt.throwOnFailure(var1);
                                 var var3: Any = this.$lastValue.element;
                                 if (this.$lastValue.element == null) {
                                    return Unit.INSTANCE;
                                 }

                                 this.$lastValue.element = null;
                                 var var5: FlowCollector = this.$downstream;
                                 var1 = var3;
                                 if (var3 === NullSurrogateKt.NULL) {
                                    var1 = null;
                                 }

                                 var3 = this;
                                 this.label = 1;
                                 if (var5.emit(var1, (Continuation<? super Unit>)var3) === var4) {
                                    return var4;
                                 }
                              }

                              return Unit.INSTANCE;
                           }
                        }) as Function2);
                        this.L$0 = var4;
                        this.L$1 = var1;
                        this.L$2 = var5;
                        this.L$3 = var3;
                        this.label = 1;
                        if (var8.doSelect(this) === var7) {
                           return var7;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }
            ) as Function3
         );
      } else {
         throw new IllegalArgumentException("Sample period should be positive".toString());
      }
   }

   @JvmStatic
   public fun <T> Flow<T>.sample(period: Duration): Flow<T> {
      return FlowKt.sample(var0, DelayKt.toDelayMillis-LRDsOJo(var1));
   }

   @JvmStatic
   public fun <T> Flow<T>.timeout(timeout: Duration): Flow<T> {
      return timeoutInternal-HG0u8IE$FlowKt__DelayKt(var0, var1);
   }

   @JvmStatic
   private fun <T> Flow<T>.timeoutInternal(timeout: Duration): Flow<T> {
      return FlowCoroutineKt.scopedFlow(
         (
            new Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object>(var1, var0, null) {
               final Flow<T> $this_timeoutInternal;
               final long $timeout;
               long J$0;
               private Object L$0;
               Object L$1;
               int label;

               {
                  super(3, var4);
                  this.$timeout = var1;
                  this.$this_timeoutInternal = var3;
               }

               public final Object invoke(CoroutineScope var1, FlowCollector<? super T> var2, Continuation<? super Unit> var3) {
                  var var4: Function3 = new <anonymous constructor>(this.$timeout, this.$this_timeoutInternal, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               @Override
               public final Object invokeSuspend(Object var1) {
                  var var8: SelectImplementation = (SelectImplementation)IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var3: Long;
                  var var13: ReceiveChannel;
                  var var14: FlowCollector;
                  var var15: <unrepresentable>;
                  if (this.label != 0) {
                     if (this.label != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var3 = this.J$0;
                     var var6: ReceiveChannel = this.L$1 as ReceiveChannel;
                     var var5: FlowCollector = this.L$0 as FlowCollector;
                     ResultKt.throwOnFailure(var1);
                     if (!var1 as java.lang.Boolean) {
                        return Unit.INSTANCE;
                     }

                     var1 = var8;
                     var14 = var5;
                     var13 = var6;
                     var15 = this;
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var1 = this.L$0 as CoroutineScope;
                     var14 = this.L$1 as FlowCollector;
                     if (Duration.compareTo-LRDsOJo(this.$timeout, Duration.Companion.getZERO-UwyO8pc()) <= 0) {
                        throw new TimeoutCancellationException("Timed out immediately");
                     }

                     var13 = FlowKt.produceIn(FlowKt.buffer$default(this.$this_timeoutInternal, 0, null, 2, null), var1);
                     var3 = this.$timeout;
                     var15 = this;
                     var1 = var8;
                  }

                  while (true) {
                     var8 = new SelectImplementation(var15.getContext());
                     var var9: SelectBuilder = var8;
                     var8.invoke(
                        var13.getOnReceiveCatching(),
                        (new Function2<ChannelResult<? extends T>, Continuation<? super java.lang.Boolean>, Object>(var14, null) {
                           final FlowCollector<T> $downStream;
                           Object L$0;
                           int label;

                           {
                              super(2, var2);
                              this.$downStream = var1;
                           }

                           @Override
                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              var var3: Function2 = new <anonymous constructor>(this.$downStream, var2);
                              var3.L$0 = var1;
                              return var3 as Continuation<Unit>;
                           }

                           public final Object invoke_WpGqRn0/* $VF was: invoke-WpGqRn0*/(Object var1, Continuation<? super java.lang.Boolean> var2) {
                              return (this.create(ChannelResult.box-impl(var1), var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                           }

                           @Override
                           public final Object invokeSuspend(Object var1) {
                              var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              if (this.label != 0) {
                                 if (this.label != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 var var3: Any = this.L$0;
                                 ResultKt.throwOnFailure(var1);
                                 var1 = var3;
                              } else {
                                 ResultKt.throwOnFailure(var1);
                                 var var7: Any = (this.L$0 as ChannelResult).unbox-impl();
                                 var var5: FlowCollector = this.$downStream;
                                 var1 = var7;
                                 if (var7 !is ChannelResult.Failed) {
                                    this.L$0 = var7;
                                    this.label = 1;
                                    if (var5.emit(var7, this) === var4) {
                                       return var4;
                                    }

                                    var1 = var7;
                                 }
                              }

                              if (var1 is ChannelResult.Closed) {
                                 ChannelResult.exceptionOrNull-impl(var1);
                                 return Boxing.boxBoolean(false);
                              } else {
                                 return Boxing.boxBoolean(true);
                              }
                           }
                        }) as Function2
                     );
                     OnTimeoutKt.onTimeout-8Mi8wO0(var9, var3, (new Function1<Continuation<?>, Object>(var3, null) {
                        final long $timeout;
                        int label;

                        {
                           super(1, var3);
                           this.$timeout = var1;
                        }

                        @Override
                        public final Continuation<Unit> create(Continuation<?> var1) {
                           return new <anonymous constructor>(this.$timeout, var1);
                        }

                        public final Object invoke(Continuation<?> var1) {
                           return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object var1) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (this.label != 0) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           } else {
                              ResultKt.throwOnFailure(var1);
                              var1 = new StringBuilder();
                              var1.append("Timed out waiting for ");
                              var1.append(Duration.toString-impl(this.$timeout));
                              throw new TimeoutCancellationException(var1.toString());
                           }
                        }
                     }) as Function1);
                     var15.L$0 = var14;
                     var15.L$1 = var13;
                     var15.J$0 = var3;
                     var15.label = 1;
                     var9 = (SelectBuilder)var8.doSelect(var15);
                     if (var9 === var1) {
                        return var1;
                     }

                     if (!var9 as java.lang.Boolean) {
                        return Unit.INSTANCE;
                     }

                     var1 = var1;
                     var14 = var14;
                     var13 = var13;
                     var15 = var15;
                  }
               }
            }
         ) as Function3
      );
   }
}
