package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractMapBasedMultimap<K, V> extends AbstractMultimap<K, V> implements Serializable {
   private static final long serialVersionUID = 2447537837011683357L;
   private transient Map<K, Collection<V>> map;
   private transient int totalSize;

   protected AbstractMapBasedMultimap(Map<K, Collection<V>> var1) {
      Preconditions.checkArgument(var1.isEmpty());
      this.map = var1;
   }

   private Collection<V> getOrCreateCollection(@ParametricNullness K var1) {
      Collection var3 = this.map.get(var1);
      Collection var2 = var3;
      if (var3 == null) {
         var2 = this.createCollection((K)var1);
         this.map.put((K)var1, var2);
      }

      return var2;
   }

   private static <E> Iterator<E> iteratorOrListIterator(Collection<E> var0) {
      Object var1;
      if (var0 instanceof List) {
         var1 = ((List)var0).listIterator();
      } else {
         var1 = var0.iterator();
      }

      return (Iterator<E>)var1;
   }

   private void removeValuesForKey(@CheckForNull Object var1) {
      var1 = Maps.safeRemove(this.map, var1);
      if (var1 != null) {
         int var2 = var1.size();
         var1.clear();
         this.totalSize -= var2;
      }
   }

   Map<K, Collection<V>> backingMap() {
      return this.map;
   }

   @Override
   public void clear() {
      Iterator var1 = this.map.values().iterator();

      while (var1.hasNext()) {
         ((Collection)var1.next()).clear();
      }

      this.map.clear();
      this.totalSize = 0;
   }

   @Override
   public boolean containsKey(@CheckForNull Object var1) {
      return this.map.containsKey(var1);
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      return new AbstractMapBasedMultimap.AsMap(this, this.map);
   }

   abstract Collection<V> createCollection();

   Collection<V> createCollection(@ParametricNullness K var1) {
      return this.createCollection();
   }

   @Override
   Collection<Entry<K, V>> createEntries() {
      return (Collection<Entry<K, V>>)(this instanceof SetMultimap ? new AbstractMultimap.EntrySet(this) : new AbstractMultimap.Entries(this));
   }

   @Override
   Set<K> createKeySet() {
      return new AbstractMapBasedMultimap.KeySet(this, this.map);
   }

   @Override
   Multiset<K> createKeys() {
      return new Multimaps.Keys<>(this);
   }

   final Map<K, Collection<V>> createMaybeNavigableAsMap() {
      Map var1 = this.map;
      if (var1 instanceof NavigableMap) {
         return new AbstractMapBasedMultimap.NavigableAsMap(this, (NavigableMap)this.map);
      } else {
         return (Map<K, Collection<V>>)(var1 instanceof SortedMap
            ? new AbstractMapBasedMultimap.SortedAsMap(this, (SortedMap)this.map)
            : new AbstractMapBasedMultimap.AsMap(this, this.map));
      }
   }

   final Set<K> createMaybeNavigableKeySet() {
      Map var1 = this.map;
      if (var1 instanceof NavigableMap) {
         return new AbstractMapBasedMultimap.NavigableKeySet(this, (NavigableMap)this.map);
      } else {
         return (Set<K>)(var1 instanceof SortedMap
            ? new AbstractMapBasedMultimap.SortedKeySet(this, (SortedMap)this.map)
            : new AbstractMapBasedMultimap.KeySet(this, this.map));
      }
   }

   Collection<V> createUnmodifiableEmptyCollection() {
      return this.unmodifiableCollectionSubclass(this.createCollection());
   }

   @Override
   Collection<V> createValues() {
      return new AbstractMultimap.Values(this);
   }

   @Override
   public Collection<Entry<K, V>> entries() {
      return super.entries();
   }

   @Override
   Iterator<Entry<K, V>> entryIterator() {
      return new AbstractMapBasedMultimap<K, V>.Itr<Entry<K, V>>(this) {
         Entry<K, V> output(@ParametricNullness K var1, @ParametricNullness V var2) {
            return Maps.immutableEntry((K)var1, (V)var2);
         }
      };
   }

   @Override
   public Collection<V> get(@ParametricNullness K var1) {
      Collection var3 = this.map.get(var1);
      Collection var2 = var3;
      if (var3 == null) {
         var2 = this.createCollection((K)var1);
      }

      return this.wrapCollection((K)var1, var2);
   }

   @Override
   public boolean put(@ParametricNullness K var1, @ParametricNullness V var2) {
      Collection var3 = this.map.get(var1);
      if (var3 == null) {
         var3 = this.createCollection((K)var1);
         if (var3.add(var2)) {
            this.totalSize++;
            this.map.put((K)var1, var3);
            return true;
         } else {
            throw new AssertionError("New Collection violated the Collection spec");
         }
      } else if (var3.add(var2)) {
         this.totalSize++;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public Collection<V> removeAll(@CheckForNull Object var1) {
      var1 = this.map.remove(var1);
      if (var1 == null) {
         return this.createUnmodifiableEmptyCollection();
      } else {
         Collection var2 = this.createCollection();
         var2.addAll(var1);
         this.totalSize = this.totalSize - var1.size();
         var1.clear();
         return this.unmodifiableCollectionSubclass(var2);
      }
   }

   @Override
   public Collection<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2) {
      Iterator var5 = var2.iterator();
      if (!var5.hasNext()) {
         return this.removeAll(var1);
      } else {
         var1 = this.getOrCreateCollection((K)var1);
         Collection var3 = this.createCollection();
         var3.addAll(var1);
         this.totalSize = this.totalSize - var1.size();
         var1.clear();

         while (var5.hasNext()) {
            if (var1.add(var5.next())) {
               this.totalSize++;
            }
         }

         return this.unmodifiableCollectionSubclass(var3);
      }
   }

   final void setMap(Map<K, Collection<V>> var1) {
      this.map = var1;
      this.totalSize = 0;

      for (Collection var3 : var1.values()) {
         Preconditions.checkArgument(var3.isEmpty() ^ true);
         this.totalSize = this.totalSize + var3.size();
      }
   }

   @Override
   public int size() {
      return this.totalSize;
   }

   <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> var1) {
      return Collections.unmodifiableCollection(var1);
   }

   @Override
   Iterator<V> valueIterator() {
      return new AbstractMapBasedMultimap<K, V>.Itr<V>(this) {
         @ParametricNullness
         @Override
         V output(@ParametricNullness K var1, @ParametricNullness V var2) {
            return (V)var2;
         }
      };
   }

   @Override
   public Collection<V> values() {
      return super.values();
   }

   Collection<V> wrapCollection(@ParametricNullness K var1, Collection<V> var2) {
      return new AbstractMapBasedMultimap.WrappedCollection(this, (Collection<V>)var1, var2, null);
   }

   final List<V> wrapList(@ParametricNullness K var1, List<V> var2, @CheckForNull AbstractMapBasedMultimap<K, V>.WrappedCollection var3) {
      if (var2 instanceof RandomAccess) {
         var1 = new AbstractMapBasedMultimap.RandomAccessWrappedList(this, (List<V>)var1, var2, var3);
      } else {
         var1 = new AbstractMapBasedMultimap.WrappedList(this, (List<V>)var1, var2, var3);
      }

      return (List<V>)var1;
   }

   private class AsMap extends Maps.ViewCachingAbstractMap<K, Collection<V>> {
      final transient Map<K, Collection<V>> submap;
      final AbstractMapBasedMultimap this$0;

      AsMap(Map<K, Collection<V>> var1, Map var2) {
         this.this$0 = var1;
         this.submap = var2;
      }

      @Override
      public void clear() {
         if (this.submap == this.this$0.map) {
            this.this$0.clear();
         } else {
            Iterators.clear(new AbstractMapBasedMultimap.AsMap.AsMapIterator(this));
         }
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return Maps.safeContainsKey(this.submap, var1);
      }

      @Override
      protected Set<Entry<K, Collection<V>>> createEntrySet() {
         return new AbstractMapBasedMultimap.AsMap.AsMapEntries(this);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var2;
         if (this != var1 && !this.submap.equals(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      @CheckForNull
      public Collection<V> get(@CheckForNull Object var1) {
         Collection var2 = Maps.safeGet(this.submap, var1);
         return var2 == null ? null : this.this$0.wrapCollection(var1, var2);
      }

      @Override
      public int hashCode() {
         return this.submap.hashCode();
      }

      @Override
      public Set<K> keySet() {
         return this.this$0.keySet();
      }

      @CheckForNull
      public Collection<V> remove(@CheckForNull Object var1) {
         Collection var2 = this.submap.remove(var1);
         if (var2 == null) {
            return null;
         } else {
            var1 = this.this$0.createCollection();
            var1.addAll(var2);
            AbstractMapBasedMultimap.access$220(this.this$0, var2.size());
            var2.clear();
            return var1;
         }
      }

      @Override
      public int size() {
         return this.submap.size();
      }

      @Override
      public String toString() {
         return this.submap.toString();
      }

      Entry<K, Collection<V>> wrapEntry(Entry<K, Collection<V>> var1) {
         Object var2 = var1.getKey();
         return Maps.immutableEntry((K)var2, this.this$0.wrapCollection(var2, (Collection<V>)var1.getValue()));
      }

      class AsMapEntries extends Maps.EntrySet<K, Collection<V>> {
         final AbstractMapBasedMultimap.AsMap this$1;

         AsMapEntries(AbstractMapBasedMultimap.AsMap var1) {
            this.this$1 = var1;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            return Collections2.safeContains(this.this$1.submap.entrySet(), var1);
         }

         @Override
         public Iterator<Entry<K, Collection<V>>> iterator() {
            return this.this$1.new AsMapIterator(this.this$1);
         }

         @Override
         Map<K, Collection<V>> map() {
            return this.this$1;
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            if (!this.contains(var1)) {
               return false;
            } else {
               var1 = var1;
               Objects.requireNonNull(var1);
               var1 = var1;
               this.this$1.this$0.removeValuesForKey(var1.getKey());
               return true;
            }
         }
      }

      class AsMapIterator implements Iterator<Entry<K, Collection<V>>> {
         @CheckForNull
         Collection<V> collection;
         final Iterator<Entry<K, Collection<V>>> delegateIterator;
         final AbstractMapBasedMultimap.AsMap this$1;

         AsMapIterator(AbstractMapBasedMultimap.AsMap var1) {
            this.this$1 = var1;
            this.delegateIterator = var1.submap.entrySet().iterator();
         }

         @Override
         public boolean hasNext() {
            return this.delegateIterator.hasNext();
         }

         public Entry<K, Collection<V>> next() {
            Entry var1 = this.delegateIterator.next();
            this.collection = (Collection<V>)var1.getValue();
            return this.this$1.wrapEntry(var1);
         }

         @Override
         public void remove() {
            boolean var1;
            if (this.collection != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            Preconditions.checkState(var1, "no calls to next() since the last call to remove()");
            this.delegateIterator.remove();
            AbstractMapBasedMultimap.access$220(this.this$1.this$0, this.collection.size());
            this.collection.clear();
            this.collection = null;
         }
      }
   }

   private abstract class Itr<T> implements Iterator<T> {
      @CheckForNull
      Collection<V> collection;
      @CheckForNull
      K key;
      final Iterator<Entry<K, Collection<V>>> keyIterator;
      final AbstractMapBasedMultimap this$0;
      Iterator<V> valueIterator;

      Itr(AbstractMapBasedMultimap var1) {
         this.this$0 = var1;
         this.keyIterator = var1.map.entrySet().iterator();
         this.key = null;
         this.collection = null;
         this.valueIterator = Iterators.emptyModifiableIterator();
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (!this.keyIterator.hasNext() && !this.valueIterator.hasNext()) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      @Override
      public T next() {
         if (!this.valueIterator.hasNext()) {
            Entry var1 = this.keyIterator.next();
            this.key = (K)var1.getKey();
            Collection var2 = (Collection)var1.getValue();
            this.collection = var2;
            this.valueIterator = var2.iterator();
         }

         return this.output(NullnessCasts.uncheckedCastNullableTToT((V)this.key), this.valueIterator.next());
      }

      abstract T output(@ParametricNullness K var1, @ParametricNullness V var2);

      @Override
      public void remove() {
         this.valueIterator.remove();
         Collection var1 = this.collection;
         Objects.requireNonNull(var1);
         if (var1.isEmpty()) {
            this.keyIterator.remove();
         }

         this.this$0.totalSize--;
      }
   }

   private class KeySet extends Maps.KeySet<K, Collection<V>> {
      final AbstractMapBasedMultimap this$0;

      KeySet(Map<K, Collection<V>> var1, Map var2) {
         super(var2);
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         Iterators.clear(this.iterator());
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return this.map().keySet().containsAll(var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var2;
         if (this != var1 && !this.map().keySet().equals(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return this.map().keySet().hashCode();
      }

      @Override
      public Iterator<K> iterator() {
         return new Iterator<K>(this, this.map().entrySet().iterator()) {
            @CheckForNull
            Entry<K, Collection<V>> entry;
            final AbstractMapBasedMultimap.KeySet this$1;
            final Iterator val$entryIterator;

            {
               this.this$1 = var1;
               this.val$entryIterator = var2;
            }

            @Override
            public boolean hasNext() {
               return this.val$entryIterator.hasNext();
            }

            @ParametricNullness
            @Override
            public K next() {
               Entry var1 = (Entry)this.val$entryIterator.next();
               this.entry = var1;
               return (K)var1.getKey();
            }

            @Override
            public void remove() {
               boolean var1;
               if (this.entry != null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               Preconditions.checkState(var1, "no calls to next() since the last call to remove()");
               Collection var2 = this.entry.getValue();
               this.val$entryIterator.remove();
               AbstractMapBasedMultimap.access$220(this.this$1.this$0, var2.size());
               var2.clear();
               this.entry = null;
            }
         };
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         var1 = (Collection)this.map().remove(var1);
         boolean var3 = false;
         int var2;
         if (var1 != null) {
            var2 = var1.size();
            var1.clear();
            AbstractMapBasedMultimap.access$220(this.this$0, var2);
         } else {
            var2 = 0;
         }

         if (var2 > 0) {
            var3 = true;
         }

         return var3;
      }
   }

   class NavigableAsMap extends AbstractMapBasedMultimap<K, V>.SortedAsMap implements NavigableMap<K, Collection<V>> {
      final AbstractMapBasedMultimap this$0;

      NavigableAsMap(NavigableMap<K, Collection<V>> var1, NavigableMap var2) {
         super(var1, var2);
         this.this$0 = var1;
      }

      @CheckForNull
      @Override
      public Entry<K, Collection<V>> ceilingEntry(@ParametricNullness K var1) {
         var1 = this.sortedMap().ceilingEntry(var1);
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = this.wrapEntry(var1);
         }

         return var1;
      }

      @CheckForNull
      @Override
      public K ceilingKey(@ParametricNullness K var1) {
         return (K)this.sortedMap().ceilingKey(var1);
      }

      NavigableSet<K> createKeySet() {
         return this.this$0.new NavigableKeySet(this.this$0, this.sortedMap());
      }

      @Override
      public NavigableSet<K> descendingKeySet() {
         return this.descendingMap().navigableKeySet();
      }

      @Override
      public NavigableMap<K, Collection<V>> descendingMap() {
         return this.this$0.new NavigableAsMap(this.this$0, this.sortedMap().descendingMap());
      }

      @CheckForNull
      @Override
      public Entry<K, Collection<V>> firstEntry() {
         Entry var1 = this.sortedMap().firstEntry();
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = this.wrapEntry(var1);
         }

         return var1;
      }

      @CheckForNull
      @Override
      public Entry<K, Collection<V>> floorEntry(@ParametricNullness K var1) {
         var1 = this.sortedMap().floorEntry(var1);
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = this.wrapEntry(var1);
         }

         return var1;
      }

      @CheckForNull
      @Override
      public K floorKey(@ParametricNullness K var1) {
         return (K)this.sortedMap().floorKey(var1);
      }

      public NavigableMap<K, Collection<V>> headMap(@ParametricNullness K var1) {
         return (NavigableMap<K, Collection<V>>)this.headMap((boolean)var1, false);
      }

      @Override
      public NavigableMap<K, Collection<V>> headMap(@ParametricNullness K var1, boolean var2) {
         return this.this$0.new NavigableAsMap(this.this$0, this.sortedMap().headMap(var1, var2));
      }

      @CheckForNull
      @Override
      public Entry<K, Collection<V>> higherEntry(@ParametricNullness K var1) {
         var1 = this.sortedMap().higherEntry(var1);
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = this.wrapEntry(var1);
         }

         return var1;
      }

      @CheckForNull
      @Override
      public K higherKey(@ParametricNullness K var1) {
         return (K)this.sortedMap().higherKey(var1);
      }

      public NavigableSet<K> keySet() {
         return (NavigableSet<K>)super.keySet();
      }

      @CheckForNull
      @Override
      public Entry<K, Collection<V>> lastEntry() {
         Entry var1 = this.sortedMap().lastEntry();
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = this.wrapEntry(var1);
         }

         return var1;
      }

      @CheckForNull
      @Override
      public Entry<K, Collection<V>> lowerEntry(@ParametricNullness K var1) {
         var1 = this.sortedMap().lowerEntry(var1);
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = this.wrapEntry(var1);
         }

         return var1;
      }

      @CheckForNull
      @Override
      public K lowerKey(@ParametricNullness K var1) {
         return (K)this.sortedMap().lowerKey(var1);
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return this.keySet();
      }

      @CheckForNull
      Entry<K, Collection<V>> pollAsMapEntry(Iterator<Entry<K, Collection<V>>> var1) {
         if (!var1.hasNext()) {
            return null;
         } else {
            Entry var2 = (Entry)var1.next();
            Collection var3 = this.this$0.createCollection();
            var3.addAll((Collection)var2.getValue());
            var1.remove();
            return Maps.immutableEntry((K)var2.getKey(), this.this$0.unmodifiableCollectionSubclass(var3));
         }
      }

      @CheckForNull
      @Override
      public Entry<K, Collection<V>> pollFirstEntry() {
         return this.pollAsMapEntry(this.entrySet().iterator());
      }

      @CheckForNull
      @Override
      public Entry<K, Collection<V>> pollLastEntry() {
         return this.pollAsMapEntry(this.descendingMap().entrySet().iterator());
      }

      NavigableMap<K, Collection<V>> sortedMap() {
         return (NavigableMap<K, Collection<V>>)super.sortedMap();
      }

      public NavigableMap<K, Collection<V>> subMap(@ParametricNullness K var1, @ParametricNullness K var2) {
         return (NavigableMap<K, Collection<V>>)this.subMap((boolean)var1, true, (boolean)var2, false);
      }

      @Override
      public NavigableMap<K, Collection<V>> subMap(@ParametricNullness K var1, boolean var2, @ParametricNullness K var3, boolean var4) {
         return this.this$0.new NavigableAsMap(this.this$0, this.sortedMap().subMap(var1, var2, var3, var4));
      }

      public NavigableMap<K, Collection<V>> tailMap(@ParametricNullness K var1) {
         return (NavigableMap<K, Collection<V>>)this.tailMap((boolean)var1, true);
      }

      @Override
      public NavigableMap<K, Collection<V>> tailMap(@ParametricNullness K var1, boolean var2) {
         return this.this$0.new NavigableAsMap(this.this$0, this.sortedMap().tailMap(var1, var2));
      }
   }

   class NavigableKeySet extends AbstractMapBasedMultimap<K, V>.SortedKeySet implements NavigableSet<K> {
      final AbstractMapBasedMultimap this$0;

      NavigableKeySet(NavigableMap<K, Collection<V>> var1, NavigableMap var2) {
         super(var1, var2);
         this.this$0 = var1;
      }

      @CheckForNull
      @Override
      public K ceiling(@ParametricNullness K var1) {
         return (K)this.sortedMap().ceilingKey(var1);
      }

      @Override
      public Iterator<K> descendingIterator() {
         return this.descendingSet().iterator();
      }

      @Override
      public NavigableSet<K> descendingSet() {
         return this.this$0.new NavigableKeySet(this.this$0, this.sortedMap().descendingMap());
      }

      @CheckForNull
      @Override
      public K floor(@ParametricNullness K var1) {
         return (K)this.sortedMap().floorKey(var1);
      }

      public NavigableSet<K> headSet(@ParametricNullness K var1) {
         return (NavigableSet<K>)this.headSet((boolean)var1, false);
      }

      @Override
      public NavigableSet<K> headSet(@ParametricNullness K var1, boolean var2) {
         return this.this$0.new NavigableKeySet(this.this$0, this.sortedMap().headMap(var1, var2));
      }

      @CheckForNull
      @Override
      public K higher(@ParametricNullness K var1) {
         return (K)this.sortedMap().higherKey(var1);
      }

      @CheckForNull
      @Override
      public K lower(@ParametricNullness K var1) {
         return (K)this.sortedMap().lowerKey(var1);
      }

      @CheckForNull
      @Override
      public K pollFirst() {
         return Iterators.pollNext(this.iterator());
      }

      @CheckForNull
      @Override
      public K pollLast() {
         return Iterators.pollNext(this.descendingIterator());
      }

      NavigableMap<K, Collection<V>> sortedMap() {
         return (NavigableMap<K, Collection<V>>)super.sortedMap();
      }

      public NavigableSet<K> subSet(@ParametricNullness K var1, @ParametricNullness K var2) {
         return (NavigableSet<K>)this.subSet((boolean)var1, true, (boolean)var2, false);
      }

      @Override
      public NavigableSet<K> subSet(@ParametricNullness K var1, boolean var2, @ParametricNullness K var3, boolean var4) {
         return this.this$0.new NavigableKeySet(this.this$0, this.sortedMap().subMap(var1, var2, var3, var4));
      }

      public NavigableSet<K> tailSet(@ParametricNullness K var1) {
         return (NavigableSet<K>)this.tailSet((boolean)var1, true);
      }

      @Override
      public NavigableSet<K> tailSet(@ParametricNullness K var1, boolean var2) {
         return this.this$0.new NavigableKeySet(this.this$0, this.sortedMap().tailMap(var1, var2));
      }
   }

   private class RandomAccessWrappedList extends AbstractMapBasedMultimap<K, V>.WrappedList implements RandomAccess {
      RandomAccessWrappedList(
         @ParametricNullness K var1,
         List<V> var2,
         @CheckForNull AbstractMapBasedMultimap<K, V>.WrappedCollection var3,
         AbstractMapBasedMultimap.WrappedCollection var4
      ) {
         super(var1, (List<V>)var2, var3, var4);
      }
   }

   private class SortedAsMap extends AbstractMapBasedMultimap<K, V>.AsMap implements SortedMap<K, Collection<V>> {
      @CheckForNull
      SortedSet<K> sortedKeySet;
      final AbstractMapBasedMultimap this$0;

      SortedAsMap(SortedMap<K, Collection<V>> var1, SortedMap var2) {
         super(var1, var2);
         this.this$0 = var1;
      }

      @CheckForNull
      @Override
      public Comparator<? super K> comparator() {
         return this.sortedMap().comparator();
      }

      SortedSet<K> createKeySet() {
         return this.this$0.new SortedKeySet(this.this$0, this.sortedMap());
      }

      @ParametricNullness
      @Override
      public K firstKey() {
         return (K)this.sortedMap().firstKey();
      }

      @Override
      public SortedMap<K, Collection<V>> headMap(@ParametricNullness K var1) {
         return this.this$0.new SortedAsMap(this.this$0, this.sortedMap().headMap(var1));
      }

      public SortedSet<K> keySet() {
         SortedSet var2 = this.sortedKeySet;
         SortedSet var1 = var2;
         if (var2 == null) {
            var1 = this.createKeySet();
            this.sortedKeySet = var1;
         }

         return var1;
      }

      @ParametricNullness
      @Override
      public K lastKey() {
         return (K)this.sortedMap().lastKey();
      }

      SortedMap<K, Collection<V>> sortedMap() {
         return (SortedMap<K, Collection<V>>)this.submap;
      }

      @Override
      public SortedMap<K, Collection<V>> subMap(@ParametricNullness K var1, @ParametricNullness K var2) {
         return this.this$0.new SortedAsMap(this.this$0, this.sortedMap().subMap(var1, var2));
      }

      @Override
      public SortedMap<K, Collection<V>> tailMap(@ParametricNullness K var1) {
         return this.this$0.new SortedAsMap(this.this$0, this.sortedMap().tailMap(var1));
      }
   }

   private class SortedKeySet extends AbstractMapBasedMultimap<K, V>.KeySet implements SortedSet<K> {
      final AbstractMapBasedMultimap this$0;

      SortedKeySet(SortedMap<K, Collection<V>> var1, SortedMap var2) {
         super(var1, var2);
         this.this$0 = var1;
      }

      @CheckForNull
      @Override
      public Comparator<? super K> comparator() {
         return this.sortedMap().comparator();
      }

      @ParametricNullness
      @Override
      public K first() {
         return (K)this.sortedMap().firstKey();
      }

      @Override
      public SortedSet<K> headSet(@ParametricNullness K var1) {
         return this.this$0.new SortedKeySet(this.this$0, this.sortedMap().headMap(var1));
      }

      @ParametricNullness
      @Override
      public K last() {
         return (K)this.sortedMap().lastKey();
      }

      SortedMap<K, Collection<V>> sortedMap() {
         return (SortedMap<K, Collection<V>>)super.map();
      }

      @Override
      public SortedSet<K> subSet(@ParametricNullness K var1, @ParametricNullness K var2) {
         return this.this$0.new SortedKeySet(this.this$0, this.sortedMap().subMap(var1, var2));
      }

      @Override
      public SortedSet<K> tailSet(@ParametricNullness K var1) {
         return this.this$0.new SortedKeySet(this.this$0, this.sortedMap().tailMap(var1));
      }
   }

   class WrappedCollection extends AbstractCollection<V> {
      @CheckForNull
      final AbstractMapBasedMultimap<K, V>.WrappedCollection ancestor;
      @CheckForNull
      final Collection<V> ancestorDelegate;
      Collection<V> delegate;
      @ParametricNullness
      final K key;
      final AbstractMapBasedMultimap this$0;

      WrappedCollection(
         @ParametricNullness K var1,
         Collection<V> var2,
         @CheckForNull AbstractMapBasedMultimap<K, V>.WrappedCollection var3,
         AbstractMapBasedMultimap.WrappedCollection var4
      ) {
         this.this$0 = var1;
         this.key = (K)var2;
         this.delegate = var3;
         this.ancestor = var4;
         Collection var5;
         if (var4 == null) {
            var5 = null;
         } else {
            var5 = var4.getDelegate();
         }

         this.ancestorDelegate = var5;
      }

      @Override
      public boolean add(@ParametricNullness V var1) {
         this.refreshIfEmpty();
         boolean var2 = this.delegate.isEmpty();
         boolean var3 = this.delegate.add((V)var1);
         if (var3) {
            this.this$0.totalSize++;
            if (var2) {
               this.addToMap();
            }
         }

         return var3;
      }

      @Override
      public boolean addAll(Collection<? extends V> var1) {
         if (var1.isEmpty()) {
            return false;
         } else {
            int var2 = this.size();
            boolean var4 = this.delegate.addAll(var1);
            if (var4) {
               int var3 = this.delegate.size();
               AbstractMapBasedMultimap.access$212(this.this$0, var3 - var2);
               if (var2 == 0) {
                  this.addToMap();
               }
            }

            return var4;
         }
      }

      void addToMap() {
         AbstractMapBasedMultimap.WrappedCollection var1 = this.ancestor;
         if (var1 != null) {
            var1.addToMap();
         } else {
            this.this$0.map.put(this.key, this.delegate);
         }
      }

      @Override
      public void clear() {
         int var1 = this.size();
         if (var1 != 0) {
            this.delegate.clear();
            AbstractMapBasedMultimap.access$220(this.this$0, var1);
            this.removeIfEmpty();
         }
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         this.refreshIfEmpty();
         return this.delegate.contains(var1);
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         this.refreshIfEmpty();
         return this.delegate.containsAll(var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 == this) {
            return true;
         } else {
            this.refreshIfEmpty();
            return this.delegate.equals(var1);
         }
      }

      @CheckForNull
      AbstractMapBasedMultimap<K, V>.WrappedCollection getAncestor() {
         return this.ancestor;
      }

      Collection<V> getDelegate() {
         return this.delegate;
      }

      @ParametricNullness
      K getKey() {
         return this.key;
      }

      @Override
      public int hashCode() {
         this.refreshIfEmpty();
         return this.delegate.hashCode();
      }

      @Override
      public Iterator<V> iterator() {
         this.refreshIfEmpty();
         return new AbstractMapBasedMultimap.WrappedCollection.WrappedIterator(this);
      }

      void refreshIfEmpty() {
         AbstractMapBasedMultimap.WrappedCollection var1 = this.ancestor;
         if (var1 != null) {
            var1.refreshIfEmpty();
            if (this.ancestor.getDelegate() != this.ancestorDelegate) {
               throw new ConcurrentModificationException();
            }
         } else if (this.delegate.isEmpty()) {
            Collection var2 = this.this$0.map.get(this.key);
            if (var2 != null) {
               this.delegate = var2;
            }
         }
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         this.refreshIfEmpty();
         boolean var2 = this.delegate.remove(var1);
         if (var2) {
            this.this$0.totalSize--;
            this.removeIfEmpty();
         }

         return var2;
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         if (var1.isEmpty()) {
            return false;
         } else {
            int var2 = this.size();
            boolean var4 = this.delegate.removeAll(var1);
            if (var4) {
               int var3 = this.delegate.size();
               AbstractMapBasedMultimap.access$212(this.this$0, var3 - var2);
               this.removeIfEmpty();
            }

            return var4;
         }
      }

      void removeIfEmpty() {
         AbstractMapBasedMultimap.WrappedCollection var1 = this.ancestor;
         if (var1 != null) {
            var1.removeIfEmpty();
         } else if (this.delegate.isEmpty()) {
            this.this$0.map.remove(this.key);
         }
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         Preconditions.checkNotNull(var1);
         int var2 = this.size();
         boolean var4 = this.delegate.retainAll(var1);
         if (var4) {
            int var3 = this.delegate.size();
            AbstractMapBasedMultimap.access$212(this.this$0, var3 - var2);
            this.removeIfEmpty();
         }

         return var4;
      }

      @Override
      public int size() {
         this.refreshIfEmpty();
         return this.delegate.size();
      }

      @Override
      public String toString() {
         this.refreshIfEmpty();
         return this.delegate.toString();
      }

      class WrappedIterator implements Iterator<V> {
         final Iterator<V> delegateIterator;
         final Collection<V> originalDelegate;
         final AbstractMapBasedMultimap.WrappedCollection this$1;

         WrappedIterator(AbstractMapBasedMultimap.WrappedCollection var1) {
            this.this$1 = var1;
            this.originalDelegate = var1.delegate;
            this.delegateIterator = AbstractMapBasedMultimap.iteratorOrListIterator(var1.delegate);
         }

         WrappedIterator(Iterator<V> var1, Iterator var2) {
            this.this$1 = var1;
            this.originalDelegate = var1.delegate;
            this.delegateIterator = var2;
         }

         Iterator<V> getDelegateIterator() {
            this.validateIterator();
            return this.delegateIterator;
         }

         @Override
         public boolean hasNext() {
            this.validateIterator();
            return this.delegateIterator.hasNext();
         }

         @ParametricNullness
         @Override
         public V next() {
            this.validateIterator();
            return this.delegateIterator.next();
         }

         @Override
         public void remove() {
            this.delegateIterator.remove();
            this.this$1.this$0.totalSize--;
            this.this$1.removeIfEmpty();
         }

         void validateIterator() {
            this.this$1.refreshIfEmpty();
            if (this.this$1.delegate != this.originalDelegate) {
               throw new ConcurrentModificationException();
            }
         }
      }
   }

   class WrappedList extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements List<V> {
      final AbstractMapBasedMultimap this$0;

      WrappedList(
         @ParametricNullness K var1,
         List<V> var2,
         @CheckForNull AbstractMapBasedMultimap<K, V>.WrappedCollection var3,
         AbstractMapBasedMultimap.WrappedCollection var4
      ) {
         super(var1, (Collection<V>)var2, var3, var4);
         this.this$0 = var1;
      }

      @Override
      public void add(int var1, @ParametricNullness V var2) {
         this.refreshIfEmpty();
         boolean var3 = this.getDelegate().isEmpty();
         this.getListDelegate().add(var1, var2);
         this.this$0.totalSize++;
         if (var3) {
            this.addToMap();
         }
      }

      @Override
      public boolean addAll(int var1, Collection<? extends V> var2) {
         if (var2.isEmpty()) {
            return false;
         } else {
            int var3 = this.size();
            boolean var4 = this.getListDelegate().addAll(var1, var2);
            if (var4) {
               var1 = this.getDelegate().size();
               AbstractMapBasedMultimap.access$212(this.this$0, var1 - var3);
               if (var3 == 0) {
                  this.addToMap();
               }
            }

            return var4;
         }
      }

      @ParametricNullness
      @Override
      public V get(int var1) {
         this.refreshIfEmpty();
         return (V)this.getListDelegate().get(var1);
      }

      List<V> getListDelegate() {
         return (List<V>)this.getDelegate();
      }

      @Override
      public int indexOf(@CheckForNull Object var1) {
         this.refreshIfEmpty();
         return this.getListDelegate().indexOf(var1);
      }

      @Override
      public int lastIndexOf(@CheckForNull Object var1) {
         this.refreshIfEmpty();
         return this.getListDelegate().lastIndexOf(var1);
      }

      @Override
      public ListIterator<V> listIterator() {
         this.refreshIfEmpty();
         return new AbstractMapBasedMultimap.WrappedList.WrappedListIterator(this);
      }

      @Override
      public ListIterator<V> listIterator(int var1) {
         this.refreshIfEmpty();
         return new AbstractMapBasedMultimap.WrappedList.WrappedListIterator(this, var1);
      }

      @ParametricNullness
      @Override
      public V remove(int var1) {
         this.refreshIfEmpty();
         Object var2 = this.getListDelegate().remove(var1);
         this.this$0.totalSize--;
         this.removeIfEmpty();
         return (V)var2;
      }

      @ParametricNullness
      @Override
      public V set(int var1, @ParametricNullness V var2) {
         this.refreshIfEmpty();
         return (V)this.getListDelegate().set(var1, var2);
      }

      @Override
      public List<V> subList(int var1, int var2) {
         this.refreshIfEmpty();
         AbstractMapBasedMultimap var4 = this.this$0;
         Object var5 = this.getKey();
         List var6 = this.getListDelegate().subList(var1, var2);
         Object var3;
         if (this.getAncestor() == null) {
            var3 = this;
         } else {
            var3 = this.getAncestor();
         }

         return var4.wrapList(var5, var6, (AbstractMapBasedMultimap<K, V>.WrappedCollection)var3);
      }

      private class WrappedListIterator extends AbstractMapBasedMultimap<K, V>.WrappedCollection.WrappedIterator implements ListIterator<V> {
         final AbstractMapBasedMultimap.WrappedList this$1;

         WrappedListIterator(AbstractMapBasedMultimap.WrappedList var1) {
            super(var1);
            this.this$1 = var1;
         }

         public WrappedListIterator(AbstractMapBasedMultimap.WrappedList var1, int var2) {
            super(var1, var1.getListDelegate().listIterator(var2));
            this.this$1 = var1;
         }

         private ListIterator<V> getDelegateListIterator() {
            return (ListIterator<V>)this.getDelegateIterator();
         }

         @Override
         public void add(@ParametricNullness V var1) {
            boolean var2 = this.this$1.isEmpty();
            this.getDelegateListIterator().add(var1);
            this.this$1.this$0.totalSize++;
            if (var2) {
               this.this$1.addToMap();
            }
         }

         @Override
         public boolean hasPrevious() {
            return this.getDelegateListIterator().hasPrevious();
         }

         @Override
         public int nextIndex() {
            return this.getDelegateListIterator().nextIndex();
         }

         @ParametricNullness
         @Override
         public V previous() {
            return (V)this.getDelegateListIterator().previous();
         }

         @Override
         public int previousIndex() {
            return this.getDelegateListIterator().previousIndex();
         }

         @Override
         public void set(@ParametricNullness V var1) {
            this.getDelegateListIterator().set(var1);
         }
      }
   }

   class WrappedNavigableSet extends AbstractMapBasedMultimap<K, V>.WrappedSortedSet implements NavigableSet<V> {
      final AbstractMapBasedMultimap this$0;

      WrappedNavigableSet(
         @ParametricNullness K var1,
         NavigableSet<V> var2,
         @CheckForNull AbstractMapBasedMultimap<K, V>.WrappedCollection var3,
         AbstractMapBasedMultimap.WrappedCollection var4
      ) {
         super(var1, (SortedSet<V>)var2, var3, var4);
         this.this$0 = var1;
      }

      private NavigableSet<V> wrap(NavigableSet<V> var1) {
         AbstractMapBasedMultimap var4 = this.this$0;
         Object var3 = this.key;
         Object var2;
         if (this.getAncestor() == null) {
            var2 = this;
         } else {
            var2 = this.getAncestor();
         }

         return var4.new WrappedNavigableSet(var4, (NavigableSet<V>)var3, var1, (AbstractMapBasedMultimap.WrappedCollection)var2);
      }

      @CheckForNull
      @Override
      public V ceiling(@ParametricNullness V var1) {
         return (V)this.getSortedSetDelegate().ceiling(var1);
      }

      @Override
      public Iterator<V> descendingIterator() {
         return new AbstractMapBasedMultimap.WrappedCollection.WrappedIterator(this, this.getSortedSetDelegate().descendingIterator());
      }

      @Override
      public NavigableSet<V> descendingSet() {
         return this.wrap(this.getSortedSetDelegate().descendingSet());
      }

      @CheckForNull
      @Override
      public V floor(@ParametricNullness V var1) {
         return (V)this.getSortedSetDelegate().floor(var1);
      }

      NavigableSet<V> getSortedSetDelegate() {
         return (NavigableSet<V>)super.getSortedSetDelegate();
      }

      @Override
      public NavigableSet<V> headSet(@ParametricNullness V var1, boolean var2) {
         return this.wrap((NavigableSet<V>)this.getSortedSetDelegate().headSet(var1, var2));
      }

      @CheckForNull
      @Override
      public V higher(@ParametricNullness V var1) {
         return (V)this.getSortedSetDelegate().higher(var1);
      }

      @CheckForNull
      @Override
      public V lower(@ParametricNullness V var1) {
         return (V)this.getSortedSetDelegate().lower(var1);
      }

      @CheckForNull
      @Override
      public V pollFirst() {
         return Iterators.pollNext(this.iterator());
      }

      @CheckForNull
      @Override
      public V pollLast() {
         return Iterators.pollNext(this.descendingIterator());
      }

      @Override
      public NavigableSet<V> subSet(@ParametricNullness V var1, boolean var2, @ParametricNullness V var3, boolean var4) {
         return this.wrap((NavigableSet<V>)this.getSortedSetDelegate().subSet(var1, var2, var3, var4));
      }

      @Override
      public NavigableSet<V> tailSet(@ParametricNullness V var1, boolean var2) {
         return this.wrap((NavigableSet<V>)this.getSortedSetDelegate().tailSet(var1, var2));
      }
   }

   class WrappedSet extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements Set<V> {
      final AbstractMapBasedMultimap this$0;

      WrappedSet(@ParametricNullness K var1, Set<V> var2, Set var3) {
         super(var1, (Collection<V>)var2, var3, null);
         this.this$0 = var1;
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         if (var1.isEmpty()) {
            return false;
         } else {
            int var2 = this.size();
            boolean var4 = Sets.removeAllImpl((Set<?>)this.delegate, var1);
            if (var4) {
               int var3 = this.delegate.size();
               AbstractMapBasedMultimap.access$212(this.this$0, var3 - var2);
               this.removeIfEmpty();
            }

            return var4;
         }
      }
   }

   class WrappedSortedSet extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements SortedSet<V> {
      final AbstractMapBasedMultimap this$0;

      WrappedSortedSet(
         @ParametricNullness K var1,
         SortedSet<V> var2,
         @CheckForNull AbstractMapBasedMultimap<K, V>.WrappedCollection var3,
         AbstractMapBasedMultimap.WrappedCollection var4
      ) {
         super(var1, (Collection<V>)var2, var3, var4);
         this.this$0 = var1;
      }

      @CheckForNull
      @Override
      public Comparator<? super V> comparator() {
         return this.getSortedSetDelegate().comparator();
      }

      @ParametricNullness
      @Override
      public V first() {
         this.refreshIfEmpty();
         return (V)this.getSortedSetDelegate().first();
      }

      SortedSet<V> getSortedSetDelegate() {
         return (SortedSet<V>)this.getDelegate();
      }

      @Override
      public SortedSet<V> headSet(@ParametricNullness V var1) {
         this.refreshIfEmpty();
         AbstractMapBasedMultimap var2 = this.this$0;
         Object var3 = this.getKey();
         SortedSet var4 = this.getSortedSetDelegate().headSet(var1);
         if (this.getAncestor() == null) {
            var1 = this;
         } else {
            var1 = this.getAncestor();
         }

         return var2.new WrappedSortedSet(var2, (SortedSet<V>)var3, var4, (AbstractMapBasedMultimap.WrappedCollection)var1);
      }

      @ParametricNullness
      @Override
      public V last() {
         this.refreshIfEmpty();
         return (V)this.getSortedSetDelegate().last();
      }

      @Override
      public SortedSet<V> subSet(@ParametricNullness V var1, @ParametricNullness V var2) {
         this.refreshIfEmpty();
         AbstractMapBasedMultimap var3 = this.this$0;
         Object var4 = this.getKey();
         var2 = this.getSortedSetDelegate().subSet(var1, var2);
         if (this.getAncestor() == null) {
            var1 = this;
         } else {
            var1 = this.getAncestor();
         }

         return var3.new WrappedSortedSet(var3, (SortedSet<V>)var4, var2, (AbstractMapBasedMultimap.WrappedCollection)var1);
      }

      @Override
      public SortedSet<V> tailSet(@ParametricNullness V var1) {
         this.refreshIfEmpty();
         AbstractMapBasedMultimap var3 = this.this$0;
         Object var2 = this.getKey();
         SortedSet var4 = this.getSortedSetDelegate().tailSet(var1);
         if (this.getAncestor() == null) {
            var1 = this;
         } else {
            var1 = this.getAncestor();
         }

         return var3.new WrappedSortedSet(var3, (SortedSet<V>)var2, var4, (AbstractMapBasedMultimap.WrappedCollection)var1);
      }
   }
}
