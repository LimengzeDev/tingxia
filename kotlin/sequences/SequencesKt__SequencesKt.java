package kotlin.sequences

import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.random.Random

// $VF: Class flags could not be determined
internal class SequencesKt__SequencesKt : SequencesKt__SequencesJVMKt {
   open fun SequencesKt__SequencesKt() {
   }

   @JvmStatic
   public inline fun <T> Sequence(crossinline iterator: () -> Iterator<T>): Sequence<T> {
      return new Sequence<T>(var0) {
         final Function0<java.util.Iterator<T>> $iterator;

         {
            this.$iterator = var1;
         }

         @Override
         public java.util.Iterator<T> iterator() {
            return this.$iterator.invoke() as java.util.Iterator<T>;
         }
      };
   }

   @JvmStatic
   public fun <T> Iterator<T>.asSequence(): Sequence<T> {
      return SequencesKt.constrainOnce(new Sequence<T>(var0) {
         final java.util.Iterator $this_asSequence$inlined;

         {
            this.$this_asSequence$inlined = var1;
         }

         @Override
         public java.util.Iterator<T> iterator() {
            return this.$this_asSequence$inlined;
         }
      });
   }

   @JvmStatic
   public fun <T> Sequence<T>.constrainOnce(): Sequence<T> {
      if (var0 !is ConstrainedOnceSequence) {
         var0 = new ConstrainedOnceSequence(var0);
      }

      return var0;
   }

   @JvmStatic
   public fun <T> emptySequence(): Sequence<T> {
      return EmptySequence.INSTANCE;
   }

   @JvmStatic
   internal fun <T, C, R> flatMapIndexed(source: Sequence<T>, transform: (Int, T) -> C, iterator: (C) -> Iterator<R>): Sequence<R> {
      return SequencesKt.sequence((new Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object>(var0, var1, var2, null) {
         final Function1<C, java.util.Iterator<R>> $iterator;
         final Sequence<T> $source;
         final Function2<Integer, T, C> $transform;
         int I$0;
         private Object L$0;
         Object L$1;
         int label;

         {
            super(2, var4);
            this.$source = var1;
            this.$transform = var2;
            this.$iterator = var3;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$source, this.$transform, this.$iterator, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super R> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var4: java.util.Iterator;
            var var9: Int;
            if (this.label != 0) {
               if (this.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var9 = this.I$0;
               var4 = this.L$1 as java.util.Iterator;
               var var5: SequenceScope = this.L$0 as SequenceScope;
               ResultKt.throwOnFailure(var1);
               var1 = var5;
            } else {
               ResultKt.throwOnFailure(var1);
               var1 = this.L$0 as SequenceScope;
               var9 = 0;
               var4 = this.$source.iterator();
            }

            while (var4.hasNext()) {
               var var7: Any = var4.next();
               var var3: Int = var9 + 1;
               if (var9 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               var7 = this.$iterator.invoke(this.$transform.invoke(Boxing.boxInt(var9), var7)) as java.util.Iterator;
               var var12: Continuation = this;
               this.L$0 = var1;
               this.L$1 = var4;
               this.I$0 = var3;
               this.label = 1;
               if (var1.yieldAll((java.util.Iterator)var7, var12) === var6) {
                  return var6;
               }

               var9 = var3;
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <T> Sequence<Sequence<T>>.flatten(): Sequence<T> {
      return flatten$SequencesKt__SequencesKt(var0, <unrepresentable>.INSTANCE);
   }

   @JvmStatic
   private fun <T, R> Sequence<T>.flatten(iterator: (T) -> Iterator<R>): Sequence<R> {
      return (Sequence<R>)(if (var0 is TransformingSequence)
         (var0 as TransformingSequence).flatten$kotlin_stdlib(var1)
         else
         new FlatteningSequence(var0, <unrepresentable>.INSTANCE, var1));
   }

   @JvmStatic
   public fun <T> Sequence<Iterable<T>>.flatten(): Sequence<T> {
      return flatten$SequencesKt__SequencesKt(var0, <unrepresentable>.INSTANCE);
   }

   @JvmStatic
   public fun <T : Any> generateSequence(seed: T?, nextFunction: (T) -> T?): Sequence<T> {
      if (var0 == null) {
         var0 = EmptySequence.INSTANCE;
      } else {
         var0 = new GeneratorSequence((new Function0<T>(var0) {
            final T $seed;

            {
               super(0);
               this.$seed = (T)var1;
            }

            @Override
            public final T invoke() {
               return this.$seed;
            }
         }) as Function0, var1);
      }

      return var0;
   }

   @JvmStatic
   public fun <T : Any> generateSequence(nextFunction: () -> T?): Sequence<T> {
      return SequencesKt.constrainOnce(new GeneratorSequence(var0, (new Function1<T, T>(var0) {
         final Function0<T> $nextFunction;

         {
            super(1);
            this.$nextFunction = var1;
         }

         @Override
         public final T invoke(T var1) {
            return (T)this.$nextFunction.invoke();
         }
      }) as Function1));
   }

   @JvmStatic
   public fun <T : Any> generateSequence(seedFunction: () -> T?, nextFunction: (T) -> T?): Sequence<T> {
      return new GeneratorSequence(var0, var1);
   }

   @JvmStatic
   public fun <T> Sequence<T>.ifEmpty(defaultValue: () -> Sequence<T>): Sequence<T> {
      return SequencesKt.sequence((new Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object>(var0, var1, null) {
         final Function0<Sequence<T>> $defaultValue;
         final Sequence<T> $this_ifEmpty;
         private Object L$0;
         int label;

         {
            super(2, var3);
            this.$this_ifEmpty = var1;
            this.$defaultValue = var2;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_ifEmpty, this.$defaultValue, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super T> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
               if (this.label != 1 && this.label != 2) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var1 = this.L$0 as SequenceScope;
               var var4: java.util.Iterator = this.$this_ifEmpty.iterator();
               if (var4.hasNext()) {
                  var var5: Continuation = this;
                  this.label = 1;
                  if (var1.yieldAll(var4, var5) === var3) {
                     return var3;
                  }
               } else {
                  var var7: Sequence = this.$defaultValue.invoke() as Sequence;
                  var var8: Continuation = this;
                  this.label = 2;
                  if (var1.yieldAll(var7, var8) === var3) {
                     return var3;
                  }
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public inline fun <T> Sequence<T>?.orEmpty(): Sequence<T> {
      var var1: Sequence = var0;
      if (var0 == null) {
         var1 = SequencesKt.emptySequence();
      }

      return var1;
   }

   @JvmStatic
   public fun <T> sequenceOf(vararg elements: T): Sequence<T> {
      var var1: Boolean;
      if (var0.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      var var2: Sequence;
      if (var1) {
         var2 = SequencesKt.emptySequence();
      } else {
         var2 = ArraysKt.asSequence(var0);
      }

      return var2;
   }

   @JvmStatic
   public fun <T> Sequence<T>.shuffled(): Sequence<T> {
      return SequencesKt.shuffled(var0, Random.Default);
   }

   @JvmStatic
   public fun <T> Sequence<T>.shuffled(random: Random): Sequence<T> {
      return SequencesKt.sequence((new Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object>(var0, var1, null) {
         final Random $random;
         final Sequence<T> $this_shuffled;
         private Object L$0;
         Object L$1;
         int label;

         {
            super(2, var3);
            this.$this_shuffled = var1;
            this.$random = var2;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_shuffled, this.$random, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super T> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var3: SequenceScope;
            if (this.label != 0) {
               if (this.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var var4: java.util.List = this.L$1 as java.util.List;
               var3 = this.L$0 as SequenceScope;
               ResultKt.throwOnFailure(var1);
               var1 = var4;
            } else {
               ResultKt.throwOnFailure(var1);
               var3 = this.L$0 as SequenceScope;
               var1 = SequencesKt.toMutableList(this.$this_shuffled);
            }

            while (var1.isEmpty() ^ true) {
               var var8: Int = this.$random.nextInt(var1.size());
               var var5: Any = CollectionsKt.removeLast(var1);
               var var9: Any = var5;
               if (var8 < var1.size()) {
                  var9 = var1.set(var8, var5);
               }

               var5 = this;
               this.L$0 = var3;
               this.L$1 = var1;
               this.label = 1;
               if (var3.yield(var9, (Continuation<? super Unit>)var5) === var6) {
                  return var6;
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <T, R> Sequence<Pair<T, R>>.unzip(): Pair<List<T>, List<R>> {
      var var1: ArrayList = new ArrayList();
      var var2: ArrayList = new ArrayList();

      for (Pair var3 : var0) {
         var1.add(var3.getFirst());
         var2.add(var3.getSecond());
      }

      return TuplesKt.to(var1, var2);
   }
}
