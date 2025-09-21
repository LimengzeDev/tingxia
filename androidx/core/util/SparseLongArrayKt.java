package androidx.core.util

import android.util.SparseLongArray

public final val size: Int
   public final inline get() {
      return var0.size();
   }

public inline operator fun SparseLongArray.contains(key: Int): Boolean {
   var var2: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun SparseLongArray.containsKey(key: Int): Boolean {
   var var2: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun SparseLongArray.containsValue(value: Long): Boolean {
   var var3: Boolean;
   if (var0.indexOfValue(var1) >= 0) {
      var3 = true;
   } else {
      var3 = false;
   }

   return var3;
}

public inline fun SparseLongArray.forEach(action: (Int, Long) -> Unit) {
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

public inline fun SparseLongArray.getOrDefault(key: Int, defaultValue: Long): Long {
   return var0.get(var1, var2);
}

public inline fun SparseLongArray.getOrElse(key: Int, defaultValue: () -> Long): Long {
   var1 = var0.indexOfKey(var1);
   var var3: Long;
   if (var1 >= 0) {
      var3 = var0.valueAt(var1);
   } else {
      var3 = (var2.invoke() as java.lang.Number).longValue();
   }

   return var3;
}

public inline fun SparseLongArray.isEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() == 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public inline fun SparseLongArray.isNotEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() != 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public fun SparseLongArray.keyIterator(): IntIterator {
   return new IntIterator(var0) {
      final SparseLongArray $this_keyIterator;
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

public operator fun SparseLongArray.plus(other: SparseLongArray): SparseLongArray {
   var var2: SparseLongArray = new SparseLongArray(var0.size() + var1.size());
   putAll(var2, var0);
   putAll(var2, var1);
   return var2;
}

public fun SparseLongArray.putAll(other: SparseLongArray) {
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

public fun SparseLongArray.remove(key: Int, value: Long): Boolean {
   var1 = var0.indexOfKey(var1);
   if (var1 >= 0 && var2 == var0.valueAt(var1)) {
      var0.removeAt(var1);
      return true;
   } else {
      return false;
   }
}

public inline operator fun SparseLongArray.set(key: Int, value: Long) {
   var0.put(var1, var2);
}

public fun SparseLongArray.valueIterator(): LongIterator {
   return new LongIterator(var0) {
      final SparseLongArray $this_valueIterator;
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

      public long nextLong() {
         return this.$this_valueIterator.valueAt(this.index++);
      }

      public final void setIndex(int var1) {
         this.index = var1;
      }
   };
}

