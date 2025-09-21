package com.google.common.collect;

import java.io.Serializable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class NullsLastOrdering<T> extends Ordering<T> implements Serializable {
   private static final long serialVersionUID = 0L;
   final Ordering<? super T> ordering;

   NullsLastOrdering(Ordering<? super T> var1) {
      this.ordering = var1;
   }

   @Override
   public int compare(@CheckForNull T var1, @CheckForNull T var2) {
      if (var1 == var2) {
         return 0;
      } else if (var1 == null) {
         return 1;
      } else {
         return var2 == null ? -1 : this.ordering.compare((T)var1, (T)var2);
      }
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof NullsLastOrdering) {
         var1 = var1;
         return this.ordering.equals(var1.ordering);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.ordering.hashCode() ^ -921210296;
   }

   @Override
   public <S extends T> Ordering<S> nullsFirst() {
      return this.ordering.nullsFirst();
   }

   @Override
   public <S extends T> Ordering<S> nullsLast() {
      return this;
   }

   @Override
   public <S extends T> Ordering<S> reverse() {
      return this.ordering.reverse().nullsFirst();
   }

   @Override
   public String toString() {
      String var2 = String.valueOf(this.ordering);
      StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 12);
      var1.append(var2);
      var1.append(".nullsLast()");
      return var1.toString();
   }
}
