package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class FilteredEntryMultimap<K, V> extends AbstractMultimap<K, V> implements FilteredMultimap<K, V> {
   final Predicate<? super Entry<K, V>> predicate;
   final Multimap<K, V> unfiltered;

   FilteredEntryMultimap(Multimap<K, V> var1, Predicate<? super Entry<K, V>> var2) {
      this.unfiltered = Preconditions.checkNotNull(var1);
      this.predicate = Preconditions.checkNotNull(var2);
   }

   static <E> Collection<E> filterCollection(Collection<E> var0, Predicate<? super E> var1) {
      return (Collection<E>)(var0 instanceof Set ? Sets.filter((Set<E>)var0, var1) : Collections2.filter(var0, var1));
   }

   private boolean satisfies(@ParametricNullness K var1, @ParametricNullness V var2) {
      return this.predicate.apply(Maps.immutableEntry((K)var1, (V)var2));
   }

   @Override
   public void clear() {
      this.entries().clear();
   }

   @Override
   public boolean containsKey(@CheckForNull Object var1) {
      boolean var2;
      if (this.asMap().get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      return new FilteredEntryMultimap.AsMap(this);
   }

   @Override
   Collection<Entry<K, V>> createEntries() {
      return filterCollection(this.unfiltered.entries(), this.predicate);
   }

   @Override
   Set<K> createKeySet() {
      return this.asMap().keySet();
   }

   @Override
   Multiset<K> createKeys() {
      return new FilteredEntryMultimap.Keys(this);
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
      return this.predicate;
   }

   @Override
   public Collection<V> get(@ParametricNullness K var1) {
      return filterCollection(this.unfiltered.get((K)var1), new FilteredEntryMultimap.ValuePredicate(this, var1));
   }

   @Override
   public Collection<V> removeAll(@CheckForNull Object var1) {
      return MoreObjects.firstNonNull(this.asMap().remove(var1), this.unmodifiableEmptyCollection());
   }

   boolean removeEntriesIf(Predicate<? super Entry<K, Collection<V>>> var1) {
      Iterator var5 = this.unfiltered.asMap().entrySet().iterator();
      boolean var2 = false;

      while (var5.hasNext()) {
         Entry var6 = (Entry)var5.next();
         Object var4 = var6.getKey();
         Collection var3 = filterCollection((Collection<V>)var6.getValue(), new FilteredEntryMultimap.ValuePredicate(this, var4));
         if (!var3.isEmpty() && var1.apply(Maps.immutableEntry(var4, var3))) {
            if (var3.size() == ((Collection)var6.getValue()).size()) {
               var5.remove();
            } else {
               var3.clear();
            }

            var2 = true;
         }
      }

      return var2;
   }

   @Override
   public int size() {
      return this.entries().size();
   }

   @Override
   public Multimap<K, V> unfiltered() {
      return this.unfiltered;
   }

   Collection<V> unmodifiableEmptyCollection() {
      Object var1;
      if (this.unfiltered instanceof SetMultimap) {
         var1 = Collections.emptySet();
      } else {
         var1 = Collections.emptyList();
      }

      return (Collection<V>)var1;
   }

   class AsMap extends Maps.ViewCachingAbstractMap<K, Collection<V>> {
      final FilteredEntryMultimap this$0;

      AsMap(FilteredEntryMultimap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         boolean var2;
         if (this.get(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      Set<Entry<K, Collection<V>>> createEntrySet() {
         return new FilteredEntryMultimap$AsMap$1EntrySetImpl(this);
      }

      @Override
      Set<K> createKeySet() {
         return new FilteredEntryMultimap$AsMap$1KeySetImpl(this);
      }

      @Override
      Collection<Collection<V>> createValues() {
         return new FilteredEntryMultimap$AsMap$1ValuesImpl(this);
      }

      @CheckForNull
      public Collection<V> get(@CheckForNull Object var1) {
         Collection var3 = this.this$0.unfiltered.asMap().get(var1);
         Object var2 = null;
         if (var3 == null) {
            return null;
         } else {
            var1 = FilteredEntryMultimap.filterCollection(var3, this.this$0.new ValuePredicate(this.this$0, var1));
            if (var1.isEmpty()) {
               var1 = (Collection)var2;
            }

            return var1;
         }
      }

      @CheckForNull
      public Collection<V> remove(@CheckForNull Object var1) {
         Collection var3 = this.this$0.unfiltered.asMap().get(var1);
         if (var3 == null) {
            return null;
         } else {
            ArrayList var2 = Lists.newArrayList();
            Iterator var5 = var3.iterator();

            while (var5.hasNext()) {
               Object var4 = var5.next();
               if (this.this$0.satisfies(var1, var4)) {
                  var5.remove();
                  var2.add(var4);
               }
            }

            if (var2.isEmpty()) {
               return null;
            } else {
               return (Collection<V>)(this.this$0.unfiltered instanceof SetMultimap
                  ? Collections.unmodifiableSet(Sets.newLinkedHashSet(var2))
                  : Collections.unmodifiableList(var2));
            }
         }
      }
   }

   class Keys extends Multimaps.Keys<K, V> {
      final FilteredEntryMultimap this$0;

      Keys(FilteredEntryMultimap var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public Set<Multiset.Entry<K>> entrySet() {
         return new Multisets.EntrySet<K>(this) {
            final FilteredEntryMultimap.Keys this$1;

            {
               this.this$1 = var1;
            }

            private boolean removeEntriesIf(Predicate<? super Multiset.Entry<K>> var1) {
               return this.this$1.this$0.removeEntriesIf(new Predicate<Map.Entry<K, Collection<V>>>(this, var1) {
                  final Predicate val$predicate;

                  {
                     this.val$predicate = var2;
                  }

                  public boolean apply(Map.Entry<K, Collection<V>> var1) {
                     return this.val$predicate.apply(Multisets.immutableEntry(var1.getKey(), ((Collection)var1.getValue()).size()));
                  }
               });
            }

            @Override
            public Iterator<Multiset.Entry<K>> iterator() {
               return this.this$1.entryIterator();
            }

            @Override
            Multiset<K> multiset() {
               return this.this$1;
            }

            @Override
            public boolean removeAll(Collection<?> var1) {
               return this.removeEntriesIf(Predicates.in(var1));
            }

            @Override
            public boolean retainAll(Collection<?> var1) {
               return this.removeEntriesIf(Predicates.not(Predicates.in(var1)));
            }

            @Override
            public int size() {
               return this.this$1.this$0.keySet().size();
            }
         };
      }

      @Override
      public int remove(@CheckForNull Object var1, int var2) {
         CollectPreconditions.checkNonnegative(var2, "occurrences");
         if (var2 == 0) {
            return this.count(var1);
         } else {
            Collection var5 = this.this$0.unfiltered.asMap().get(var1);
            int var3 = 0;
            if (var5 == null) {
               return 0;
            } else {
               Iterator var7 = var5.iterator();

               while (var7.hasNext()) {
                  Object var6 = var7.next();
                  if (this.this$0.satisfies(var1, var6)) {
                     int var4 = var3 + 1;
                     var3 = var4;
                     if (var4 <= var2) {
                        var7.remove();
                        var3 = var4;
                     }
                  }
               }

               return var3;
            }
         }
      }
   }

   final class ValuePredicate implements Predicate<V> {
      @ParametricNullness
      private final K key;
      final FilteredEntryMultimap this$0;

      ValuePredicate(@ParametricNullness K var1, Object var2) {
         this.this$0 = var1;
         this.key = (K)var2;
      }

      @Override
      public boolean apply(@ParametricNullness V var1) {
         return this.this$0.satisfies(this.key, var1);
      }
   }
}
