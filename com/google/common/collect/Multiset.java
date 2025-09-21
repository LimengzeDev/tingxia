package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface Multiset<E> extends Collection<E> {
   int add(@ParametricNullness E var1, int var2);

   @Override
   boolean add(@ParametricNullness E var1);

   @Override
   boolean contains(@CheckForNull Object var1);

   @Override
   boolean containsAll(Collection<?> var1);

   int count(@CheckForNull Object var1);

   Set<E> elementSet();

   Set<Multiset.Entry<E>> entrySet();

   @Override
   boolean equals(@CheckForNull Object var1);

   @Override
   int hashCode();

   @Override
   Iterator<E> iterator();

   int remove(@CheckForNull Object var1, int var2);

   @Override
   boolean remove(@CheckForNull Object var1);

   @Override
   boolean removeAll(Collection<?> var1);

   @Override
   boolean retainAll(Collection<?> var1);

   int setCount(@ParametricNullness E var1, int var2);

   boolean setCount(@ParametricNullness E var1, int var2, int var3);

   @Override
   int size();

   @Override
   String toString();

   public interface Entry<E> {
      @Override
      boolean equals(@CheckForNull Object var1);

      int getCount();

      @ParametricNullness
      E getElement();

      @Override
      int hashCode();

      @Override
      String toString();
   }
}
