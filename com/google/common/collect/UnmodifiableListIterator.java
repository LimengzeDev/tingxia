package com.google.common.collect;

import java.util.ListIterator;

@ElementTypesAreNonnullByDefault
public abstract class UnmodifiableListIterator<E> extends UnmodifiableIterator<E> implements ListIterator<E> {
   protected UnmodifiableListIterator() {
   }

   @Deprecated
   @Override
   public final void add(@ParametricNullness E var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void set(@ParametricNullness E var1) {
      throw new UnsupportedOperationException();
   }
}
