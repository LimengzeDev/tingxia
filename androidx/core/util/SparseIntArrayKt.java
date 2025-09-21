package androidx.core.util

import android.util.SparseIntArray

public final val size: Int
   public final inline get() {
      return var0.size();
   }

public inline operator fun SparseIntArray.contains(key: Int): Boolean {
   var var2: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun SparseIntArray.containsKey(key: Int): Boolean {
   var var2: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun SparseIntArray.containsValue(value: Int): Boolean {
   var var2: Boolean;
   if (var0.indexOfValue(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun SparseIntArray.forEach(action: (Int, Int) -> Unit) {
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

public inline fun SparseIntArray.getOrDefault(key: Int, defaultValue: Int): Int {
   return var0.get(var1, var2);
}

public inline fun SparseIntArray.getOrElse(key: Int, defaultValue: () -> Int): Int {
   var1 = var0.indexOfKey(var1);
   if (var1 >= 0) {
      var1 = var0.valueAt(var1);
   } else {
      var1 = (var2.invoke() as java.lang.Number).intValue();
   }

   return var1;
}

public inline fun SparseIntArray.isEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() == 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public inline fun SparseIntArray.isNotEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() != 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public fun SparseIntArray.keyIterator(): IntIterator {
   return new IntIterator(var0) {
      final SparseIntArray $this_keyIterator;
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

public operator fun SparseIntArray.plus(other: SparseIntArray): SparseIntArray {
   var var2: SparseIntArray = new SparseIntArray(var0.size() + var1.size());
   putAll(var2, var0);
   putAll(var2, var1);
   return var2;
}

public fun SparseIntArray.putAll(other: SparseIntArray) {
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

public fun SparseIntArray.remove(key: Int, value: Int): Boolean {
   var1 = var0.indexOfKey(var1);
   if (var1 >= 0 && var2 == var0.valueAt(var1)) {
      var0.removeAt(var1);
      return true;
   } else {
      return false;
   }
}

public inline operator fun SparseIntArray.set(key: Int, value: Int) {
   var0.put(var1, var2);
}

public fun SparseIntArray.valueIterator(): IntIterator {
   return new IntIterator(var0) {
      final SparseIntArray $this_valueIterator;
      private int index;

      {
         this.$this_valueIterator = var1;
      }

      public final int getIndex() {
         return this.index;
      }

      public boolean hasNext() {
         var var1: Boolean;
         if (this.index < this.$this_valueIterator.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public int nextInt() {
         return this.$this_valueIterator.valueAt(this.index++);
      }

      public final void setIndex(int var1) {
         this.index = var1;
      }
   };
}

