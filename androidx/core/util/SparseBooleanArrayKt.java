package androidx.core.util

import android.util.SparseBooleanArray

public final val size: Int
   public final inline get() {
      return var0.size();
   }

public inline operator fun SparseBooleanArray.contains(key: Int): Boolean {
   var var2: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun SparseBooleanArray.containsKey(key: Int): Boolean {
   var var2: Boolean;
   if (var0.indexOfKey(var1) >= 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun SparseBooleanArray.containsValue(value: Boolean): Boolean {
   if (var0.indexOfValue(var1) >= 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public inline fun SparseBooleanArray.forEach(action: (Int, Boolean) -> Unit) {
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

public inline fun SparseBooleanArray.getOrDefault(key: Int, defaultValue: Boolean): Boolean {
   return var0.get(var1, var2);
}

public inline fun SparseBooleanArray.getOrElse(key: Int, defaultValue: () -> Boolean): Boolean {
   var1 = var0.indexOfKey(var1);
   var var3: Boolean;
   if (var1 >= 0) {
      var3 = var0.valueAt(var1);
   } else {
      var3 = var2.invoke() as java.lang.Boolean;
   }

   return var3;
}

public inline fun SparseBooleanArray.isEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() == 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public inline fun SparseBooleanArray.isNotEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() != 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public fun SparseBooleanArray.keyIterator(): IntIterator {
   return new IntIterator(var0) {
      final SparseBooleanArray $this_keyIterator;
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

public operator fun SparseBooleanArray.plus(other: SparseBooleanArray): SparseBooleanArray {
   var var2: SparseBooleanArray = new SparseBooleanArray(var0.size() + var1.size());
   putAll(var2, var0);
   putAll(var2, var1);
   return var2;
}

public fun SparseBooleanArray.putAll(other: SparseBooleanArray) {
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

public fun SparseBooleanArray.remove(key: Int, value: Boolean): Boolean {
   var var3: Int = var0.indexOfKey(var1);
   if (var3 >= 0 && var2 == var0.valueAt(var3)) {
      var0.delete(var1);
      return true;
   } else {
      return false;
   }
}

public inline operator fun SparseBooleanArray.set(key: Int, value: Boolean) {
   var0.put(var1, var2);
}

public fun SparseBooleanArray.valueIterator(): BooleanIterator {
   return new BooleanIterator(var0) {
      final SparseBooleanArray $this_valueIterator;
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

      public boolean nextBoolean() {
         return this.$this_valueIterator.valueAt(this.index++);
      }

      public final void setIndex(int var1) {
         this.index = var1;
      }
   };
}

