package androidx.core.view

import android.view.Menu
import android.view.MenuItem

public final val children: Sequence<MenuItem>
   public final get() {
      return new Sequence<MenuItem>(var0) {
         final Menu $this_children;

         {
            this.$this_children = var1;
         }

         public java.util.Iterator<MenuItem> iterator() {
            return MenuKt.iterator(this.$this_children);
         }
      };
   }

public final val size: Int
   public final inline get() {
      return var0.size();
   }

public operator fun Menu.contains(item: MenuItem): Boolean {
   var var4: Int = var0.size();
   if (var4 > 0) {
      var var2: Int = 0;

      while (true) {
         var var3: Int = var2 + 1;
         if (var0.getItem(var2) == var1) {
            return true;
         }

         if (var3 >= var4) {
            break;
         }

         var2 = var3;
      }
   }

   return false;
}

public inline fun Menu.forEach(action: (MenuItem) -> Unit) {
   var var4: Int = var0.size();
   if (var4 > 0) {
      var var2: Int = 0;

      while (true) {
         var var3: Int = var2 + 1;
         var var5: MenuItem = var0.getItem(var2);
         var1.invoke(var5);
         if (var3 >= var4) {
            break;
         }

         var2 = var3;
      }
   }
}

public inline fun Menu.forEachIndexed(action: (Int, MenuItem) -> Unit) {
   var var4: Int = var0.size();
   if (var4 > 0) {
      var var2: Int = 0;

      while (true) {
         var var3: Int = var2 + 1;
         var var5: MenuItem = var0.getItem(var2);
         var1.invoke(var2, var5);
         if (var3 >= var4) {
            break;
         }

         var2 = var3;
      }
   }
}

public inline operator fun Menu.get(index: Int): MenuItem {
   var var2: MenuItem = var0.getItem(var1);
   return var2;
}

public inline fun Menu.isEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() == 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public inline fun Menu.isNotEmpty(): Boolean {
   var var1: Boolean;
   if (var0.size() != 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public operator fun Menu.iterator(): MutableIterator<MenuItem> {
   return new java.util.Iterator<MenuItem>(var0) {
      final Menu $this_iterator;
      private int index;

      {
         this.$this_iterator = var1;
      }

      @Override
      public boolean hasNext() {
         var var1: Boolean;
         if (this.index < this.$this_iterator.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public MenuItem next() {
         var var3: MenuItem = this.$this_iterator.getItem(this.index++);
         if (var3 != null) {
            return var3;
         } else {
            throw new IndexOutOfBoundsException();
         }
      }

      @Override
      public void remove() {
         var var2: Menu = this.$this_iterator;
         var var1: Int = this.index - 1;
         this.index--;
         var2.removeItem(var1);
      }
   };
}

public inline operator fun Menu.minusAssign(item: MenuItem) {
   var0.removeItem(var1.getItemId());
}

