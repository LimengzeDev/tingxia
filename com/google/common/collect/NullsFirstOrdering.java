package com.google.common.collect;

import java.io.Serializable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class NullsFirstOrdering<T> extends Ordering<T> implements Serializable {
   private static final long serialVersionUID = 0L;
   final Ordering<? super T> ordering;

   NullsFirstOrdering(Ordering<? super T> var1) {
      this.ordering = var1;
   }

   @Override
   public int compare(@CheckForNull T var1, @CheckForNull T var2) {
      if (var1 == var2) {
         return 0;
      } else if (var1 == null) {
         return -1;
      } else {
         return var2 == null ? 1 : this.ordering.compare((T)var1, (T)var2);
      }
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof NullsFirstOrdering) {
         var1 = var1;
         return this.ordering.equals(var1.ordering);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.ordering.hashCode() ^ 957692532;
   }

   @Override
   public <S extends T> Ordering<S> nullsFirst() {
      return this;
   }

   @Override
   public <S extends T> Ordering<S> nullsLast() {
      return this.ordering.nullsLast();
   }

   @Override
   public <S extends T> Ordering<S> reverse() {
      return this.ordering.reverse().nullsLast();
   }

   @Override
   public String toString() {
      String var2 = String.valueOf(this.ordering);
      StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 13);
      var1.append(var2);
      var1.append(".nullsFirst()");
      return var1.toString();
   }
}
