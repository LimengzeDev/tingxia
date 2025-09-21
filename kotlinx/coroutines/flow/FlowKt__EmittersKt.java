package kotlinx.coroutines.flow

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.InlineMarker
import kotlin.jvm.internal.Ref
import kotlinx.coroutines.flow.internal.SafeCollector

@JvmSynthetic
// $VF: Class flags could not be determined
internal class FlowKt__EmittersKt {
   @JvmStatic
   internal fun FlowCollector<*>.ensureActive() {
      if (var0 is ThrowingCollector) {
         throw (var0 as ThrowingCollector).e;
      }
   }

   @JvmStatic
   private suspend fun <T> FlowCollector<T>.invokeSafely(action: (FlowCollector<T>, Throwable?, Continuation<Unit>) -> Any?, cause: Throwable?) {
      var var5: Any;
      label67: {
         if (var3 is <unrepresentable>) {
            var5 = var3 as <unrepresentable>;
            if (((var3 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               ((<unrepresentable>)var5).label += Integer.MIN_VALUE;
               break label67;
            }
         }

         var5 = new ContinuationImpl(var3) {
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
               return FlowKt__EmittersKt.access$invokeSafely$FlowKt__EmittersKt(null, null, null, this);
            }
         };
      }

      var var7: Any = ((<unrepresentable>)var5).result;
      var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      var var30: java.lang.Throwable;
      var var10000: java.lang.Throwable;
      if (((<unrepresentable>)var5).label != 0) {
         if (((<unrepresentable>)var5).label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var30 = ((<unrepresentable>)var5).L$0 as java.lang.Throwable;

         label46:
         try {
            ResultKt.throwOnFailure(var7);
            return Unit.INSTANCE;
         } catch (java.lang.Throwable var8) {
            var10000 = var8;
            break label46;
         }
      } else {
         label240: {
            ResultKt.throwOnFailure(var7);
            var30 = var2;

            try {
               ((<unrepresentable>)var5).L$0 = var2;
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label240;
            }

            var30 = var2;

            try {
               ((<unrepresentable>)var5).label = 1;
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label240;
            }

            var30 = var2;

            try {
               var29 = var1.invoke(var0, var2, var5);
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label240;
            }

            if (var29 === var6) {
               return var6;
            }

            return Unit.INSTANCE;
         }
      }

      if (var30 != null && var30 != var10000) {
         ExceptionsKt.addSuppressed(var10000, var30);
      }

      throw var10000;
   }

   @JvmStatic
   public fun <T> Flow<T>.onCompletion(action: (FlowCollector<T>, Throwable?, Continuation<Unit>) -> Any?): Flow<T> {
      return new Flow<T>(var0, var1) {
         final Function3 $action$inlined;
         final Flow $this_onCompletion$inlined;

         {
            this.$this_onCompletion$inlined = var1;
            this.$action$inlined = var2;
         }

         @Override
         public Object collect(FlowCollector<? super T> param1, Continuation<? super Unit> param2) {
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
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
            //
            // Bytecode:
            // 000: aload 2
            // 001: instanceof kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1
            // 004: ifeq 02b
            // 007: aload 2
            // 008: checkcast kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1
            // 00b: astore 4
            // 00d: aload 4
            // 00f: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label I
            // 012: ldc -2147483648
            // 014: iand
            // 015: ifeq 02b
            // 018: aload 4
            // 01a: aload 4
            // 01c: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label I
            // 01f: ldc -2147483648
            // 021: iadd
            // 022: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label I
            // 025: aload 4
            // 027: astore 2
            // 028: goto 035
            // 02b: new kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1
            // 02e: dup
            // 02f: aload 0
            // 030: aload 2
            // 031: invokespecial kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.<init> (Lkotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;Lkotlin/coroutines/Continuation;)V
            // 034: astore 2
            // 035: aload 2
            // 036: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.result Ljava/lang/Object;
            // 039: astore 7
            // 03b: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
            // 03e: astore 6
            // 040: aload 2
            // 041: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label I
            // 044: istore 3
            // 045: iload 3
            // 046: ifeq 0b1
            // 049: iload 3
            // 04a: bipush 1
            // 04b: if_icmpeq 087
            // 04e: iload 3
            // 04f: bipush 2
            // 050: if_icmpeq 076
            // 053: iload 3
            // 054: bipush 3
            // 055: if_icmpne 06c
            // 058: aload 2
            // 059: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 Ljava/lang/Object;
            // 05c: checkcast kotlinx/coroutines/flow/internal/SafeCollector
            // 05f: astore 1
            // 060: aload 7
            // 062: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 065: goto 12c
            // 068: astore 2
            // 069: goto 135
            // 06c: new java/lang/IllegalStateException
            // 06f: dup
            // 070: ldc "call to 'resume' before 'invoke' with coroutine"
            // 072: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
            // 075: athrow
            // 076: aload 2
            // 077: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 Ljava/lang/Object;
            // 07a: checkcast java/lang/Throwable
            // 07d: astore 4
            // 07f: aload 7
            // 081: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 084: goto 176
            // 087: aload 2
            // 088: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 Ljava/lang/Object;
            // 08b: checkcast kotlinx/coroutines/flow/FlowCollector
            // 08e: astore 5
            // 090: aload 2
            // 091: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 Ljava/lang/Object;
            // 094: checkcast kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1
            // 097: astore 1
            // 098: aload 7
            // 09a: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 09d: aload 1
            // 09e: astore 4
            // 0a0: aload 5
            // 0a2: astore 1
            // 0a3: goto 0e9
            // 0a6: astore 5
            // 0a8: aload 1
            // 0a9: astore 4
            // 0ab: aload 5
            // 0ad: astore 1
            // 0ae: goto 13f
            // 0b1: aload 7
            // 0b3: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 0b6: aload 2
            // 0b7: checkcast kotlin/coroutines/Continuation
            // 0ba: astore 4
            // 0bc: aload 0
            // 0bd: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$this_onCompletion$inlined Lkotlinx/coroutines/flow/Flow;
            // 0c0: astore 4
            // 0c2: aload 2
            // 0c3: aload 0
            // 0c4: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 Ljava/lang/Object;
            // 0c7: aload 2
            // 0c8: aload 1
            // 0c9: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 Ljava/lang/Object;
            // 0cc: aload 2
            // 0cd: bipush 1
            // 0ce: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label I
            // 0d1: aload 4
            // 0d3: aload 1
            // 0d4: aload 2
            // 0d5: invokeinterface kotlinx/coroutines/flow/Flow.collect (Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
            // 0da: astore 4
            // 0dc: aload 4
            // 0de: aload 6
            // 0e0: if_acmpne 0e6
            // 0e3: aload 6
            // 0e5: areturn
            // 0e6: aload 0
            // 0e7: astore 4
            // 0e9: new kotlinx/coroutines/flow/internal/SafeCollector
            // 0ec: dup
            // 0ed: aload 1
            // 0ee: aload 2
            // 0ef: invokeinterface kotlin/coroutines/Continuation.getContext ()Lkotlin/coroutines/CoroutineContext; 1
            // 0f4: invokespecial kotlinx/coroutines/flow/internal/SafeCollector.<init> (Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/CoroutineContext;)V
            // 0f7: astore 1
            // 0f8: aload 4
            // 0fa: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined Lkotlin/jvm/functions/Function3;
            // 0fd: astore 4
            // 0ff: aload 2
            // 100: aload 1
            // 101: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 Ljava/lang/Object;
            // 104: aload 2
            // 105: aconst_null
            // 106: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 Ljava/lang/Object;
            // 109: aload 2
            // 10a: bipush 3
            // 10b: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label I
            // 10e: bipush 6
            // 110: invokestatic kotlin/jvm/internal/InlineMarker.mark (I)V
            // 113: aload 4
            // 115: aload 1
            // 116: aconst_null
            // 117: aload 2
            // 118: invokeinterface kotlin/jvm/functions/Function3.invoke (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 4
            // 11d: astore 2
            // 11e: bipush 7
            // 120: invokestatic kotlin/jvm/internal/InlineMarker.mark (I)V
            // 123: aload 2
            // 124: aload 6
            // 126: if_acmpne 12c
            // 129: aload 6
            // 12b: areturn
            // 12c: aload 1
            // 12d: invokevirtual kotlinx/coroutines/flow/internal/SafeCollector.releaseIntercepted ()V
            // 130: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
            // 133: areturn
            // 134: astore 2
            // 135: aload 1
            // 136: invokevirtual kotlinx/coroutines/flow/internal/SafeCollector.releaseIntercepted ()V
            // 139: aload 2
            // 13a: athrow
            // 13b: astore 1
            // 13c: aload 0
            // 13d: astore 4
            // 13f: new kotlinx/coroutines/flow/ThrowingCollector
            // 142: dup
            // 143: aload 1
            // 144: invokespecial kotlinx/coroutines/flow/ThrowingCollector.<init> (Ljava/lang/Throwable;)V
            // 147: checkcast kotlinx/coroutines/flow/FlowCollector
            // 14a: astore 5
            // 14c: aload 4
            // 14e: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined Lkotlin/jvm/functions/Function3;
            // 151: astore 7
            // 153: aload 2
            // 154: aload 1
            // 155: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 Ljava/lang/Object;
            // 158: aload 2
            // 159: aconst_null
            // 15a: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 Ljava/lang/Object;
            // 15d: aload 2
            // 15e: bipush 2
            // 15f: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label I
            // 162: aload 1
            // 163: astore 4
            // 165: aload 5
            // 167: aload 7
            // 169: aload 1
            // 16a: aload 2
            // 16b: invokestatic kotlinx/coroutines/flow/FlowKt__EmittersKt.access$invokeSafely$FlowKt__EmittersKt (Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
            // 16e: aload 6
            // 170: if_acmpne 176
            // 173: aload 6
            // 175: areturn
            // 176: aload 4
            // 178: athrow
         }
      };
   }

   @JvmStatic
   public fun <T> Flow<T>.onEmpty(action: (FlowCollector<T>, Continuation<Unit>) -> Any?): Flow<T> {
      return new Flow<T>(var0, var1) {
         final Function2 $action$inlined;
         final Flow $this_onEmpty$inlined;

         {
            this.$this_onEmpty$inlined = var1;
            this.$action$inlined = var2;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            label110: {
               if (var2 is <unrepresentable>) {
                  var var4: <unrepresentable> = var2 as <unrepresentable>;
                  if ((var2.label and Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var2 = var4;
                     break label110;
                  }
               }

               var2 = new ContinuationImpl(this, var2) {
                  Object L$0;
                  Object L$1;
                  Object L$2;
                  int label;
                  Object result;
                  final <unrepresentable> this$0;

                  {
                     super(var2);
                     this.this$0 = var1;
                  }

                  @Override
                  public final Object invokeSuspend(Object var1) {
                     this.result = var1;
                     this.label |= Integer.MIN_VALUE;
                     return this.this$0.collect(null, this);
                  }
               };
            }

            var var10000: java.lang.Throwable;
            label634: {
               var var106: SafeCollector;
               label113: {
                  var var7: Any = var2.result;
                  var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var5: Ref.BooleanRef;
                  var var102: <unrepresentable>;
                  if (var2.label != 0) {
                     if (var2.label != 1) {
                        if (var2.label != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var106 = var2.L$0 as SafeCollector;
                        var1 = var2.L$0 as SafeCollector;

                        try {
                           ResultKt.throwOnFailure(var7);
                           break label113;
                        } catch (java.lang.Throwable var16) {
                           var10000 = var16;
                           break label634;
                        }
                     }

                     var5 = var2.L$2 as Ref.BooleanRef;
                     var1 = var2.L$1 as FlowCollector;
                     var102 = var2.L$0 as <unrepresentable>;
                     ResultKt.throwOnFailure(var7);
                  } else {
                     ResultKt.throwOnFailure(var7);
                     var var103: Continuation = var2;
                     var5 = new Ref.BooleanRef();
                     var5.element = true;
                     var7 = this.$this_onEmpty$inlined;
                     var var104: FlowCollector = new FlowCollector(var5, var1) {
                        final Ref.BooleanRef $isEmpty;
                        final FlowCollector<T> $this_unsafeFlow;

                        {
                           this.$isEmpty = var1;
                           this.$this_unsafeFlow = var2;
                        }

                        @Override
                        public final Object emit(T var1, Continuation<? super Unit> var2) {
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
                           var var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (var2.label != 0) {
                              if (var2.label != 1) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              ResultKt.throwOnFailure(var5);
                           } else {
                              ResultKt.throwOnFailure(var5);
                              this.$isEmpty.element = false;
                              var5 = this.$this_unsafeFlow;
                              var2.label = 1;
                              if (((FlowCollector<Object>)var5).emit(var1, var2) === var7) {
                                 return var7;
                              }
                           }

                           return Unit.INSTANCE;
                        }
                     };
                     var2.L$0 = this;
                     var2.L$1 = var1;
                     var2.L$2 = var5;
                     var2.label = 1;
                     if (((Flow)var7).collect(var104, var2) === var6) {
                        return var6;
                     }

                     var102 = this;
                  }

                  if (!var5.element) {
                     return Unit.INSTANCE;
                  }

                  var106 = new SafeCollector(var1, var2.getContext());
                  var1 = var106;

                  try {
                     var105 = var102.$action$inlined;
                  } catch (java.lang.Throwable var15) {
                     var10000 = var15;
                     break label634;
                  }

                  var1 = var106;

                  try {
                     var2.L$0 = var106;
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break label634;
                  }

                  var1 = var106;

                  try {
                     var2.L$1 = null;
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break label634;
                  }

                  var1 = var106;

                  try {
                     var2.L$2 = null;
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label634;
                  }

                  var1 = var106;

                  try {
                     var2.label = 2;
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label634;
                  }

                  var1 = var106;

                  try {
                     InlineMarker.mark(6);
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break label634;
                  }

                  var1 = var106;

                  try {
                     var100 = var105.invoke(var106, var2);
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break label634;
                  }

                  var1 = var106;

                  try {
                     InlineMarker.mark(7);
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label634;
                  }

                  if (var100 === var6) {
                     return var6;
                  }
               }

               var106.releaseIntercepted();
               return Unit.INSTANCE;
            }

            var1.releaseIntercepted();
            throw var10000;
         }
      };
   }

   @JvmStatic
   public fun <T> Flow<T>.onStart(action: (FlowCollector<T>, Continuation<Unit>) -> Any?): Flow<T> {
      return new Flow<T>(var1, var0) {
         final Function2 $action$inlined;
         final Flow $this_onStart$inlined;

         {
            this.$action$inlined = var1;
            this.$this_onStart$inlined = var2;
         }

         @Override
         public Object collect(FlowCollector<? super T> param1, Continuation<? super Unit> param2) {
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
            //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
            //
            // Bytecode:
            // 000: aload 2
            // 001: instanceof kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1
            // 004: ifeq 02b
            // 007: aload 2
            // 008: checkcast kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1
            // 00b: astore 4
            // 00d: aload 4
            // 00f: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.label I
            // 012: ldc -2147483648
            // 014: iand
            // 015: ifeq 02b
            // 018: aload 4
            // 01a: aload 4
            // 01c: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.label I
            // 01f: ldc -2147483648
            // 021: iadd
            // 022: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.label I
            // 025: aload 4
            // 027: astore 2
            // 028: goto 035
            // 02b: new kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1
            // 02e: dup
            // 02f: aload 0
            // 030: aload 2
            // 031: invokespecial kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.<init> (Lkotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;Lkotlin/coroutines/Continuation;)V
            // 034: astore 2
            // 035: aload 2
            // 036: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.result Ljava/lang/Object;
            // 039: astore 6
            // 03b: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
            // 03e: astore 7
            // 040: aload 2
            // 041: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.label I
            // 044: istore 3
            // 045: iload 3
            // 046: ifeq 093
            // 049: iload 3
            // 04a: bipush 1
            // 04b: if_icmpeq 065
            // 04e: iload 3
            // 04f: bipush 2
            // 050: if_icmpne 05b
            // 053: aload 6
            // 055: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 058: goto 123
            // 05b: new java/lang/IllegalStateException
            // 05e: dup
            // 05f: ldc "call to 'resume' before 'invoke' with coroutine"
            // 061: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
            // 064: athrow
            // 065: aload 2
            // 066: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.L$2 Ljava/lang/Object;
            // 069: checkcast kotlinx/coroutines/flow/internal/SafeCollector
            // 06c: astore 1
            // 06d: aload 2
            // 06e: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.L$1 Ljava/lang/Object;
            // 071: checkcast kotlinx/coroutines/flow/FlowCollector
            // 074: astore 4
            // 076: aload 2
            // 077: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.L$0 Ljava/lang/Object;
            // 07a: checkcast kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1
            // 07d: astore 5
            // 07f: aload 6
            // 081: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 084: aload 1
            // 085: astore 6
            // 087: goto 0f3
            // 08a: astore 2
            // 08b: aload 1
            // 08c: astore 4
            // 08e: aload 2
            // 08f: astore 1
            // 090: goto 128
            // 093: aload 6
            // 095: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
            // 098: aload 2
            // 099: checkcast kotlin/coroutines/Continuation
            // 09c: astore 4
            // 09e: new kotlinx/coroutines/flow/internal/SafeCollector
            // 0a1: dup
            // 0a2: aload 1
            // 0a3: aload 2
            // 0a4: invokeinterface kotlin/coroutines/Continuation.getContext ()Lkotlin/coroutines/CoroutineContext; 1
            // 0a9: invokespecial kotlinx/coroutines/flow/internal/SafeCollector.<init> (Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/CoroutineContext;)V
            // 0ac: astore 4
            // 0ae: aload 0
            // 0af: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.$action$inlined Lkotlin/jvm/functions/Function2;
            // 0b2: astore 5
            // 0b4: aload 2
            // 0b5: aload 0
            // 0b6: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.L$0 Ljava/lang/Object;
            // 0b9: aload 2
            // 0ba: aload 1
            // 0bb: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.L$1 Ljava/lang/Object;
            // 0be: aload 2
            // 0bf: aload 4
            // 0c1: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.L$2 Ljava/lang/Object;
            // 0c4: aload 2
            // 0c5: bipush 1
            // 0c6: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.label I
            // 0c9: bipush 6
            // 0cb: invokestatic kotlin/jvm/internal/InlineMarker.mark (I)V
            // 0ce: aload 5
            // 0d0: aload 4
            // 0d2: aload 2
            // 0d3: invokeinterface kotlin/jvm/functions/Function2.invoke (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
            // 0d8: astore 5
            // 0da: bipush 7
            // 0dc: invokestatic kotlin/jvm/internal/InlineMarker.mark (I)V
            // 0df: aload 5
            // 0e1: aload 7
            // 0e3: if_acmpne 0e9
            // 0e6: aload 7
            // 0e8: areturn
            // 0e9: aload 0
            // 0ea: astore 5
            // 0ec: aload 4
            // 0ee: astore 6
            // 0f0: aload 1
            // 0f1: astore 4
            // 0f3: aload 6
            // 0f5: invokevirtual kotlinx/coroutines/flow/internal/SafeCollector.releaseIntercepted ()V
            // 0f8: aload 5
            // 0fa: getfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.$this_onStart$inlined Lkotlinx/coroutines/flow/Flow;
            // 0fd: astore 1
            // 0fe: aload 2
            // 0ff: aconst_null
            // 100: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.L$0 Ljava/lang/Object;
            // 103: aload 2
            // 104: aconst_null
            // 105: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.L$1 Ljava/lang/Object;
            // 108: aload 2
            // 109: aconst_null
            // 10a: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.L$2 Ljava/lang/Object;
            // 10d: aload 2
            // 10e: bipush 2
            // 10f: putfield kotlinx/coroutines/flow/FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1.label I
            // 112: aload 1
            // 113: aload 4
            // 115: aload 2
            // 116: invokeinterface kotlinx/coroutines/flow/Flow.collect (Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
            // 11b: aload 7
            // 11d: if_acmpne 123
            // 120: aload 7
            // 122: areturn
            // 123: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
            // 126: areturn
            // 127: astore 1
            // 128: aload 4
            // 12a: invokevirtual kotlinx/coroutines/flow/internal/SafeCollector.releaseIntercepted ()V
            // 12d: aload 1
            // 12e: athrow
         }
      };
   }

   @JvmStatic
   public inline fun <T, R> Flow<T>.transform(crossinline transform: (FlowCollector<R>, T, Continuation<Unit>) -> Any?): Flow<R> {
      return FlowKt.flow((new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(var0, var1, null) {
         final Flow<T> $this_transform;
         final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;
         private Object L$0;
         int label;

         {
            super(2, var3);
            this.$this_transform = var1;
            this.$transform = var2;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_transform, this.$transform, var2);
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
               var1 = this.$this_transform;
               var4 = new FlowCollector(this.$transform, var4) {
                  final FlowCollector<R> $$this$flow;
                  final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;

                  {
                     this.$transform = var1;
                     this.$$this$flow = var2;
                  }

                  @Override
                  public final Object emit(T var1, Continuation<? super Unit> var2) {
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
                     var var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (var2.label != 0) {
                        if (var2.label != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var5);
                     } else {
                        ResultKt.throwOnFailure(var5);
                        var var6: Function3 = this.$transform;
                        var5 = this.$$this$flow;
                        var2.label = 1;
                        if (var6.invoke(var5, var1, var2) === var8) {
                           return var8;
                        }
                     }

                     return Unit.INSTANCE;
                  }

                  public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                     InlineMarker.mark(4);
                     new ContinuationImpl(this, var2) {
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
                           return this.this$0.emit(null, this as Continuation<? super Unit>);
                        }
                     };
                     InlineMarker.mark(5);
                     this.$transform.invoke(this.$$this$flow, (T)var1, var2);
                     return Unit.INSTANCE;
                  }
               };
               var var5: Continuation = this;
               this.label = 1;
               if (var1.collect(var4, var5) === var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }

         public final Object invokeSuspend$$forInline(Object var1) {
            var var2: FlowCollector = this.L$0 as FlowCollector;
            var1 = this.$this_transform;
            var var3: FlowCollector = new FlowCollector(this.$transform, var2) {
               final FlowCollector<R> $$this$flow;
               final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;

               {
                  this.$transform = var1;
                  this.$$this$flow = var2;
               }

               @Override
               public final Object emit(T var1, Continuation<? super Unit> var2) {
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
                           return this.this$0.emit(null, this as Continuation<? super Unit>);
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
                     var var6: Function3 = this.$transform;
                     var5 = this.$$this$flow;
                     var2.label = 1;
                     if (var6.invoke(var5, var1, var2) === var8) {
                        return var8;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                  InlineMarker.mark(4);
                  new ContinuationImpl(this, var2) {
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
                        return this.this$0.emit(null, this as Continuation<? super Unit>);
                     }
                  };
                  InlineMarker.mark(5);
                  this.$transform.invoke(this.$$this$flow, (T)var1, var2);
                  return Unit.INSTANCE;
               }
            };
            var var5: Continuation = this;
            InlineMarker.mark(0);
            var1.collect(var3, var5);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   internal inline fun <T, R> Flow<T>.unsafeTransform(crossinline transform: (FlowCollector<R>, T, Continuation<Unit>) -> Any?): Flow<R> {
      return new Flow<R>(var0, var1) {
         final Flow $this_unsafeTransform$inlined;
         final Function3 $transform$inlined;

         {
            this.$this_unsafeTransform$inlined = var1;
            this.$transform$inlined = var2;
         }

         @Override
         public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            var var3: Any = this.$this_unsafeTransform$inlined.collect(new FlowCollector(this.$transform$inlined, var1) {
               final FlowCollector<R> $this_unsafeFlow;
               final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;

               {
                  this.$transform = var1;
                  this.$this_unsafeFlow = var2;
               }

               @Override
               public final Object emit(T var1, Continuation<? super Unit> var2) {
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
                  var var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (var2.label != 0) {
                     if (var2.label != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var5);
                  } else {
                     ResultKt.throwOnFailure(var5);
                     var var6: Function3 = this.$transform;
                     var5 = this.$this_unsafeFlow;
                     var2.label = 1;
                     if (var6.invoke(var5, var1, var2) === var8) {
                        return var8;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                  InlineMarker.mark(4);
                  new ContinuationImpl(this, var2) {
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
                        return this.this$0.emit(null, this as Continuation<? super Unit>);
                     }
                  };
                  InlineMarker.mark(5);
                  this.$transform.invoke(this.$this_unsafeFlow, (T)var1, var2);
                  return Unit.INSTANCE;
               }
            }, var2);
            return if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var3 else Unit.INSTANCE;
         }

         public Object collect$$forInline(FlowCollector var1, Continuation var2) {
            InlineMarker.mark(4);
            new ContinuationImpl(this, var2) {
               int label;
               Object result;
               final <unrepresentable> this$0;

               {
                  super(var2);
                  this.this$0 = var1;
               }

               @Override
               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.collect(null, this);
               }
            };
            InlineMarker.mark(5);
            var var3: Flow = this.$this_unsafeTransform$inlined;
            var1 = new FlowCollector(this.$transform$inlined, var1) {
               final FlowCollector<R> $this_unsafeFlow;
               final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;

               {
                  this.$transform = var1;
                  this.$this_unsafeFlow = var2;
               }

               @Override
               public final Object emit(T var1, Continuation<? super Unit> var2) {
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
                           return this.this$0.emit(null, this as Continuation<? super Unit>);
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
                     var var6: Function3 = this.$transform;
                     var5 = this.$this_unsafeFlow;
                     var2.label = 1;
                     if (var6.invoke(var5, var1, var2) === var8) {
                        return var8;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                  InlineMarker.mark(4);
                  new ContinuationImpl(this, var2) {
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
                        return this.this$0.emit(null, this as Continuation<? super Unit>);
                     }
                  };
                  InlineMarker.mark(5);
                  this.$transform.invoke(this.$this_unsafeFlow, (T)var1, var2);
                  return Unit.INSTANCE;
               }
            };
            InlineMarker.mark(0);
            var3.collect(var1, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      };
   }
}
