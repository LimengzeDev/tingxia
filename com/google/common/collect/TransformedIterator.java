package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Iterator;

@ElementTypesAreNonnullByDefault
abstract class TransformedIterator<F, T> implements Iterator<T> {
   final Iterator<? extends F> backingIterator;

   TransformedIterator(Iterator<? extends F> var1) {
      this.backingIterator = Preconditions.checkNotNull(var1);
   }

   @Override
   public final boolean hasNext() {
      return this.backingIterator.hasNext();
   }

   @ParametricNullness
   @Override
   public final T next() {
      return this.transform((F)this.backingIterator.next());
   }

   @Override
   public final void remove() {
      this.backingIterator.remove();
   }

   @ParametricNullness
   abstract T transform(@ParametricNullness F var1);
}
