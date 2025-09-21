package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface SortedMultiset<E> extends SortedMultisetBridge<E>, SortedIterable<E> {
   @Override
   Comparator<? super E> comparator();

   SortedMultiset<E> descendingMultiset();

   NavigableSet<E> elementSet();

   @Override
   Set<Multiset.Entry<E>> entrySet();

   @CheckForNull
   Multiset.Entry<E> firstEntry();

   SortedMultiset<E> headMultiset(@ParametricNullness E var1, BoundType var2);

   @Override
   Iterator<E> iterator();

   @CheckForNull
   Multiset.Entry<E> lastEntry();

   @CheckForNull
   Multiset.Entry<E> pollFirstEntry();

   @CheckForNull
   Multiset.Entry<E> pollLastEntry();

   SortedMultiset<E> subMultiset(@ParametricNullness E var1, BoundType var2, @ParametricNullness E var3, BoundType var4);

   SortedMultiset<E> tailMultiset(@ParametricNullness E var1, BoundType var2);
}
