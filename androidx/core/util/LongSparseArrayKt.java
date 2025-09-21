package androidx.core.util

import android.util.LongSparseArray

public final val size: Int
   public final inline get() {
      return var0.size();
   }

public inline operator fun <T> LongSparseArray<T>.contains(key: Long): Boolean {
   var var3: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var3 = true;
   } else {
      var3 = false;
   }

   return var3;
}

public inline fun <T> LongSparseArray<T>.containsKey(key: Long): Boolean {
   var var3: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var3 = true;
   } else {
      var3 = false;
   }

   return var3;
}

public inline fun <T> LongSparseArray<T>.containsValue(value: T): Boolean {
   var var2: Boolean;
   if (var0.indexOfValue(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun <T> LongSparseArray<T>.forEach(action: (Long, T) -> Unit) {
   var var4: Int = var0.size();
   if (var4 > 0) {
      var var2: Int = 0;

      while (true) {
         var var3: Int = var2 + 1;
         var1.invoke(var0.keyAt(var2), var0.valueAt(var2));
         if (var3 >= var4) {
            break;
         }

         var2 = var3;
      }
   }
}

public inline fun <T> LongSparseArray<T>.getOrDefault(key: Long, defaultValue: T): T {
   var var4: Any = var0.get(var1);
   if (var4 != null) {
      var3 = var4;
   }

   return (T)var3;
}

public inline fun <T> LongSparseArray<T>.getOrElse(key: Long, defaultValue: () -> T): T {
   var var4: Any = var0.get(var1);
   var var5: Any = var4;
   if (var4 == null) {
      var5 = var3.invoke();
   }

   return (T)var5;
}

public inline fun <T> LongSparseArray<T>.isEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() == 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public inline fun <T> LongSparseArray<T>.isNotEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() != 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public fun <T> LongSparseArray<T>.keyIterator(): LongIterator {
   return new LongIterator(var0) {
      final LongSparseArray<T> $this_keyIterator;
      private int index;

      {
         this.$this_keyIterator = var1;
      }

      public final int getIndex() {
         return this.index;
      }

      public boolean hasNext() {
         var var1: Boolean;
         if (this.index < this.$this_keyIterator.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public long nextLong() {
         return this.$this_keyIterator.keyAt(this.index++);
      }

      public final void setIndex(int var1) {
         this.index = var1;
      }
   };
}

public operator fun <T> LongSparseArray<T>.plus(other: LongSparseArray<T>): LongSparseArray<T> {
   var var2: LongSparseArray = new LongSparseArray(var0.size() + var1.size());
   putAll(var2, var0);
   putAll(var2, var1);
   return var2;
}

public fun <T> LongSparseArray<T>.putAll(other: LongSparseArray<T>) {
   var var4: Int = var1.size();
   if (var4 > 0) {
      var var2: Int = 0;

      while (true) {
         var var3: Int = var2 + 1;
         var0.put(var1.keyAt(var2), var1.valueAt(var2));
         if (var3 >= var4) {
            break;
         }

         var2 = var3;
      }
   }
}

public fun <T> LongSparseArray<T>.remove(key: Long, value: T): Boolean {
   var var4: Int = var0.indexOfKey(var1);
   if (var4 >= 0 && var3 == var0.valueAt(var4)) {
      var0.removeAt(var4);
      return true;
   } else {
      return false;
   }
}

public inline operator fun <T> LongSparseArray<T>.set(key: Long, value: T) {
   var0.put(var1, var3);
}

public fun <T> LongSparseArray<T>.valueIterator(): Iterator<T> {
   return new java.util.Iterator<T>(var0) {
      final LongSparseArray<T> $this_valueIterator;
      private int index;

      {
         this.$this_valueIterator = var1;
      }

      public final int getIndex() {
         return this.index;
      }

      @Override
      public boolean hasNext() {
         var var1: Boolean;
         if (this.index < this.$this_valueIterator.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public T next() {
         return (T)this.$this_valueIterator.valueAt(this.index++);
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException("Operation is not supported for read-only collection");
      }

      public final void setIndex(int var1) {
         this.index = var1;
      }
   };
}

