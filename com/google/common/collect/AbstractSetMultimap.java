package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractSetMultimap<K, V> extends AbstractMapBasedMultimap<K, V> implements SetMultimap<K, V> {
   private static final long serialVersionUID = 7431625294878419160L;

   protected AbstractSetMultimap(Map<K, Collection<V>> var1) {
      super(var1);
   }

   @Override
   public Map<K, Collection<V>> asMap() {
      return super.asMap();
   }

   abstract Set<V> createCollection();

   Set<V> createUnmodifiableEmptyCollection() {
      return Collections.emptySet();
   }

   @Override
   public Set<Entry<K, V>> entries() {
      return (Set<Entry<K, V>>)super.entries();
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      return super.equals(var1);
   }

   @Override
   public Set<V> get(@ParametricNullness K var1) {
      return (Set<V>)super.get((K)var1);
   }

   @Override
   public boolean put(@ParametricNullness K var1, @ParametricNullness V var2) {
      return super.put((K)var1, (V)var2);
   }

   @Override
   public Set<V> removeAll(@CheckForNull Object var1) {
      return (Set<V>)super.removeAll(var1);
   }

   @Override
   public Set<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2) {
      return (Set<V>)super.replaceValues((K)var1, var2);
   }

   @Override
   <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> var1) {
      return Collections.unmodifiableSet((Set<? extends E>)var1);
   }

   @Override
   Collection<V> wrapCollection(@ParametricNullness K var1, Collection<V> var2) {
      return new AbstractMapBasedMultimap.WrappedSet(this, (Set<V>)var1, (Set)var2);
   }
}
