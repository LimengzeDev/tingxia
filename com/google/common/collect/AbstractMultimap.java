package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractMultimap<K, V> implements Multimap<K, V> {
   @LazyInit
   @CheckForNull
   private transient Map<K, Collection<V>> asMap;
   @LazyInit
   @CheckForNull
   private transient Collection<Entry<K, V>> entries;
   @LazyInit
   @CheckForNull
   private transient Set<K> keySet;
   @LazyInit
   @CheckForNull
   private transient Multiset<K> keys;
   @LazyInit
   @CheckForNull
   private transient Collection<V> values;

   @Override
   public Map<K, Collection<V>> asMap() {
      Map var2 = this.asMap;
      Map var1 = var2;
      if (var2 == null) {
         var1 = this.createAsMap();
         this.asMap = var1;
      }

      return var1;
   }

   @Override
   public boolean containsEntry(@CheckForNull Object var1, @CheckForNull Object var2) {
      var1 = this.asMap().get(var1);
      boolean var3;
      if (var1 != null && var1.contains(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      Iterator var2 = this.asMap().values().iterator();

      while (var2.hasNext()) {
         if (((Collection)var2.next()).contains(var1)) {
            return true;
         }
      }

      return false;
   }

   abstract Map<K, Collection<V>> createAsMap();

   abstract Collection<Entry<K, V>> createEntries();

   abstract Set<K> createKeySet();

   abstract Multiset<K> createKeys();

   abstract Collection<V> createValues();

   @Override
   public Collection<Entry<K, V>> entries() {
      Collection var2 = this.entries;
      Collection var1 = var2;
      if (var2 == null) {
         var1 = this.createEntries();
         this.entries = var1;
      }

      return var1;
   }

   abstract Iterator<Entry<K, V>> entryIterator();

   @Override
   public boolean equals(@CheckForNull Object var1) {
      return Multimaps.equalsImpl(this, var1);
   }

   @Override
   public int hashCode() {
      return this.asMap().hashCode();
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Set<K> keySet() {
      Set var2 = this.keySet;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createKeySet();
         this.keySet = var1;
      }

      return var1;
   }

   @Override
   public Multiset<K> keys() {
      Multiset var2 = this.keys;
      Multiset var1 = var2;
      if (var2 == null) {
         var1 = this.createKeys();
         this.keys = var1;
      }

      return var1;
   }

   @Override
   public boolean put(@ParametricNullness K var1, @ParametricNullness V var2) {
      return this.get((K)var1).add((V)var2);
   }

   @Override
   public boolean putAll(Multimap<? extends K, ? extends V> var1) {
      Iterator var4 = var1.entries().iterator();
      boolean var2 = false;

      while (var4.hasNext()) {
         Entry var3 = (Entry)var4.next();
         var2 |= this.put((K)var3.getKey(), (V)var3.getValue());
      }

      return var2;
   }

   @Override
   public boolean putAll(@ParametricNullness K var1, Iterable<? extends V> var2) {
      Preconditions.checkNotNull(var2);
      boolean var5 = var2 instanceof Collection;
      boolean var4 = true;
      boolean var3 = true;
      if (var5) {
         Collection var7 = (Collection)var2;
         if (var7.isEmpty() || !this.get((K)var1).addAll(var7)) {
            var3 = false;
         }

         return var3;
      } else {
         Iterator var6 = var2.iterator();
         if (var6.hasNext() && Iterators.addAll(this.get((K)var1), var6)) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   @Override
   public boolean remove(@CheckForNull Object var1, @CheckForNull Object var2) {
      var1 = this.asMap().get(var1);
      boolean var3;
      if (var1 != null && var1.remove(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public Collection<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2) {
      Preconditions.checkNotNull(var2);
      Collection var3 = this.removeAll(var1);
      this.putAll((K)var1, var2);
      return var3;
   }

   @Override
   public String toString() {
      return this.asMap().toString();
   }

   Iterator<V> valueIterator() {
      return Maps.valueIterator(this.entries().iterator());
   }

   @Override
   public Collection<V> values() {
      Collection var2 = this.values;
      Collection var1 = var2;
      if (var2 == null) {
         var1 = this.createValues();
         this.values = var1;
      }

      return var1;
   }

   class Entries extends Multimaps.Entries<K, V> {
      final AbstractMultimap this$0;

      Entries(AbstractMultimap var1) {
         this.this$0 = var1;
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return this.this$0.entryIterator();
      }

      @Override
      Multimap<K, V> multimap() {
         return this.this$0;
      }
   }

   class EntrySet extends AbstractMultimap<K, V>.Entries implements Set<Entry<K, V>> {
      EntrySet(AbstractMultimap var1) {
         super(var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         return Sets.equalsImpl(this, var1);
      }

      @Override
      public int hashCode() {
         return Sets.hashCodeImpl(this);
      }
   }

   class Values extends AbstractCollection<V> {
      final AbstractMultimap this$0;

      Values(AbstractMultimap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.this$0.containsValue(var1);
      }

      @Override
      public Iterator<V> iterator() {
         return this.this$0.valueIterator();
      }

      @Override
      public int size() {
         return this.this$0.size();
      }
   }
}
