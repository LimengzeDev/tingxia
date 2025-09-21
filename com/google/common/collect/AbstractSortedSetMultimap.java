package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableSet;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractSortedSetMultimap<K, V> extends AbstractSetMultimap<K, V> implements SortedSetMultimap<K, V> {
   private static final long serialVersionUID = 430848587173315748L;

   protected AbstractSortedSetMultimap(Map<K, Collection<V>> var1) {
      super(var1);
   }

   @Override
   public Map<K, Collection<V>> asMap() {
      return super.asMap();
   }

   abstract SortedSet<V> createCollection();

   SortedSet<V> createUnmodifiableEmptyCollection() {
      return this.unmodifiableCollectionSubclass(this.createCollection());
   }

   @Override
   public SortedSet<V> get(@ParametricNullness K var1) {
      return (SortedSet<V>)super.get((K)var1);
   }

   @Override
   public SortedSet<V> removeAll(@CheckForNull Object var1) {
      return (SortedSet<V>)super.removeAll(var1);
   }

   @Override
   public SortedSet<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2) {
      return (SortedSet<V>)super.replaceValues((K)var1, var2);
   }

   <E> SortedSet<E> unmodifiableCollectionSubclass(Collection<E> var1) {
      return (SortedSet<E>)(var1 instanceof NavigableSet
         ? Sets.unmodifiableNavigableSet((NavigableSet<E>)var1)
         : Collections.unmodifiableSortedSet((SortedSet<E>)var1));
   }

   @Override
   public Collection<V> values() {
      return super.values();
   }

   @Override
   Collection<V> wrapCollection(@ParametricNullness K var1, Collection<V> var2) {
      return (Collection<V>)(var2 instanceof NavigableSet
         ? new AbstractMapBasedMultimap.WrappedNavigableSet(this, (NavigableSet<V>)var1, (NavigableSet)var2, null)
         : new AbstractMapBasedMultimap.WrappedSortedSet(this, (SortedSet<V>)var1, (SortedSet)var2, null));
   }
}
