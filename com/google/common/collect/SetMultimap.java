package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface SetMultimap<K, V> extends Multimap<K, V> {
   @Override
   Map<K, Collection<V>> asMap();

   Set<Entry<K, V>> entries();

   @Override
   boolean equals(@CheckForNull Object var1);

   Set<V> get(@ParametricNullness K var1);

   Set<V> removeAll(@CheckForNull Object var1);

   Set<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2);
}
