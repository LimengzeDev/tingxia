package kotlin

import java.util.Arrays
import java.util.NoSuchElementException
import kotlin.jvm.internal.CollectionToArray
import kotlin.jvm.internal.markers.KMappedMarker

@JvmInline
inline class UIntArray : java.util.Collection<UInt>, KMappedMarker {
   public open val size: Int
      public open get() {
         return var0.length;
      }

   internal final val storage: IntArray

   @JvmStatic
   fun `constructor-impl`(var0: Int): IntArray {
      return constructor-impl(new int[var0]);
   }

   @JvmStatic
   fun `constructor-impl`(var0: IntArray): IntArray {
      return var0;
   }

   @JvmStatic
   public open operator fun contains(element: UInt): Boolean {
      return ArraysKt.contains(var0, var1);
   }

   @JvmStatic
   public open fun containsAll(elements: Collection<UInt>): Boolean {
      var var6: java.lang.Iterable = var1;
      if (!(var1 as java.util.Collection).isEmpty()) {
         for (Object var5 : var6) {
            var var2: Boolean;
            if (var5 is UInt && ArraysKt.contains(var0, (var5 as UInt).unbox-impl())) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               return false;
            }
         }
      }

      return true;
   }

   @JvmStatic
   public open operator fun equals(other: Any?): Boolean {
      if (var1 !is UIntArray) {
         return false;
      } else {
         return var0 == (var1 as UIntArray).unbox-impl();
      }
   }

   @JvmStatic
   fun `equals-impl0`(var0: IntArray, var1: IntArray): Boolean {
      return var0 == var1;
   }

   @JvmStatic
   public operator fun get(index: Int): UInt {
      return UInt.constructor-impl(var0[var1]);
   }

   @JvmStatic
   public open fun hashCode(): Int {
      return Arrays.hashCode(var0);
   }

   @JvmStatic
   public open fun isEmpty(): Boolean {
      var var1: Boolean;
      if (var0.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @JvmStatic
   public open operator fun iterator(): kotlin.collections.Iterator<UInt> {
      return new UIntArray.Iterator(var0);
   }

   @JvmStatic
   public operator fun set(index: Int, value: UInt) {
      var0[var1] = var2;
   }

   @JvmStatic
   public open fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("UIntArray(storage=");
      var1.append(Arrays.toString(var0));
      var1.append(')');
      return var1.toString();
   }

   fun `add-WZ4Q5Ns`(var1: Int): Boolean {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   override fun addAll(var1: MutableCollection<UInt>): Boolean {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   override fun clear() {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   fun `contains-WZ4Q5Ns`(var1: Int): Boolean {
      return contains-WZ4Q5Ns(this.storage, var1);
   }

   override fun containsAll(var1: MutableCollection<Any>): Boolean {
      return containsAll-impl(this.storage, var1);
   }

   override fun equals(var1: Any): Boolean {
      return equals-impl(this.storage, var1);
   }

   fun getSize(): Int {
      return getSize-impl(this.storage);
   }

   override fun hashCode(): Int {
      return hashCode-impl(this.storage);
   }

   override fun isEmpty(): Boolean {
      return isEmpty-impl(this.storage);
   }

   override fun iterator(): MutableIterator<UInt> {
      return iterator-impl(this.storage);
   }

   override fun remove(var1: Any): Boolean {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   override fun removeAll(var1: MutableCollection<Any>): Boolean {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   override fun retainAll(var1: MutableCollection<Any>): Boolean {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   override fun toArray(): Array<Any> {
      return CollectionToArray.toArray(this as java.util.Collection<?>);
   }

   override fun <T> toArray(var1: Array<T>): Array<T> {
      return (T[])CollectionToArray.toArray(this as java.util.Collection<?>, var1);
   }

   override fun toString(): java.lang.String {
      return toString-impl(this.storage);
   }

   private class Iterator(array: IntArray) : java.util.Iterator<UInt>, KMappedMarker {
      private final val array: IntArray
      private final var index: Int

      init {
         this.array = var1;
      }

      public override operator fun hasNext(): Boolean {
         var var1: Boolean;
         if (this.index < this.array.length) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public open operator fun next(): UInt {
         var var1: Int = this.index;
         var var2: IntArray = this.array;
         if (this.index < this.array.length) {
            this.index++;
            return UInt.constructor-impl(var2[var1]);
         } else {
            throw new NoSuchElementException(java.lang.String.valueOf(this.index));
         }
      }

      override fun remove() {
         throw new UnsupportedOperationException("Operation is not supported for read-only collection");
      }
   }
}
