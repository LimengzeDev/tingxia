package kotlin.collections

import java.util.ArrayList
import kotlin.jvm.functions.Function0

// $VF: Class flags could not be determined
internal class CollectionsKt__IterablesKt : CollectionsKt__CollectionsKt {
   open fun CollectionsKt__IterablesKt() {
   }

   @JvmStatic
   public inline fun <T> Iterable(crossinline iterator: () -> Iterator<T>): Iterable<T> {
      return new java.lang.Iterable<T>(var0) {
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
   internal fun <T> Iterable<T>.collectionSizeOrDefault(default: Int): Int {
      if (var0 is java.util.Collection) {
         var1 = (var0 as java.util.Collection).size();
      }

      return var1;
   }

   @JvmStatic
   internal fun <T> Iterable<T>.collectionSizeOrNull(): Int? {
      var var1: Int;
      if (var0 is java.util.Collection) {
         var1 = (var0 as java.util.Collection).size();
      } else {
         var1 = null;
      }

      return var1;
   }

   @JvmStatic
   public fun <T> Iterable<Iterable<T>>.flatten(): List<T> {
      var var1: ArrayList = new ArrayList();

      for (java.lang.Iterable var2 : var0) {
         CollectionsKt.addAll(var1, var2);
      }

      return var1;
   }

   @JvmStatic
   public fun <T, R> Iterable<Pair<T, R>>.unzip(): Pair<List<T>, List<R>> {
      var var1: Int = CollectionsKt.collectionSizeOrDefault(var0, 10);
      var var2: ArrayList = new ArrayList(var1);
      var var3: ArrayList = new ArrayList(var1);

      for (Pair var4 : var0) {
         var2.add(var4.getFirst());
         var3.add(var4.getSecond());
      }

      return TuplesKt.to(var2, var3);
   }
}
