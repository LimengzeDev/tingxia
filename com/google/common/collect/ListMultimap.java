package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface ListMultimap<K, V> extends Multimap<K, V> {
   @Override
   Map<K, Collection<V>> asMap();

   @Override
   boolean equals(@CheckForNull Object var1);

   List<V> get(@ParametricNullness K var1);

   List<V> removeAll(@CheckForNull Object var1);

   List<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2);
}
