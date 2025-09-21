package com.google.common.collect;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@DoNotMock("Use ImmutableMultimap, HashMultimap, or another implementation")
public interface Multimap<K, V> {
   Map<K, Collection<V>> asMap();

   void clear();

   boolean containsEntry(@CheckForNull Object var1, @CheckForNull Object var2);

   boolean containsKey(@CheckForNull Object var1);

   boolean containsValue(@CheckForNull Object var1);

   Collection<Entry<K, V>> entries();

   @Override
   boolean equals(@CheckForNull Object var1);

   Collection<V> get(@ParametricNullness K var1);

   @Override
   int hashCode();

   boolean isEmpty();

   Set<K> keySet();

   Multiset<K> keys();

   boolean put(@ParametricNullness K var1, @ParametricNullness V var2);

   boolean putAll(Multimap<? extends K, ? extends V> var1);

   boolean putAll(@ParametricNullness K var1, Iterable<? extends V> var2);

   boolean remove(@CheckForNull Object var1, @CheckForNull Object var2);

   Collection<V> removeAll(@CheckForNull Object var1);

   Collection<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2);

   int size();

   Collection<V> values();
}
