package kotlinx.coroutines.flow

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.BroadcastChannel
import kotlinx.coroutines.channels.ChannelIterator
import kotlinx.coroutines.channels.ChannelsKt
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.flow.internal.ChannelFlowKt

@JvmSynthetic
// $VF: Class flags could not be determined
internal class FlowKt__ChannelsKt {
   @Deprecated(level = DeprecationLevel.ERROR, message = "'BroadcastChannel' is obsolete and all corresponding operators are deprecated in the favour of StateFlow and SharedFlow")
   @JvmStatic
   public fun <T> BroadcastChannel<T>.asFlow(): Flow<T> {
      return new Flow<T>(var0) {
         final BroadcastChannel $this_asFlow$inlined;

         {
            this.$this_asFlow$inlined = var1;
         }

         @Override
         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            var var3: Any = FlowKt.emitAll(var1, this.$this_asFlow$inlined.openSubscription(), var2);
            return if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var3 else Unit.INSTANCE;
         }
      };
   }

   @JvmStatic
   public fun <T> ReceiveChannel<T>.consumeAsFlow(): Flow<T> {
      return new ChannelAsFlow(var0, true, null, 0, null, 28, null);
   }

   @JvmStatic
   public suspend fun <T> FlowCollector<T>.emitAll(channel: ReceiveChannel<T>) {
      var var3: Any = emitAllImpl$FlowKt__ChannelsKt(var0, var1, true, var2);
      return if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var3 else Unit.INSTANCE;
   }

   @JvmStatic
   private suspend fun <T> FlowCollector<T>.emitAllImpl(channel: ReceiveChannel<T>, consume: Boolean) {
      label2908: {
         var var6: Any;
         label234: {
            if (var3 is <unrepresentable>) {
               var6 = var3 as <unrepresentable>;
               if (((var3 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
                  ((<unrepresentable>)var6).label += Integer.MIN_VALUE;
                  break label234;
               }
            }

            var6 = new ContinuationImpl(var3) {
               Object L$0;
               Object L$1;
               Object L$2;
               boolean Z$0;
               int label;
               Object result;

               {
                  super(var1);
               }

               @Override
               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return FlowKt__ChannelsKt.access$emitAllImpl$FlowKt__ChannelsKt(null, null, false, this);
               }
            };
         }

         label238: {
            var var5: Boolean;
            var var10000: java.lang.Throwable;
            label227: {
               var var9: Any = ((<unrepresentable>)var6).result;
               var var10: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var8: Any;
               var var512: Any;
               if (((<unrepresentable>)var6).label != 0) {
                  if (((<unrepresentable>)var6).label != 1) {
                     if (((<unrepresentable>)var6).label != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var2 = ((<unrepresentable>)var6).Z$0;
                     var var506: ChannelIterator = ((<unrepresentable>)var6).L$2 as ChannelIterator;
                     var0 = ((<unrepresentable>)var6).L$1 as ReceiveChannel;
                     var var7: FlowCollector = ((<unrepresentable>)var6).L$0 as FlowCollector;
                     var508 = var0;
                     var5 = ((<unrepresentable>)var6).Z$0;

                     try {
                        ResultKt.throwOnFailure(var9);
                     } catch (java.lang.Throwable var28) {
                        var10000 = var28;
                        break label227;
                     }

                     var8 = var7;
                     var1 = var0;
                     var512 = var506;
                  } else {
                     var2 = ((<unrepresentable>)var6).Z$0;
                     var var507: ChannelIterator = ((<unrepresentable>)var6).L$2 as ChannelIterator;
                     var0 = ((<unrepresentable>)var6).L$1 as ReceiveChannel;
                     var var513: FlowCollector = ((<unrepresentable>)var6).L$0 as FlowCollector;
                     var508 = var0;
                     var5 = ((<unrepresentable>)var6).Z$0;

                     try {
                        ResultKt.throwOnFailure(var9);
                     } catch (java.lang.Throwable var27) {
                        var10000 = var27;
                        break label227;
                     }

                     var508 = var0;
                     var5 = var2;

                     try {
                        if (!var9 as java.lang.Boolean) {
                           break label238;
                        }
                     } catch (java.lang.Throwable var19) {
                        var10000 = var19;
                        break label227;
                     }

                     var508 = var0;
                     var5 = var2;

                     try {
                        var8 = var507.next();
                     } catch (java.lang.Throwable var18) {
                        var10000 = var18;
                        break label227;
                     }

                     var508 = var0;
                     var5 = var2;

                     try {
                        ((<unrepresentable>)var6).L$0 = var513;
                     } catch (java.lang.Throwable var17) {
                        var10000 = var17;
                        break label227;
                     }

                     var508 = var0;
                     var5 = var2;

                     try {
                        ((<unrepresentable>)var6).L$1 = var0;
                     } catch (java.lang.Throwable var16) {
                        var10000 = var16;
                        break label227;
                     }

                     var508 = var0;
                     var5 = var2;

                     try {
                        ((<unrepresentable>)var6).L$2 = var507;
                     } catch (java.lang.Throwable var15) {
                        var10000 = var15;
                        break label227;
                     }

                     var508 = var0;
                     var5 = var2;

                     try {
                        ((<unrepresentable>)var6).Z$0 = var2;
                     } catch (java.lang.Throwable var14) {
                        var10000 = var14;
                        break label227;
                     }

                     var508 = var0;
                     var5 = var2;

                     try {
                        ((<unrepresentable>)var6).label = 2;
                     } catch (java.lang.Throwable var13) {
                        var10000 = var13;
                        break label227;
                     }

                     var508 = var0;
                     var5 = var2;

                     try {
                        var8 = var513.emit(var8, (Continuation<? super Unit>)var6);
                     } catch (java.lang.Throwable var12) {
                        var10000 = var12;
                        break label227;
                     }

                     if (var8 === var10) {
                        return var10;
                     }

                     var8 = var513;
                     var1 = var0;
                     var512 = var507;
                  }
               } else {
                  ResultKt.throwOnFailure(var9);
                  FlowKt.ensureActive((FlowCollector<?>)var0);
                  var508 = var1;
                  var5 = var2;

                  try {
                     var512 = ((ReceiveChannel)var1).iterator();
                  } catch (java.lang.Throwable var26) {
                     var10000 = var26;
                     break label227;
                  }

                  var8 = var0;
               }

               while (true) {
                  var508 = var1;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).L$0 = var8;
                  } catch (java.lang.Throwable var25) {
                     var10000 = var25;
                     break;
                  }

                  var508 = var1;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).L$1 = var1;
                  } catch (java.lang.Throwable var24) {
                     var10000 = var24;
                     break;
                  }

                  var508 = var1;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).L$2 = var512;
                  } catch (java.lang.Throwable var23) {
                     var10000 = var23;
                     break;
                  }

                  var508 = var1;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).Z$0 = var2;
                  } catch (java.lang.Throwable var22) {
                     var10000 = var22;
                     break;
                  }

                  var508 = var1;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).label = 1;
                  } catch (java.lang.Throwable var21) {
                     var10000 = var21;
                     break;
                  }

                  var508 = var1;
                  var5 = var2;

                  try {
                     var9 = ((ChannelIterator)var512).hasNext((Continuation<? super java.lang.Boolean>)var6);
                  } catch (java.lang.Throwable var20) {
                     var10000 = var20;
                     break;
                  }

                  if (var9 === var10) {
                     return var10;
                  }

                  var508 = var0;
                  var5 = var2;

                  try {
                     if (!var9 as java.lang.Boolean) {
                        break label238;
                     }
                  } catch (java.lang.Throwable var29) {
                     var10000 = var29;
                     break;
                  }

                  var508 = var0;
                  var5 = var2;

                  try {
                     var8 = ((ChannelIterator)var1).next();
                  } catch (java.lang.Throwable var30) {
                     var10000 = var30;
                     break;
                  }

                  var508 = var0;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).L$0 = var512;
                  } catch (java.lang.Throwable var31) {
                     var10000 = var31;
                     break;
                  }

                  var508 = var0;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).L$1 = var0;
                  } catch (java.lang.Throwable var32) {
                     var10000 = var32;
                     break;
                  }

                  var508 = var0;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).L$2 = var1;
                  } catch (java.lang.Throwable var33) {
                     var10000 = var33;
                     break;
                  }

                  var508 = var0;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).Z$0 = var2;
                  } catch (java.lang.Throwable var34) {
                     var10000 = var34;
                     break;
                  }

                  var508 = var0;
                  var5 = var2;

                  try {
                     ((<unrepresentable>)var6).label = 2;
                  } catch (java.lang.Throwable var35) {
                     var10000 = var35;
                     break;
                  }

                  var508 = var0;
                  var5 = var2;

                  try {
                     var8 = ((FlowCollector<Object>)var512).emit(var8, (Continuation<? super Unit>)var6);
                  } catch (java.lang.Throwable var36) {
                     var10000 = var36;
                     break;
                  }

                  if (var8 === var10) {
                     return var10;
                  }

                  var var511: Any = var1;
                  var8 = var512;
                  var1 = var0;
                  var512 = var511;
               }
            }

            var var505: java.lang.Throwable = var10000;

            try {
               throw var505;
            } catch (java.lang.Throwable var11) {
               if (var5) {
                  ChannelsKt.cancelConsumed((ReceiveChannel<?>)var508, var10000);
               }
            }
         }

         if (var2) {
            ChannelsKt.cancelConsumed((ReceiveChannel<?>)var0, null);
         }

         return Unit.INSTANCE;
      }
   }

   @JvmStatic
   public fun <T> Flow<T>.produceIn(scope: CoroutineScope): ReceiveChannel<T> {
      return ChannelFlowKt.asChannelFlow(var0).produceImpl(var1);
   }

   @JvmStatic
   public fun <T> ReceiveChannel<T>.receiveAsFlow(): Flow<T> {
      return new ChannelAsFlow(var0, false, null, 0, null, 28, null);
   }
}
