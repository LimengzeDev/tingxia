package kotlin.sequences

import java.math.BigDecimal
import java.math.BigInteger
import java.util.Comparator
import java.util.SortedSet
import java.util.TreeSet
import kotlin.jvm.functions.Function1

// $VF: Class flags could not be determined
internal class SequencesKt___SequencesJvmKt : SequencesKt__SequencesKt {
   open fun SequencesKt___SequencesJvmKt() {
   }

   @JvmStatic
   public fun <R> Sequence<*>.filterIsInstance(klass: Class<R>): Sequence<R> {
      var0 = SequencesKt.filter(var0, (new Function1<Object, java.lang.Boolean>(var1) {
         final Class<R> $klass;

         {
            super(1);
            this.$klass = var1;
         }

         public final java.lang.Boolean invoke(Object var1) {
            return this.$klass.isInstance(var1);
         }
      }) as Function1);
      return var0;
   }

   @JvmStatic
   public fun <C : MutableCollection<in R>, R> Sequence<*>.filterIsInstanceTo(destination: C, klass: Class<R>): C {
      for (Object var3 : var0) {
         if (var2.isInstance(var3)) {
            var1.add(var3);
         }
      }

      return (C)var1;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.sumOf(selector: (T) -> BigDecimal): BigDecimal {
      var var2: BigDecimal = BigDecimal.valueOf(0L);
      var var3: java.util.Iterator = var0.iterator();
      var var4: BigDecimal = var2;

      while (var3.hasNext()) {
         var4 = var4.add(var1.invoke(var3.next()) as BigDecimal);
      }

      return var4;
   }

   @JvmStatic
   public inline fun <T> Sequence<T>.sumOf(selector: (T) -> BigInteger): BigInteger {
      var var2: BigInteger = BigInteger.valueOf(0L);
      var var3: java.util.Iterator = var0.iterator();
      var var4: BigInteger = var2;

      while (var3.hasNext()) {
         var4 = var4.add(var1.invoke(var3.next()) as BigInteger);
      }

      return var4;
   }

   @JvmStatic
   public fun <T : Comparable<T>> Sequence<T>.toSortedSet(): SortedSet<T> {
      return SequencesKt.toCollection(var0, new TreeSet()) as SortedSet<T>;
   }

   @JvmStatic
   public fun <T> Sequence<T>.toSortedSet(comparator: Comparator<in T>): SortedSet<T> {
      return SequencesKt.toCollection(var0, new TreeSet(var1)) as SortedSet<T>;
   }
}
