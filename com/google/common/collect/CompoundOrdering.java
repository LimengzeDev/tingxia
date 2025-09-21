package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class CompoundOrdering<T> extends Ordering<T> implements Serializable {
   private static final long serialVersionUID = 0L;
   final Comparator<? super T>[] comparators;

   CompoundOrdering(Iterable<? extends Comparator<? super T>> var1) {
      this.comparators = Iterables.toArray(var1, new Comparator[0]);
   }

   CompoundOrdering(Comparator<? super T> var1, Comparator<? super T> var2) {
      this.comparators = new Comparator[]{var1, var2};
   }

   @Override
   public int compare(@ParametricNullness T var1, @ParametricNullness T var2) {
      int var3 = 0;

      while (true) {
         Comparator[] var5 = this.comparators;
         if (var3 >= var5.length) {
            return 0;
         }

         int var4 = var5[var3].compare(var1, var2);
         if (var4 != 0) {
            return var4;
         }

         var3++;
      }
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof CompoundOrdering) {
         var1 = var1;
         return Arrays.equals((Object[])this.comparators, (Object[])var1.comparators);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode((Object[])this.comparators);
   }

   @Override
   public String toString() {
      String var2 = Arrays.toString((Object[])this.comparators);
      StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 19);
      var1.append("Ordering.compound(");
      var1.append(var2);
      var1.append(")");
      return var1.toString();
   }
}
