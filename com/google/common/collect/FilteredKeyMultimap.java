package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class FilteredKeyMultimap<K, V> extends AbstractMultimap<K, V> implements FilteredMultimap<K, V> {
   final Predicate<? super K> keyPredicate;
   final Multimap<K, V> unfiltered;

   FilteredKeyMultimap(Multimap<K, V> var1, Predicate<? super K> var2) {
      this.unfiltered = Preconditions.checkNotNull(var1);
      this.keyPredicate = Preconditions.checkNotNull(var2);
   }

   @Override
   public void clear() {
      this.keySet().clear();
   }

   @Override
   public boolean containsKey(@CheckForNull Object var1) {
      return this.unfiltered.containsKey(var1) ? this.keyPredicate.apply((K)var1) : false;
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      return Maps.filterKeys(this.unfiltered.asMap(), this.keyPredicate);
   }

   @Override
   Collection<Entry<K, V>> createEntries() {
      return new FilteredKeyMultimap.Entries(this);
   }

   @Override
   Set<K> createKeySet() {
      return Sets.filter(this.unfiltered.keySet(), this.keyPredicate);
   }

   @Override
   Multiset<K> createKeys() {
      return Multisets.filter(this.unfiltered.keys(), this.keyPredicate);
   }

   @Override
   Collection<V> createValues() {
      return new FilteredMultimapValues<>(this);
   }

   @Override
   Iterator<Entry<K, V>> entryIterator() {
      throw new AssertionError("should never be called");
   }

   @Override
   public Predicate<? super Entry<K, V>> entryPredicate() {
      return Maps.keyPredicateOnEntries(this.keyPredicate);
   }

   @Override
   public Collection<V> get(@ParametricNullness K var1) {
      if (this.keyPredicate.apply((K)var1)) {
         return this.unfiltered.get((K)var1);
      } else {
         return (Collection<V>)(this.unfiltered instanceof SetMultimap
            ? new FilteredKeyMultimap.AddRejectingSet<>(var1)
            : new FilteredKeyMultimap.AddRejectingList<>(var1));
      }
   }

   @Override
   public Collection<V> removeAll(@CheckForNull Object var1) {
      if (this.containsKey(var1)) {
         var1 = this.unfiltered.removeAll(var1);
      } else {
         var1 = this.unmodifiableEmptyCollection();
      }

      return var1;
   }

   @Override
   public int size() {
      Iterator var2 = this.asMap().values().iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((Collection)var2.next()).size();
      }

      return var1;
   }

   @Override
   public Multimap<K, V> unfiltered() {
      return this.unfiltered;
   }

   Collection<V> unmodifiableEmptyCollection() {
      return (Collection<V>)(this.unfiltered instanceof SetMultimap ? Collections.emptySet() : Collections.emptyList());
   }

   static class AddRejectingList<K, V> extends ForwardingList<V> {
      @ParametricNullness
      final K key;

      AddRejectingList(@ParametricNullness K var1) {
         this.key = (K)var1;
      }

      @Override
      public void add(int var1, @ParametricNullness V var2) {
         Preconditions.checkPositionIndex(var1, 0);
         var2 = String.valueOf(this.key);
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 32);
         var3.append("Key does not satisfy predicate: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }

      @Override
      public boolean add(@ParametricNullness V var1) {
         this.add(0, (V)var1);
         return true;
      }

      @Override
      public boolean addAll(int var1, Collection<? extends V> var2) {
         Preconditions.checkNotNull(var2);
         Preconditions.checkPositionIndex(var1, 0);
         String var4 = String.valueOf(this.key);
         StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 32);
         var3.append("Key does not satisfy predicate: ");
         var3.append(var4);
         throw new IllegalArgumentException(var3.toString());
      }

      @Override
      public boolean addAll(Collection<? extends V> var1) {
         this.addAll(0, var1);
         return true;
      }

      @Override
      protected List<V> delegate() {
         return Collections.emptyList();
      }
   }

   static class AddRejectingSet<K, V> extends ForwardingSet<V> {
      @ParametricNullness
      final K key;

      AddRejectingSet(@ParametricNullness K var1) {
         this.key = (K)var1;
      }

      @Override
      public boolean add(@ParametricNullness V var1) {
         var1 = String.valueOf(this.key);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 32);
         var2.append("Key does not satisfy predicate: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }

      @Override
      public boolean addAll(Collection<? extends V> var1) {
         Preconditions.checkNotNull(var1);
         String var3 = String.valueOf(this.key);
         StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 32);
         var2.append("Key does not satisfy predicate: ");
         var2.append(var3);
         throw new IllegalArgumentException(var2.toString());
      }

      @Override
      protected Set<V> delegate() {
         return Collections.emptySet();
      }
   }

   class Entries extends ForwardingCollection<Entry<K, V>> {
      final FilteredKeyMultimap this$0;

      Entries(FilteredKeyMultimap var1) {
         this.this$0 = var1;
      }

      @Override
      protected Collection<Entry<K, V>> delegate() {
         return Collections2.filter(this.this$0.unfiltered.entries(), this.this$0.entryPredicate());
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         if (var1 instanceof Entry) {
            var1 = var1;
            if (this.this$0.unfiltered.containsKey(var1.getKey()) && this.this$0.keyPredicate.apply((K)var1.getKey())) {
               return this.this$0.unfiltered.remove(var1.getKey(), var1.getValue());
            }
         }

         return false;
      }
   }
}
