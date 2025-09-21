package kotlin.collections

import java.util.NoSuchElementException
import java.util.RandomAccess
import kotlin.jvm.internal.TypeIntrinsics

// $VF: Class flags could not be determined
internal class CollectionsKt__MutableCollectionsKt : CollectionsKt__MutableCollectionsJVMKt {
   open fun CollectionsKt__MutableCollectionsKt() {
   }

   @JvmStatic
   public fun <T> MutableCollection<in T>.addAll(elements: Iterable<T>): Boolean {
      if (var1 is java.util.Collection) {
         return var0.addAll(var1 as java.util.Collection);
      } else {
         var var2: Boolean = false;
         var var3: java.util.Iterator = var1.iterator();

         while (var3.hasNext()) {
            if (var0.add(var3.next())) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @JvmStatic
   public fun <T> MutableCollection<in T>.addAll(elements: Sequence<T>): Boolean {
      var var3: java.util.Iterator = var1.iterator();
      var var2: Boolean = false;

      while (var3.hasNext()) {
         if (var0.add(var3.next())) {
            var2 = true;
         }
      }

      return var2;
   }

   @JvmStatic
   public fun <T> MutableCollection<in T>.addAll(elements: Array<out T>): Boolean {
      return var0.addAll(ArraysKt.asList(var1));
   }

   @JvmStatic
   internal fun <T> Iterable<T>.convertToListIfNotCollection(): Collection<T> {
      if (var0 !is java.util.Collection) {
         var0 = CollectionsKt.toList((java.lang.Iterable)var0);
      }

      return var0 as java.util.Collection<T>;
   }

   @JvmStatic
   private fun <T> MutableIterable<T>.filterInPlace(predicate: (T) -> Boolean, predicateResultToRemove: Boolean): Boolean {
      var var4: java.util.Iterator = var0.iterator();
      var var3: Boolean = false;

      while (var4.hasNext()) {
         if (var1.invoke(var4.next()) as java.lang.Boolean == var2) {
            var4.remove();
            var3 = true;
         }
      }

      return var3;
   }

   @JvmStatic
   private fun <T> MutableList<T>.filterInPlace(predicate: (T) -> Boolean, predicateResultToRemove: Boolean): Boolean {
      if (var0 !is RandomAccess) {
         return filterInPlace$CollectionsKt__MutableCollectionsKt(TypeIntrinsics.asMutableIterable(var0), var1, var2);
      } else {
         var var5: IntIterator = new IntRange(0, CollectionsKt.getLastIndex(var0)).iterator();
         var var3: Int = 0;

         while (var5.hasNext()) {
            var var4: Int = var5.nextInt();
            var var6: Any = var0.get(var4);
            if (var1.invoke(var6) as java.lang.Boolean != var2) {
               if (var3 != var4) {
                  var0.set(var3, var6);
               }

               var3++;
            }
         }

         if (var3 >= var0.size()) {
            return false;
         } else {
            var var7: Int = CollectionsKt.getLastIndex(var0);
            if (var3 <= var7) {
               while (true) {
                  var0.remove(var7);
                  if (var7 == var3) {
                     break;
                  }

                  var7--;
               }
            }

            return true;
         }
      }
   }

   @JvmStatic
   public inline operator fun <T> MutableCollection<in T>.minusAssign(elements: Iterable<T>) {
      CollectionsKt.removeAll(var0, var1);
   }

   @JvmStatic
   public inline operator fun <T> MutableCollection<in T>.minusAssign(element: T) {
      var0.remove(var1);
   }

   @JvmStatic
   public inline operator fun <T> MutableCollection<in T>.minusAssign(elements: Sequence<T>) {
      CollectionsKt.removeAll(var0, var1);
   }

   @JvmStatic
   public inline operator fun <T> MutableCollection<in T>.minusAssign(elements: Array<T>) {
      CollectionsKt.removeAll(var0, var1);
   }

   @JvmStatic
   public inline operator fun <T> MutableCollection<in T>.plusAssign(elements: Iterable<T>) {
      CollectionsKt.addAll(var0, var1);
   }

   @JvmStatic
   public inline operator fun <T> MutableCollection<in T>.plusAssign(element: T) {
      var0.add(var1);
   }

   @JvmStatic
   public inline operator fun <T> MutableCollection<in T>.plusAssign(elements: Sequence<T>) {
      CollectionsKt.addAll(var0, var1);
   }

   @JvmStatic
   public inline operator fun <T> MutableCollection<in T>.plusAssign(elements: Array<T>) {
      CollectionsKt.addAll(var0, var1);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "Use removeAt(index) instead.", replaceWith = @ReplaceWith(expression = "removeAt(index)", imports = []))
   @JvmStatic
   public inline fun <T> MutableList<T>.remove(index: Int): T {
      return (T)var0.remove(var1);
   }

   @JvmStatic
   public inline fun <T> MutableCollection<out T>.remove(element: T): Boolean {
      return TypeIntrinsics.asMutableCollection(var0).remove(var1);
   }

   @JvmStatic
   public fun <T> MutableIterable<T>.removeAll(predicate: (T) -> Boolean): Boolean {
      return filterInPlace$CollectionsKt__MutableCollectionsKt(var0, var1, true);
   }

   @JvmStatic
   public fun <T> MutableCollection<in T>.removeAll(elements: Iterable<T>): Boolean {
      return var0.removeAll(CollectionsKt.convertToListIfNotCollection(var1));
   }

   @JvmStatic
   public inline fun <T> MutableCollection<out T>.removeAll(elements: Collection<T>): Boolean {
      return TypeIntrinsics.asMutableCollection(var0).removeAll(var1);
   }

   @JvmStatic
   public fun <T> MutableCollection<in T>.removeAll(elements: Sequence<T>): Boolean {
      var var4: java.util.Collection = SequencesKt.toList(var1);
      var var3: Boolean = var4.isEmpty();
      var var2: Boolean = true;
      if (!(var3 xor true) || !var0.removeAll(var4)) {
         var2 = false;
      }

      return var2;
   }

   @JvmStatic
   public fun <T> MutableCollection<in T>.removeAll(elements: Array<out T>): Boolean {
      var var5: Boolean;
      if (var1.length == 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      var var3: Boolean = false;
      if (var5 xor true) {
         var3 = false;
         if (var0.removeAll(ArraysKt.asList(var1))) {
            var3 = true;
         }
      }

      return var3;
   }

   @JvmStatic
   public fun <T> MutableList<T>.removeAll(predicate: (T) -> Boolean): Boolean {
      return filterInPlace$CollectionsKt__MutableCollectionsKt(var0, var1, true);
   }

   @JvmStatic
   public fun <T> MutableList<T>.removeFirst(): T {
      if (!var0.isEmpty()) {
         return (T)var0.remove(0);
      } else {
         throw new NoSuchElementException("List is empty.");
      }
   }

   @JvmStatic
   public fun <T> MutableList<T>.removeFirstOrNull(): T? {
      var var1: Any;
      if (var0.isEmpty()) {
         var1 = null;
      } else {
         var1 = var0.remove(0);
      }

      return (T)var1;
   }

   @JvmStatic
   public fun <T> MutableList<T>.removeLast(): T {
      if (!var0.isEmpty()) {
         return (T)var0.remove(CollectionsKt.getLastIndex(var0));
      } else {
         throw new NoSuchElementException("List is empty.");
      }
   }

   @JvmStatic
   public fun <T> MutableList<T>.removeLastOrNull(): T? {
      var var1: Any;
      if (var0.isEmpty()) {
         var1 = null;
      } else {
         var1 = var0.remove(CollectionsKt.getLastIndex(var0));
      }

      return (T)var1;
   }

   @JvmStatic
   public fun <T> MutableIterable<T>.retainAll(predicate: (T) -> Boolean): Boolean {
      return filterInPlace$CollectionsKt__MutableCollectionsKt(var0, var1, false);
   }

   @JvmStatic
   public fun <T> MutableCollection<in T>.retainAll(elements: Iterable<T>): Boolean {
      return var0.retainAll(CollectionsKt.convertToListIfNotCollection(var1));
   }

   @JvmStatic
   public inline fun <T> MutableCollection<out T>.retainAll(elements: Collection<T>): Boolean {
      return TypeIntrinsics.asMutableCollection(var0).retainAll(var1);
   }

   @JvmStatic
   public fun <T> MutableCollection<in T>.retainAll(elements: Sequence<T>): Boolean {
      var var2: java.util.Collection = SequencesKt.toList(var1);
      return if (var2.isEmpty() xor true) var0.retainAll(var2) else retainNothing$CollectionsKt__MutableCollectionsKt(var0);
   }

   @JvmStatic
   public fun <T> MutableCollection<in T>.retainAll(elements: Array<out T>): Boolean {
      var var2: Boolean;
      if (var1.length == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return if (var2 xor true) var0.retainAll(ArraysKt.asList(var1)) else retainNothing$CollectionsKt__MutableCollectionsKt(var0);
   }

   @JvmStatic
   public fun <T> MutableList<T>.retainAll(predicate: (T) -> Boolean): Boolean {
      return filterInPlace$CollectionsKt__MutableCollectionsKt(var0, var1, false);
   }

   @JvmStatic
   private fun MutableCollection<*>.retainNothing(): Boolean {
      var var1: Boolean = var0.isEmpty();
      var0.clear();
      return var1 xor true;
   }
}
