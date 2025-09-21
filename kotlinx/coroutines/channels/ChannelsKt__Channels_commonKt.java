package kotlinx.coroutines.channels

import java.util.concurrent.CancellationException
import kotlin.contracts.InvocationKind
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.InlineMarker
import kotlinx.coroutines.ExceptionsKt

@JvmSynthetic
// $VF: Class flags could not be determined
internal class ChannelsKt__Channels_commonKt {
   internal const val DEFAULT_CLOSE_MESSAGE: String

   @JvmStatic
   internal fun ReceiveChannel<*>.cancelConsumed(cause: Throwable?) {
      var var2: CancellationException = null;
      var var3: CancellationException = null;
      if (var1 != null) {
         if (var1 is CancellationException) {
            var3 = var1 as CancellationException;
         }

         var2 = var3;
         if (var3 == null) {
            var2 = ExceptionsKt.CancellationException("Channel was consumed, consumer had failed", var1);
         }
      }

      var0.cancel(var2);
   }

   @Deprecated(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
   @JvmStatic
   public inline fun <E, R> BroadcastChannel<E>.consume(block: (ReceiveChannel<E>) -> R): R {
      label13: {
         var var4: ReceiveChannel = var0.openSubscription();

         try {
            var var5: Any = var1.invoke(var4);
         } catch (java.lang.Throwable var2) {
            InlineMarker.finallyStart(1);
            ReceiveChannel.DefaultImpls.cancel$default(var4, null, 1, null);
            InlineMarker.finallyEnd(1);
         }

         InlineMarker.finallyStart(1);
         ReceiveChannel.DefaultImpls.cancel$default(var4, null, 1, null);
         InlineMarker.finallyEnd(1);
      }
   }

   @JvmStatic
   public inline fun <E, R> ReceiveChannel<E>.consume(block: (ReceiveChannel<E>) -> R): R {
      contract {
         callsInPlace(block, InvocationKind.EXACTLY_ONCE)
      }

      label15: {
         try {
            var9 = var1.invoke(var0);
         } catch (java.lang.Throwable var4) {
            var var2: java.lang.Throwable = var4;

            try {
               throw var2;
            } catch (java.lang.Throwable var3) {
               InlineMarker.finallyStart(1);
               ChannelsKt.cancelConsumed(var0, var4);
               InlineMarker.finallyEnd(1);
            }
         }

         InlineMarker.finallyStart(1);
         ChannelsKt.cancelConsumed(var0, null);
         InlineMarker.finallyEnd(1);
         return (R)var9;
      }
   }

   @Deprecated(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
   @JvmStatic
   public suspend inline fun <E> BroadcastChannel<E>.consumeEach(action: (E) -> Unit) {
      label75: {
         if (var2 is <unrepresentable>) {
            var var4: <unrepresentable> = var2 as <unrepresentable>;
            if ((var2.label and Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var2 = var4;
               break label75;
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
               return ChannelsKt__Channels_commonKt.consumeEach(null, null, this);
            }
         };
      }

      label69: {
         label68: {
            var var7: Any = var2.result;
            var var37: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var5: Function1;
            var var6: ChannelIterator;
            if (var2.label != 0) {
               if (var2.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var6 = var2.L$2 as ChannelIterator;
               var33 = var2.L$1 as ReceiveChannel;
               var5 = var2.L$0 as Function1;

               try {
                  ResultKt.throwOnFailure(var7);
               } catch (java.lang.Throwable var11) {
                  break label68;
               }

               try {
                  if (!var7 as java.lang.Boolean) {
                     break label69;
                  }

                  var5.invoke(var6.next());
               } catch (java.lang.Throwable var8) {
                  var33 = var0;
                  var0 = var8;
                  break label68;
               }
            } else {
               ResultKt.throwOnFailure(var7);
               var0 = ((BroadcastChannel)var0).openSubscription();

               try {
                  var6 = ((ReceiveChannel)var0).iterator();
               } catch (java.lang.Throwable var10) {
                  var33 = var0;
                  var0 = var10;
                  break label68;
               }

               var5 = var1;
               var33 = var37;
            }

            while (true) {
               try {
                  var2.L$0 = var5;
                  var2.L$1 = var0;
                  var2.L$2 = var6;
                  var2.label = 1;
                  var37 = var6.hasNext(var2);
               } catch (java.lang.Throwable var9) {
                  var33 = var0;
                  var0 = var9;
                  break;
               }

               if (var37 === var33) {
                  return var33;
               }

               var7 = var37;

               try {
                  if (!var7 as java.lang.Boolean) {
                     break label69;
                  }

                  var5.invoke(var6.next());
               } catch (java.lang.Throwable var12) {
                  var33 = var0;
                  var0 = var12;
                  break;
               }
            }
         }

         InlineMarker.finallyStart(1);
         ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel)var33, null, 1, null);
         InlineMarker.finallyEnd(1);
         throw var0;
      }

      InlineMarker.finallyStart(1);
      ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel)var0, null, 1, null);
      InlineMarker.finallyEnd(1);
      return Unit.INSTANCE;
   }

   @JvmStatic
   public suspend inline fun <E> ReceiveChannel<E>.consumeEach(action: (E) -> Unit) {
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
               return ChannelsKt__Channels_commonKt.consumeEach(null, null, this);
            }
         };
      }

      label125: {
         var var10000: java.lang.Throwable;
         label134: {
            label123: {
               var var167: Any = var2.result;
               var var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var6: ChannelIterator;
               if (var2.label != 0) {
                  if (var2.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var6 = var2.L$2 as ChannelIterator;
                  var1 = var2.L$1 as ReceiveChannel;
                  var var7: Function1 = var2.L$0 as Function1;
                  var0 = var1;

                  try {
                     ResultKt.throwOnFailure(var167);
                  } catch (java.lang.Throwable var18) {
                     var10000 = var18;
                     break label134;
                  }

                  var0 = var1;

                  try {
                     if (!var167 as java.lang.Boolean) {
                        break label123;
                     }
                  } catch (java.lang.Throwable var19) {
                     var10000 = var19;
                     break label134;
                  }

                  var0 = var1;

                  try {
                     var2.invoke(var6.next());
                  } catch (java.lang.Throwable var17) {
                     var10000 = var17;
                     break label134;
                  }

                  var167 = var2;
               } else {
                  ResultKt.throwOnFailure(var167);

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
                     ((<unrepresentable>)var5).L$0 = var167;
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
                     if (!var167 as java.lang.Boolean) {
                        break;
                     }
                  } catch (java.lang.Throwable var20) {
                     var10000 = var20;
                     break label134;
                  }

                  var0 = var1;

                  try {
                     var2.invoke(var6.next());
                  } catch (java.lang.Throwable var21) {
                     var10000 = var21;
                     break label134;
                  }

                  var167 = var2;
               }
            }

            var0 = var1;

            try {
               ;
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label134;
            }

            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed((ReceiveChannel<?>)var1, null);
            InlineMarker.finallyEnd(1);
            return Unit.INSTANCE;
         }

         var1 = var10000;
      }

      label63:
      try {
         throw var1;
      } catch (java.lang.Throwable var9) {
         InlineMarker.finallyStart(1);
         ChannelsKt.cancelConsumed((ReceiveChannel<?>)var0, (java.lang.Throwable)var1);
         InlineMarker.finallyEnd(1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Deprecated(level = DeprecationLevel.WARNING, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
   @JvmStatic
   fun <E> `consumeEach$$forInline`(var0: BroadcastChannel<E>, var1: (E?) -> Unit, var2: Continuation<? super Unit>): Any {
      var var16: ReceiveChannel = var0.openSubscription();

      label34: {
         var var10000: java.lang.Throwable;
         label33: {
            try {
               var19 = var16.iterator();
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label33;
            }

            while (true) {
               try {
                  InlineMarker.mark(3);
                  InlineMarker.mark(0);
                  var var3: Any = var19.hasNext(null);
                  InlineMarker.mark(1);
                  if (var3 as java.lang.Boolean) {
                     var1.invoke(var19.next());
                     continue;
                  }
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break;
               }

               try {
                  break label34;
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break;
               }
            }
         }

         InlineMarker.finallyStart(1);
         ReceiveChannel.DefaultImpls.cancel$default(var16, null, 1, null);
         InlineMarker.finallyEnd(1);
         throw var10000;
      }

      InlineMarker.finallyStart(1);
      ReceiveChannel.DefaultImpls.cancel$default(var16, null, 1, null);
      InlineMarker.finallyEnd(1);
      return Unit.INSTANCE;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @JvmStatic
   fun <E> `consumeEach$$forInline`(var0: ReceiveChannel<? extends E>, var1: (E?) -> Unit, var2: Continuation<? super Unit>): Any {
      label39: {
         label40: {
            var var10000: java.lang.Throwable;
            label37: {
               var var3: ChannelIterator;
               try {
                  var3 = var0.iterator();
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label37;
               }

               while (true) {
                  try {
                     InlineMarker.mark(3);
                     InlineMarker.mark(0);
                     var var25: Any = var3.hasNext(null);
                     InlineMarker.mark(1);
                     if (var25 as java.lang.Boolean) {
                        var1.invoke(var3.next());
                        continue;
                     }
                  } catch (java.lang.Throwable var7) {
                     var10000 = var7;
                     break;
                  }

                  try {
                     break label40;
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break;
                  }
               }
            }

            var var26: java.lang.Throwable = var10000;

            try {
               throw var26;
            } catch (java.lang.Throwable var4) {
               InlineMarker.finallyStart(1);
               ChannelsKt.cancelConsumed(var0, var10000);
               InlineMarker.finallyEnd(1);
            }
         }

         InlineMarker.finallyStart(1);
         ChannelsKt.cancelConsumed(var0, null);
         InlineMarker.finallyEnd(1);
         return Unit.INSTANCE;
      }
   }

   @JvmStatic
   public suspend fun <E> ReceiveChannel<E>.toList(): List<E> {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:64)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:70)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:266)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:359)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:504)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:279)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 000: aload 1
      // 001: instanceof kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1
      // 004: ifeq 026
      // 007: aload 1
      // 008: checkcast kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1
      // 00b: astore 3
      // 00c: aload 3
      // 00d: getfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.label I
      // 010: ldc -2147483648
      // 012: iand
      // 013: ifeq 026
      // 016: aload 3
      // 017: aload 3
      // 018: getfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.label I
      // 01b: ldc -2147483648
      // 01d: iadd
      // 01e: putfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.label I
      // 021: aload 3
      // 022: astore 1
      // 023: goto 02f
      // 026: new kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1
      // 029: dup
      // 02a: aload 1
      // 02b: invokespecial kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.<init> (Lkotlin/coroutines/Continuation;)V
      // 02e: astore 1
      // 02f: aload 1
      // 030: getfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.result Ljava/lang/Object;
      // 033: astore 7
      // 035: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 038: astore 9
      // 03a: aload 1
      // 03b: getfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.label I
      // 03e: istore 2
      // 03f: iload 2
      // 040: ifeq 08b
      // 043: iload 2
      // 044: bipush 1
      // 045: if_icmpne 081
      // 048: aload 1
      // 049: getfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.L$3 Ljava/lang/Object;
      // 04c: checkcast kotlinx/coroutines/channels/ChannelIterator
      // 04f: astore 5
      // 051: aload 1
      // 052: getfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.L$2 Ljava/lang/Object;
      // 055: checkcast kotlinx/coroutines/channels/ReceiveChannel
      // 058: astore 0
      // 059: aload 1
      // 05a: getfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.L$1 Ljava/lang/Object;
      // 05d: checkcast java/util/List
      // 060: astore 6
      // 062: aload 1
      // 063: getfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.L$0 Ljava/lang/Object;
      // 066: checkcast java/util/List
      // 069: astore 8
      // 06b: aload 0
      // 06c: astore 3
      // 06d: aload 7
      // 06f: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 072: aload 1
      // 073: astore 4
      // 075: aload 8
      // 077: astore 1
      // 078: goto 0de
      // 07b: astore 1
      // 07c: aload 3
      // 07d: astore 0
      // 07e: goto 11f
      // 081: new java/lang/IllegalStateException
      // 084: dup
      // 085: ldc "call to 'resume' before 'invoke' with coroutine"
      // 087: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 08a: athrow
      // 08b: aload 7
      // 08d: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 090: invokestatic kotlin/collections/CollectionsKt.createListBuilder ()Ljava/util/List;
      // 093: astore 3
      // 094: aload 0
      // 095: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.iterator ()Lkotlinx/coroutines/channels/ChannelIterator; 1
      // 09a: astore 5
      // 09c: aload 3
      // 09d: astore 6
      // 09f: aload 3
      // 0a0: astore 4
      // 0a2: aload 1
      // 0a3: astore 3
      // 0a4: aload 3
      // 0a5: aload 6
      // 0a7: putfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.L$0 Ljava/lang/Object;
      // 0aa: aload 3
      // 0ab: aload 4
      // 0ad: putfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.L$1 Ljava/lang/Object;
      // 0b0: aload 3
      // 0b1: aload 0
      // 0b2: putfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.L$2 Ljava/lang/Object;
      // 0b5: aload 3
      // 0b6: aload 5
      // 0b8: putfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.L$3 Ljava/lang/Object;
      // 0bb: aload 3
      // 0bc: bipush 1
      // 0bd: putfield kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt$toList$1.label I
      // 0c0: aload 5
      // 0c2: aload 3
      // 0c3: invokeinterface kotlinx/coroutines/channels/ChannelIterator.hasNext (Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 2
      // 0c8: astore 7
      // 0ca: aload 7
      // 0cc: aload 9
      // 0ce: if_acmpne 0d4
      // 0d1: aload 9
      // 0d3: areturn
      // 0d4: aload 6
      // 0d6: astore 1
      // 0d7: aload 4
      // 0d9: astore 6
      // 0db: aload 3
      // 0dc: astore 4
      // 0de: aload 0
      // 0df: astore 3
      // 0e0: aload 7
      // 0e2: checkcast java/lang/Boolean
      // 0e5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e8: ifeq 109
      // 0eb: aload 0
      // 0ec: astore 3
      // 0ed: aload 6
      // 0ef: aload 5
      // 0f1: invokeinterface kotlinx/coroutines/channels/ChannelIterator.next ()Ljava/lang/Object; 1
      // 0f6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0fb: pop
      // 0fc: aload 4
      // 0fe: astore 3
      // 0ff: aload 6
      // 101: astore 4
      // 103: aload 1
      // 104: astore 6
      // 106: goto 0a4
      // 109: aload 0
      // 10a: astore 3
      // 10b: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 10e: astore 4
      // 110: aload 0
      // 111: aconst_null
      // 112: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
      // 115: aload 1
      // 116: invokestatic kotlin/collections/CollectionsKt.build (Ljava/util/List;)Ljava/util/List;
      // 119: areturn
      // 11a: astore 1
      // 11b: goto 11f
      // 11e: astore 1
      // 11f: aload 1
      // 120: athrow
      // 121: astore 3
      // 122: aload 0
      // 123: aload 1
      // 124: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
      // 127: aload 3
      // 128: athrow
   }
}
