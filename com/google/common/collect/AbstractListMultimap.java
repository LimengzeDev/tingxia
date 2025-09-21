package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractListMultimap<K, V> extends AbstractMapBasedMultimap<K, V> implements ListMultimap<K, V> {
   private static final long serialVersionUID = 6588350623831699109L;

   protected AbstractListMultimap(Map<K, Collection<V>> var1) {
      super(var1);
   }

   @Override
   public Map<K, Collection<V>> asMap() {
      return super.asMap();
   }

   abstract List<V> createCollection();

   List<V> createUnmodifiableEmptyCollection() {
      return Collections.emptyList();
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      return super.equals(var1);
   }

   @Override
   public List<V> get(@ParametricNullness K var1) {
      return (List<V>)super.get((K)var1);
   }

   @Override
   public boolean put(@ParametricNullness K var1, @ParametricNullness V var2) {
      return super.put((K)var1, (V)var2);
   }

   @Override
   public List<V> removeAll(@CheckForNull Object var1) {
      return (List<V>)super.removeAll(var1);
   }

   @Override
   public List<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2) {
      return (List<V>)super.replaceValues((K)var1, var2);
   }

   @Override
   <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> var1) {
      return Collections.unmodifiableList((List<? extends E>)var1);
   }

   @Override
   Collection<V> wrapCollection(@ParametricNullness K var1, Collection<V> var2) {
      return this.wrapList((K)var1, (List<V>)var2, null);
   }
}
