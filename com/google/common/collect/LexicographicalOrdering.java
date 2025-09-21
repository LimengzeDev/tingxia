package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class LexicographicalOrdering<T> extends Ordering<Iterable<T>> implements Serializable {
   private static final long serialVersionUID = 0L;
   final Comparator<? super T> elementOrder;

   LexicographicalOrdering(Comparator<? super T> var1) {
      this.elementOrder = var1;
   }

   public int compare(Iterable<T> var1, Iterable<T> var2) {
      Iterator var4 = var1.iterator();
      Iterator var5 = var2.iterator();

      while (var4.hasNext()) {
         if (!var5.hasNext()) {
            return 1;
         }

         int var3 = this.elementOrder.compare((T)var4.next(), (T)var5.next());
         if (var3 != 0) {
            return var3;
         }
      }

      return var5.hasNext() ? -1 : 0;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof LexicographicalOrdering) {
         var1 = var1;
         return this.elementOrder.equals(var1.elementOrder);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.elementOrder.hashCode() ^ 2075626741;
   }

   @Override
   public String toString() {
      String var2 = String.valueOf(this.elementOrder);
      StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 18);
      var1.append(var2);
      var1.append(".lexicographical()");
      return var1.toString();
   }
}
