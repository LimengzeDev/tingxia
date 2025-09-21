package kotlin.sequences

import java.util.ArrayList
import java.util.Comparator
import java.util.HashSet
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import java.util.NoSuchElementException
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Ref

// $VF: Class flags could not be determined
internal class SequencesKt___SequencesKt : SequencesKt___SequencesJvmKt {
   open fun SequencesKt___SequencesKt() {
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.all(predicate: (T) -> Boolean): Boolean {
      var var2: java.util.Iterator = var0.iterator();

      while (var2.hasNext()) {
         if (!var1.invoke(var2.next()) as java.lang.Boolean) {
            return false;
         }
      }

      return true;
   }

   @JvmStatic
   public fun <T> Sequence<T>.any(): Boolean {
      return var0.iterator().hasNext();
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.any(predicate: (T) -> Boolean): Boolean {
      var var2: java.util.Iterator = var0.iterator();

      while (var2.hasNext()) {
         if (var1.invoke(var2.next()) as java.lang.Boolean) {
            return true;
         }
      }

      return false;
   }

   @JvmStatic
   public fun <T> Sequence<T>.asIterable(): Iterable<T> {
      return new java.lang.Iterable<T>(var0) {
         final Sequence $this_asIterable$inlined;

         {
            this.$this_asIterable$inlined = var1;
         }

         @Override
         public java.util.Iterator<T> iterator() {
            return this.$this_asIterable$inlined.iterator();
         }
      };
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.asSequence(): Sequence<T> {
      return var0;
   }

   @JvmStatic
   public inline fun <T, K, V> Sequence<T>.associate(transform: (T) -> Pair<K, V>): Map<K, V> {
      var var2: java.util.Map = new LinkedHashMap();
      var var3: java.util.Iterator = var0.iterator();

      while (var3.hasNext()) {
         var var4: Pair = var1.invoke(var3.next()) as Pair;
         var2.put(var4.getFirst(), var4.getSecond());
      }

      return var2;
   }

   @JvmStatic
   public inline fun <T, K> Sequence<T>.associateBy(keySelector: (T) -> K): Map<K, T> {
      var var2: java.util.Map = new LinkedHashMap();

      for (Object var3 : var0) {
         var2.put(var1.invoke(var3), var3);
      }

      return var2;
   }

   @JvmStatic
   public inline fun <T, K, V> Sequence<T>.associateBy(keySelector: (T) -> K, valueTransform: (T) -> V): Map<K, V> {
      var var3: java.util.Map = new LinkedHashMap();

      for (Object var5 : var0) {
         var3.put(var1.invoke(var5), var2.invoke(var5));
      }

      return var3;
   }

   @JvmStatic
   public inline fun <T, K, M : MutableMap<in K, in T>> Sequence<T>.associateByTo(destination: M, keySelector: (T) -> K): M {
      for (Object var4 : var0) {
         var1.put(var2.invoke(var4), var4);
      }

      return (M)var1;
   }

   @JvmStatic
   public inline fun <T, K, V, M : MutableMap<in K, in V>> Sequence<T>.associateByTo(destination: M, keySelector: (T) -> K, valueTransform: (T) -> V): M {
      for (Object var4 : var0) {
         var1.put(var2.invoke(var4), var3.invoke(var4));
      }

      return (M)var1;
   }

   @JvmStatic
   public inline fun <T, K, V, M : MutableMap<in K, in V>> Sequence<T>.associateTo(destination: M, transform: (T) -> Pair<K, V>): M {
      var var3: java.util.Iterator = var0.iterator();

      while (var3.hasNext()) {
         var var4: Pair = var2.invoke(var3.next()) as Pair;
         var1.put(var4.getFirst(), var4.getSecond());
      }

      return (M)var1;
   }

   @JvmStatic
   public inline fun <K, V> Sequence<K>.associateWith(valueSelector: (K) -> V): Map<K, V> {
      var var2: LinkedHashMap = new LinkedHashMap();

      for (Object var3 : var0) {
         var2.put(var3, var1.invoke(var3));
      }

      return var2;
   }

   @JvmStatic
   public inline fun <K, V, M : MutableMap<in K, in V>> Sequence<K>.associateWithTo(destination: M, valueSelector: (K) -> V): M {
      for (Object var3 : var0) {
         var1.put(var3, var2.invoke(var3));
      }

      return (M)var1;
   }

   @JvmStatic
   public fun Sequence<Byte>.average(): Double {
      var var7: java.util.Iterator = var0.iterator();
      var var1: Double = 0.0;
      var var5: Int = 0;

      while (var7.hasNext()) {
         var var3: Double = var1 + (double)(var7.next() as java.lang.Number).byteValue();
         var var6: Int = var5 + 1;
         var1 = var3;
         var5 = var6;
         if (var6 < 0) {
            CollectionsKt.throwCountOverflow();
            var1 = var3;
            var5 = var6;
         }
      }

      if (var5 == 0) {
         var1 = java.lang.Double.NaN;
      } else {
         var1 = var1 / (double)var5;
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<Double>.average(): Double {
      var var7: java.util.Iterator = var0.iterator();
      var var1: Double = 0.0;
      var var5: Int = 0;

      while (var7.hasNext()) {
         var var3: Double = var1 + (var7.next() as java.lang.Number).doubleValue();
         var var6: Int = var5 + 1;
         var1 = var3;
         var5 = var6;
         if (var6 < 0) {
            CollectionsKt.throwCountOverflow();
            var1 = var3;
            var5 = var6;
         }
      }

      if (var5 == 0) {
         var1 = java.lang.Double.NaN;
      } else {
         var1 = var1 / (double)var5;
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<Float>.average(): Double {
      var var7: java.util.Iterator = var0.iterator();
      var var1: Double = 0.0;
      var var5: Int = 0;

      while (var7.hasNext()) {
         var var3: Double = var1 + (double)(var7.next() as java.lang.Number).floatValue();
         var var6: Int = var5 + 1;
         var1 = var3;
         var5 = var6;
         if (var6 < 0) {
            CollectionsKt.throwCountOverflow();
            var1 = var3;
            var5 = var6;
         }
      }

      if (var5 == 0) {
         var1 = java.lang.Double.NaN;
      } else {
         var1 = var1 / (double)var5;
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<Int>.average(): Double {
      var var7: java.util.Iterator = var0.iterator();
      var var1: Double = 0.0;
      var var5: Int = 0;

      while (var7.hasNext()) {
         var var3: Double = var1 + (double)(var7.next() as java.lang.Number).intValue();
         var var6: Int = var5 + 1;
         var1 = var3;
         var5 = var6;
         if (var6 < 0) {
            CollectionsKt.throwCountOverflow();
            var1 = var3;
            var5 = var6;
         }
      }

      if (var5 == 0) {
         var1 = java.lang.Double.NaN;
      } else {
         var1 = var1 / (double)var5;
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<Long>.average(): Double {
      var var7: java.util.Iterator = var0.iterator();
      var var1: Double = 0.0;
      var var5: Int = 0;

      while (var7.hasNext()) {
         var var3: Double = var1 + (double)(var7.next() as java.lang.Number).longValue();
         var var6: Int = var5 + 1;
         var1 = var3;
         var5 = var6;
         if (var6 < 0) {
            CollectionsKt.throwCountOverflow();
            var1 = var3;
            var5 = var6;
         }
      }

      if (var5 == 0) {
         var1 = java.lang.Double.NaN;
      } else {
         var1 = var1 / (double)var5;
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<Short>.average(): Double {
      var var7: java.util.Iterator = var0.iterator();
      var var1: Double = 0.0;
      var var5: Int = 0;

      while (var7.hasNext()) {
         var var3: Double = var1 + (double)(var7.next() as java.lang.Number).shortValue();
         var var6: Int = var5 + 1;
         var1 = var3;
         var5 = var6;
         if (var6 < 0) {
            CollectionsKt.throwCountOverflow();
            var1 = var3;
            var5 = var6;
         }
      }

      if (var5 == 0) {
         var1 = java.lang.Double.NaN;
      } else {
         var1 = var1 / (double)var5;
      }

      return var1;
   }

   @JvmStatic
   public fun <T> Sequence<T>.chunked(size: Int): Sequence<List<T>> {
      return SequencesKt.windowed(var0, var1, var1, true);
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.chunked(size: Int, transform: (List<T>) -> R): Sequence<R> {
      return SequencesKt.windowed(var0, var1, var1, true, var2);
   }

   @JvmStatic
   public operator fun <T> Sequence<T>.contains(element: T): Boolean {
      var var2: Boolean;
      if (SequencesKt.indexOf(var0, var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @JvmStatic
   public fun <T> Sequence<T>.count(): Int {
      var var3: java.util.Iterator = var0.iterator();
      var var1: Int = 0;

      while (var3.hasNext()) {
         var3.next();
         var var2: Int = var1 + 1;
         var1 += 1;
         if (var2 < 0) {
            CollectionsKt.throwCountOverflow();
            var1 = var2;
         }
      }

      return var1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.count(predicate: (T) -> Boolean): Int {
      var var4: java.util.Iterator = var0.iterator();
      var var2: Int = 0;

      while (var4.hasNext()) {
         if (var1.invoke(var4.next()) as java.lang.Boolean) {
            var var3: Int = var2 + 1;
            var2 += 1;
            if (var3 < 0) {
               CollectionsKt.throwCountOverflow();
               var2 = var3;
            }
         }
      }

      return var2;
   }

   @JvmStatic
   public fun <T> Sequence<T>.distinct(): Sequence<T> {
      return SequencesKt.distinctBy(var0, <unrepresentable>.INSTANCE);
   }

   @JvmStatic
   public fun <T, K> Sequence<T>.distinctBy(selector: (T) -> K): Sequence<T> {
      return new DistinctSequence(var0, var1);
   }

   @JvmStatic
   public fun <T> Sequence<T>.drop(n: Int): Sequence<T> {
      var var2: Boolean;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         if (var1 != 0) {
            if (var0 is DropTakeSequence) {
               var0 = (var0 as DropTakeSequence).drop(var1);
            } else {
               var0 = new DropSequence(var0, var1);
            }
         }

         return var0;
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Requested element count ");
         var3.append(var1);
         var3.append(" is less than zero.");
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.dropWhile(predicate: (T) -> Boolean): Sequence<T> {
      return new DropWhileSequence(var0, var1);
   }

   @JvmStatic
   public fun <T> Sequence<T>.elementAt(index: Int): T {
      return (T)SequencesKt.elementAtOrElse(var0, var1, (new Function1<Integer, T>(var1) {
         final int $index;

         {
            super(1);
            this.$index = var1;
         }

         public final T invoke(int var1) {
            var var2: StringBuilder = new StringBuilder();
            var2.append("Sequence doesn't contain element at index ");
            var2.append(this.$index);
            var2.append('.');
            throw new IndexOutOfBoundsException(var2.toString());
         }
      }) as Function1);
   }

   @JvmStatic
   public fun <T> Sequence<T>.elementAtOrElse(index: Int, defaultValue: (Int) -> T): T {
      if (var1 < 0) {
         return (T)var2.invoke(var1);
      } else {
         var var5: java.util.Iterator = var0.iterator();

         for (int var3 = 0; var5.hasNext(); var3++) {
            var var4: Any = var5.next();
            if (var1 == var3) {
               return (T)var4;
            }
         }

         return (T)var2.invoke(var1);
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.elementAtOrNull(index: Int): T? {
      if (var1 < 0) {
         return null;
      } else {
         var var3: java.util.Iterator = var0.iterator();

         for (int var2 = 0; var3.hasNext(); var2++) {
            var var4: Any = var3.next();
            if (var1 == var2) {
               return (T)var4;
            }
         }

         return null;
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.filter(predicate: (T) -> Boolean): Sequence<T> {
      return new FilteringSequence(var0, true, var1);
   }

   @JvmStatic
   public fun <T> Sequence<T>.filterIndexed(predicate: (Int, T) -> Boolean): Sequence<T> {
      return new TransformingSequence<>(
         new FilteringSequence<>(new IndexingSequence(var0), true, (new Function1<IndexedValue<? extends T>, java.lang.Boolean>(var1) {
            final Function2<Integer, T, java.lang.Boolean> $predicate;

            {
               super(1);
               this.$predicate = var1;
            }

            public final java.lang.Boolean invoke(IndexedValue<? extends T> var1) {
               return this.$predicate.invoke(var1.getIndex(), var1.getValue());
            }
         }) as Function1), <unrepresentable>.INSTANCE
      );
   }

   @JvmStatic
   public inline fun <T, C : MutableCollection<in T>> Sequence<T>.filterIndexedTo(destination: C, predicate: (Int, T) -> Boolean): C {
      var var4: java.util.Iterator = var0.iterator();

      for (int var3 = 0; var4.hasNext(); var3++) {
         var var5: Any = var4.next();
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         if (var2.invoke(var3, var5) as java.lang.Boolean) {
            var1.add(var5);
         }
      }

      return (C)var1;
   }

   @JvmStatic
   public fun <T> Sequence<T>.filterNot(predicate: (T) -> Boolean): Sequence<T> {
      return new FilteringSequence(var0, false, var1);
   }

   @JvmStatic
   public fun <T : Any> Sequence<T?>.filterNotNull(): Sequence<T> {
      var0 = SequencesKt.filterNot(var0, <unrepresentable>.INSTANCE);
      return var0;
   }

   @JvmStatic
   public fun <C : MutableCollection<in T>, T : Any> Sequence<T?>.filterNotNullTo(destination: C): C {
      for (Object var3 : var0) {
         if (var3 != null) {
            var1.add(var3);
         }
      }

      return (C)var1;
   }

   @JvmStatic
   public inline fun <T, C : MutableCollection<in T>> Sequence<T>.filterNotTo(destination: C, predicate: (T) -> Boolean): C {
      for (Object var3 : var0) {
         if (!var2.invoke(var3) as java.lang.Boolean) {
            var1.add(var3);
         }
      }

      return (C)var1;
   }

   @JvmStatic
   public inline fun <T, C : MutableCollection<in T>> Sequence<T>.filterTo(destination: C, predicate: (T) -> Boolean): C {
      for (Object var3 : var0) {
         if (var2.invoke(var3) as java.lang.Boolean) {
            var1.add(var3);
         }
      }

      return (C)var1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.find(predicate: (T) -> Boolean): T? {
      var var2: java.util.Iterator = var0.iterator();

      do {
         if (!var2.hasNext()) {
            var3 = null;
            break;
         }

         var3 = var2.next();
      } while (!var1.invoke(var3));

      return (T)var3;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.findLast(predicate: (T) -> Boolean): T? {
      var var3: java.util.Iterator = var0.iterator();
      var var4: Any = null;

      while (var3.hasNext()) {
         var var2: Any = var3.next();
         if (var1.invoke(var2) as java.lang.Boolean) {
            var4 = var2;
         }
      }

      return (T)var4;
   }

   @JvmStatic
   public fun <T> Sequence<T>.first(): T {
      var var1: java.util.Iterator = var0.iterator();
      if (var1.hasNext()) {
         return (T)var1.next();
      } else {
         throw new NoSuchElementException("Sequence is empty.");
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.first(predicate: (T) -> Boolean): T {
      for (Object var3 : var0) {
         if (var1.invoke(var3) as java.lang.Boolean) {
            return (T)var3;
         }
      }

      throw new NoSuchElementException("Sequence contains no element matching the predicate.");
   }

   @JvmStatic
   public inline fun <T, R : Any> Sequence<T>.firstNotNullOf(transform: (T) -> R?): R {
      var var3: java.util.Iterator = var0.iterator();

      while (true) {
         if (var3.hasNext()) {
            var var2: Any = var1.invoke(var3.next());
            var4 = var2;
            if (var2 == null) {
               continue;
            }
            break;
         }

         var4 = null;
         break;
      }

      if (var4 != null) {
         return (R)var4;
      } else {
         throw new NoSuchElementException("No element of the sequence was transformed to a non-null value.");
      }
   }

   @JvmStatic
   public inline fun <T, R : Any> Sequence<T>.firstNotNullOfOrNull(transform: (T) -> R?): R? {
      var var3: java.util.Iterator = var0.iterator();

      while (var3.hasNext()) {
         var var2: Any = var1.invoke(var3.next());
         if (var2 != null) {
            return (R)var2;
         }
      }

      return null;
   }

   @JvmStatic
   public fun <T> Sequence<T>.firstOrNull(): T? {
      var var1: java.util.Iterator = var0.iterator();
      return (T)(if (!var1.hasNext()) null else var1.next());
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.firstOrNull(predicate: (T) -> Boolean): T? {
      for (Object var3 : var0) {
         if (var1.invoke(var3) as java.lang.Boolean) {
            return (T)var3;
         }
      }

      return null;
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.flatMap(transform: (T) -> Sequence<R>): Sequence<R> {
      return new FlatteningSequence<>(var0, var1, <unrepresentable>.INSTANCE);
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.flatMapIndexed(transform: (Int, T) -> Iterable<R>): Sequence<R> {
      return SequencesKt.flatMapIndexed(var0, var1, <unrepresentable>.INSTANCE);
   }

   @JvmStatic
   public inline fun <T, R, C : MutableCollection<in R>> Sequence<T>.flatMapIndexedTo(destination: C, transform: (Int, T) -> Iterable<R>): C {
      var var5: java.util.Iterator = var0.iterator();

      for (int var3 = 0; var5.hasNext(); var3++) {
         var var4: Any = var5.next();
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         CollectionsKt.addAll(var1, var2.invoke(var3, var4) as java.lang.Iterable);
      }

      return (C)var1;
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.flatMapIndexed(transform: (Int, T) -> Sequence<R>): Sequence<R> {
      return SequencesKt.flatMapIndexed(var0, var1, <unrepresentable>.INSTANCE);
   }

   @JvmStatic
   public inline fun <T, R, C : MutableCollection<in R>> Sequence<T>.flatMapIndexedTo(destination: C, transform: (Int, T) -> Sequence<R>): C {
      var var5: java.util.Iterator = var0.iterator();

      for (int var3 = 0; var5.hasNext(); var3++) {
         var var4: Any = var5.next();
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         CollectionsKt.addAll(var1, var2.invoke(var3, var4) as Sequence);
      }

      return (C)var1;
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.flatMap(transform: (T) -> Iterable<R>): Sequence<R> {
      return new FlatteningSequence<>(var0, var1, <unrepresentable>.INSTANCE);
   }

   @JvmStatic
   public inline fun <T, R, C : MutableCollection<in R>> Sequence<T>.flatMapTo(destination: C, transform: (T) -> Iterable<R>): C {
      var var3: java.util.Iterator = var0.iterator();

      while (var3.hasNext()) {
         CollectionsKt.addAll(var1, var2.invoke(var3.next()) as java.lang.Iterable);
      }

      return (C)var1;
   }

   @JvmStatic
   public inline fun <T, R, C : MutableCollection<in R>> Sequence<T>.flatMapTo(destination: C, transform: (T) -> Sequence<R>): C {
      var var3: java.util.Iterator = var0.iterator();

      while (var3.hasNext()) {
         CollectionsKt.addAll(var1, var2.invoke(var3.next()) as Sequence);
      }

      return (C)var1;
   }

   @JvmStatic
   public inline fun <T, R> Sequence<T>.fold(initial: R, operation: (R, T) -> R): R {
      var var3: java.util.Iterator = var0.iterator();

      while (var3.hasNext()) {
         var1 = var2.invoke(var1, var3.next());
      }

      return (R)var1;
   }

   @JvmStatic
   public inline fun <T, R> Sequence<T>.foldIndexed(initial: R, operation: (Int, R, T) -> R): R {
      var var5: java.util.Iterator = var0.iterator();

      for (int var3 = 0; var5.hasNext(); var3++) {
         var var4: Any = var5.next();
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         var1 = var2.invoke(var3, var1, var4);
      }

      return (R)var1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.forEach(action: (T) -> Unit) {
      var var2: java.util.Iterator = var0.iterator();

      while (var2.hasNext()) {
         var1.invoke(var2.next());
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.forEachIndexed(action: (Int, T) -> Unit) {
      var var3: java.util.Iterator = var0.iterator();

      for (int var2 = 0; var3.hasNext(); var2++) {
         var var4: Any = var3.next();
         if (var2 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         var1.invoke(var2, var4);
      }
   }

   @JvmStatic
   public inline fun <T, K> Sequence<T>.groupBy(keySelector: (T) -> K): Map<K, List<T>> {
      var var3: java.util.Map = new LinkedHashMap();

      for (Object var5 : var0) {
         var var6: Any = var1.invoke(var5);
         var var2: Any = var3.get(var6);
         var var7: Any = var2;
         if (var2 == null) {
            var7 = new ArrayList();
            var3.put(var6, var7);
         }

         (var7 as java.util.List).add(var5);
      }

      return var3;
   }

   @JvmStatic
   public inline fun <T, K, V> Sequence<T>.groupBy(keySelector: (T) -> K, valueTransform: (T) -> V): Map<K, List<V>> {
      var var4: java.util.Map = new LinkedHashMap();

      for (Object var7 : var0) {
         var var5: Any = var1.invoke(var7);
         var var3: Any = var4.get(var5);
         var var8: Any = var3;
         if (var3 == null) {
            var8 = new ArrayList();
            var4.put(var5, var8);
         }

         (var8 as java.util.List).add(var2.invoke(var7));
      }

      return var4;
   }

   @JvmStatic
   public inline fun <T, K, M : MutableMap<in K, MutableList<T>>> Sequence<T>.groupByTo(destination: M, keySelector: (T) -> K): M {
      for (Object var6 : var0) {
         var var4: Any = var2.invoke(var6);
         var var3: Any = var1.get(var4);
         var var7: Any = var3;
         if (var3 == null) {
            var7 = new ArrayList();
            var1.put(var4, var7);
         }

         (var7 as java.util.List).add(var6);
      }

      return (M)var1;
   }

   @JvmStatic
   public inline fun <T, K, V, M : MutableMap<in K, MutableList<V>>> Sequence<T>.groupByTo(destination: M, keySelector: (T) -> K, valueTransform: (T) -> V): M {
      for (Object var7 : var0) {
         var var5: Any = var2.invoke(var7);
         var var4: Any = var1.get(var5);
         var var8: Any = var4;
         if (var4 == null) {
            var8 = new ArrayList();
            var1.put(var5, var8);
         }

         (var8 as java.util.List).add(var3.invoke(var7));
      }

      return (M)var1;
   }

   @JvmStatic
   public inline fun <T, K> Sequence<T>.groupingBy(crossinline keySelector: (T) -> K): Grouping<T, K> {
      return new Grouping<T, K>(var0, var1) {
         final Function1<T, K> $keySelector;
         final Sequence<T> $this_groupingBy;

         {
            this.$this_groupingBy = var1;
            this.$keySelector = var2;
         }

         @Override
         public K keyOf(T var1) {
            return (K)this.$keySelector.invoke(var1);
         }

         @Override
         public java.util.Iterator<T> sourceIterator() {
            return this.$this_groupingBy.iterator();
         }
      };
   }

   @JvmStatic
   public fun <T> Sequence<T>.indexOf(element: T): Int {
      var var4: java.util.Iterator = var0.iterator();

      for (int var2 = 0; var4.hasNext(); var2++) {
         var var3: Any = var4.next();
         if (var2 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         if (var1 == var3) {
            return var2;
         }
      }

      return -1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.indexOfFirst(predicate: (T) -> Boolean): Int {
      var var4: java.util.Iterator = var0.iterator();

      for (int var2 = 0; var4.hasNext(); var2++) {
         var var3: Any = var4.next();
         if (var2 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         if (var1.invoke(var3) as java.lang.Boolean) {
            return var2;
         }
      }

      return -1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.indexOfLast(predicate: (T) -> Boolean): Int {
      var var5: java.util.Iterator = var0.iterator();
      var var3: Int = -1;

      for (int var2 = 0; var5.hasNext(); var2++) {
         var var4: Any = var5.next();
         if (var2 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         if (var1.invoke(var4) as java.lang.Boolean) {
            var3 = var2;
         }
      }

      return var3;
   }

   @JvmStatic
   public fun <T, A : Appendable> Sequence<T>.joinTo(
      buffer: A,
      separator: CharSequence,
      prefix: CharSequence,
      postfix: CharSequence,
      limit: Int,
      truncated: CharSequence,
      transform: ((T) -> CharSequence)?
   ): A {
      var1.append(var3);
      var var10: java.util.Iterator = var0.iterator();
      var var8: Int = 0;

      var var9: Int;
      while (true) {
         var9 = var8;
         if (!var10.hasNext()) {
            break;
         }

         var var11: Any = var10.next();
         if (++var8 > 1) {
            var1.append(var2);
         }

         if (var5 >= 0) {
            var9 = var8;
            if (var8 > var5) {
               break;
            }
         }

         StringsKt.appendElement(var1, var11, var7);
      }

      if (var5 >= 0 && var9 > var5) {
         var1.append(var6);
      }

      var1.append(var4);
      return (A)var1;
   }

   @JvmStatic
   public fun <T> Sequence<T>.joinToString(
      separator: CharSequence,
      prefix: CharSequence,
      postfix: CharSequence,
      limit: Int,
      truncated: CharSequence,
      transform: ((T) -> CharSequence)?
   ): String {
      var var7: java.lang.String = SequencesKt.joinTo(var0, new StringBuilder(), var1, var2, var3, var4, var5, var6).toString();
      return var7;
   }

   @JvmStatic
   public fun <T> Sequence<T>.last(): T {
      var var1: java.util.Iterator = var0.iterator();
      if (!var1.hasNext()) {
         throw new NoSuchElementException("Sequence is empty.");
      } else {
         var var2: Any = var1.next();

         while (var1.hasNext()) {
            var2 = var1.next();
         }

         return (T)var2;
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.last(predicate: (T) -> Boolean): T {
      var var4: java.util.Iterator = var0.iterator();
      var var5: Any = null;
      var var2: Boolean = false;

      while (var4.hasNext()) {
         var var3: Any = var4.next();
         if (var1.invoke(var3) as java.lang.Boolean) {
            var2 = true;
            var5 = var3;
         }
      }

      if (var2) {
         return (T)var5;
      } else {
         throw new NoSuchElementException("Sequence contains no element matching the predicate.");
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.lastIndexOf(element: T): Int {
      var var5: java.util.Iterator = var0.iterator();
      var var3: Int = -1;

      for (int var2 = 0; var5.hasNext(); var2++) {
         var var4: Any = var5.next();
         if (var2 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         if (var1 == var4) {
            var3 = var2;
         }
      }

      return var3;
   }

   @JvmStatic
   public fun <T> Sequence<T>.lastOrNull(): T? {
      var var1: java.util.Iterator = var0.iterator();
      if (!var1.hasNext()) {
         return null;
      } else {
         var var2: Any = var1.next();

         while (var1.hasNext()) {
            var2 = var1.next();
         }

         return (T)var2;
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.lastOrNull(predicate: (T) -> Boolean): T? {
      var var3: java.util.Iterator = var0.iterator();
      var var4: Any = null;

      while (var3.hasNext()) {
         var var2: Any = var3.next();
         if (var1.invoke(var2) as java.lang.Boolean) {
            var4 = var2;
         }
      }

      return (T)var4;
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.map(transform: (T) -> R): Sequence<R> {
      return new TransformingSequence(var0, var1);
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.mapIndexed(transform: (Int, T) -> R): Sequence<R> {
      return new TransformingIndexedSequence(var0, var1);
   }

   @JvmStatic
   public fun <T, R : Any> Sequence<T>.mapIndexedNotNull(transform: (Int, T) -> R?): Sequence<R> {
      return SequencesKt.filterNotNull(new TransformingIndexedSequence(var0, var1));
   }

   @JvmStatic
   public inline fun <T, R : Any, C : MutableCollection<in R>> Sequence<T>.mapIndexedNotNullTo(destination: C, transform: (Int, T) -> R?): C {
      var var5: java.util.Iterator = var0.iterator();

      for (int var3 = 0; var5.hasNext(); var3++) {
         var var4: Any = var5.next();
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         var4 = var2.invoke(var3, var4);
         if (var4 != null) {
            var1.add(var4);
         }
      }

      return (C)var1;
   }

   @JvmStatic
   public inline fun <T, R, C : MutableCollection<in R>> Sequence<T>.mapIndexedTo(destination: C, transform: (Int, T) -> R): C {
      var var5: java.util.Iterator = var0.iterator();

      for (int var3 = 0; var5.hasNext(); var3++) {
         var var4: Any = var5.next();
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         var1.add(var2.invoke(var3, var4));
      }

      return (C)var1;
   }

   @JvmStatic
   public fun <T, R : Any> Sequence<T>.mapNotNull(transform: (T) -> R?): Sequence<R> {
      return SequencesKt.filterNotNull(new TransformingSequence(var0, var1));
   }

   @JvmStatic
   public inline fun <T, R : Any, C : MutableCollection<in R>> Sequence<T>.mapNotNullTo(destination: C, transform: (T) -> R?): C {
      var var4: java.util.Iterator = var0.iterator();

      while (var4.hasNext()) {
         var var3: Any = var2.invoke(var4.next());
         if (var3 != null) {
            var1.add(var3);
         }
      }

      return (C)var1;
   }

   @JvmStatic
   public inline fun <T, R, C : MutableCollection<in R>> Sequence<T>.mapTo(destination: C, transform: (T) -> R): C {
      var var3: java.util.Iterator = var0.iterator();

      while (var3.hasNext()) {
         var1.add(var2.invoke(var3.next()));
      }

      return (C)var1;
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.maxByOrNull(selector: (T) -> R): T? {
      var var7: java.util.Iterator = var0.iterator();
      if (!var7.hasNext()) {
         return null;
      } else {
         var var4: Any = var7.next();
         if (!var7.hasNext()) {
            return (T)var4;
         } else {
            var var2: java.lang.Comparable = var1.invoke(var4) as java.lang.Comparable;

            var var3: Any;
            do {
               var var6: Any = var7.next();
               var var5: java.lang.Comparable = var1.invoke(var6) as java.lang.Comparable;
               var3 = var4;
               var var8: java.lang.Comparable = var2;
               if (var2.compareTo(var5) < 0) {
                  var3 = var6;
                  var8 = var5;
               }

               var4 = var3;
               var2 = var8;
            } while (var7.hasNext());

            return (T)var3;
         }
      }
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.maxBy(selector: (T) -> R): T {
      var var7: java.util.Iterator = var0.iterator();
      if (!var7.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var3: Any = var7.next();
         if (!var7.hasNext()) {
            return (T)var3;
         } else {
            var var8: java.lang.Comparable = var1.invoke(var3) as java.lang.Comparable;

            var var4: Any;
            do {
               var var6: Any = var7.next();
               var var5: java.lang.Comparable = var1.invoke(var6) as java.lang.Comparable;
               var4 = var3;
               var var2: java.lang.Comparable = var8;
               if (var8.compareTo(var5) < 0) {
                  var4 = var6;
                  var2 = var5;
               }

               var3 = var4;
               var8 = var2;
            } while (var7.hasNext());

            return (T)var4;
         }
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.maxOf(selector: (T) -> Double): Double {
      var var4: java.util.Iterator = var0.iterator();
      if (!var4.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var2: Double = (var1.invoke(var4.next()) as java.lang.Number).doubleValue();

         while (var4.hasNext()) {
            var2 = Math.max(var2, (var1.invoke(var4.next()) as java.lang.Number).doubleValue());
         }

         return var2;
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.maxOf(selector: (T) -> Float): Float {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var2: Float = (var1.invoke(var3.next()) as java.lang.Number).floatValue();

         while (var3.hasNext()) {
            var2 = Math.max(var2, (var1.invoke(var3.next()) as java.lang.Number).floatValue());
         }

         return var2;
      }
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.maxOf(selector: (T) -> R): R {
      var var3: java.util.Iterator = var0.iterator();
      if (var3.hasNext()) {
         var var4: java.lang.Comparable = var1.invoke(var3.next()) as java.lang.Comparable;

         while (var3.hasNext()) {
            var var2: java.lang.Comparable = var1.invoke(var3.next()) as java.lang.Comparable;
            if (var4.compareTo(var2) < 0) {
               var4 = var2;
            }
         }

         return (R)var4;
      } else {
         throw new NoSuchElementException();
      }
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.maxOfOrNull(selector: (T) -> R): R? {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         return null;
      } else {
         var var4: java.lang.Comparable = var1.invoke(var3.next()) as java.lang.Comparable;

         while (var3.hasNext()) {
            var var2: java.lang.Comparable = var1.invoke(var3.next()) as java.lang.Comparable;
            if (var4.compareTo(var2) < 0) {
               var4 = var2;
            }
         }

         return (R)var4;
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.maxOfOrNull(selector: (T) -> Double): Double? {
      var var4: java.util.Iterator = var0.iterator();
      if (!var4.hasNext()) {
         return null;
      } else {
         var var2: Double = (var1.invoke(var4.next()) as java.lang.Number).doubleValue();

         while (var4.hasNext()) {
            var2 = Math.max(var2, (var1.invoke(var4.next()) as java.lang.Number).doubleValue());
         }

         return var2;
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.maxOfOrNull(selector: (T) -> Float): Float? {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         return null;
      } else {
         var var2: Float = (var1.invoke(var3.next()) as java.lang.Number).floatValue();

         while (var3.hasNext()) {
            var2 = Math.max(var2, (var1.invoke(var3.next()) as java.lang.Number).floatValue());
         }

         return var2;
      }
   }

   @JvmStatic
   public inline fun <T, R> Sequence<T>.maxOfWith(comparator: Comparator<in R>, selector: (T) -> R): R {
      var var4: java.util.Iterator = var0.iterator();
      if (var4.hasNext()) {
         var var5: Any = var2.invoke(var4.next());

         while (var4.hasNext()) {
            var var3: Any = var2.invoke(var4.next());
            if (var1.compare(var5, var3) < 0) {
               var5 = var3;
            }
         }

         return (R)var5;
      } else {
         throw new NoSuchElementException();
      }
   }

   @JvmStatic
   public inline fun <T, R> Sequence<T>.maxOfWithOrNull(comparator: Comparator<in R>, selector: (T) -> R): R? {
      var var4: java.util.Iterator = var0.iterator();
      if (!var4.hasNext()) {
         return null;
      } else {
         var var5: Any = var2.invoke(var4.next());

         while (var4.hasNext()) {
            var var3: Any = var2.invoke(var4.next());
            if (var1.compare(var5, var3) < 0) {
               var5 = var3;
            }
         }

         return (R)var5;
      }
   }

   @JvmStatic
   public fun <T : Comparable<T>> Sequence<T>.maxOrNull(): T? {
      var var2: java.util.Iterator = var0.iterator();
      if (!var2.hasNext()) {
         return null;
      } else {
         var var3: java.lang.Comparable = var2.next() as java.lang.Comparable;

         while (var2.hasNext()) {
            var var1: java.lang.Comparable = var2.next() as java.lang.Comparable;
            if (var3.compareTo(var1) < 0) {
               var3 = var1;
            }
         }

         return (T)var3;
      }
   }

   @JvmStatic
   public fun Sequence<Double>.maxOrNull(): Double? {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         return null;
      } else {
         var var1: Double = (var3.next() as java.lang.Number).doubleValue();

         while (var3.hasNext()) {
            var1 = Math.max(var1, (var3.next() as java.lang.Number).doubleValue());
         }

         return var1;
      }
   }

   @JvmStatic
   public fun Sequence<Float>.maxOrNull(): Float? {
      var var2: java.util.Iterator = var0.iterator();
      if (!var2.hasNext()) {
         return null;
      } else {
         var var1: Float = (var2.next() as java.lang.Number).floatValue();

         while (var2.hasNext()) {
            var1 = Math.max(var1, (var2.next() as java.lang.Number).floatValue());
         }

         return var1;
      }
   }

   @JvmStatic
   public fun Sequence<Double>.max(): Double {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var1: Double = (var3.next() as java.lang.Number).doubleValue();

         while (var3.hasNext()) {
            var1 = Math.max(var1, (var3.next() as java.lang.Number).doubleValue());
         }

         return var1;
      }
   }

   @JvmStatic
   public fun Sequence<Float>.max(): Float {
      var var2: java.util.Iterator = var0.iterator();
      if (!var2.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var1: Float = (var2.next() as java.lang.Number).floatValue();

         while (var2.hasNext()) {
            var1 = Math.max(var1, (var2.next() as java.lang.Number).floatValue());
         }

         return var1;
      }
   }

   @JvmStatic
   public fun <T : Comparable<T>> Sequence<T>.max(): T {
      var var2: java.util.Iterator = var0.iterator();
      if (var2.hasNext()) {
         var var3: java.lang.Comparable = var2.next() as java.lang.Comparable;

         while (var2.hasNext()) {
            var var1: java.lang.Comparable = var2.next() as java.lang.Comparable;
            if (var3.compareTo(var1) < 0) {
               var3 = var1;
            }
         }

         return (T)var3;
      } else {
         throw new NoSuchElementException();
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.maxWithOrNull(comparator: Comparator<in T>): T? {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         return null;
      } else {
         var var4: Any = var3.next();

         while (var3.hasNext()) {
            var var2: Any = var3.next();
            if (var1.compare(var4, var2) < 0) {
               var4 = var2;
            }
         }

         return (T)var4;
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.maxWith(comparator: Comparator<in T>): T {
      var var3: java.util.Iterator = var0.iterator();
      if (var3.hasNext()) {
         var var4: Any = var3.next();

         while (var3.hasNext()) {
            var var2: Any = var3.next();
            if (var1.compare(var4, var2) < 0) {
               var4 = var2;
            }
         }

         return (T)var4;
      } else {
         throw new NoSuchElementException();
      }
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.minByOrNull(selector: (T) -> R): T? {
      var var7: java.util.Iterator = var0.iterator();
      if (!var7.hasNext()) {
         return null;
      } else {
         var var4: Any = var7.next();
         if (!var7.hasNext()) {
            return (T)var4;
         } else {
            var var8: java.lang.Comparable = var1.invoke(var4) as java.lang.Comparable;

            var var3: Any;
            do {
               var var6: Any = var7.next();
               var var5: java.lang.Comparable = var1.invoke(var6) as java.lang.Comparable;
               var3 = var4;
               var var2: java.lang.Comparable = var8;
               if (var8.compareTo(var5) > 0) {
                  var3 = var6;
                  var2 = var5;
               }

               var4 = var3;
               var8 = var2;
            } while (var7.hasNext());

            return (T)var3;
         }
      }
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.minBy(selector: (T) -> R): T {
      var var7: java.util.Iterator = var0.iterator();
      if (!var7.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var3: Any = var7.next();
         if (!var7.hasNext()) {
            return (T)var3;
         } else {
            var var2: java.lang.Comparable = var1.invoke(var3) as java.lang.Comparable;

            var var4: Any;
            do {
               var var6: Any = var7.next();
               var var5: java.lang.Comparable = var1.invoke(var6) as java.lang.Comparable;
               var4 = var3;
               var var8: java.lang.Comparable = var2;
               if (var2.compareTo(var5) > 0) {
                  var4 = var6;
                  var8 = var5;
               }

               var3 = var4;
               var2 = var8;
            } while (var7.hasNext());

            return (T)var4;
         }
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.minOf(selector: (T) -> Double): Double {
      var var4: java.util.Iterator = var0.iterator();
      if (!var4.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var2: Double = (var1.invoke(var4.next()) as java.lang.Number).doubleValue();

         while (var4.hasNext()) {
            var2 = Math.min(var2, (var1.invoke(var4.next()) as java.lang.Number).doubleValue());
         }

         return var2;
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.minOf(selector: (T) -> Float): Float {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var2: Float = (var1.invoke(var3.next()) as java.lang.Number).floatValue();

         while (var3.hasNext()) {
            var2 = Math.min(var2, (var1.invoke(var3.next()) as java.lang.Number).floatValue());
         }

         return var2;
      }
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.minOf(selector: (T) -> R): R {
      var var3: java.util.Iterator = var0.iterator();
      if (var3.hasNext()) {
         var var4: java.lang.Comparable = var1.invoke(var3.next()) as java.lang.Comparable;

         while (var3.hasNext()) {
            var var2: java.lang.Comparable = var1.invoke(var3.next()) as java.lang.Comparable;
            if (var4.compareTo(var2) > 0) {
               var4 = var2;
            }
         }

         return (R)var4;
      } else {
         throw new NoSuchElementException();
      }
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.minOfOrNull(selector: (T) -> R): R? {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         return null;
      } else {
         var var4: java.lang.Comparable = var1.invoke(var3.next()) as java.lang.Comparable;

         while (var3.hasNext()) {
            var var2: java.lang.Comparable = var1.invoke(var3.next()) as java.lang.Comparable;
            if (var4.compareTo(var2) > 0) {
               var4 = var2;
            }
         }

         return (R)var4;
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.minOfOrNull(selector: (T) -> Double): Double? {
      var var4: java.util.Iterator = var0.iterator();
      if (!var4.hasNext()) {
         return null;
      } else {
         var var2: Double = (var1.invoke(var4.next()) as java.lang.Number).doubleValue();

         while (var4.hasNext()) {
            var2 = Math.min(var2, (var1.invoke(var4.next()) as java.lang.Number).doubleValue());
         }

         return var2;
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.minOfOrNull(selector: (T) -> Float): Float? {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         return null;
      } else {
         var var2: Float = (var1.invoke(var3.next()) as java.lang.Number).floatValue();

         while (var3.hasNext()) {
            var2 = Math.min(var2, (var1.invoke(var3.next()) as java.lang.Number).floatValue());
         }

         return var2;
      }
   }

   @JvmStatic
   public inline fun <T, R> Sequence<T>.minOfWith(comparator: Comparator<in R>, selector: (T) -> R): R {
      var var4: java.util.Iterator = var0.iterator();
      if (var4.hasNext()) {
         var var5: Any = var2.invoke(var4.next());

         while (var4.hasNext()) {
            var var3: Any = var2.invoke(var4.next());
            if (var1.compare(var5, var3) > 0) {
               var5 = var3;
            }
         }

         return (R)var5;
      } else {
         throw new NoSuchElementException();
      }
   }

   @JvmStatic
   public inline fun <T, R> Sequence<T>.minOfWithOrNull(comparator: Comparator<in R>, selector: (T) -> R): R? {
      var var4: java.util.Iterator = var0.iterator();
      if (!var4.hasNext()) {
         return null;
      } else {
         var var5: Any = var2.invoke(var4.next());

         while (var4.hasNext()) {
            var var3: Any = var2.invoke(var4.next());
            if (var1.compare(var5, var3) > 0) {
               var5 = var3;
            }
         }

         return (R)var5;
      }
   }

   @JvmStatic
   public fun <T : Comparable<T>> Sequence<T>.minOrNull(): T? {
      var var2: java.util.Iterator = var0.iterator();
      if (!var2.hasNext()) {
         return null;
      } else {
         var var3: java.lang.Comparable = var2.next() as java.lang.Comparable;

         while (var2.hasNext()) {
            var var1: java.lang.Comparable = var2.next() as java.lang.Comparable;
            if (var3.compareTo(var1) > 0) {
               var3 = var1;
            }
         }

         return (T)var3;
      }
   }

   @JvmStatic
   public fun Sequence<Double>.minOrNull(): Double? {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         return null;
      } else {
         var var1: Double = (var3.next() as java.lang.Number).doubleValue();

         while (var3.hasNext()) {
            var1 = Math.min(var1, (var3.next() as java.lang.Number).doubleValue());
         }

         return var1;
      }
   }

   @JvmStatic
   public fun Sequence<Float>.minOrNull(): Float? {
      var var2: java.util.Iterator = var0.iterator();
      if (!var2.hasNext()) {
         return null;
      } else {
         var var1: Float = (var2.next() as java.lang.Number).floatValue();

         while (var2.hasNext()) {
            var1 = Math.min(var1, (var2.next() as java.lang.Number).floatValue());
         }

         return var1;
      }
   }

   @JvmStatic
   public fun Sequence<Double>.min(): Double {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var1: Double = (var3.next() as java.lang.Number).doubleValue();

         while (var3.hasNext()) {
            var1 = Math.min(var1, (var3.next() as java.lang.Number).doubleValue());
         }

         return var1;
      }
   }

   @JvmStatic
   public fun Sequence<Float>.min(): Float {
      var var2: java.util.Iterator = var0.iterator();
      if (!var2.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var1: Float = (var2.next() as java.lang.Number).floatValue();

         while (var2.hasNext()) {
            var1 = Math.min(var1, (var2.next() as java.lang.Number).floatValue());
         }

         return var1;
      }
   }

   @JvmStatic
   public fun <T : Comparable<T>> Sequence<T>.min(): T {
      var var2: java.util.Iterator = var0.iterator();
      if (var2.hasNext()) {
         var var3: java.lang.Comparable = var2.next() as java.lang.Comparable;

         while (var2.hasNext()) {
            var var1: java.lang.Comparable = var2.next() as java.lang.Comparable;
            if (var3.compareTo(var1) > 0) {
               var3 = var1;
            }
         }

         return (T)var3;
      } else {
         throw new NoSuchElementException();
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.minWithOrNull(comparator: Comparator<in T>): T? {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         return null;
      } else {
         var var4: Any = var3.next();

         while (var3.hasNext()) {
            var var2: Any = var3.next();
            if (var1.compare(var4, var2) > 0) {
               var4 = var2;
            }
         }

         return (T)var4;
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.minWith(comparator: Comparator<in T>): T {
      var var3: java.util.Iterator = var0.iterator();
      if (var3.hasNext()) {
         var var4: Any = var3.next();

         while (var3.hasNext()) {
            var var2: Any = var3.next();
            if (var1.compare(var4, var2) > 0) {
               var4 = var2;
            }
         }

         return (T)var4;
      } else {
         throw new NoSuchElementException();
      }
   }

   @JvmStatic
   public operator fun <T> Sequence<T>.minus(elements: Iterable<T>): Sequence<T> {
      return new Sequence<T>(var1, var0) {
         final java.lang.Iterable<T> $elements;
         final Sequence<T> $this_minus;

         {
            this.$elements = var1;
            this.$this_minus = var2;
         }

         @Override
         public java.util.Iterator<T> iterator() {
            var var1: java.util.Collection = CollectionsKt.convertToListIfNotCollection(this.$elements);
            return if (var1.isEmpty()) this.$this_minus.iterator() else SequencesKt.filterNot(this.$this_minus, (new Function1<T, java.lang.Boolean>(var1) {
               final java.util.Collection<T> $other;

               {
                  super(1);
                  this.$other = var1;
               }

               public final java.lang.Boolean invoke(T var1) {
                  return this.$other.contains(var1);
               }
            }) as Function1).iterator();
         }
      };
   }

   @JvmStatic
   public operator fun <T> Sequence<T>.minus(element: T): Sequence<T> {
      return new Sequence<T>(var0, var1) {
         final T $element;
         final Sequence<T> $this_minus;

         {
            this.$this_minus = var1;
            this.$element = (T)var2;
         }

         @Override
         public java.util.Iterator<T> iterator() {
            return SequencesKt.filter(this.$this_minus, (new Function1<T, java.lang.Boolean>(new Ref.BooleanRef(), this.$element) {
               final T $element;
               final Ref.BooleanRef $removed;

               {
                  super(1);
                  this.$removed = var1;
                  this.$element = (T)var2;
               }

               public final java.lang.Boolean invoke(T var1) {
                  var var2: Boolean = true;
                  if (!this.$removed.element) {
                     var2 = true;
                     if (var1 == this.$element) {
                        this.$removed.element = true;
                        var2 = false;
                     }
                  }

                  return var2;
               }
            }) as Function1).iterator();
         }
      };
   }

   @JvmStatic
   public operator fun <T> Sequence<T>.minus(elements: Sequence<T>): Sequence<T> {
      return new Sequence<T>(var1, var0) {
         final Sequence<T> $elements;
         final Sequence<T> $this_minus;

         {
            this.$elements = var1;
            this.$this_minus = var2;
         }

         @Override
         public java.util.Iterator<T> iterator() {
            var var1: java.util.List = SequencesKt.toList(this.$elements);
            return if (var1.isEmpty()) this.$this_minus.iterator() else SequencesKt.filterNot(this.$this_minus, (new Function1<T, java.lang.Boolean>(var1) {
               final java.util.List<T> $other;

               {
                  super(1);
                  this.$other = var1;
               }

               public final java.lang.Boolean invoke(T var1) {
                  return this.$other.contains(var1);
               }
            }) as Function1).iterator();
         }
      };
   }

   @JvmStatic
   public operator fun <T> Sequence<T>.minus(elements: Array<out T>): Sequence<T> {
      var var2: Boolean;
      if (var1.length == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return if (var2) var0 else new Sequence<T>(var0, var1) {
         final T[] $elements;
         final Sequence<T> $this_minus;

         {
            this.$this_minus = var1;
            this.$elements = (T[])var2;
         }

         @Override
         public java.util.Iterator<T> iterator() {
            return SequencesKt.filterNot(this.$this_minus, (new Function1<T, java.lang.Boolean>(this.$elements) {
               final T[] $elements;

               {
                  super(1);
                  this.$elements = (T[])var1;
               }

               public final java.lang.Boolean invoke(T var1) {
                  return ArraysKt.contains(this.$elements, var1);
               }
            }) as Function1).iterator();
         }
      };
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.minusElement(element: T): Sequence<T> {
      return (Sequence<T>)SequencesKt.minus(var0, var1);
   }

   @JvmStatic
   public fun <T> Sequence<T>.none(): Boolean {
      return var0.iterator().hasNext() xor true;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.none(predicate: (T) -> Boolean): Boolean {
      var var2: java.util.Iterator = var0.iterator();

      while (var2.hasNext()) {
         if (var1.invoke(var2.next()) as java.lang.Boolean) {
            return false;
         }
      }

      return true;
   }

   @JvmStatic
   public fun <T> Sequence<T>.onEach(action: (T) -> Unit): Sequence<T> {
      return SequencesKt.map(var0, (new Function1<T, T>(var1) {
         final Function1<T, Unit> $action;

         {
            super(1);
            this.$action = var1;
         }

         @Override
         public final T invoke(T var1) {
            this.$action.invoke(var1);
            return (T)var1;
         }
      }) as Function1);
   }

   @JvmStatic
   public fun <T> Sequence<T>.onEachIndexed(action: (Int, T) -> Unit): Sequence<T> {
      return SequencesKt.mapIndexed(var0, (new Function2<Integer, T, T>(var1) {
         final Function2<Integer, T, Unit> $action;

         {
            super(2);
            this.$action = var1;
         }

         public final T invoke(int var1, T var2) {
            this.$action.invoke(var1, var2);
            return (T)var2;
         }
      }) as Function2);
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.partition(predicate: (T) -> Boolean): Pair<List<T>, List<T>> {
      var var2: ArrayList = new ArrayList();
      var var3: ArrayList = new ArrayList();

      for (Object var4 : var0) {
         if (var1.invoke(var4) as java.lang.Boolean) {
            var2.add(var4);
         } else {
            var3.add(var4);
         }
      }

      return new Pair<>(var2, var3);
   }

   @JvmStatic
   public operator fun <T> Sequence<T>.plus(elements: Iterable<T>): Sequence<T> {
      return SequencesKt.flatten(SequencesKt.sequenceOf(new Sequence[]{var0, CollectionsKt.asSequence(var1)}));
   }

   @JvmStatic
   public operator fun <T> Sequence<T>.plus(element: T): Sequence<T> {
      return SequencesKt.flatten(SequencesKt.sequenceOf(new Sequence[]{var0, SequencesKt.sequenceOf(new Object[]{var1})}));
   }

   @JvmStatic
   public operator fun <T> Sequence<T>.plus(elements: Sequence<T>): Sequence<T> {
      return SequencesKt.flatten(SequencesKt.sequenceOf(new Sequence[]{var0, var1}));
   }

   @JvmStatic
   public operator fun <T> Sequence<T>.plus(elements: Array<out T>): Sequence<T> {
      return (Sequence<T>)SequencesKt.plus(var0, ArraysKt.asList(var1));
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.plusElement(element: T): Sequence<T> {
      return (Sequence<T>)SequencesKt.plus(var0, var1);
   }

   @JvmStatic
   public inline fun <S, T : S> Sequence<T>.reduce(operation: (S, T) -> S): S {
      var var2: java.util.Iterator = var0.iterator();
      if (!var2.hasNext()) {
         throw new UnsupportedOperationException("Empty sequence can't be reduced.");
      } else {
         var var3: Any = var2.next();

         while (var2.hasNext()) {
            var3 = var1.invoke(var3, var2.next());
         }

         return (S)var3;
      }
   }

   @JvmStatic
   public inline fun <S, T : S> Sequence<T>.reduceIndexed(operation: (Int, S, T) -> S): S {
      var var3: java.util.Iterator = var0.iterator();
      if (var3.hasNext()) {
         var var4: Any = var3.next();

         for (int var2 = 1; var3.hasNext(); var2++) {
            if (var2 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            var4 = var1.invoke(var2, var4, var3.next());
         }

         return (S)var4;
      } else {
         throw new UnsupportedOperationException("Empty sequence can't be reduced.");
      }
   }

   @JvmStatic
   public inline fun <S, T : S> Sequence<T>.reduceIndexedOrNull(operation: (Int, S, T) -> S): S? {
      var var3: java.util.Iterator = var0.iterator();
      if (!var3.hasNext()) {
         return null;
      } else {
         var var4: Any = var3.next();

         for (int var2 = 1; var3.hasNext(); var2++) {
            if (var2 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            var4 = var1.invoke(var2, var4, var3.next());
         }

         return (S)var4;
      }
   }

   @JvmStatic
   public inline fun <S, T : S> Sequence<T>.reduceOrNull(operation: (S, T) -> S): S? {
      var var2: java.util.Iterator = var0.iterator();
      if (!var2.hasNext()) {
         return null;
      } else {
         var var3: Any = var2.next();

         while (var2.hasNext()) {
            var3 = var1.invoke(var3, var2.next());
         }

         return (S)var3;
      }
   }

   @JvmStatic
   public fun <T : Any> Sequence<T?>.requireNoNulls(): Sequence<T> {
      return SequencesKt.map(var0, (new Function1<T, T>(var0) {
         final Sequence<T> $this_requireNoNulls;

         {
            super(1);
            this.$this_requireNoNulls = var1;
         }

         @Override
         public final T invoke(T var1) {
            if (var1 != null) {
               return (T)var1;
            } else {
               var1 = new StringBuilder();
               var1.append("null element found in ");
               var1.append(this.$this_requireNoNulls);
               var1.append('.');
               throw new IllegalArgumentException(var1.toString());
            }
         }
      }) as Function1);
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.runningFold(initial: R, operation: (R, T) -> R): Sequence<R> {
      return SequencesKt.sequence((new Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object>(var1, var0, var2, null) {
         final R $initial;
         final Function2<R, T, R> $operation;
         final Sequence<T> $this_runningFold;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            super(2, var4);
            this.$initial = (R)var1;
            this.$this_runningFold = var2;
            this.$operation = var3;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$initial, this.$this_runningFold, this.$operation, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super R> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var4: java.util.Iterator;
            var var6: Any;
            var var10: SequenceScope;
            label28: {
               var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label != 0) {
                  if (this.label != 1) {
                     if (this.label != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var4 = this.L$2 as java.util.Iterator;
                     var var5: Any = this.L$1;
                     var10 = this.L$0 as SequenceScope;
                     ResultKt.throwOnFailure(var1);
                     var1 = var5;
                     break label28;
                  }

                  var10 = this.L$0 as SequenceScope;
                  ResultKt.throwOnFailure(var1);
                  var1 = var10;
               } else {
                  ResultKt.throwOnFailure(var1);
                  var10 = this.L$0 as SequenceScope;
                  var var13: Any = this.$initial;
                  var var12: Continuation = this;
                  this.L$0 = var10;
                  this.label = 1;
                  var1 = var10;
                  if (var10.yield(var13, var12) === var6) {
                     return var6;
                  }
               }

               var var14: Any = this.$initial;
               var4 = this.$this_runningFold.iterator();
               var10 = var1;
               var1 = var14;
            }

            while (var4.hasNext()) {
               var var16: Any = this.$operation.invoke(var1, var4.next());
               var var7: Continuation = this;
               this.L$0 = var10;
               this.L$1 = var16;
               this.L$2 = var4;
               this.label = 2;
               var1 = var16;
               if (var10.yield(var16, var7) === var6) {
                  return var6;
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.runningFoldIndexed(initial: R, operation: (Int, R, T) -> R): Sequence<R> {
      return SequencesKt.sequence((new Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object>(var1, var0, var2, null) {
         final R $initial;
         final Function3<Integer, R, T, R> $operation;
         final Sequence<T> $this_runningFoldIndexed;
         int I$0;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            super(2, var4);
            this.$initial = (R)var1;
            this.$this_runningFoldIndexed = var2;
            this.$operation = var3;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$initial, this.$this_runningFoldIndexed, this.$operation, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super R> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var5: java.util.Iterator;
            var var7: Any;
            var var11: Int;
            var var12: SequenceScope;
            label34: {
               var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label != 0) {
                  if (this.label != 1) {
                     if (this.label != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var11 = this.I$0;
                     var5 = this.L$2 as java.util.Iterator;
                     var var6: Any = this.L$1;
                     var12 = this.L$0 as SequenceScope;
                     ResultKt.throwOnFailure(var1);
                     var1 = var6;
                     break label34;
                  }

                  var12 = this.L$0 as SequenceScope;
                  ResultKt.throwOnFailure(var1);
                  var1 = var12;
               } else {
                  ResultKt.throwOnFailure(var1);
                  var12 = this.L$0 as SequenceScope;
                  var var15: Any = this.$initial;
                  var var14: Continuation = this;
                  this.L$0 = var12;
                  this.label = 1;
                  var1 = var12;
                  if (var12.yield(var15, var14) === var7) {
                     return var7;
                  }
               }

               var11 = 0;
               var var16: Any = this.$initial;
               var5 = this.$this_runningFoldIndexed.iterator();
               var12 = var1;
               var1 = var16;
            }

            while (var5.hasNext()) {
               var var8: Any = var5.next();
               var var3: Int = var11 + 1;
               if (var11 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               var1 = this.$operation.invoke(Boxing.boxInt(var11), var1, var8);
               var var18: Continuation = this;
               this.L$0 = var12;
               this.L$1 = var1;
               this.L$2 = var5;
               this.I$0 = var3;
               this.label = 2;
               if (var12.yield(var1, var18) === var7) {
                  return var7;
               }

               var11 = var3;
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <S, T : S> Sequence<T>.runningReduce(operation: (S, T) -> S): Sequence<S> {
      return SequencesKt.sequence((new Function2<SequenceScope<? super S>, Continuation<? super Unit>, Object>(var0, var1, null) {
         final Function2<S, T, S> $operation;
         final Sequence<T> $this_runningReduce;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            super(2, var3);
            this.$this_runningReduce = var1;
            this.$operation = var2;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_runningReduce, this.$operation, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super S> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var3: java.util.Iterator;
            var var4: SequenceScope;
            if (this.label != 0) {
               if (this.label != 1 && this.label != 2) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var var5: Any = this.L$2;
               var3 = this.L$1 as java.util.Iterator;
               var4 = this.L$0 as SequenceScope;
               ResultKt.throwOnFailure(var1);
               var1 = var5;
            } else {
               ResultKt.throwOnFailure(var1);
               var4 = this.L$0 as SequenceScope;
               var3 = this.$this_runningReduce.iterator();
               if (!var3.hasNext()) {
                  return Unit.INSTANCE;
               }

               var1 = var3.next();
               var var9: Continuation = this;
               this.L$0 = var4;
               this.L$1 = var3;
               this.L$2 = var1;
               this.label = 1;
               if (var4.yield(var1, var9) === var6) {
                  return var6;
               }
            }

            while (var3.hasNext()) {
               var var10: Any = this.$operation.invoke(var1, var3.next());
               var var7: Continuation = this;
               this.L$0 = var4;
               this.L$1 = var3;
               this.L$2 = var10;
               this.label = 2;
               var1 = var10;
               if (var4.yield(var10, var7) === var6) {
                  return var6;
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <S, T : S> Sequence<T>.runningReduceIndexed(operation: (Int, S, T) -> S): Sequence<S> {
      return SequencesKt.sequence((new Function2<SequenceScope<? super S>, Continuation<? super Unit>, Object>(var0, var1, null) {
         final Function3<Integer, S, T, S> $operation;
         final Sequence<T> $this_runningReduceIndexed;
         int I$0;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            super(2, var3);
            this.$this_runningReduceIndexed = var1;
            this.$operation = var2;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_runningReduceIndexed, this.$operation, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super S> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var2: Int = 1;
            var var4: java.util.Iterator;
            var var5: SequenceScope;
            if (this.label != 0) {
               if (this.label != 1) {
                  if (this.label != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var2 = this.I$0;
                  var var6: Any = this.L$2;
                  var4 = this.L$1 as java.util.Iterator;
                  var5 = this.L$0 as SequenceScope;
                  ResultKt.throwOnFailure(var1);
                  var1 = var6;
               } else {
                  var var12: Any = this.L$2;
                  var4 = this.L$1 as java.util.Iterator;
                  var5 = this.L$0 as SequenceScope;
                  ResultKt.throwOnFailure(var1);
                  var1 = var12;
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var var13: SequenceScope = this.L$0 as SequenceScope;
               var4 = this.$this_runningReduceIndexed.iterator();
               if (!var4.hasNext()) {
                  return Unit.INSTANCE;
               }

               var var7: Any = var4.next();
               var var9: Continuation = this;
               this.L$0 = var13;
               this.L$1 = var4;
               this.L$2 = var7;
               this.label = 1;
               var1 = var7;
               var5 = var13;
               if (var13.yield(var7, var9) === var8) {
                  return var8;
               }
            }

            while (var4.hasNext()) {
               var var11: Int = var2 + 1;
               if (var2 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               var1 = this.$operation.invoke(Boxing.boxInt(var2), var1, var4.next());
               var var15: Continuation = this;
               this.L$0 = var5;
               this.L$1 = var4;
               this.L$2 = var1;
               this.I$0 = var11;
               this.label = 2;
               if (var5.yield(var1, var15) === var8) {
                  return var8;
               }

               var2 = var11;
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.scan(initial: R, operation: (R, T) -> R): Sequence<R> {
      return (Sequence<R>)SequencesKt.runningFold(var0, var1, var2);
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.scanIndexed(initial: R, operation: (Int, R, T) -> R): Sequence<R> {
      return (Sequence<R>)SequencesKt.runningFoldIndexed(var0, var1, var2);
   }

   @JvmStatic
   public fun <T> Sequence<T>.single(): T {
      var var1: java.util.Iterator = var0.iterator();
      if (var1.hasNext()) {
         var var2: Any = var1.next();
         if (!var1.hasNext()) {
            return (T)var2;
         } else {
            throw new IllegalArgumentException("Sequence has more than one element.");
         }
      } else {
         throw new NoSuchElementException("Sequence is empty.");
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.single(predicate: (T) -> Boolean): T {
      var var4: java.util.Iterator = var0.iterator();
      var var5: Any = null;
      var var2: Boolean = false;

      while (var4.hasNext()) {
         var var3: Any = var4.next();
         if (var1.invoke(var3) as java.lang.Boolean) {
            if (var2) {
               throw new IllegalArgumentException("Sequence contains more than one matching element.");
            }

            var2 = true;
            var5 = var3;
         }
      }

      if (var2) {
         return (T)var5;
      } else {
         throw new NoSuchElementException("Sequence contains no element matching the predicate.");
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.singleOrNull(): T? {
      var var1: java.util.Iterator = var0.iterator();
      if (!var1.hasNext()) {
         return null;
      } else {
         return (T)(if (var1.hasNext()) null else var1.next());
      }
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.singleOrNull(predicate: (T) -> Boolean): T? {
      var var4: java.util.Iterator = var0.iterator();
      var var2: Boolean = false;
      var var5: Any = null;

      while (var4.hasNext()) {
         var var3: Any = var4.next();
         if (var1.invoke(var3) as java.lang.Boolean) {
            if (var2) {
               return null;
            }

            var2 = true;
            var5 = var3;
         }
      }

      return (T)(if (!var2) null else var5);
   }

   @JvmStatic
   public fun <T : Comparable<T>> Sequence<T>.sorted(): Sequence<T> {
      return new Sequence<T>(var0) {
         final Sequence<T> $this_sorted;

         {
            this.$this_sorted = var1;
         }

         @Override
         public java.util.Iterator<T> iterator() {
            var var1: java.util.List = SequencesKt.toMutableList(this.$this_sorted);
            CollectionsKt.sort(var1);
            return var1.iterator();
         }
      };
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.sortedBy(crossinline selector: (T) -> R?): Sequence<T> {
      return SequencesKt.sortedWith(var0, new Comparator(var1) {
         final Function1<T, java.lang.Comparable<?>> $selector;

         {
            this.$selector = var1;
         }

         @Override
         public final int compare(T var1, T var2) {
            var var3: Function1 = this.$selector;
            return ComparisonsKt.compareValues(this.$selector.invoke((T)var1) as java.lang.Comparable<?>, var3.invoke(var2) as java.lang.Comparable<?>);
         }
      });
   }

   @JvmStatic
   public inline fun <T, R : Comparable<R>> Sequence<T>.sortedByDescending(crossinline selector: (T) -> R?): Sequence<T> {
      return SequencesKt.sortedWith(var0, new Comparator(var1) {
         final Function1<T, java.lang.Comparable<?>> $selector;

         {
            this.$selector = var1;
         }

         @Override
         public final int compare(T var1, T var2) {
            var var3: Function1 = this.$selector;
            return ComparisonsKt.compareValues(this.$selector.invoke((T)var2) as java.lang.Comparable<?>, var3.invoke(var1) as java.lang.Comparable<?>);
         }
      });
   }

   @JvmStatic
   public fun <T : Comparable<T>> Sequence<T>.sortedDescending(): Sequence<T> {
      return SequencesKt.sortedWith(var0, ComparisonsKt.reverseOrder());
   }

   @JvmStatic
   public fun <T> Sequence<T>.sortedWith(comparator: Comparator<in T>): Sequence<T> {
      return new Sequence<T>(var0, var1) {
         final Comparator<? super T> $comparator;
         final Sequence<T> $this_sortedWith;

         {
            this.$this_sortedWith = var1;
            this.$comparator = var2;
         }

         @Override
         public java.util.Iterator<T> iterator() {
            var var1: java.util.List = SequencesKt.toMutableList(this.$this_sortedWith);
            CollectionsKt.sortWith(var1, this.$comparator);
            return var1.iterator();
         }
      };
   }

   @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = []))
   @DeprecatedSinceKotlin(warningSince = "1.5")
   @JvmStatic
   public inline fun <T> Sequence<T>.sumBy(selector: (T) -> Int): Int {
      var var3: java.util.Iterator = var0.iterator();
      var var2: Int = 0;

      while (var3.hasNext()) {
         var2 += (var1.invoke(var3.next()) as java.lang.Number).intValue();
      }

      return var2;
   }

   @Deprecated(message = "Use sumOf instead.", replaceWith = @ReplaceWith(expression = "this.sumOf(selector)", imports = []))
   @DeprecatedSinceKotlin(warningSince = "1.5")
   @JvmStatic
   public inline fun <T> Sequence<T>.sumByDouble(selector: (T) -> Double): Double {
      var var4: java.util.Iterator = var0.iterator();
      var var2: Double = 0.0;

      while (var4.hasNext()) {
         var2 += (var1.invoke(var4.next()) as java.lang.Number).doubleValue();
      }

      return var2;
   }

   @JvmStatic
   public fun Sequence<Byte>.sum(): Int {
      var var2: java.util.Iterator = var0.iterator();
      var var1: Int = 0;

      while (var2.hasNext()) {
         var1 += (var2.next() as java.lang.Number).byteValue();
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<Double>.sum(): Double {
      var var3: java.util.Iterator = var0.iterator();
      var var1: Double = 0.0;

      while (var3.hasNext()) {
         var1 += (var3.next() as java.lang.Number).doubleValue();
      }

      return var1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.sumOf(selector: (T) -> Double): Double {
      var var4: java.util.Iterator = var0.iterator();
      var var2: Double = 0.0;

      while (var4.hasNext()) {
         var2 += (var1.invoke(var4.next()) as java.lang.Number).doubleValue();
      }

      return var2;
   }

   @JvmStatic
   public fun Sequence<Float>.sum(): Float {
      var var2: java.util.Iterator = var0.iterator();
      var var1: Float = 0.0F;

      while (var2.hasNext()) {
         var1 += (var2.next() as java.lang.Number).floatValue();
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<Int>.sum(): Int {
      var var2: java.util.Iterator = var0.iterator();
      var var1: Int = 0;

      while (var2.hasNext()) {
         var1 += (var2.next() as java.lang.Number).intValue();
      }

      return var1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.sumOf(selector: (T) -> Int): Int {
      var var3: java.util.Iterator = var0.iterator();
      var var2: Int = 0;

      while (var3.hasNext()) {
         var2 += (var1.invoke(var3.next()) as java.lang.Number).intValue();
      }

      return var2;
   }

   @JvmStatic
   public fun Sequence<Long>.sum(): Long {
      var var3: java.util.Iterator = var0.iterator();
      var var1: Long = 0L;

      while (var3.hasNext()) {
         var1 += (var3.next() as java.lang.Number).longValue();
      }

      return var1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.sumOf(selector: (T) -> Long): Long {
      var var4: java.util.Iterator = var0.iterator();
      var var2: Long = 0L;

      while (var4.hasNext()) {
         var2 += (var1.invoke(var4.next()) as java.lang.Number).longValue();
      }

      return var2;
   }

   @JvmStatic
   public fun Sequence<Short>.sum(): Int {
      var var2: java.util.Iterator = var0.iterator();
      var var1: Int = 0;

      while (var2.hasNext()) {
         var1 += (var2.next() as java.lang.Number).shortValue();
      }

      return var1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.sumOf(selector: (T) -> UInt): UInt {
      var var2: Int = UInt.constructor-impl(0);
      var var3: java.util.Iterator = var0.iterator();

      while (var3.hasNext()) {
         var2 = UInt.constructor-impl(var2 + (var1.invoke(var3.next()) as UInt).unbox-impl());
      }

      return var2;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.sumOf(selector: (T) -> ULong): ULong {
      var var2: Long = ULong.constructor-impl(0L);
      var var4: java.util.Iterator = var0.iterator();

      while (var4.hasNext()) {
         var2 = ULong.constructor-impl(var2 + (var1.invoke(var4.next()) as ULong).unbox-impl());
      }

      return var2;
   }

   @JvmStatic
   public fun <T> Sequence<T>.take(n: Int): Sequence<T> {
      var var2: Boolean;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         if (var1 == 0) {
            var0 = SequencesKt.emptySequence();
         } else if (var0 is DropTakeSequence) {
            var0 = (var0 as DropTakeSequence).take(var1);
         } else {
            var0 = new TakeSequence(var0, var1);
         }

         return var0;
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Requested element count ");
         var3.append(var1);
         var3.append(" is less than zero.");
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   @JvmStatic
   public fun <T> Sequence<T>.takeWhile(predicate: (T) -> Boolean): Sequence<T> {
      return new TakeWhileSequence(var0, var1);
   }

   @JvmStatic
   public fun <T, C : MutableCollection<in T>> Sequence<T>.toCollection(destination: C): C {
      var var2: java.util.Iterator = var0.iterator();

      while (var2.hasNext()) {
         var1.add(var2.next());
      }

      return (C)var1;
   }

   @JvmStatic
   public fun <T> Sequence<T>.toHashSet(): HashSet<T> {
      return SequencesKt.toCollection(var0, new HashSet()) as HashSet<T>;
   }

   @JvmStatic
   public fun <T> Sequence<T>.toList(): List<T> {
      return CollectionsKt.optimizeReadOnlyList(SequencesKt.toMutableList(var0));
   }

   @JvmStatic
   public fun <T> Sequence<T>.toMutableList(): MutableList<T> {
      return SequencesKt.toCollection(var0, new ArrayList()) as java.util.List<T>;
   }

   @JvmStatic
   public fun <T> Sequence<T>.toMutableSet(): MutableSet<T> {
      var var1: LinkedHashSet = new LinkedHashSet();
      var var2: java.util.Iterator = var0.iterator();

      while (var2.hasNext()) {
         var1.add(var2.next());
      }

      return var1;
   }

   @JvmStatic
   public fun <T> Sequence<T>.toSet(): Set<T> {
      return SetsKt.optimizeReadOnlySet(SequencesKt.toCollection(var0, new LinkedHashSet()));
   }

   @JvmStatic
   public fun <T> Sequence<T>.windowed(size: Int, step: Int, partialWindows: Boolean): Sequence<List<T>> {
      return SlidingWindowKt.windowedSequence(var0, var1, var2, var3, false);
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.windowed(size: Int, step: Int, partialWindows: Boolean, transform: (List<T>) -> R): Sequence<R> {
      return SequencesKt.map(SlidingWindowKt.windowedSequence(var0, var1, var2, var3, true), var4);
   }

   @JvmStatic
   public fun <T> Sequence<T>.withIndex(): Sequence<IndexedValue<T>> {
      return new IndexingSequence(var0);
   }

   @JvmStatic
   public infix fun <T, R> Sequence<T>.zip(other: Sequence<R>): Sequence<Pair<T, R>> {
      return new MergingSequence<>(var0, var1, <unrepresentable>.INSTANCE);
   }

   @JvmStatic
   public fun <T, R, V> Sequence<T>.zip(other: Sequence<R>, transform: (T, R) -> V): Sequence<V> {
      return new MergingSequence(var0, var1, var2);
   }

   @JvmStatic
   public fun <T> Sequence<T>.zipWithNext(): Sequence<Pair<T, T>> {
      return SequencesKt.zipWithNext(var0, <unrepresentable>.INSTANCE);
   }

   @JvmStatic
   public fun <T, R> Sequence<T>.zipWithNext(transform: (T, T) -> R): Sequence<R> {
      return SequencesKt.sequence((new Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object>(var0, var1, null) {
         final Sequence<T> $this_zipWithNext;
         final Function2<T, T, R> $transform;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            super(2, var3);
            this.$this_zipWithNext = var1;
            this.$transform = var2;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_zipWithNext, this.$transform, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super R> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var3: java.util.Iterator;
            var var4: SequenceScope;
            if (this.label != 0) {
               if (this.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var var5: Any = this.L$2;
               var3 = this.L$1 as java.util.Iterator;
               var4 = this.L$0 as SequenceScope;
               ResultKt.throwOnFailure(var1);
               var1 = var5;
            } else {
               ResultKt.throwOnFailure(var1);
               var4 = this.L$0 as SequenceScope;
               var3 = this.$this_zipWithNext.iterator();
               if (!var3.hasNext()) {
                  return Unit.INSTANCE;
               }

               var1 = var3.next();
            }

            while (var3.hasNext()) {
               var var10: Any = var3.next();
               var1 = this.$transform.invoke(var1, var10);
               var var7: Continuation = this;
               this.L$0 = var4;
               this.L$1 = var3;
               this.L$2 = var10;
               this.label = 1;
               if (var4.yield(var1, var7) === var6) {
                  return var6;
               }

               var1 = var10;
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }
}
