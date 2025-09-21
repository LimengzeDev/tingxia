package androidx.core.util

import android.util.SparseArray

public final val size: Int
   public final inline get() {
      return var0.size();
   }

public inline operator fun <T> SparseArray<T>.contains(key: Int): Boolean {
   var var2: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun <T> SparseArray<T>.containsKey(key: Int): Boolean {
   var var2: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun <T> SparseArray<T>.containsValue(value: T): Boolean {
   var var2: Boolean;
   if (var0.indexOfValue(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun <T> SparseArray<T>.forEach(action: (Int, T) -> Unit) {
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

public inline fun <T> SparseArray<T>.getOrDefault(key: Int, defaultValue: T): T {
   var var3: Any = var0.get(var1);
   if (var3 != null) {
      var2 = var3;
   }

   return (T)var2;
}

public inline fun <T> SparseArray<T>.getOrElse(key: Int, defaultValue: () -> T): T {
   var var3: Any = var0.get(var1);
   var var4: Any = var3;
   if (var3 == null) {
      var4 = var2.invoke();
   }

   return (T)var4;
}

public inline fun <T> SparseArray<T>.isEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() == 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public inline fun <T> SparseArray<T>.isNotEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() != 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public fun <T> SparseArray<T>.keyIterator(): IntIterator {
   return new IntIterator(var0) {
      final SparseArray<T> $this_keyIterator;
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

      public int nextInt() {
         return this.$this_keyIterator.keyAt(this.index++);
      }

      public final void setIndex(int var1) {
         this.index = var1;
      }
   };
}

public operator fun <T> SparseArray<T>.plus(other: SparseArray<T>): SparseArray<T> {
   var var2: SparseArray = new SparseArray(var0.size() + var1.size());
   putAll(var2, var0);
   putAll(var2, var1);
   return var2;
}

public fun <T> SparseArray<T>.putAll(other: SparseArray<T>) {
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

public fun <T> SparseArray<T>.remove(key: Int, value: T): Boolean {
   var1 = var0.indexOfKey(var1);
   if (var1 >= 0 && var2 == var0.valueAt(var1)) {
      var0.removeAt(var1);
      return true;
   } else {
      return false;
   }
}

public inline operator fun <T> SparseArray<T>.set(key: Int, value: T) {
   var0.put(var1, var2);
}

public fun <T> SparseArray<T>.valueIterator(): Iterator<T> {
   return new java.util.Iterator<T>(var0) {
      final SparseArray<T> $this_valueIterator;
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

