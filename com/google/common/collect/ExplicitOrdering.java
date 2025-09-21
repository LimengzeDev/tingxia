package com.google.common.collect;

import java.io.Serializable;
import java.util.List;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class ExplicitOrdering<T> extends Ordering<T> implements Serializable {
   private static final long serialVersionUID = 0L;
   final ImmutableMap<T, Integer> rankMap;

   ExplicitOrdering(ImmutableMap<T, Integer> var1) {
      this.rankMap = var1;
   }

   ExplicitOrdering(List<T> var1) {
      this(Maps.indexMap(var1));
   }

   private int rank(T var1) {
      Integer var2 = this.rankMap.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         throw new Ordering.IncomparableValueException(var1);
      }
   }

   @Override
   public int compare(T var1, T var2) {
      return this.rank((T)var1) - this.rank((T)var2);
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 instanceof ExplicitOrdering) {
         var1 = var1;
         return this.rankMap.equals(var1.rankMap);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.rankMap.hashCode();
   }

   @Override
   public String toString() {
      String var2 = String.valueOf(this.rankMap.keySet());
      StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 19);
      var1.append("Ordering.explicit(");
      var1.append(var2);
      var1.append(")");
      return var1.toString();
   }
}
