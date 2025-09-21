package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class ReverseOrdering<T> extends Ordering<T> implements Serializable {
   private static final long serialVersionUID = 0L;
   final Ordering<? super T> forwardOrder;

   ReverseOrdering(Ordering<? super T> var1) {
      this.forwardOrder = Preconditions.checkNotNull(var1);
   }

   @Override
   public int compare(@ParametricNullness T var1, @ParametricNullness T var2) {
      return this.forwardOrder.compare((T)var2, (T)var1);
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof ReverseOrdering) {
         var1 = var1;
         return this.forwardOrder.equals(var1.forwardOrder);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return -this.forwardOrder.hashCode();
   }

   @Override
   public <E extends T> E max(Iterable<E> var1) {
      return this.forwardOrder.min(var1);
   }

   @Override
   public <E extends T> E max(@ParametricNullness E var1, @ParametricNullness E var2) {
      return this.forwardOrder.min((E)var1, (E)var2);
   }

   @Override
   public <E extends T> E max(@ParametricNullness E var1, @ParametricNullness E var2, @ParametricNullness E var3, E... var4) {
      return this.forwardOrder.min((E)var1, (E)var2, (E)var3, (E[])var4);
   }

   @Override
   public <E extends T> E max(Iterator<E> var1) {
      return this.forwardOrder.min(var1);
   }

   @Override
   public <E extends T> E min(Iterable<E> var1) {
      return this.forwardOrder.max(var1);
   }

   @Override
   public <E extends T> E min(@ParametricNullness E var1, @ParametricNullness E var2) {
      return this.forwardOrder.max((E)var1, (E)var2);
   }

   @Override
   public <E extends T> E min(@ParametricNullness E var1, @ParametricNullness E var2, @ParametricNullness E var3, E... var4) {
      return this.forwardOrder.max((E)var1, (E)var2, (E)var3, (E[])var4);
   }

   @Override
   public <E extends T> E min(Iterator<E> var1) {
      return this.forwardOrder.max(var1);
   }

   @Override
   public <S extends T> Ordering<S> reverse() {
      return this.forwardOrder;
   }

   @Override
   public String toString() {
      String var1 = String.valueOf(this.forwardOrder);
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 10);
      var2.append(var1);
      var2.append(".reverse()");
      return var2.toString();
   }
}
