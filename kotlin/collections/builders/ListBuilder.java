package kotlin.collections.builders

import java.io.NotSerializableException
import java.io.Serializable
import java.util.Arrays
import java.util.NoSuchElementException
import java.util.RandomAccess
import kotlin.jvm.internal.markers.KMutableList
import kotlin.jvm.internal.markers.KMutableListIterator

internal class ListBuilder<E> private constructor(vararg array: Any,
      offset: Int,
      length: Int,
      isReadOnly: Boolean,
      backing: ListBuilder<Any>?,
      root: ListBuilder<Any>?
   )
   : AbstractMutableList<E>,
   java.util.List<E>,
   RandomAccess,
   Serializable,
   KMutableList {
   private E[] array;

   private final var array: Array<Any>
   private final val backing: ListBuilder<Any>?
   private final val isEffectivelyReadOnly: Boolean
      private final get() {
         return this.isReadOnly || this.root != null && this.root.isReadOnly;
      }

   private final var isReadOnly: Boolean
   private final var length: Int
   private final var offset: Int
   private final val root: ListBuilder<Any>?
   public open val size: Int
      public open get() {
         return this.length;
      }


   public constructor() : this(10)
   public constructor(initialCapacity: Int) : this((E[])ListBuilderKt.arrayOfUninitializedElements(var1), 0, 0, false, null, null)
   init {
      this.array = (E[])var1;
      this.offset = var2;
      this.length = var3;
      this.isReadOnly = var4;
      this.backing = var5;
      this.root = var6;
   }

   private fun addAllInternal(i: Int, elements: Collection<Any>, n: Int) {
      if (this.backing != null) {
         this.backing.addAllInternal(var1, var2, var3);
         this.array = this.backing.array;
         this.length += var3;
      } else {
         this.insertAtInternal(var1, var3);
         var var4: Int = 0;

         for (java.util.Iterator var6 = var2.iterator(); var4 < var3; var4++) {
            this.array[var1 + var4] = (E)var6.next();
         }
      }
   }

   private fun addAtInternal(i: Int, element: Any) {
      if (this.backing != null) {
         this.backing.addAtInternal(var1, (E)var2);
         this.array = this.backing.array;
         this.length++;
      } else {
         this.insertAtInternal(var1, 1);
         this.array[var1] = (E)var2;
      }
   }

   private fun checkIsMutable() {
      if (this.isEffectivelyReadOnly()) {
         throw new UnsupportedOperationException();
      }
   }

   private fun contentEquals(other: List<*>): Boolean {
      return ListBuilderKt.access$subarrayContentEquals(this.array, this.offset, this.length, var1);
   }

   private fun ensureCapacity(minCapacity: Int) {
      if (this.backing == null) {
         if (var1 >= 0) {
            if (var1 > this.array.length) {
               this.array = ListBuilderKt.copyOfUninitializedElements(this.array, ArrayDeque.Companion.newCapacity$kotlin_stdlib(this.array.length, var1));
            }
         } else {
            throw new OutOfMemoryError();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private fun ensureExtraCapacity(n: Int) {
      this.ensureCapacity(this.length + var1);
   }

   private fun insertAtInternal(i: Int, n: Int) {
      this.ensureExtraCapacity(var2);
      ArraysKt.copyInto(this.array, this.array, var1 + var2, var1, this.offset + this.length);
      this.length += var2;
   }

   private fun removeAtInternal(i: Int): Any {
      if (this.backing != null) {
         var var5: Any = this.backing.removeAtInternal(var1);
         this.length--;
         return (E)var5;
      } else {
         var var3: Any = this.array[var1];
         ArraysKt.copyInto(this.array, this.array, var1, var1 + 1, this.offset + this.length);
         ListBuilderKt.resetAt(this.array, this.offset + this.length - 1);
         this.length--;
         return (E)var3;
      }
   }

   private fun removeRangeInternal(rangeOffset: Int, rangeLength: Int) {
      if (this.backing != null) {
         this.backing.removeRangeInternal(var1, var2);
      } else {
         ArraysKt.copyInto(this.array, this.array, var1, var1 + var2, this.length);
         ListBuilderKt.resetRange(this.array, this.length - var2, this.length);
      }

      this.length -= var2;
   }

   private fun retainOrRemoveAllInternal(rangeOffset: Int, rangeLength: Int, elements: Collection<Any>, retain: Boolean): Int {
      if (this.backing != null) {
         var1 = this.backing.retainOrRemoveAllInternal(var1, var2, var3, var4);
         this.length -= var1;
         return var1;
      } else {
         var var5: Int = 0;
         var var6: Int = 0;

         while (var5 < var2) {
            var var7: Int = var1 + var5;
            if (var3.contains(this.array[var1 + var5]) == var4) {
               var5++;
               this.array[var6 + var1] = this.array[var7];
               var6++;
            } else {
               var5++;
            }
         }

         var5 = var2 - var6;
         ArraysKt.copyInto(this.array, this.array, var1 + var6, var2 + var1, this.length);
         ListBuilderKt.resetRange(this.array, this.length - var5, this.length);
         this.length -= var5;
         return var5;
      }
   }

   private fun writeReplace(): Any {
      if (this.isEffectivelyReadOnly()) {
         return new SerializedCollection(this, 0);
      } else {
         throw new NotSerializableException("The list cannot be serialized while it is being built.");
      }
   }

   public override fun add(index: Int, element: Any) {
      this.checkIsMutable();
      AbstractList.Companion.checkPositionIndex$kotlin_stdlib(var1, this.length);
      this.addAtInternal(this.offset + var1, (E)var2);
   }

   public override fun add(element: Any): Boolean {
      this.checkIsMutable();
      this.addAtInternal(this.offset + this.length, (E)var1);
      return true;
   }

   public override fun addAll(index: Int, elements: Collection<Any>): Boolean {
      this.checkIsMutable();
      AbstractList.Companion.checkPositionIndex$kotlin_stdlib(var1, this.length);
      var var3: Int = var2.size();
      this.addAllInternal(this.offset + var1, var2, var3);
      var var4: Boolean;
      if (var3 > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public override fun addAll(elements: Collection<Any>): Boolean {
      this.checkIsMutable();
      var var2: Int = var1.size();
      this.addAllInternal(this.offset + this.length, var1, var2);
      var var3: Boolean;
      if (var2 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public fun build(): List<Any> {
      if (this.backing == null) {
         this.checkIsMutable();
         this.isReadOnly = true;
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   public override fun clear() {
      this.checkIsMutable();
      this.removeRangeInternal(this.offset, this.length);
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean;
      if (var1 === this || var1 is java.util.List && this.contentEquals(var1 as java.util.List<?>)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public override operator fun get(index: Int): Any {
      AbstractList.Companion.checkElementIndex$kotlin_stdlib(var1, this.length);
      return this.array[this.offset + var1];
   }

   public override fun hashCode(): Int {
      return ListBuilderKt.access$subarrayContentHashCode(this.array, this.offset, this.length);
   }

   public override fun indexOf(element: Any): Int {
      for (int var2 = 0; var2 < this.length; var2++) {
         if (this.array[this.offset + var2] == var1) {
            return var2;
         }
      }

      return -1;
   }

   public override fun isEmpty(): Boolean {
      var var1: Boolean;
      if (this.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public override operator fun iterator(): MutableIterator<Any> {
      return new ListBuilder.Itr<>(this, 0);
   }

   public override fun lastIndexOf(element: Any): Int {
      for (int var2 = this.length - 1; var2 >= 0; var2--) {
         if (this.array[this.offset + var2] == var1) {
            return var2;
         }
      }

      return -1;
   }

   public override fun listIterator(): MutableListIterator<Any> {
      return new ListBuilder.Itr<>(this, 0);
   }

   public override fun listIterator(index: Int): MutableListIterator<Any> {
      AbstractList.Companion.checkPositionIndex$kotlin_stdlib(var1, this.length);
      return new ListBuilder.Itr<>(this, var1);
   }

   public override fun remove(element: Any): Boolean {
      this.checkIsMutable();
      var var2: Int = this.indexOf(var1);
      if (var2 >= 0) {
         this.remove(var2);
      }

      var var3: Boolean;
      if (var2 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public override fun removeAll(elements: Collection<Any>): Boolean {
      this.checkIsMutable();
      var var4: Boolean = false;
      if (this.retainOrRemoveAllInternal(this.offset, this.length, var1, false) > 0) {
         var4 = true;
      }

      return var4;
   }

   public override fun removeAt(index: Int): Any {
      this.checkIsMutable();
      AbstractList.Companion.checkElementIndex$kotlin_stdlib(var1, this.length);
      return this.removeAtInternal(this.offset + var1);
   }

   public override fun retainAll(elements: Collection<Any>): Boolean {
      this.checkIsMutable();
      var var4: Boolean = true;
      if (this.retainOrRemoveAllInternal(this.offset, this.length, var1, true) <= 0) {
         var4 = false;
      }

      return var4;
   }

   public override operator fun set(index: Int, element: Any): Any {
      this.checkIsMutable();
      AbstractList.Companion.checkElementIndex$kotlin_stdlib(var1, this.length);
      var var5: Any = this.array[this.offset + var1];
      this.array[this.offset + var1] = (E)var2;
      return (E)var5;
   }

   public override fun subList(fromIndex: Int, toIndex: Int): MutableList<Any> {
      AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(var1, var2, this.length);
      var var5: ListBuilder = this.root;
      if (this.root == null) {
         var5 = this;
      }

      return new ListBuilder<>(this.array, this.offset + var1, var2 - var1, this.isReadOnly, this, var5);
   }

   public override fun toArray(): Array<Any?> {
      return ArraysKt.copyOfRange(this.array, this.offset, this.length + this.offset);
   }

   public override fun <T> toArray(destination: Array<T>): Array<T> {
      if (var1.length < this.length) {
         var1 = Arrays.copyOfRange(this.array, this.offset, this.length + this.offset, (Class<? extends Object[]>)var1.getClass());
         return (T[])var1;
      } else {
         ArraysKt.copyInto(this.array, (E[])var1, 0, this.offset, this.length + this.offset);
         if (var1.length > this.length) {
            var1[this.length] = null;
         }

         return (T[])var1;
      }
   }

   public override fun toString(): String {
      return ListBuilderKt.access$subarrayContentToString(this.array, this.offset, this.length);
   }

   private class Itr<E> : java.util.ListIterator<E>, KMutableListIterator {
      private final var index: Int
      private final var lastIndex: Int
      private final val list: ListBuilder<Any>

      public constructor(list: ListBuilder<Any>, index: Int)  {
         this.list = var1;
         this.index = var2;
         this.lastIndex = -1;
      }

      public override fun add(element: Any) {
         this.list.add(this.index++, (E)var1);
         this.lastIndex = -1;
      }

      public override operator fun hasNext(): Boolean {
         var var1: Boolean;
         if (this.index < ListBuilder.access$getLength$p(this.list)) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public override fun hasPrevious(): Boolean {
         var var1: Boolean;
         if (this.index > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public override operator fun next(): Any {
         if (this.index < ListBuilder.access$getLength$p(this.list)) {
            this.lastIndex = this.index++;
            return (E)ListBuilder.access$getArray$p(this.list)[ListBuilder.access$getOffset$p(this.list) + this.lastIndex];
         } else {
            throw new NoSuchElementException();
         }
      }

      public override fun nextIndex(): Int {
         return this.index;
      }

      public override fun previous(): Any {
         if (this.index > 0) {
            this.index = --this.index;
            var var1: Int;
            this.lastIndex = var1;
            return (E)ListBuilder.access$getArray$p(this.list)[ListBuilder.access$getOffset$p(this.list) + this.lastIndex];
         } else {
            throw new NoSuchElementException();
         }
      }

      public override fun previousIndex(): Int {
         return this.index - 1;
      }

      public override fun remove() {
         var var1: Boolean;
         if (this.lastIndex != -1) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            this.list.remove(this.lastIndex);
            this.index = this.lastIndex;
            this.lastIndex = -1;
         } else {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
         }
      }

      public override fun set(element: Any) {
         var var2: Boolean;
         if (this.lastIndex != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            this.list.set(this.lastIndex, (E)var1);
         } else {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
         }
      }
   }
}
