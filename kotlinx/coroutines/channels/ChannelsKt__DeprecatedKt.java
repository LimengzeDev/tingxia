package kotlinx.coroutines.channels

import java.util.HashSet
import java.util.LinkedHashSet
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlinx.coroutines.GlobalScope

@JvmSynthetic
// $VF: Class flags could not be determined
internal class ChannelsKt__DeprecatedKt {
   @JvmStatic
   internal fun ReceiveChannel<*>.consumes(): (Throwable?) -> Unit {
      return (new Function1<java.lang.Throwable, Unit>(var0) {
         final ReceiveChannel<?> $this_consumes;

         {
            super(1);
            this.$this_consumes = var1;
         }

         public final void invoke(java.lang.Throwable var1) {
            ChannelsKt.cancelConsumed(this.$this_consumes, var1);
         }
      }) as Function1<java.lang.Throwable, Unit>;
   }

   @JvmStatic
   internal fun consumesAll(vararg channels: ReceiveChannel<*>): (Throwable?) -> Unit {
      return (
         new Function1<java.lang.Throwable, Unit>(var0) {
            final ReceiveChannel<?>[] $channels;

            {
               super(1);
               this.$channels = var1;
            }

            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            public final void invoke(java.lang.Throwable var1) {
               var var6: Array<ReceiveChannel> = this.$channels;
               var var3: Int = this.$channels.length;
               var var4: java.lang.Throwable = null;

               for (int var2 = 0; var2 < var3; var2++) {
                  var var5: ReceiveChannel = var6[var2];

                  try {
                     ChannelsKt.cancelConsumed(var5, var1);
                  } catch (java.lang.Throwable var7) {
                     if (var4 == null) {
                        var4 = var7;
                     } else {
                        ExceptionsKt.addSuppressed(var4, var7);
                     }
                     continue;
                  }
               }

               if (var4 != null) {
                  throw var4;
               }
            }
         }
      ) as Function1<java.lang.Throwable, Unit>;
   }

   @JvmStatic
   internal fun <E, K> ReceiveChannel<E>.distinctBy(context: CoroutineContext, selector: (E, Continuation<K>) -> Any?): ReceiveChannel<E> {
      return ProduceKt.produce$default(
         GlobalScope.INSTANCE,
         var1,
         0,
         null,
         ChannelsKt.consumes(var0),
         (new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var0, var2, null) {
            final Function2<E, Continuation<? super K>, Object> $selector;
            final ReceiveChannel<E> $this_distinctBy;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
               super(2, var3);
               this.$this_distinctBy = var1;
               this.$selector = var2;
            }

            @Override
            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(this.$this_distinctBy, this.$selector, var2);
               var3.L$0 = var1;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            @Override
            public final Object invokeSuspend(Object var1) {
               var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var4: HashSet;
               var var6: <unrepresentable>;
               var var25: ProducerScope;
               if (this.label != 0) {
                  if (this.label != 1) {
                     if (this.label != 2) {
                        if (this.label != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var var8: Any = this.L$3;
                        var var5: ChannelIterator = this.L$2 as ChannelIterator;
                        var4 = this.L$1 as HashSet;
                        var var7: ProducerScope = this.L$0 as ProducerScope;
                        ResultKt.throwOnFailure(var1);
                        var6 = this;
                        var4.add(var8);
                        var1 = var5;
                        var25 = var7;
                     } else {
                        var var46: Any = this.L$3;
                        var var9: ChannelIterator = this.L$2 as ChannelIterator;
                        var var32: HashSet = this.L$1 as HashSet;
                        var var21: ProducerScope = this.L$0 as ProducerScope;
                        ResultKt.throwOnFailure(var1);
                        if (!var32.contains(var1)) {
                           var var54: Continuation = this;
                           this.L$0 = var21;
                           this.L$1 = var32;
                           this.L$2 = var9;
                           this.L$3 = var1;
                           this.label = 3;
                           if (var21.send(var46, var54) === var3) {
                              return var3;
                           }

                           var6 = this;
                           var4 = var32;
                           var3 = var3;
                           var32.add(var1);
                           var1 = var9;
                           var25 = var21;
                        } else {
                           var1 = var9;
                           var3 = var3;
                           var4 = var32;
                           var25 = var21;
                           var6 = this;
                        }
                     }
                  } else {
                     var var49: ChannelIterator = this.L$2 as ChannelIterator;
                     var4 = this.L$1 as HashSet;
                     var var34: ProducerScope = this.L$0 as ProducerScope;
                     ResultKt.throwOnFailure(var1);
                     if (!var1 as java.lang.Boolean) {
                        return Unit.INSTANCE;
                     }

                     var var50: Any = var49.next();
                     var1 = this.$selector;
                     this.L$0 = var34;
                     this.L$1 = var4;
                     this.L$2 = var49;
                     this.L$3 = var50;
                     this.label = 2;
                     var1 = var1.invoke(var50, this);
                     if (var1 === var3) {
                        return var3;
                     }

                     if (!var4.contains(var1)) {
                        var var57: Continuation = this;
                        this.L$0 = var34;
                        this.L$1 = var4;
                        this.L$2 = var49;
                        this.L$3 = var1;
                        this.label = 3;
                        if (var34.send(var50, var57) === var3) {
                           return var3;
                        }

                        var6 = this;
                        var4 = var4;
                        var3 = var3;
                        var4.add(var1);
                        var1 = var49;
                        var25 = var34;
                     } else {
                        var1 = var49;
                        var3 = var3;
                        var4 = var4;
                        var25 = var34;
                        var6 = this;
                     }
                  }
               } else {
                  ResultKt.throwOnFailure(var1);
                  var25 = this.L$0 as ProducerScope;
                  var4 = new HashSet();
                  var1 = this.$this_distinctBy.iterator();
                  var6 = this;
               }

               while (true) {
                  var var42: Continuation = var6;
                  var6.L$0 = var25;
                  var6.L$1 = var4;
                  var6.L$2 = var1;
                  var6.L$3 = null;
                  var6.label = 1;
                  var var59: Any = var1.hasNext(var42);
                  if (var59 === var3) {
                     return var3;
                  }

                  if (!var59 as java.lang.Boolean) {
                     return Unit.INSTANCE;
                  }

                  var var52: Any = var1.next();
                  var var15: Function2 = var6.$selector;
                  var6.L$0 = var25;
                  var6.L$1 = var4;
                  var6.L$2 = var1;
                  var6.L$3 = var52;
                  var6.label = 2;
                  var1 = var15.invoke(var52, var6);
                  if (var1 === var3) {
                     return var3;
                  }

                  if (!var4.contains(var1)) {
                     var59 = var6;
                     var6.L$0 = var25;
                     var6.L$1 = var4;
                     var6.L$2 = var1;
                     var6.L$3 = var1;
                     var6.label = 3;
                     if (var25.send(var52, (Continuation<? super Unit>)var59) === var3) {
                        return var3;
                     }

                     var59 = var4;
                     var6 = var6;
                     var4 = var4;
                     var3 = var3;
                     (var59 as java.util.Collection).add(var1);
                     var1 = var1;
                     var25 = var25;
                  } else {
                     var1 = var1;
                     var3 = var3;
                     var4 = var4;
                     var25 = var25;
                     var6 = var6;
                  }
               }
            }
         }) as Function2,
         6,
         null
      );
   }

   @JvmStatic
   internal fun <E> ReceiveChannel<E>.filter(context: CoroutineContext, predicate: (E, Continuation<Boolean>) -> Any?): ReceiveChannel<E> {
      return ProduceKt.produce$default(
         GlobalScope.INSTANCE,
         var1,
         0,
         null,
         ChannelsKt.consumes(var0),
         (new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var0, var2, null) {
            final Function2<E, Continuation<? super java.lang.Boolean>, Object> $predicate;
            final ReceiveChannel<E> $this_filter;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
               super(2, var3);
               this.$this_filter = var1;
               this.$predicate = var2;
            }

            @Override
            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(this.$this_filter, this.$predicate, var2);
               var3.L$0 = var1;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            @Override
            public final Object invokeSuspend(Object var1) {
               var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var4: ProducerScope;
               var var19: <unrepresentable>;
               if (this.label != 0) {
                  if (this.label != 1) {
                     if (this.label != 2) {
                        if (this.label != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var var5: ChannelIterator = this.L$1 as ChannelIterator;
                        var4 = this.L$0 as ProducerScope;
                        ResultKt.throwOnFailure(var1);
                        var1 = var5;
                        var19 = this;
                     } else {
                        var var7: Any = this.L$2;
                        var var20: ChannelIterator = this.L$1 as ChannelIterator;
                        var var6: ProducerScope = this.L$0 as ProducerScope;
                        ResultKt.throwOnFailure(var1);
                        if (var1 as java.lang.Boolean) {
                           var1 = this;
                           this.L$0 = var6;
                           this.L$1 = var20;
                           this.L$2 = null;
                           this.label = 3;
                           if (var6.send(var7, var1) === var3) {
                              return var3;
                           }
                        }

                        var3 = var3;
                        var1 = var20;
                        var4 = var6;
                        var19 = this;
                     }
                  } else {
                     var var21: ChannelIterator = this.L$1 as ChannelIterator;
                     var var23: ProducerScope = this.L$0 as ProducerScope;
                     ResultKt.throwOnFailure(var1);
                     if (!var1 as java.lang.Boolean) {
                        return Unit.INSTANCE;
                     }

                     var var27: Any = var21.next();
                     var1 = this.$predicate;
                     this.L$0 = var23;
                     this.L$1 = var21;
                     this.L$2 = var27;
                     this.label = 2;
                     var1 = var1.invoke(var27, this);
                     if (var1 === var3) {
                        return var3;
                     }

                     if (var1 as java.lang.Boolean) {
                        var1 = this;
                        this.L$0 = var23;
                        this.L$1 = var21;
                        this.L$2 = null;
                        this.label = 3;
                        if (var23.send(var27, var1) === var3) {
                           return var3;
                        }
                     }

                     var3 = var3;
                     var1 = var21;
                     var4 = var23;
                     var19 = this;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);
                  var4 = this.L$0 as ProducerScope;
                  var1 = this.$this_filter.iterator();
                  var19 = this;
               }

               while (true) {
                  var var24: Continuation = var19;
                  var19.L$0 = var4;
                  var19.L$1 = var1;
                  var19.L$2 = null;
                  var19.label = 1;
                  var24 = (Continuation)var1.hasNext(var24);
                  if (var24 === var3) {
                     return var3;
                  }

                  if (!var24 as java.lang.Boolean) {
                     return Unit.INSTANCE;
                  }

                  var var29: Any = var1.next();
                  var var14: Function2 = var19.$predicate;
                  var19.L$0 = var4;
                  var19.L$1 = var1;
                  var19.L$2 = var29;
                  var19.label = 2;
                  var1 = var14.invoke(var29, var19);
                  if (var1 === var3) {
                     return var3;
                  }

                  if (var1 as java.lang.Boolean) {
                     var var16: Continuation = var19;
                     var19.L$0 = var4;
                     var19.L$1 = var1;
                     var19.L$2 = null;
                     var19.label = 3;
                     if (var4.send(var29, var16) === var3) {
                        return var3;
                     }
                  }

                  var3 = var3;
                  var1 = var1;
                  var4 = var4;
                  var19 = var19;
               }
            }
         }) as Function2,
         6,
         null
      );
   }

   @JvmStatic
   internal fun <E : Any> ReceiveChannel<E?>.filterNotNull(): ReceiveChannel<E> {
      var0 = ChannelsKt.filter$default(var0, null, (new Function2<E, Continuation<? super java.lang.Boolean>, Object>(null) {
         Object L$0;
         int label;

         {
            super(2, var1);
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(E var1, Continuation<? super java.lang.Boolean> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               var var2: Boolean;
               if (this.L$0 != null) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               return Boxing.boxBoolean(var2);
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }) as Function2, 1, null);
      return var0;
   }

   @JvmStatic
   internal fun <E, R> ReceiveChannel<E>.map(context: CoroutineContext, transform: (E, Continuation<R>) -> Any?): ReceiveChannel<R> {
      return ProduceKt.produce$default(
         GlobalScope.INSTANCE,
         var1,
         0,
         null,
         ChannelsKt.consumes(var0),
         (new Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object>(var0, var2, null) {
            final ReceiveChannel<E> $this_map;
            final Function2<E, Continuation<? super R>, Object> $transform;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            {
               super(2, var3);
               this.$this_map = var1;
               this.$transform = var2;
            }

            @Override
            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(this.$this_map, this.$transform, var2);
               var3.L$0 = var1;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(ProducerScope<? super R> var1, Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Irreducible bytecode was duplicated to produce valid code
            @Override
            public final Object invokeSuspend(Object var1) {
               var var3: Any;
               label375: {
                  var var10000: java.lang.Throwable;
                  label378: {
                     var var1388: Any;
                     label373: {
                        var var7: Any;
                        label372: {
                           var var11: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           var var4: ChannelIterator;
                           var var1391: Any;
                           var var1394: Any;
                           var var1395: Any;
                           if (this.label != 0) {
                              if (this.label != 1) {
                                 if (this.label != 2) {
                                    if (this.label != 3) {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    var4 = this.L$3 as ChannelIterator;
                                    var1388 = this.L$2 as ReceiveChannel;
                                    var var8: Function2 = this.L$1 as Function2;
                                    var7 = this.L$0 as ProducerScope;
                                    var3 = var1388;

                                    try {
                                       ResultKt.throwOnFailure(var1);
                                    } catch (java.lang.Throwable var29) {
                                       var10000 = var29;
                                       break label378;
                                    }

                                    var1391 = this;
                                    var1 = (ReceiveChannel)var1388;
                                    var1388 = var8;
                                 } else {
                                    var1395 = this.L$4 as ProducerScope;
                                    var var1393: ChannelIterator = this.L$3 as ChannelIterator;
                                    var3 = this.L$2 as ReceiveChannel;
                                    var var1390: Function2 = this.L$1 as Function2;
                                    var1388 = this.L$0 as ProducerScope;
                                    var7 = var3;

                                    try {
                                       ResultKt.throwOnFailure(var1);
                                    } catch (java.lang.Throwable var39) {
                                       var10000 = var39;
                                       break label372;
                                    }

                                    var7 = var3;

                                    try {
                                       ((<unrepresentable>)var1385).L$0 = var1388;
                                    } catch (java.lang.Throwable var38) {
                                       var10000 = var38;
                                       break label372;
                                    }

                                    var7 = var3;

                                    try {
                                       ((<unrepresentable>)var1385).L$1 = var1390;
                                    } catch (java.lang.Throwable var37) {
                                       var10000 = var37;
                                       break label372;
                                    }

                                    var7 = var3;

                                    try {
                                       ((<unrepresentable>)var1385).L$2 = var3;
                                    } catch (java.lang.Throwable var36) {
                                       var10000 = var36;
                                       break label372;
                                    }

                                    var7 = var3;

                                    try {
                                       ((<unrepresentable>)var1385).L$3 = var1393;
                                    } catch (java.lang.Throwable var35) {
                                       var10000 = var35;
                                       break label372;
                                    }

                                    var7 = var3;

                                    try {
                                       ((<unrepresentable>)var1385).L$4 = null;
                                    } catch (java.lang.Throwable var34) {
                                       var10000 = var34;
                                       break label372;
                                    }

                                    var7 = var3;

                                    try {
                                       ((<unrepresentable>)var1385).label = 3;
                                    } catch (java.lang.Throwable var33) {
                                       var10000 = var33;
                                       break label372;
                                    }

                                    var7 = var3;

                                    try {
                                       var1 = var1395.send(var1, (Continuation<? super Unit>)var1385);
                                    } catch (java.lang.Throwable var32) {
                                       var10000 = var32;
                                       break label372;
                                    }

                                    if (var1 === var11) {
                                       return var11;
                                    }

                                    var1 = (ReceiveChannel)var3;
                                    var7 = var1388;
                                    var4 = var1393;
                                    var1388 = var1390;
                                    var1391 = var1385;
                                 }

                                 var3 = var1;

                                 try {
                                    var1391.L$0 = var7;
                                 } catch (java.lang.Throwable var19) {
                                    var10000 = var19;
                                    break label378;
                                 }

                                 var3 = var1;

                                 try {
                                    var1391.L$1 = var1388;
                                 } catch (java.lang.Throwable var18) {
                                    var10000 = var18;
                                    break label378;
                                 }

                                 var3 = var1;

                                 try {
                                    var1391.L$2 = var1;
                                 } catch (java.lang.Throwable var17) {
                                    var10000 = var17;
                                    break label378;
                                 }

                                 var3 = var1;

                                 try {
                                    var1391.L$3 = var4;
                                 } catch (java.lang.Throwable var16) {
                                    var10000 = var16;
                                    break label378;
                                 }

                                 var3 = var1;

                                 try {
                                    var1391.label = 1;
                                 } catch (java.lang.Throwable var15) {
                                    var10000 = var15;
                                    break label378;
                                 }

                                 var3 = var1;

                                 try {
                                    var1395 = (ProducerScope)var4.hasNext(var1391);
                                 } catch (java.lang.Throwable var14) {
                                    var10000 = var14;
                                    break label378;
                                 }

                                 if (var1395 === var11) {
                                    return var11;
                                 }

                                 var1394 = var1391;
                                 var1391 = var1388;
                                 var1388 = var1;
                              } else {
                                 var4 = this.L$3 as ChannelIterator;
                                 var1388 = this.L$2 as ReceiveChannel;
                                 var1391 = this.L$1 as Function2;
                                 var7 = this.L$0 as ProducerScope;
                                 var3 = var1388;

                                 try {
                                    ResultKt.throwOnFailure(var1);
                                 } catch (java.lang.Throwable var30) {
                                    var10000 = var30;
                                    break label378;
                                 }

                                 var1394 = this;
                                 var1395 = (ProducerScope)var1;
                              }
                           } else {
                              ResultKt.throwOnFailure(var1);
                              var7 = this.L$0 as ProducerScope;
                              var1 = this.$this_map;
                              var1388 = this.$transform;
                              var3 = this.$this_map;

                              try {
                                 var4 = var1.iterator();
                              } catch (java.lang.Throwable var28) {
                                 var10000 = var28;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1391.L$0 = var7;
                              } catch (java.lang.Throwable var47) {
                                 var10000 = var47;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1391.L$1 = var1388;
                              } catch (java.lang.Throwable var48) {
                                 var10000 = var48;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1391.L$2 = var1;
                              } catch (java.lang.Throwable var49) {
                                 var10000 = var49;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1391.L$3 = var4;
                              } catch (java.lang.Throwable var50) {
                                 var10000 = var50;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1391.label = 1;
                              } catch (java.lang.Throwable var51) {
                                 var10000 = var51;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1395 = (ProducerScope)var4.hasNext(var1391);
                              } catch (java.lang.Throwable var52) {
                                 var10000 = var52;
                                 break label378;
                              }

                              if (var1395 === var11) {
                                 return var11;
                              }

                              var1394 = var1391;
                              var1391 = var1388;
                              var1388 = var1;
                           }

                           while (true) {
                              var3 = var1388;

                              try {
                                 if (!var1395 as java.lang.Boolean) {
                                    break label373;
                                 }
                              } catch (java.lang.Throwable var31) {
                                 var10000 = var31;
                                 break label378;
                              }

                              var3 = var1388;

                              try {
                                 var1 = var4.next();
                              } catch (java.lang.Throwable var27) {
                                 var10000 = var27;
                                 break label378;
                              }

                              var3 = var1388;

                              try {
                                 ((<unrepresentable>)var1394).L$0 = var7;
                              } catch (java.lang.Throwable var26) {
                                 var10000 = var26;
                                 break label378;
                              }

                              var3 = var1388;

                              try {
                                 ((<unrepresentable>)var1394).L$1 = var1391;
                              } catch (java.lang.Throwable var25) {
                                 var10000 = var25;
                                 break label378;
                              }

                              var3 = var1388;

                              try {
                                 ((<unrepresentable>)var1394).L$2 = var1388;
                              } catch (java.lang.Throwable var24) {
                                 var10000 = var24;
                                 break label378;
                              }

                              var3 = var1388;

                              try {
                                 ((<unrepresentable>)var1394).L$3 = var4;
                              } catch (java.lang.Throwable var23) {
                                 var10000 = var23;
                                 break label378;
                              }

                              var3 = var1388;

                              try {
                                 ((<unrepresentable>)var1394).L$4 = var7;
                              } catch (java.lang.Throwable var22) {
                                 var10000 = var22;
                                 break label378;
                              }

                              var3 = var1388;

                              try {
                                 ((<unrepresentable>)var1394).label = 2;
                              } catch (java.lang.Throwable var21) {
                                 var10000 = var21;
                                 break label378;
                              }

                              var3 = var1388;

                              try {
                                 var1 = var1391.invoke(var1, var1394);
                              } catch (java.lang.Throwable var20) {
                                 var10000 = var20;
                                 break label378;
                              }

                              if (var1 === var11) {
                                 return var11;
                              }

                              var7 = var1388;

                              try {
                                 var4.L$0 = var1388;
                              } catch (java.lang.Throwable var40) {
                                 var10000 = var40;
                                 break;
                              }

                              var7 = var1388;

                              try {
                                 var4.L$1 = var1391;
                              } catch (java.lang.Throwable var41) {
                                 var10000 = var41;
                                 break;
                              }

                              var7 = var1388;

                              try {
                                 var4.L$2 = var3;
                              } catch (java.lang.Throwable var42) {
                                 var10000 = var42;
                                 break;
                              }

                              var7 = var1388;

                              try {
                                 var4.L$3 = var1394;
                              } catch (java.lang.Throwable var43) {
                                 var10000 = var43;
                                 break;
                              }

                              var7 = var1388;

                              try {
                                 var4.L$4 = null;
                              } catch (java.lang.Throwable var44) {
                                 var10000 = var44;
                                 break;
                              }

                              var7 = var1388;

                              try {
                                 var4.label = 3;
                              } catch (java.lang.Throwable var45) {
                                 var10000 = var45;
                                 break;
                              }

                              var7 = var1388;

                              try {
                                 var1 = var1395.send(var1, var4);
                              } catch (java.lang.Throwable var46) {
                                 var10000 = var46;
                                 break;
                              }

                              if (var1 === var11) {
                                 return var11;
                              }

                              var3 = var1;

                              try {
                                 var1391.L$0 = var7;
                              } catch (java.lang.Throwable var53) {
                                 var10000 = var53;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1391.L$1 = var1388;
                              } catch (java.lang.Throwable var54) {
                                 var10000 = var54;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1391.L$2 = var1;
                              } catch (java.lang.Throwable var55) {
                                 var10000 = var55;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1391.L$3 = var4;
                              } catch (java.lang.Throwable var56) {
                                 var10000 = var56;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1391.label = 1;
                              } catch (java.lang.Throwable var57) {
                                 var10000 = var57;
                                 break label378;
                              }

                              var3 = var1;

                              try {
                                 var1395 = (ProducerScope)var4.hasNext(var1391);
                              } catch (java.lang.Throwable var58) {
                                 var10000 = var58;
                                 break label378;
                              }

                              if (var1395 === var11) {
                                 return var11;
                              }

                              var1394 = var1391;
                              var1391 = var1388;
                              var1388 = var1;
                           }
                        }

                        var1 = var10000;
                        var3 = var7;
                        break label375;
                     }

                     var3 = var1388;

                     try {
                        ;
                     } catch (java.lang.Throwable var13) {
                        var10000 = var13;
                        break label378;
                     }

                     ChannelsKt.cancelConsumed((ReceiveChannel<?>)var1388, null);
                     return Unit.INSTANCE;
                  }

                  var1 = var10000;
               }

               label137:
               try {
                  throw var1;
               } catch (java.lang.Throwable var12) {
                  ChannelsKt.cancelConsumed((ReceiveChannel<?>)var3, var1);
               }
            }
         }) as Function2,
         6,
         null
      );
   }

   @JvmStatic
   internal fun <E, R> ReceiveChannel<E>.mapIndexed(context: CoroutineContext, transform: (Int, E, Continuation<R>) -> Any?): ReceiveChannel<R> {
      return ProduceKt.produce$default(
         GlobalScope.INSTANCE,
         var1,
         0,
         null,
         ChannelsKt.consumes(var0),
         (new Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object>(var0, var2, null) {
            final ReceiveChannel<E> $this_mapIndexed;
            final Function3<Integer, E, Continuation<? super R>, Object> $transform;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
               super(2, var3);
               this.$this_mapIndexed = var1;
               this.$transform = var2;
            }

            @Override
            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(this.$this_mapIndexed, this.$transform, var2);
               var3.L$0 = var1;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(ProducerScope<? super R> var1, Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            @Override
            public final Object invokeSuspend(Object var1) {
               var var9: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var5: ProducerScope;
               var var15: Int;
               var var17: ChannelIterator;
               var var20: <unrepresentable>;
               var var24: Any;
               if (this.label != 0) {
                  if (this.label != 1) {
                     var var16: <unrepresentable>;
                     if (this.label != 2) {
                        if (this.label != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var15 = this.I$0;
                        var17 = this.L$1 as ChannelIterator;
                        var5 = this.L$0 as ProducerScope;
                        ResultKt.throwOnFailure(var1);
                        var1 = var17;
                        var16 = this;
                     } else {
                        var15 = this.I$0;
                        var24 = this.L$2 as ProducerScope;
                        var var6: ChannelIterator = this.L$1 as ChannelIterator;
                        var5 = this.L$0 as ProducerScope;
                        ResultKt.throwOnFailure(var1);
                        var16 = this;
                        var var8: Continuation = this;
                        this.L$0 = var5;
                        this.L$1 = var6;
                        this.L$2 = null;
                        this.I$0 = var15;
                        this.label = 3;
                        if (((ProducerScope<Object>)var24).send(var1, var8) === var9) {
                           return var9;
                        }

                        var1 = var6;
                     }

                     var var19: Continuation = var16;
                     var16.L$0 = var5;
                     var16.L$1 = var1;
                     var16.I$0 = var15;
                     var16.label = 1;
                     var24 = var1.hasNext(var19);
                     if (var24 === var9) {
                        return var9;
                     }

                     var20 = var16;
                     var17 = var1;
                  } else {
                     var15 = this.I$0;
                     var17 = this.L$1 as ChannelIterator;
                     var5 = this.L$0 as ProducerScope;
                     ResultKt.throwOnFailure(var1);
                     var20 = this;
                     var24 = var1;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);
                  var5 = this.L$0 as ProducerScope;
                  var15 = 0;
                  var1 = this.$this_mapIndexed.iterator();
                  var var21: Continuation = this;
                  this.L$0 = var5;
                  this.L$1 = var1;
                  this.I$0 = 0;
                  this.label = 1;
                  var24 = var1.hasNext(var21);
                  if (var24 === var9) {
                     return var9;
                  }

                  var20 = this;
                  var17 = var1;
               }

               while ((java.lang.Boolean)var24) {
                  var1 = var17.next();
                  var var26: Function3 = var20.$transform;
                  var var3: Int = var15 + 1;
                  var24 = Boxing.boxInt(var15);
                  var20.L$0 = var5;
                  var20.L$1 = var17;
                  var20.L$2 = var5;
                  var20.I$0 = var3;
                  var20.label = 2;
                  var1 = var26.invoke(var24, var1, var20);
                  if (var1 === var9) {
                     return var9;
                  }

                  var15 = var3;
                  var var28: Continuation = var20;
                  var20.L$0 = var5;
                  var20.L$1 = var17;
                  var20.L$2 = null;
                  var20.I$0 = var3;
                  var20.label = 3;
                  if (var5.send(var1, var28) === var9) {
                     return var9;
                  }

                  var var23: Continuation = var20;
                  var20.L$0 = var5;
                  var20.L$1 = var17;
                  var20.I$0 = var3;
                  var20.label = 1;
                  var24 = var17.hasNext(var23);
                  if (var24 === var9) {
                     return var9;
                  }

                  var20 = var20;
                  var17 = var17;
               }

               return Unit.INSTANCE;
            }
         }) as Function2,
         6,
         null
      );
   }

   @JvmStatic
   internal suspend fun <E, C : SendChannel<E>> ReceiveChannel<E>.toChannel(destination: C): C {
      label212: {
         if (var2 is <unrepresentable>) {
            var var4: <unrepresentable> = var2 as <unrepresentable>;
            if ((var2.label and Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var2 = var4;
               break label212;
            }
         }

         var2 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            {
               super(var1);
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.toChannel(null, null, this as Continuation<? super C>);
            }
         };
      }

      label206: {
         var var10000: java.lang.Throwable;
         label215: {
            var var447: Any;
            label204: {
               label203: {
                  var var5: Any = var2.result;
                  var var9: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var6: Any;
                  if (var2.label != 0) {
                     if (var2.label != 1) {
                        if (var2.label != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var var8: ChannelIterator = var2.L$2 as ChannelIterator;
                        var6 = var2.L$1 as ReceiveChannel;
                        var var7: SendChannel = var2.L$0 as SendChannel;
                        var0 = var6;

                        try {
                           ResultKt.throwOnFailure(var5);
                        } catch (java.lang.Throwable var19) {
                           var10000 = var19;
                           break label215;
                        }

                        var0 = var6;
                        var1 = var7;
                        var2 = var5;
                        var5 = var8;
                     } else {
                        var6 = var2.L$2 as ChannelIterator;
                        var1 = var2.L$1 as ReceiveChannel;
                        var447 = var2.L$0 as SendChannel;
                        var0 = var1;

                        try {
                           ResultKt.throwOnFailure(var5);
                        } catch (java.lang.Throwable var20) {
                           var10000 = var20;
                           break label215;
                        }

                        var0 = var1;

                        try {
                           if (!var5 as java.lang.Boolean) {
                              break label204;
                           }
                        } catch (java.lang.Throwable var28) {
                           var10000 = var28;
                           break label215;
                        }

                        var0 = var1;

                        var var10: Any;
                        try {
                           var10 = var6.next();
                        } catch (java.lang.Throwable var29) {
                           var10000 = var29;
                           break label215;
                        }

                        var0 = var1;

                        try {
                           var2.L$0 = var447;
                        } catch (java.lang.Throwable var30) {
                           var10000 = var30;
                           break label215;
                        }

                        var0 = var1;

                        try {
                           var2.L$1 = var1;
                        } catch (java.lang.Throwable var31) {
                           var10000 = var31;
                           break label215;
                        }

                        var0 = var1;

                        try {
                           var2.L$2 = var6;
                        } catch (java.lang.Throwable var32) {
                           var10000 = var32;
                           break label215;
                        }

                        var0 = var1;

                        try {
                           var2.label = 2;
                        } catch (java.lang.Throwable var33) {
                           var10000 = var33;
                           break label215;
                        }

                        var6 = (ChannelIterator)var1;
                        var0 = var1;

                        try {
                           if (((SendChannel<Object>)var447).send(var10, var2) === var9) {
                              return var9;
                           }
                        } catch (java.lang.Throwable var34) {
                           var10000 = var34;
                           break label215;
                        }

                        var0 = var1;
                        var1 = var447;
                        var2 = var2;
                        var5 = var6;
                     }
                  } else {
                     ResultKt.throwOnFailure(var5);
                     var447 = var0;

                     try {
                        var5 = ((ReceiveChannel)var0).iterator();
                     } catch (java.lang.Throwable var27) {
                        var10000 = var27;
                        break label203;
                     }
                  }

                  while (true) {
                     var447 = var0;

                     try {
                        var2.L$0 = var1;
                     } catch (java.lang.Throwable var26) {
                        var10000 = var26;
                        break;
                     }

                     var447 = var0;

                     try {
                        var2.L$1 = var0;
                     } catch (java.lang.Throwable var25) {
                        var10000 = var25;
                        break;
                     }

                     var447 = var0;

                     try {
                        var2.L$2 = var5;
                     } catch (java.lang.Throwable var24) {
                        var10000 = var24;
                        break;
                     }

                     var447 = var0;

                     try {
                        var2.label = 1;
                     } catch (java.lang.Throwable var23) {
                        var10000 = var23;
                        break;
                     }

                     var447 = var0;

                     var var450: Any;
                     try {
                        var450 = ((ChannelIterator)var5).hasNext(var2);
                     } catch (java.lang.Throwable var22) {
                        var10000 = var22;
                        break;
                     }

                     if (var450 === var9) {
                        return var9;
                     }

                     var0 = var1;

                     try {
                        if (!var5 as java.lang.Boolean) {
                           break label204;
                        }
                     } catch (java.lang.Throwable var21) {
                        var10000 = var21;
                        break label215;
                     }

                     var0 = var1;

                     var var453: Any;
                     try {
                        var453 = var6.next();
                     } catch (java.lang.Throwable var18) {
                        var10000 = var18;
                        break label215;
                     }

                     var0 = var1;

                     try {
                        var2.L$0 = var447;
                     } catch (java.lang.Throwable var17) {
                        var10000 = var17;
                        break label215;
                     }

                     var0 = var1;

                     try {
                        var2.L$1 = var1;
                     } catch (java.lang.Throwable var16) {
                        var10000 = var16;
                        break label215;
                     }

                     var0 = var1;

                     try {
                        var2.L$2 = var6;
                     } catch (java.lang.Throwable var15) {
                        var10000 = var15;
                        break label215;
                     }

                     var0 = var1;

                     try {
                        var2.label = 2;
                     } catch (java.lang.Throwable var14) {
                        var10000 = var14;
                        break label215;
                     }

                     var var452: Any = var6;
                     var6 = (ChannelIterator)var1;
                     var0 = var1;

                     try {
                        if (((SendChannel<Object>)var447).send(var453, var2) === var9) {
                           return var9;
                        }
                     } catch (java.lang.Throwable var13) {
                        var10000 = var13;
                        break label215;
                     }

                     var0 = var1;
                     var1 = var447;
                     var2 = var2;
                     var5 = var452;
                  }
               }

               var444 = var10000;
               var0 = var447;
               break label206;
            }

            var0 = var1;

            try {
               ;
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label215;
            }

            ChannelsKt.cancelConsumed((ReceiveChannel<?>)var1, null);
            return var447;
         }

         var444 = var10000;
      }

      label90:
      try {
         throw var444;
      } catch (java.lang.Throwable var11) {
         ChannelsKt.cancelConsumed((ReceiveChannel<?>)var0, var444);
      }
   }

   @JvmStatic
   internal suspend fun <E, C : MutableCollection<in E>> ReceiveChannel<E>.toCollection(destination: C): C {
      label131: {
         if (var2 is <unrepresentable>) {
            var var4: <unrepresentable> = var2 as <unrepresentable>;
            if ((var2.label and Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var2 = var4;
               break label131;
            }
         }

         var2 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            {
               super(var1);
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.toCollection(null, null, this as Continuation<? super C>);
            }
         };
      }

      label125: {
         var var10000: java.lang.Throwable;
         label134: {
            label123: {
               var var166: Any = var2.result;
               var var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var6: ChannelIterator;
               if (var2.label != 0) {
                  if (var2.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var6 = var2.L$2 as ChannelIterator;
                  var1 = var2.L$1 as ReceiveChannel;
                  var var7: java.util.Collection = var2.L$0 as java.util.Collection;
                  var0 = var1;

                  try {
                     ResultKt.throwOnFailure(var166);
                  } catch (java.lang.Throwable var18) {
                     var10000 = var18;
                     break label134;
                  }

                  var0 = var1;

                  try {
                     if (!var166 as java.lang.Boolean) {
                        break label123;
                     }
                  } catch (java.lang.Throwable var19) {
                     var10000 = var19;
                     break label134;
                  }

                  var0 = var1;

                  try {
                     var2.add(var6.next());
                  } catch (java.lang.Throwable var17) {
                     var10000 = var17;
                     break label134;
                  }

                  var166 = var2;
               } else {
                  ResultKt.throwOnFailure(var166);

                  try {
                     var6 = ((ReceiveChannel)var0).iterator();
                  } catch (java.lang.Throwable var11) {
                     break label125;
                  }
               }

               while (true) {
                  var0 = var1;

                  var var5: Any;
                  try {
                     ((<unrepresentable>)var5).L$0 = var166;
                  } catch (java.lang.Throwable var16) {
                     var10000 = var16;
                     break label134;
                  }

                  var0 = var1;

                  try {
                     ((<unrepresentable>)var5).L$1 = var1;
                  } catch (java.lang.Throwable var15) {
                     var10000 = var15;
                     break label134;
                  }

                  var0 = var1;

                  try {
                     ((<unrepresentable>)var5).L$2 = var6;
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break label134;
                  }

                  var0 = var1;

                  try {
                     ((<unrepresentable>)var5).label = 1;
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break label134;
                  }

                  var0 = var1;

                  var var168: Any;
                  try {
                     var168 = var6.hasNext((Continuation<? super java.lang.Boolean>)var5);
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label134;
                  }

                  if (var168 === var8) {
                     return var8;
                  }

                  var0 = var1;

                  try {
                     if (!var166 as java.lang.Boolean) {
                        break;
                     }
                  } catch (java.lang.Throwable var20) {
                     var10000 = var20;
                     break label134;
                  }

                  var0 = var1;

                  try {
                     var2.add(var6.next());
                  } catch (java.lang.Throwable var21) {
                     var10000 = var21;
                     break label134;
                  }

                  var166 = var2;
               }
            }

            var0 = var1;

            try {
               ;
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label134;
            }

            ChannelsKt.cancelConsumed((ReceiveChannel<?>)var1, null);
            return var2;
         }

         var1 = var10000;
      }

      label63:
      try {
         throw var1;
      } catch (java.lang.Throwable var9) {
         ChannelsKt.cancelConsumed((ReceiveChannel<?>)var0, (java.lang.Throwable)var1);
      }
   }

   @JvmStatic
   internal suspend fun <K, V, M : MutableMap<in K, in V>> ReceiveChannel<Pair<K, V>>.toMap(destination: M): M {
      var var4: Any;
      label144: {
         if (var2 is <unrepresentable>) {
            var4 = var2;
            if ((var2.label and Integer.MIN_VALUE) != 0) {
               ((<unrepresentable>)var4).label += Integer.MIN_VALUE;
               var2 = var4;
               break label144;
            }
         }

         var2 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            {
               super(var1);
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.toMap(null, null, this as Continuation<? super M>);
            }
         };
      }

      label138: {
         var var10000: java.lang.Throwable;
         label147: {
            label136: {
               var var7: Any = var2.result;
               var var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var208: Any;
               if (var2.label != 0) {
                  if (var2.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var var205: ChannelIterator = var2.L$2 as ChannelIterator;
                  var1 = var2.L$1 as ReceiveChannel;
                  var var6: java.util.Map = var2.L$0 as java.util.Map;
                  var0 = var1;

                  try {
                     ResultKt.throwOnFailure(var7);
                  } catch (java.lang.Throwable var19) {
                     var10000 = var19;
                     break label147;
                  }

                  var0 = var1;

                  try {
                     if (!var7 as java.lang.Boolean) {
                        break label136;
                     }
                  } catch (java.lang.Throwable var20) {
                     var10000 = var20;
                     break label147;
                  }

                  var0 = var1;

                  try {
                     var207 = var205.next() as Pair;
                  } catch (java.lang.Throwable var18) {
                     var10000 = var18;
                     break label147;
                  }

                  var0 = var1;

                  try {
                     var2.put(var207.getFirst(), var207.getSecond());
                  } catch (java.lang.Throwable var17) {
                     var10000 = var17;
                     break label147;
                  }

                  var208 = var205;
                  var4 = var2;
               } else {
                  ResultKt.throwOnFailure(var7);

                  try {
                     var208 = ((ReceiveChannel)var0).iterator();
                  } catch (java.lang.Throwable var11) {
                     break label138;
                  }
               }

               while (true) {
                  var0 = var1;

                  var var5: Any;
                  try {
                     ((<unrepresentable>)var5).L$0 = var4;
                  } catch (java.lang.Throwable var16) {
                     var10000 = var16;
                     break label147;
                  }

                  var0 = var1;

                  try {
                     ((<unrepresentable>)var5).L$1 = var1;
                  } catch (java.lang.Throwable var15) {
                     var10000 = var15;
                     break label147;
                  }

                  var0 = var1;

                  try {
                     ((<unrepresentable>)var5).L$2 = var208;
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break label147;
                  }

                  var0 = var1;

                  try {
                     ((<unrepresentable>)var5).label = 1;
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break label147;
                  }

                  var0 = var1;

                  try {
                     var7 = ((ChannelIterator)var208).hasNext((Continuation<? super java.lang.Boolean>)var5);
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label147;
                  }

                  if (var7 === var8) {
                     return var8;
                  }

                  var0 = var1;

                  try {
                     if (!var7 as java.lang.Boolean) {
                        break;
                     }
                  } catch (java.lang.Throwable var21) {
                     var10000 = var21;
                     break label147;
                  }

                  var0 = var1;

                  try {
                     var209 = ((ChannelIterator)var4).next() as Pair;
                  } catch (java.lang.Throwable var22) {
                     var10000 = var22;
                     break label147;
                  }

                  var0 = var1;

                  try {
                     var2.put(var209.getFirst(), var209.getSecond());
                  } catch (java.lang.Throwable var23) {
                     var10000 = var23;
                     break label147;
                  }

                  var208 = var4;
                  var4 = var2;
               }
            }

            var0 = var1;

            try {
               ;
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label147;
            }

            ChannelsKt.cancelConsumed((ReceiveChannel<?>)var1, null);
            return var2;
         }

         var1 = var10000;
      }

      label67:
      try {
         throw var1;
      } catch (java.lang.Throwable var9) {
         ChannelsKt.cancelConsumed((ReceiveChannel<?>)var0, (java.lang.Throwable)var1);
      }
   }

   @JvmStatic
   internal suspend fun <E> ReceiveChannel<E>.toMutableSet(): MutableSet<E> {
      return ChannelsKt.toCollection(var0, new LinkedHashSet(), var1);
   }

   @JvmStatic
   internal fun <E, R, V> ReceiveChannel<E>.zip(other: ReceiveChannel<R>, context: CoroutineContext, transform: (E, R) -> V): ReceiveChannel<V> {
      return ProduceKt.produce$default(
         GlobalScope.INSTANCE,
         var2,
         0,
         null,
         ChannelsKt.consumesAll(var0, var1),
         (
            new Function2<ProducerScope<? super V>, Continuation<? super Unit>, Object>(var1, var0, var3, null) {
               final ReceiveChannel<R> $other;
               final ReceiveChannel<E> $this_zip;
               final Function2<E, R, V> $transform;
               private Object L$0;
               Object L$1;
               Object L$2;
               Object L$3;
               Object L$4;
               Object L$5;
               int label;

               {
                  super(2, var4);
                  this.$other = var1;
                  this.$this_zip = var2;
                  this.$transform = var3;
               }

               @Override
               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$other, this.$this_zip, this.$transform, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(ProducerScope<? super V> var1, Continuation<? super Unit> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               @Override
               public final Object invokeSuspend(Object param1) {
                  // $VF: Couldn't be decompiled
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  // java.lang.RuntimeException: parsing failure!
                  //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
                  //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
                  //
                  // Bytecode:
                  // 000: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
                  // 003: astore 4
                  // 005: aload 0
                  // 006: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.label I
                  // 009: istore 2
                  // 00a: iload 2
                  // 00b: ifeq 0f9
                  // 00e: iload 2
                  // 00f: bipush 1
                  // 010: if_icmpeq 0b8
                  // 013: iload 2
                  // 014: bipush 2
                  // 015: if_icmpeq 06b
                  // 018: iload 2
                  // 019: bipush 3
                  // 01a: if_icmpne 061
                  // 01d: aload 0
                  // 01e: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$4 Ljava/lang/Object;
                  // 021: checkcast kotlinx/coroutines/channels/ChannelIterator
                  // 024: astore 6
                  // 026: aload 0
                  // 027: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$3 Ljava/lang/Object;
                  // 02a: checkcast kotlinx/coroutines/channels/ReceiveChannel
                  // 02d: astore 5
                  // 02f: aload 0
                  // 030: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$2 Ljava/lang/Object;
                  // 033: checkcast kotlin/jvm/functions/Function2
                  // 036: astore 9
                  // 038: aload 0
                  // 039: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$1 Ljava/lang/Object;
                  // 03c: checkcast kotlinx/coroutines/channels/ChannelIterator
                  // 03f: astore 7
                  // 041: aload 0
                  // 042: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$0 Ljava/lang/Object;
                  // 045: checkcast kotlinx/coroutines/channels/ProducerScope
                  // 048: astore 8
                  // 04a: aload 5
                  // 04c: astore 3
                  // 04d: aload 1
                  // 04e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
                  // 051: aload 5
                  // 053: astore 1
                  // 054: aload 6
                  // 056: astore 5
                  // 058: aload 0
                  // 059: astore 6
                  // 05b: aload 9
                  // 05d: astore 3
                  // 05e: goto 290
                  // 061: new java/lang/IllegalStateException
                  // 064: dup
                  // 065: ldc "call to 'resume' before 'invoke' with coroutine"
                  // 067: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
                  // 06a: athrow
                  // 06b: aload 0
                  // 06c: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$5 Ljava/lang/Object;
                  // 06f: astore 11
                  // 071: aload 0
                  // 072: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$4 Ljava/lang/Object;
                  // 075: checkcast kotlinx/coroutines/channels/ChannelIterator
                  // 078: astore 5
                  // 07a: aload 0
                  // 07b: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$3 Ljava/lang/Object;
                  // 07e: checkcast kotlinx/coroutines/channels/ReceiveChannel
                  // 081: astore 3
                  // 082: aload 0
                  // 083: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$2 Ljava/lang/Object;
                  // 086: checkcast kotlin/jvm/functions/Function2
                  // 089: astore 9
                  // 08b: aload 0
                  // 08c: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$1 Ljava/lang/Object;
                  // 08f: checkcast kotlinx/coroutines/channels/ChannelIterator
                  // 092: astore 7
                  // 094: aload 0
                  // 095: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$0 Ljava/lang/Object;
                  // 098: checkcast kotlinx/coroutines/channels/ProducerScope
                  // 09b: astore 6
                  // 09d: aload 3
                  // 09e: astore 8
                  // 0a0: aload 1
                  // 0a1: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
                  // 0a4: aload 6
                  // 0a6: astore 8
                  // 0a8: aload 0
                  // 0a9: astore 6
                  // 0ab: aload 1
                  // 0ac: astore 10
                  // 0ae: goto 22d
                  // 0b1: astore 1
                  // 0b2: aload 8
                  // 0b4: astore 3
                  // 0b5: goto 2c0
                  // 0b8: aload 0
                  // 0b9: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$4 Ljava/lang/Object;
                  // 0bc: checkcast kotlinx/coroutines/channels/ChannelIterator
                  // 0bf: astore 6
                  // 0c1: aload 0
                  // 0c2: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$3 Ljava/lang/Object;
                  // 0c5: checkcast kotlinx/coroutines/channels/ReceiveChannel
                  // 0c8: astore 5
                  // 0ca: aload 0
                  // 0cb: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$2 Ljava/lang/Object;
                  // 0ce: checkcast kotlin/jvm/functions/Function2
                  // 0d1: astore 7
                  // 0d3: aload 0
                  // 0d4: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$1 Ljava/lang/Object;
                  // 0d7: checkcast kotlinx/coroutines/channels/ChannelIterator
                  // 0da: astore 9
                  // 0dc: aload 0
                  // 0dd: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$0 Ljava/lang/Object;
                  // 0e0: checkcast kotlinx/coroutines/channels/ProducerScope
                  // 0e3: astore 10
                  // 0e5: aload 5
                  // 0e7: astore 3
                  // 0e8: aload 1
                  // 0e9: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
                  // 0ec: aload 5
                  // 0ee: astore 3
                  // 0ef: aload 6
                  // 0f1: astore 5
                  // 0f3: aload 0
                  // 0f4: astore 6
                  // 0f6: goto 19b
                  // 0f9: aload 1
                  // 0fa: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
                  // 0fd: aload 0
                  // 0fe: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$0 Ljava/lang/Object;
                  // 101: checkcast kotlinx/coroutines/channels/ProducerScope
                  // 104: astore 8
                  // 106: aload 0
                  // 107: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.$other Lkotlinx/coroutines/channels/ReceiveChannel;
                  // 10a: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.iterator ()Lkotlinx/coroutines/channels/ChannelIterator; 1
                  // 10f: astore 7
                  // 111: aload 0
                  // 112: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.$this_zip Lkotlinx/coroutines/channels/ReceiveChannel;
                  // 115: astore 1
                  // 116: aload 0
                  // 117: getfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.$transform Lkotlin/jvm/functions/Function2;
                  // 11a: astore 6
                  // 11c: aload 1
                  // 11d: astore 3
                  // 11e: aload 1
                  // 11f: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.iterator ()Lkotlinx/coroutines/channels/ChannelIterator; 1
                  // 124: astore 5
                  // 126: aload 0
                  // 127: astore 9
                  // 129: aload 1
                  // 12a: astore 3
                  // 12b: aload 9
                  // 12d: aload 8
                  // 12f: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$0 Ljava/lang/Object;
                  // 132: aload 1
                  // 133: astore 3
                  // 134: aload 9
                  // 136: aload 7
                  // 138: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$1 Ljava/lang/Object;
                  // 13b: aload 1
                  // 13c: astore 3
                  // 13d: aload 9
                  // 13f: aload 6
                  // 141: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$2 Ljava/lang/Object;
                  // 144: aload 1
                  // 145: astore 3
                  // 146: aload 9
                  // 148: aload 1
                  // 149: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$3 Ljava/lang/Object;
                  // 14c: aload 1
                  // 14d: astore 3
                  // 14e: aload 9
                  // 150: aload 5
                  // 152: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$4 Ljava/lang/Object;
                  // 155: aload 1
                  // 156: astore 3
                  // 157: aload 9
                  // 159: aconst_null
                  // 15a: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$5 Ljava/lang/Object;
                  // 15d: aload 1
                  // 15e: astore 3
                  // 15f: aload 9
                  // 161: bipush 1
                  // 162: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.label I
                  // 165: aload 1
                  // 166: astore 3
                  // 167: aload 5
                  // 169: aload 9
                  // 16b: invokeinterface kotlinx/coroutines/channels/ChannelIterator.hasNext (Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 2
                  // 170: astore 10
                  // 172: aload 10
                  // 174: aload 4
                  // 176: if_acmpne 17c
                  // 179: aload 4
                  // 17b: areturn
                  // 17c: aload 9
                  // 17e: astore 11
                  // 180: aload 10
                  // 182: astore 3
                  // 183: aload 8
                  // 185: astore 10
                  // 187: aload 1
                  // 188: astore 8
                  // 18a: aload 3
                  // 18b: astore 1
                  // 18c: aload 7
                  // 18e: astore 9
                  // 190: aload 6
                  // 192: astore 7
                  // 194: aload 8
                  // 196: astore 3
                  // 197: aload 11
                  // 199: astore 6
                  // 19b: aload 3
                  // 19c: astore 8
                  // 19e: aload 1
                  // 19f: checkcast java/lang/Boolean
                  // 1a2: invokevirtual java/lang/Boolean.booleanValue ()Z
                  // 1a5: ifeq 2af
                  // 1a8: aload 3
                  // 1a9: astore 8
                  // 1ab: aload 5
                  // 1ad: invokeinterface kotlinx/coroutines/channels/ChannelIterator.next ()Ljava/lang/Object; 1
                  // 1b2: astore 1
                  // 1b3: aload 3
                  // 1b4: astore 8
                  // 1b6: aload 6
                  // 1b8: aload 10
                  // 1ba: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$0 Ljava/lang/Object;
                  // 1bd: aload 3
                  // 1be: astore 8
                  // 1c0: aload 6
                  // 1c2: aload 9
                  // 1c4: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$1 Ljava/lang/Object;
                  // 1c7: aload 3
                  // 1c8: astore 8
                  // 1ca: aload 6
                  // 1cc: aload 7
                  // 1ce: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$2 Ljava/lang/Object;
                  // 1d1: aload 3
                  // 1d2: astore 8
                  // 1d4: aload 6
                  // 1d6: aload 3
                  // 1d7: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$3 Ljava/lang/Object;
                  // 1da: aload 3
                  // 1db: astore 8
                  // 1dd: aload 6
                  // 1df: aload 5
                  // 1e1: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$4 Ljava/lang/Object;
                  // 1e4: aload 3
                  // 1e5: astore 8
                  // 1e7: aload 6
                  // 1e9: aload 1
                  // 1ea: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$5 Ljava/lang/Object;
                  // 1ed: aload 3
                  // 1ee: astore 8
                  // 1f0: aload 6
                  // 1f2: bipush 2
                  // 1f3: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.label I
                  // 1f6: aload 3
                  // 1f7: astore 8
                  // 1f9: aload 9
                  // 1fb: aload 6
                  // 1fd: invokeinterface kotlinx/coroutines/channels/ChannelIterator.hasNext (Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 2
                  // 202: astore 11
                  // 204: aload 11
                  // 206: aload 4
                  // 208: if_acmpne 20e
                  // 20b: aload 4
                  // 20d: areturn
                  // 20e: aload 11
                  // 210: astore 8
                  // 212: aload 10
                  // 214: astore 12
                  // 216: aload 7
                  // 218: astore 11
                  // 21a: aload 8
                  // 21c: astore 10
                  // 21e: aload 12
                  // 220: astore 8
                  // 222: aload 9
                  // 224: astore 7
                  // 226: aload 11
                  // 228: astore 9
                  // 22a: aload 1
                  // 22b: astore 11
                  // 22d: aload 10
                  // 22f: checkcast java/lang/Boolean
                  // 232: invokevirtual java/lang/Boolean.booleanValue ()Z
                  // 235: ifeq 29a
                  // 238: aload 9
                  // 23a: aload 11
                  // 23c: aload 7
                  // 23e: invokeinterface kotlinx/coroutines/channels/ChannelIterator.next ()Ljava/lang/Object; 1
                  // 243: invokeinterface kotlin/jvm/functions/Function2.invoke (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
                  // 248: astore 1
                  // 249: aload 6
                  // 24b: aload 8
                  // 24d: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$0 Ljava/lang/Object;
                  // 250: aload 6
                  // 252: aload 7
                  // 254: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$1 Ljava/lang/Object;
                  // 257: aload 6
                  // 259: aload 9
                  // 25b: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$2 Ljava/lang/Object;
                  // 25e: aload 6
                  // 260: aload 3
                  // 261: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$3 Ljava/lang/Object;
                  // 264: aload 6
                  // 266: aload 5
                  // 268: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$4 Ljava/lang/Object;
                  // 26b: aload 6
                  // 26d: aconst_null
                  // 26e: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.L$5 Ljava/lang/Object;
                  // 271: aload 6
                  // 273: bipush 3
                  // 274: putfield kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2.label I
                  // 277: aload 8
                  // 279: aload 1
                  // 27a: aload 6
                  // 27c: invokeinterface kotlinx/coroutines/channels/ProducerScope.send (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
                  // 281: astore 1
                  // 282: aload 1
                  // 283: aload 4
                  // 285: if_acmpne 28b
                  // 288: aload 4
                  // 28a: areturn
                  // 28b: aload 3
                  // 28c: astore 1
                  // 28d: aload 9
                  // 28f: astore 3
                  // 290: aload 6
                  // 292: astore 9
                  // 294: aload 3
                  // 295: astore 6
                  // 297: goto 129
                  // 29a: aload 6
                  // 29c: astore 10
                  // 29e: aload 3
                  // 29f: astore 1
                  // 2a0: aload 9
                  // 2a2: astore 6
                  // 2a4: aload 10
                  // 2a6: astore 9
                  // 2a8: goto 129
                  // 2ab: astore 1
                  // 2ac: goto 2c0
                  // 2af: aload 3
                  // 2b0: astore 8
                  // 2b2: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
                  // 2b5: astore 1
                  // 2b6: aload 3
                  // 2b7: aconst_null
                  // 2b8: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
                  // 2bb: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
                  // 2be: areturn
                  // 2bf: astore 1
                  // 2c0: aload 1
                  // 2c1: athrow
                  // 2c2: astore 4
                  // 2c4: aload 3
                  // 2c5: aload 1
                  // 2c6: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
                  // 2c9: aload 4
                  // 2cb: athrow
               }
            }
         ) as Function2,
         6,
         null
      );
   }
}
