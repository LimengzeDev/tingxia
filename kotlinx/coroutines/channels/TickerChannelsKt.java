package kotlinx.coroutines.channels

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.AbstractTimeSource
import kotlinx.coroutines.AbstractTimeSourceKt
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.EventLoop_commonKt
import kotlinx.coroutines.GlobalScope

@JvmSynthetic
fun `access$fixedDelayTicker`(var0: Long, var2: Long, var4: SendChannel, var5: Continuation): Any {
   return fixedDelayTicker(var0, var2, var4, var5);
}

@JvmSynthetic
fun `access$fixedPeriodTicker`(var0: Long, var2: Long, var4: SendChannel, var5: Continuation): Any {
   return fixedPeriodTicker(var0, var2, var4, var5);
}

private suspend fun fixedDelayTicker(delayMillis: Long, initialDelayMillis: Long, channel: SendChannel<Unit>) {
   label33: {
      if (var5 is <unrepresentable>) {
         var var7: <unrepresentable> = var5 as <unrepresentable>;
         if ((var5.label and Integer.MIN_VALUE) != 0) {
            var7.label += Integer.MIN_VALUE;
            var5 = var7;
            break label33;
         }
      }

      var5 = new ContinuationImpl(var5) {
         long J$0;
         Object L$0;
         int label;
         Object result;

         {
            super(var1);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            this.result = var1;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.access$fixedDelayTicker(0L, 0L, null, this);
         }
      };
   }

   var var13: Any = var5.result;
   var var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   if (var5.label != 0) {
      if (var5.label != 1) {
         if (var5.label != 2) {
            if (var5.label != 3) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var0 = var5.J$0;
            var4 = var5.L$0 as SendChannel;
            ResultKt.throwOnFailure(var13);
            var13 = var5;
         } else {
            var2 = var5.J$0;
            var4 = var5.L$0 as SendChannel;
            ResultKt.throwOnFailure(var13);
            var5.L$0 = var4;
            var5.J$0 = var2;
            var5.label = 3;
            var0 = var2;
            if (DelayKt.delay(var2, var5) === var8) {
               return var8;
            }

            var13 = var5;
         }
      } else {
         var0 = var5.J$0;
         var4 = var5.L$0 as SendChannel;
         ResultKt.throwOnFailure(var13);
         var13 = var5;
      }
   } else {
      ResultKt.throwOnFailure(var13);
      var5.L$0 = var4;
      var5.J$0 = var0;
      var5.label = 1;
      var13 = var5;
      if (DelayKt.delay(var2, var5) === var8) {
         return var8;
      }
   }

   while (true) {
      var var12: Unit = Unit.INSTANCE;
      ((<unrepresentable>)var13).L$0 = var4;
      ((<unrepresentable>)var13).J$0 = var0;
      ((<unrepresentable>)var13).label = 2;
      if (var4.send(var12, (Continuation<? super Unit>)var13) === var8) {
         return var8;
      }

      var2 = var0;
      ((<unrepresentable>)var13).L$0 = var4;
      ((<unrepresentable>)var13).J$0 = var0;
      ((<unrepresentable>)var13).label = 3;
      var0 = var0;
      if (DelayKt.delay(var2, (Continuation<? super Unit>)var13) === var8) {
         return var8;
      }

      var13 = var13;
   }
}

private suspend fun fixedPeriodTicker(delayMillis: Long, initialDelayMillis: Long, channel: SendChannel<Unit>) {
   label54: {
      if (var5 is <unrepresentable>) {
         var var11: <unrepresentable> = var5 as <unrepresentable>;
         if ((var5.label and Integer.MIN_VALUE) != 0) {
            var11.label += Integer.MIN_VALUE;
            var5 = var11;
            break label54;
         }
      }

      var5 = new ContinuationImpl(var5) {
         long J$0;
         long J$1;
         Object L$0;
         int label;
         Object result;

         {
            super(var1);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            this.result = var1;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.access$fixedPeriodTicker(0L, 0L, null, this);
         }
      };
   }

   var var33: AbstractTimeSource = (AbstractTimeSource)var5.result;
   var var12: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   if (var5.label != 0) {
      if (var5.label != 1) {
         if (var5.label != 2) {
            if (var5.label != 3) {
               if (var5.label != 4) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var2 = var5.J$1;
               var0 = var5.J$0;
               var4 = var5.L$0 as SendChannel;
               ResultKt.throwOnFailure(var33);
            } else {
               var2 = var5.J$1;
               var0 = var5.J$0;
               var4 = var5.L$0 as SendChannel;
               ResultKt.throwOnFailure(var33);
            }
         } else {
            var2 = var5.J$1;
            var0 = var5.J$0;
            var4 = var5.L$0 as SendChannel;
            ResultKt.throwOnFailure(var33);
            var33 = var5;
            var var18: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
            var var7: Long;
            if (var18 != null) {
               var7 = var18.nanoTime();
            } else {
               var7 = System.nanoTime();
            }

            var var9: Long = RangesKt.coerceAtLeast(var0 - var7, 0L);
            if (var9 == 0L) {
               if (var2 != 0L) {
                  var9 = var2 - (var7 - var0) % var2;
                  var0 = var7 + (var2 - (var7 - var0) % var2);
                  var7 = EventLoop_commonKt.delayNanosToMillis(var9);
                  var5.L$0 = var4;
                  var5.J$0 = var0;
                  var5.J$1 = var2;
                  var5.label = 3;
                  var5 = var5;
                  if (DelayKt.delay(var7, (Continuation<? super Unit>)var33) === var12) {
                     return var12;
                  }
               } else {
                  var7 = EventLoop_commonKt.delayNanosToMillis(var9);
                  var5.L$0 = var4;
                  var5.J$0 = var0;
                  var5.J$1 = var2;
                  var5.label = 4;
                  var5 = var5;
                  if (DelayKt.delay(var7, (Continuation<? super Unit>)var33) === var12) {
                     return var12;
                  }
               }
            } else {
               var7 = EventLoop_commonKt.delayNanosToMillis(var9);
               var5.L$0 = var4;
               var5.J$0 = var0;
               var5.J$1 = var2;
               var5.label = 4;
               var5 = var5;
               if (DelayKt.delay(var7, (Continuation<? super Unit>)var33) === var12) {
                  return var12;
               }
            }
         }
      } else {
         var0 = var5.J$1;
         var2 = var5.J$0;
         var4 = var5.L$0 as SendChannel;
         ResultKt.throwOnFailure(var33);
         var2 = EventLoop_commonKt.delayToNanos(var2);
      }
   } else {
      ResultKt.throwOnFailure(var33);
      var33 = AbstractTimeSourceKt.getTimeSource();
      var var23: Long;
      if (var33 != null) {
         var23 = var33.nanoTime();
      } else {
         var23 = System.nanoTime();
      }

      var23 = var23 + EventLoop_commonKt.delayToNanos(var2);
      var5.L$0 = var4;
      var5.J$0 = var0;
      var5.J$1 = var23;
      var5.label = 1;
      if (DelayKt.delay(var2, var5) === var12) {
         return var12;
      }

      var0 = var23;
      var2 = EventLoop_commonKt.delayToNanos(var0);
   }

   while (true) {
      var0 += var2;
      var var36: Unit = Unit.INSTANCE;
      var5.L$0 = var4;
      var5.J$0 = var0;
      var5.J$1 = var2;
      var5.label = 2;
      if (var4.send(var36, var5) === var12) {
         return var12;
      }

      var33 = var5;
      var var19: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
      var var26: Long;
      if (var19 != null) {
         var26 = var19.nanoTime();
      } else {
         var26 = System.nanoTime();
      }

      var var31: Long = RangesKt.coerceAtLeast(var0 - var26, 0L);
      if (var31 == 0L) {
         if (var2 != 0L) {
            var31 = var2 - (var26 - var0) % var2;
            var0 = var26 + (var2 - (var26 - var0) % var2);
            var26 = EventLoop_commonKt.delayNanosToMillis(var31);
            var5.L$0 = var4;
            var5.J$0 = var0;
            var5.J$1 = var2;
            var5.label = 3;
            var5 = var5;
            if (DelayKt.delay(var26, var33) === var12) {
               return var12;
            }
         } else {
            var26 = EventLoop_commonKt.delayNanosToMillis(var31);
            var5.L$0 = var4;
            var5.J$0 = var0;
            var5.J$1 = var2;
            var5.label = 4;
            var5 = var5;
            if (DelayKt.delay(var26, var33) === var12) {
               return var12;
            }
         }
      } else {
         var26 = EventLoop_commonKt.delayNanosToMillis(var31);
         var5.L$0 = var4;
         var5.J$0 = var0;
         var5.J$1 = var2;
         var5.label = 4;
         var5 = var5;
         if (DelayKt.delay(var26, var33) === var12) {
            return var12;
         }
      }
   }
}

public fun ticker(delayMillis: Long, initialDelayMillis: Long, context: CoroutineContext, mode: TickerMode): ReceiveChannel<Unit> {
   var var6: Boolean;
   if (var0 >= 0L) {
      var6 = true;
   } else {
      var6 = false;
   }

   if (var6) {
      if (var2 >= 0L) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6) {
         return ProduceKt.produce(
            GlobalScope.INSTANCE,
            Dispatchers.getUnconfined().plus(var4),
            0,
            (new Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object>(var5, var0, var2, null) {
               final long $delayMillis;
               final long $initialDelayMillis;
               final TickerMode $mode;
               private Object L$0;
               int label;

               {
                  super(2, var6);
                  this.$mode = var1;
                  this.$delayMillis = var2;
                  this.$initialDelayMillis = var4;
               }

               @Override
               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$mode, this.$delayMillis, this.$initialDelayMillis, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(ProducerScope<? super Unit> var1, Continuation<? super Unit> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               @Override
               public final Object invokeSuspend(Object var1) {
                  var var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label != 0) {
                     if (this.label != 1 && this.label != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var var8: ProducerScope = this.L$0 as ProducerScope;
                     var var12: Int = WhenMappings.$EnumSwitchMapping$0[this.$mode.ordinal()];
                     if (var12 != 1) {
                        if (var12 == 2) {
                           var var3: Long = this.$delayMillis;
                           var var5: Long = this.$initialDelayMillis;
                           var var15: SendChannel = var8.getChannel();
                           var1 = this;
                           this.label = 2;
                           if (TickerChannelsKt.access$fixedDelayTicker(var3, var5, var15, var1) === var7) {
                              return var7;
                           }
                        }
                     } else {
                        var var13: Long = this.$delayMillis;
                        var var14: Long = this.$initialDelayMillis;
                        var var16: SendChannel = var8.getChannel();
                        var1 = this;
                        this.label = 1;
                        if (TickerChannelsKt.access$fixedPeriodTicker(var13, var14, var16, var1) === var7) {
                           return var7;
                        }
                     }
                  }

                  return Unit.INSTANCE;
               }
            }) as Function2<? super ProducerScope<? super Unit>, ? super Continuation<? super Unit>, ? extends Object>
         );
      } else {
         var var9: StringBuilder = new StringBuilder();
         var9.append("Expected non-negative initial delay, but has ");
         var9.append(var2);
         var9.append(" ms");
         throw new IllegalArgumentException(var9.toString().toString());
      }
   } else {
      var var8: StringBuilder = new StringBuilder();
      var8.append("Expected non-negative delay, but has ");
      var8.append(var0);
      var8.append(" ms");
      throw new IllegalArgumentException(var8.toString().toString());
   }
}

@JvmSynthetic
fun `ticker$default`(var0: Long, var2: Long, var4: CoroutineContext, var5: TickerMode, var6: Int, var7: Any): ReceiveChannel {
   if ((var6 and 2) != 0) {
      var2 = var0;
   }

   if ((var6 and 4) != 0) {
      var4 = EmptyCoroutineContext.INSTANCE;
   }

   if ((var6 and 8) != 0) {
      var5 = TickerMode.FIXED_PERIOD;
   }

   return ticker(var0, var2, var4, var5);
}

