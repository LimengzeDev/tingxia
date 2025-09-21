package kotlinx.coroutines.flow

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.InlineMarker
import kotlin.jvm.internal.Ref
import kotlinx.coroutines.flow.internal.AbortFlowException
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt

@JvmSynthetic
// $VF: Class flags could not be determined
internal class FlowKt__LimitKt {
   @JvmStatic
   internal suspend inline fun <T> Flow<T>.collectWhile(crossinline predicate: (T, Continuation<Boolean>) -> Any?) {
      label45: {
         if (var2 is <unrepresentable>) {
            var var4: <unrepresentable> = var2 as <unrepresentable>;
            if ((var2.label and Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var2 = var4;
               break label45;
            }
         }

         var2 = new ContinuationImpl(var2) {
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
               return FlowKt__LimitKt.collectWhile(null, null, this);
            }
         };
      }

      var var5: Any = var2.result;
      var var12: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      var var8: AbortFlowException;
      var var10: Any;
      if (var2.label != 0) {
         if (var2.label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var10 = var2.L$0 as <unrepresentable>;

         try {
            ResultKt.throwOnFailure(var5);
            return Unit.INSTANCE;
         } catch (AbortFlowException var6) {
            var8 = var6;
         }
      } else {
         label57: {
            ResultKt.throwOnFailure(var5);
            var10 = new FlowCollector<T>(var1) {
               final Function2<T, Continuation<? super java.lang.Boolean>, Object> $predicate;

               {
                  this.$predicate = var1;
               }

               @Override
               public Object emit(T var1, Continuation<? super Unit> var2) {
                  label29: {
                     if (var2 is <unrepresentable>) {
                        var var4: <unrepresentable> = var2 as <unrepresentable>;
                        if ((var2.label and Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var2 = var4;
                           break label29;
                        }
                     }

                     var2 = new ContinuationImpl(this, var2) {
                        Object L$0;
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

                  var var9: Function2 = (Function2)var2.result;
                  var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var8: Any;
                  if (var2.label != 0) {
                     if (var2.label != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var1 = var2.L$0 as <unrepresentable>;
                     ResultKt.throwOnFailure(var9);
                     var8 = var9;
                  } else {
                     ResultKt.throwOnFailure(var9);
                     var9 = this.$predicate;
                     var2.L$0 = this;
                     var2.label = 1;
                     var8 = var9.invoke(var1, var2);
                     if (var8 === var5) {
                        return var5;
                     }

                     var1 = this;
                  }

                  if (var8 as java.lang.Boolean) {
                     return Unit.INSTANCE;
                  } else {
                     throw new AbortFlowException(var1);
                  }
               }

               public Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                  InlineMarker.mark(4);
                  new ContinuationImpl(this, var2) {
                     Object L$0;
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
                  if (this.$predicate.invoke(var1, var2) as java.lang.Boolean) {
                     return Unit.INSTANCE;
                  } else {
                     throw new AbortFlowException(this as FlowCollector<?>);
                  }
               }
            };

            try {
               var5 = var10 as FlowCollector;
               var2.L$0 = var10;
               var2.label = 1;
               var9 = var0.collect((FlowCollector)var5, var2);
            } catch (AbortFlowException var7) {
               var8 = var7;
               break label57;
            }

            if (var9 === var12) {
               return var12;
            }

            return Unit.INSTANCE;
         }
      }

      FlowExceptions_commonKt.checkOwnership(var8, var10 as FlowCollector<?>);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun <T> `collectWhile$$forInline`(var0: Flow<? extends T>, var1: (T?, Continuation<? super java.lang.Boolean>?) -> Any, var2: Continuation<? super Unit>): Any {
      var var5: FlowCollector = new FlowCollector<T>(var1) {
         final Function2<T, Continuation<? super java.lang.Boolean>, Object> $predicate;

         {
            this.$predicate = var1;
         }

         @Override
         public Object emit(T var1, Continuation<? super Unit> var2) {
            label29: {
               if (var2 is <unrepresentable>) {
                  var var4: <unrepresentable> = var2 as <unrepresentable>;
                  if ((var2.label and Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var2 = var4;
                     break label29;
                  }
               }

               var2 = new ContinuationImpl(this, var2) {
                  Object L$0;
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

            var var9: Function2 = (Function2)var2.result;
            var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var8: Any;
            if (var2.label != 0) {
               if (var2.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var1 = var2.L$0 as <unrepresentable>;
               ResultKt.throwOnFailure(var9);
               var8 = var9;
            } else {
               ResultKt.throwOnFailure(var9);
               var9 = this.$predicate;
               var2.L$0 = this;
               var2.label = 1;
               var8 = var9.invoke(var1, var2);
               if (var8 === var5) {
                  return var5;
               }

               var1 = this;
            }

            if (var8 as java.lang.Boolean) {
               return Unit.INSTANCE;
            } else {
               throw new AbortFlowException(var1 as FlowCollector<?>);
            }
         }

         public Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
            InlineMarker.mark(4);
            new ContinuationImpl(this, var2) {
               Object L$0;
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
            if (this.$predicate.invoke(var1, var2) as java.lang.Boolean) {
               return Unit.INSTANCE;
            } else {
               throw new AbortFlowException(this as FlowCollector<?>);
            }
         }
      };

      try {
         var var3: FlowCollector = var5;
         InlineMarker.mark(0);
         var0.collect(var3, var2);
         InlineMarker.mark(1);
      } catch (AbortFlowException var4) {
         FlowExceptions_commonKt.checkOwnership(var4, var5);
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   public fun <T> Flow<T>.drop(count: Int): Flow<T> {
      var var2: Boolean;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         return new Flow<T>(var0, var1) {
            final int $count$inlined;
            final Flow $this_drop$inlined;

            {
               this.$this_drop$inlined = var1;
               this.$count$inlined = var2;
            }

            @Override
            public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
               var var4: Any = this.$this_drop$inlined.collect(new FlowCollector(new Ref.IntRef(), this.$count$inlined, var1) {
                  final int $count;
                  final Ref.IntRef $skipped;
                  final FlowCollector<T> $this_unsafeFlow;

                  {
                     this.$skipped = var1;
                     this.$count = var2;
                     this.$this_unsafeFlow = var3;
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

                     var var5: Any = var2.result;
                     var var9: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (var2.label != 0) {
                        if (var2.label != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var5);
                     } else {
                        ResultKt.throwOnFailure(var5);
                        if (this.$skipped.element < this.$count) {
                           this.$skipped.element++;
                           var var8: Int = this.$skipped.element;
                           return Unit.INSTANCE;
                        }

                        var5 = this.$this_unsafeFlow;
                        var2.label = 1;
                        if (((FlowCollector<Object>)var5).emit(var1, var2) === var9) {
                           return var9;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }, var2);
               return if (var4 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var4 else Unit.INSTANCE;
            }
         };
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Drop count should be non-negative, but had ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   @JvmStatic
   public fun <T> Flow<T>.dropWhile(predicate: (T, Continuation<Boolean>) -> Any?): Flow<T> {
      return new Flow<T>(var0, var1) {
         final Function2 $predicate$inlined;
         final Flow $this_dropWhile$inlined;

         {
            this.$this_dropWhile$inlined = var1;
            this.$predicate$inlined = var2;
         }

         @Override
         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            var var4: Any = this.$this_dropWhile$inlined.collect(new FlowCollector(new Ref.BooleanRef(), var1, this.$predicate$inlined) {
               final Ref.BooleanRef $matched;
               final Function2<T, Continuation<? super java.lang.Boolean>, Object> $predicate;
               final FlowCollector<T> $this_unsafeFlow;

               {
                  this.$matched = var1;
                  this.$this_unsafeFlow = var2;
                  this.$predicate = var3;
               }

               @Override
               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  label52: {
                     if (var2 is <unrepresentable>) {
                        var var4: <unrepresentable> = var2 as <unrepresentable>;
                        if ((var2.label and Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var2 = var4;
                           break label52;
                        }
                     }

                     var2 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        Object L$1;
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
                  var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var8: <unrepresentable>;
                  if (var2.label != 0) {
                     if (var2.label == 1) {
                        ResultKt.throwOnFailure(var5);
                        return Unit.INSTANCE;
                     }

                     if (var2.label != 2) {
                        if (var2.label != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var5);
                        return Unit.INSTANCE;
                     }

                     var1 = var2.L$1;
                     var8 = var2.L$0 as <unrepresentable>;
                     ResultKt.throwOnFailure(var5);
                  } else {
                     ResultKt.throwOnFailure(var5);
                     if (this.$matched.element) {
                        var var11: FlowCollector = this.$this_unsafeFlow;
                        var2.label = 1;
                        if (var11.emit(var1, var2) === var6) {
                           return var6;
                        }

                        return Unit.INSTANCE;
                     }

                     var var9: Function2 = this.$predicate;
                     var2.L$0 = this;
                     var2.L$1 = var1;
                     var2.label = 2;
                     var5 = var9.invoke(var1, var2);
                     if (var5 === var6) {
                        return var6;
                     }

                     var8 = this;
                  }

                  if (var5 as java.lang.Boolean) {
                     return Unit.INSTANCE;
                  } else {
                     var8.$matched.element = true;
                     var var10: FlowCollector = var8.$this_unsafeFlow;
                     var2.L$0 = null;
                     var2.L$1 = null;
                     var2.label = 3;
                     return if (var10.emit(var1, var2) === var6) var6 else Unit.INSTANCE;
                  }
               }
            }, var2);
            return if (var4 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var4 else Unit.INSTANCE;
         }
      };
   }

   @JvmStatic
   private suspend fun <T> FlowCollector<T>.emitAbort(value: T) {
      label23: {
         if (var2 is <unrepresentable>) {
            var var4: <unrepresentable> = var2 as <unrepresentable>;
            if ((var2.label and Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var2 = var4;
               break label23;
            }
         }

         var2 = new ContinuationImpl(var2) {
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
               return FlowKt__LimitKt.access$emitAbort$FlowKt__LimitKt(null, null, this);
            }
         };
      }

      var var6: Any = var2.result;
      var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      var var8: FlowCollector;
      if (var2.label != 0) {
         if (var2.label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var8 = var2.L$0 as FlowCollector;
         ResultKt.throwOnFailure(var6);
      } else {
         ResultKt.throwOnFailure(var6);
         var2.L$0 = var0;
         var2.label = 1;
         var8 = var0;
         if (var0.emit(var1, var2) === var5) {
            return var5;
         }
      }

      throw new AbortFlowException(var8);
   }

   @JvmStatic
   public fun <T> Flow<T>.take(count: Int): Flow<T> {
      var var2: Boolean;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         return new Flow<T>(var0, var1) {
            final int $count$inlined;
            final Flow $this_take$inlined;

            {
               this.$this_take$inlined = var1;
               this.$count$inlined = var2;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            @Override
            public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
               var var4: Any;
               label93: {
                  if (var2 is <unrepresentable>) {
                     var4 = var2 as <unrepresentable>;
                     if (((var2 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
                        ((<unrepresentable>)var4).label += Integer.MIN_VALUE;
                        break label93;
                     }
                  }

                  var4 = new ContinuationImpl(this, var2) {
                     Object L$0;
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

               var var6: Flow = (Flow)((<unrepresentable>)var4).result;
               var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var19: FlowCollector;
               var var10000: AbortFlowException;
               if (((<unrepresentable>)var4).label != 0) {
                  if (((<unrepresentable>)var4).label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var19 = ((<unrepresentable>)var4).L$0 as FlowCollector;

                  try {
                     ResultKt.throwOnFailure(var6);
                     return Unit.INSTANCE;
                  } catch (AbortFlowException var9) {
                     var10000 = var9;
                  }
               } else {
                  label105: {
                     ResultKt.throwOnFailure(var6);
                     var2 = var4 as Continuation;
                     var var8: Ref.IntRef = new Ref.IntRef();
                     var19 = var1;

                     try {
                        var6 = this.$this_take$inlined;
                     } catch (AbortFlowException var16) {
                        var10000 = var16;
                        break label105;
                     }

                     var19 = var1;

                     var var7: FlowCollector;
                     try {
                        var7 = new FlowCollector() {
                           final Ref.IntRef $consumed;
                           final int $count;
                           final FlowCollector<T> $this_unsafeFlow;

                           {
                              this.$consumed = var1;
                              this.$count = var2;
                              this.$this_unsafeFlow = var3;
                           }

                           @Override
                           public final Object emit(T var1, Continuation<? super Unit> var2) {
                              label37: {
                                 if (var2 is <unrepresentable>) {
                                    var var4: <unrepresentable> = var2 as <unrepresentable>;
                                    if ((var2.label and Integer.MIN_VALUE) != 0) {
                                       var4.label += Integer.MIN_VALUE;
                                       var2 = var4;
                                       break label37;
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
                                 if (var2.label == 1) {
                                    ResultKt.throwOnFailure(var5);
                                    return Unit.INSTANCE;
                                 }

                                 if (var2.label != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 ResultKt.throwOnFailure(var5);
                              } else {
                                 ResultKt.throwOnFailure(var5);
                                 this.$consumed.element++;
                                 if (this.$consumed.element < this.$count) {
                                    var5 = this.$this_unsafeFlow;
                                    var2.label = 1;
                                    if (((FlowCollector<Object>)var5).emit(var1, var2) === var7) {
                                       return var7;
                                    }

                                    return Unit.INSTANCE;
                                 }

                                 var5 = this.$this_unsafeFlow;
                                 var2.label = 2;
                                 if (FlowKt__LimitKt.access$emitAbort$FlowKt__LimitKt((FlowCollector)var5, var1, var2) === var7) {
                                    return var7;
                                 }
                              }

                              return Unit.INSTANCE;
                           }
                        };
                     } catch (AbortFlowException var15) {
                        var10000 = var15;
                        break label105;
                     }

                     var19 = var1;

                     try {
                        var7./* $VF: Unable to resugar constructor */<init>(var8, this.$count$inlined, var1);
                     } catch (AbortFlowException var14) {
                        var10000 = var14;
                        break label105;
                     }

                     var19 = var1;

                     try {
                        var7 = var7;
                     } catch (AbortFlowException var13) {
                        var10000 = var13;
                        break label105;
                     }

                     var19 = var1;

                     try {
                        ((<unrepresentable>)var4).L$0 = var1;
                     } catch (AbortFlowException var12) {
                        var10000 = var12;
                        break label105;
                     }

                     var19 = var1;

                     try {
                        ((<unrepresentable>)var4).label = 1;
                     } catch (AbortFlowException var11) {
                        var10000 = var11;
                        break label105;
                     }

                     var19 = var1;

                     try {
                        var18 = var6.collect(var7, (Continuation<? super Unit>)var4);
                     } catch (AbortFlowException var10) {
                        var10000 = var10;
                        break label105;
                     }

                     if (var18 === var5) {
                        return var5;
                     }

                     return Unit.INSTANCE;
                  }
               }

               FlowExceptions_commonKt.checkOwnership(var10000, var19);
               return Unit.INSTANCE;
            }
         };
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Requested element count ");
         var3.append(var1);
         var3.append(" should be positive");
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   @JvmStatic
   public fun <T> Flow<T>.takeWhile(predicate: (T, Continuation<Boolean>) -> Any?): Flow<T> {
      return new Flow<T>(var0, var1) {
         final Function2 $predicate$inlined;
         final Flow $this_takeWhile$inlined;

         {
            this.$this_takeWhile$inlined = var1;
            this.$predicate$inlined = var2;
         }

         @Override
         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            label45: {
               if (var2 is <unrepresentable>) {
                  var var4: <unrepresentable> = var2 as <unrepresentable>;
                  if ((var2.label and Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var2 = var4;
                     break label45;
                  }
               }

               var2 = new ContinuationImpl(this, var2) {
                  Object L$0;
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

            var var14: Any = var2.result;
            var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var9: AbortFlowException;
            var var13: Any;
            if (var2.label != 0) {
               if (var2.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var13 = var2.L$0 as <unrepresentable>;

               try {
                  ResultKt.throwOnFailure(var14);
                  return Unit.INSTANCE;
               } catch (AbortFlowException var7) {
                  var9 = var7;
               }
            } else {
               label57: {
                  ResultKt.throwOnFailure(var14);
                  var14 = var2;
                  var var6: Flow = this.$this_takeWhile$inlined;
                  var14 = new FlowCollector<T>(this.$predicate$inlined, var1) {
                     final Function2 $predicate$inlined;
                     final FlowCollector $this_unsafeFlow$inlined;

                     {
                        this.$predicate$inlined = var1;
                        this.$this_unsafeFlow$inlined = var2;
                     }

                     @Override
                     public Object emit(T var1, Continuation<? super Unit> var2) {
                        label41: {
                           if (var2 is <unrepresentable>) {
                              var var5: <unrepresentable> = var2 as <unrepresentable>;
                              if ((var2.label and Integer.MIN_VALUE) != 0) {
                                 var5.label += Integer.MIN_VALUE;
                                 var2 = var5;
                                 break label41;
                              }
                           }

                           var2 = new ContinuationImpl(this, var2) {
                              Object L$0;
                              Object L$1;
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
                                 return this.this$0.emit(null, this);
                              }
                           };
                        }

                        var var3: Boolean;
                        label36: {
                           var var6: Any = var2.result;
                           var var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           var3 = true;
                           var var10: Any;
                           if (var2.label != 0) {
                              if (var2.label != 1) {
                                 if (var2.label != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 var1 = var2.L$0 as <unrepresentable>;
                                 ResultKt.throwOnFailure(var6);
                                 break label36;
                              }

                              var10 = (Function2)var2.L$1;
                              var1 = var2.L$0 as <unrepresentable>;
                              ResultKt.throwOnFailure(var6);
                           } else {
                              ResultKt.throwOnFailure(var6);
                              var10 = var2;
                              var10 = this.$predicate$inlined;
                              var2.L$0 = this;
                              var2.L$1 = var1;
                              var2.label = 1;
                              InlineMarker.mark(6);
                              var6 = var10.invoke(var1, var2);
                              InlineMarker.mark(7);
                              if (var6 === var7) {
                                 return var7;
                              }

                              var10 = var1;
                              var1 = this;
                           }

                           if (var6 as java.lang.Boolean) {
                              var6 = var1.$this_unsafeFlow$inlined;
                              var2.L$0 = var1;
                              var2.L$1 = null;
                              var2.label = 2;
                              if (((FlowCollector<Function2>)var6).emit(var10, var2) === var7) {
                                 return var7;
                              }
                           } else {
                              var3 = false;
                           }
                        }

                        if (var3) {
                           return Unit.INSTANCE;
                        } else {
                           throw new AbortFlowException(var1);
                        }
                     }
                  };

                  try {
                     var1 = var14 as FlowCollector;
                     var2.L$0 = var14;
                     var2.label = 1;
                     var11 = var6.collect(var1, var2);
                  } catch (AbortFlowException var8) {
                     var9 = var8;
                     var13 = var14;
                     break label57;
                  }

                  if (var11 === var5) {
                     return var5;
                  }

                  return Unit.INSTANCE;
               }
            }

            FlowExceptions_commonKt.checkOwnership(var9, var13 as FlowCollector<?>);
            return Unit.INSTANCE;
         }
      };
   }

   @JvmStatic
   public fun <T, R> Flow<T>.transformWhile(transform: (FlowCollector<R>, T, Continuation<Boolean>) -> Any?): Flow<R> {
      return FlowKt.flow((new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(var0, var1, null) {
         final Flow<T> $this_transformWhile;
         final Function3<FlowCollector<? super R>, T, Continuation<? super java.lang.Boolean>, Object> $transform;
         private Object L$0;
         int label;

         {
            super(2, var3);
            this.$this_transformWhile = var1;
            this.$transform = var2;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_transformWhile, this.$transform, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var3: Any;
            if (this.label != 0) {
               if (this.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var3 = this.L$0 as <unrepresentable>;

               try {
                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               } catch (AbortFlowException var7) {
                  var1 = var7;
               }
            } else {
               label46: {
                  ResultKt.throwOnFailure(var1);
                  var3 = this.L$0 as FlowCollector;
                  var1 = this.$this_transformWhile;
                  var3 = new FlowCollector<T>(this.$transform, (FlowCollector)var3) {
                     final FlowCollector $$this$flow$inlined;
                     final Function3 $transform$inlined;

                     {
                        this.$transform$inlined = var1;
                        this.$$this$flow$inlined = var2;
                     }

                     @Override
                     public Object emit(T var1, Continuation<? super Unit> var2) {
                        label29: {
                           if (var2 is <unrepresentable>) {
                              var var4: <unrepresentable> = var2 as <unrepresentable>;
                              if ((var2.label and Integer.MIN_VALUE) != 0) {
                                 var4.label += Integer.MIN_VALUE;
                                 var2 = var4;
                                 break label29;
                              }
                           }

                           var2 = new ContinuationImpl(this, var2) {
                              Object L$0;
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
                                 return this.this$0.emit(null, this);
                              }
                           };
                        }

                        var var10: Any = var2.result;
                        var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var var9: Any;
                        if (var2.label != 0) {
                           if (var2.label != 1) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           var1 = var2.L$0 as <unrepresentable>;
                           ResultKt.throwOnFailure(var10);
                           var9 = var10;
                        } else {
                           ResultKt.throwOnFailure(var10);
                           var10 = var2;
                           var var6: Function3 = this.$transform$inlined;
                           var10 = this.$$this$flow$inlined;
                           var2.L$0 = this;
                           var2.label = 1;
                           InlineMarker.mark(6);
                           var9 = var6.invoke(var10, var1, var2);
                           InlineMarker.mark(7);
                           if (var9 === var5) {
                              return var5;
                           }

                           var1 = this;
                        }

                        if (var9 as java.lang.Boolean) {
                           return Unit.INSTANCE;
                        } else {
                           throw new AbortFlowException(var1);
                        }
                     }
                  };

                  try {
                     var var6: FlowCollector = var3 as FlowCollector;
                     var var5: Continuation = this;
                     this.L$0 = var3;
                     this.label = 1;
                     var1 = var1.collect(var6, var5);
                  } catch (AbortFlowException var8) {
                     var1 = var8;
                     break label46;
                  }

                  if (var1 === var4) {
                     return var4;
                  }

                  return Unit.INSTANCE;
               }
            }

            FlowExceptions_commonKt.checkOwnership(var1, var3 as FlowCollector<?>);
            return Unit.INSTANCE;
         }
      }) as Function2);
   }
}
