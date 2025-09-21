package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface SortedSetMultimap<K, V> extends SetMultimap<K, V> {
   @Override
   Map<K, Collection<V>> asMap();

   SortedSet<V> get(@ParametricNullness K var1);

   SortedSet<V> removeAll(@CheckForNull Object var1);

   SortedSet<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2);

   @CheckForNull
   Comparator<? super V> valueComparator();
}
