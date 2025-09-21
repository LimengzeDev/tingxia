package kotlin.collections

import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2

internal fun checkWindowSizeStep(size: Int, step: Int) {
   var var2: Boolean;
   if (var0 > 0 && var1 > 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   if (!var2) {
      var var4: java.lang.String;
      if (var0 != var1) {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Both size ");
         var3.append(var0);
         var3.append(" and step ");
         var3.append(var1);
         var3.append(" must be greater than zero.");
         var4 = var3.toString();
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("size ");
         var5.append(var0);
         var5.append(" must be greater than zero.");
         var4 = var5.toString();
      }

      throw new IllegalArgumentException(var4.toString());
   }
}

internal fun <T> windowedIterator(iterator: Iterator<T>, size: Int, step: Int, partialWindows: Boolean, reuseBuffer: Boolean): Iterator<List<T>> {
   return (java.util.Iterator<java.util.List<T>>)(if (!var0.hasNext())
      EmptyIterator.INSTANCE
      else
      SequencesKt.iterator(
         (new Function2<SequenceScope<? super java.util.List<? extends T>>, Continuation<? super Unit>, Object>(var1, var2, var0, var4, var3, null) {
            final java.util.Iterator<T> $iterator;
            final boolean $partialWindows;
            final boolean $reuseBuffer;
            final int $size;
            final int $step;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
               super(2, var6);
               this.$size = var1;
               this.$step = var2;
               this.$iterator = var3;
               this.$reuseBuffer = var4;
               this.$partialWindows = var5;
            }

            @Override
            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(this.$size, this.$step, this.$iterator, this.$reuseBuffer, this.$partialWindows, var2);
               var3.L$0 = var1;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(SequenceScope<? super java.util.List<? extends T>> var1, Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            @Override
            public final Object invokeSuspend(Object var1) {
               var var9: Any;
               var var18: <unrepresentable>;
               var var22: RingBuffer;
               label137: {
                  var var23: java.util.Iterator;
                  label147: {
                     var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var3: Int;
                     var var6: <unrepresentable>;
                     var var7: java.util.Iterator;
                     var var11: ArrayList;
                     var var14: Int;
                     if (this.label != 0) {
                        if (this.label != 1) {
                           if (this.label == 2) {
                              ResultKt.throwOnFailure(var1);
                              return Unit.INSTANCE;
                           }

                           if (this.label != 3) {
                              if (this.label != 4) {
                                 if (this.label != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 ResultKt.throwOnFailure(var1);
                                 return Unit.INSTANCE;
                              }

                              var22 = this.L$1 as RingBuffer;
                              var var24: SequenceScope = this.L$0 as SequenceScope;
                              ResultKt.throwOnFailure(var1);
                              var18 = this;
                              var22.removeFirst(this.$step);
                              var1 = var24;
                              break label137;
                           }

                           var23 = this.L$2 as java.util.Iterator;
                           var22 = this.L$1 as RingBuffer;
                           var var27: SequenceScope = this.L$0 as SequenceScope;
                           ResultKt.throwOnFailure(var1);
                           var18 = this;
                           var1 = var22;
                           var22.removeFirst(this.$step);
                           var5 = var27;
                           break label147;
                        }

                        var3 = this.I$0;
                        var7 = this.L$2 as java.util.Iterator;
                        var var4: ArrayList = this.L$1 as ArrayList;
                        var var8: SequenceScope = this.L$0 as SequenceScope;
                        ResultKt.throwOnFailure(var1);
                        var6 = this;
                        if (this.$reuseBuffer) {
                           var4.clear();
                           var11 = var4;
                        } else {
                           var11 = new ArrayList(this.$size);
                        }

                        var14 = var3;
                        var5 = var8;
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var5 = this.L$0 as SequenceScope;
                        var14 = RangesKt.coerceAtMost(this.$size, 1024);
                        var3 = this.$step - this.$size;
                        if (this.$step - this.$size < 0) {
                           var1 = new RingBuffer(var14);
                           var23 = this.$iterator;
                           var18 = this;
                           break label147;
                        }

                        var11 = new ArrayList(var14);
                        var14 = 0;
                        var7 = this.$iterator;
                        var6 = this;
                     }

                     while (var7.hasNext()) {
                        var var19: Any = var7.next();
                        if (var14 > 0) {
                           var14--;
                        } else {
                           var11.add(var19);
                           if (var11.size() == var6.$size) {
                              var var10: Continuation = var6;
                              var6.L$0 = var5;
                              var6.L$1 = var11;
                              var6.L$2 = var7;
                              var6.I$0 = var3;
                              var6.label = 1;
                              if (var5.yield(var11, var10) === var9) {
                                 return var9;
                              }

                              if (var6.$reuseBuffer) {
                                 var11.clear();
                                 var11 = var11;
                              } else {
                                 var11 = new ArrayList(var6.$size);
                              }

                              var14 = var3;
                              var5 = var5;
                           }
                        }
                     }

                     if (var11.isEmpty() xor true && (var6.$partialWindows || var11.size() == var6.$size)) {
                        var var20: Continuation = var6;
                        var6.L$0 = null;
                        var6.L$1 = null;
                        var6.L$2 = null;
                        var6.label = 2;
                        if (var5.yield(var11, var20) === var9) {
                           return var9;
                        }
                     }

                     return Unit.INSTANCE;
                  }

                  while (var23.hasNext()) {
                     var1.add(var23.next());
                     if (var1.isFull()) {
                        if (var1.size() < var18.$size) {
                           var1 = var1.expanded(var18.$size);
                        } else {
                           var var29: java.util.List;
                           if (var18.$reuseBuffer) {
                              var29 = var1;
                           } else {
                              var29 = new ArrayList(var1);
                           }

                           var var31: Continuation = var18;
                           var18.L$0 = var5;
                           var18.L$1 = var1;
                           var18.L$2 = var23;
                           var18.label = 3;
                           if (var5.yield(var29, var31) === var9) {
                              return var9;
                           }

                           var1.removeFirst(var18.$step);
                           var5 = var5;
                        }
                     }
                  }

                  if (!var18.$partialWindows) {
                     return Unit.INSTANCE;
                  }

                  var1 = var5;
                  var22 = var1;
               }

               while (var22.size() > var18.$step) {
                  var var28: java.util.List;
                  if (var18.$reuseBuffer) {
                     var28 = var22;
                  } else {
                     var28 = new ArrayList(var22);
                  }

                  var var30: Continuation = var18;
                  var18.L$0 = var1;
                  var18.L$1 = var22;
                  var18.L$2 = null;
                  var18.label = 4;
                  if (var1.yield(var28, var30) === var9) {
                     return var9;
                  }

                  var22.removeFirst(var18.$step);
                  var1 = var1;
               }

               if (var22.isEmpty() xor true) {
                  var var26: Continuation = var18;
                  var18.L$0 = null;
                  var18.L$1 = null;
                  var18.L$2 = null;
                  var18.label = 5;
                  if (var1.yield(var22, var26) === var9) {
                     return var9;
                  }
               }

               return Unit.INSTANCE;
            }
         }) as Function2
      ));
}

internal fun <T> Sequence<T>.windowedSequence(size: Int, step: Int, partialWindows: Boolean, reuseBuffer: Boolean): Sequence<List<T>> {
   checkWindowSizeStep(var1, var2);
   return (Sequence<java.util.List<T>>)(new Sequence<java.util.List<? extends T>>(var0, var1, var2, var3, var4) {
      final boolean $partialWindows$inlined;
      final boolean $reuseBuffer$inlined;
      final int $size$inlined;
      final int $step$inlined;
      final Sequence $this_windowedSequence$inlined;

      {
         this.$this_windowedSequence$inlined = var1;
         this.$size$inlined = var2;
         this.$step$inlined = var3;
         this.$partialWindows$inlined = var4;
         this.$reuseBuffer$inlined = var5;
      }

      @Override
      public java.util.Iterator<java.util.List<? extends T>> iterator() {
         return SlidingWindowKt.windowedIterator(
            this.$this_windowedSequence$inlined.iterator(), this.$size$inlined, this.$step$inlined, this.$partialWindows$inlined, this.$reuseBuffer$inlined
         );
      }
   });
}

