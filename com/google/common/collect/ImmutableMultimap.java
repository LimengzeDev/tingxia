package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ImmutableMultimap<K, V> extends BaseImmutableMultimap<K, V> implements Serializable {
   private static final long serialVersionUID = 0L;
   final transient ImmutableMap<K, ? extends ImmutableCollection<V>> map;
   final transient int size;

   ImmutableMultimap(ImmutableMap<K, ? extends ImmutableCollection<V>> var1, int var2) {
      this.map = var1;
      this.size = var2;
   }

   public static <K, V> ImmutableMultimap.Builder<K, V> builder() {
      return new ImmutableMultimap.Builder<>();
   }

   public static <K, V> ImmutableMultimap<K, V> copyOf(Multimap<? extends K, ? extends V> var0) {
      if (var0 instanceof ImmutableMultimap) {
         ImmutableMultimap var1 = (ImmutableMultimap)var0;
         if (!var1.isPartialView()) {
            return var1;
         }
      }

      return ImmutableListMultimap.copyOf(var0);
   }

   public static <K, V> ImmutableMultimap<K, V> copyOf(Iterable<? extends Entry<? extends K, ? extends V>> var0) {
      return ImmutableListMultimap.copyOf(var0);
   }

   public static <K, V> ImmutableMultimap<K, V> of() {
      return ImmutableListMultimap.of();
   }

   public static <K, V> ImmutableMultimap<K, V> of(K var0, V var1) {
      return ImmutableListMultimap.of((K)var0, (V)var1);
   }

   public static <K, V> ImmutableMultimap<K, V> of(K var0, V var1, K var2, V var3) {
      return ImmutableListMultimap.of((K)var0, (V)var1, (K)var2, (V)var3);
   }

   public static <K, V> ImmutableMultimap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5) {
      return ImmutableListMultimap.of((K)var0, (V)var1, (K)var2, (V)var3, (K)var4, (V)var5);
   }

   public static <K, V> ImmutableMultimap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      return ImmutableListMultimap.of((K)var0, (V)var1, (K)var2, (V)var3, (K)var4, (V)var5, (K)var6, (V)var7);
   }

   public static <K, V> ImmutableMultimap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9) {
      return ImmutableListMultimap.of((K)var0, (V)var1, (K)var2, (V)var3, (K)var4, (V)var5, (K)var6, (V)var7, (K)var8, (V)var9);
   }

   public ImmutableMap<K, Collection<V>> asMap() {
      return (ImmutableMap<K, Collection<V>>)this.map;
   }

   @Deprecated
   @Override
   public final void clear() {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean containsKey(@CheckForNull Object var1) {
      return this.map.containsKey(var1);
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      boolean var2;
      if (var1 != null && super.containsValue(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   Map<K, Collection<V>> createAsMap() {
      throw new AssertionError("should never be called");
   }

   ImmutableCollection<Entry<K, V>> createEntries() {
      return new ImmutableMultimap.EntryCollection<>(this);
   }

   @Override
   Set<K> createKeySet() {
      throw new AssertionError("unreachable");
   }

   ImmutableMultiset<K> createKeys() {
      return new ImmutableMultimap.Keys(this);
   }

   ImmutableCollection<V> createValues() {
      return new ImmutableMultimap.Values<>(this);
   }

   public ImmutableCollection<Entry<K, V>> entries() {
      return (ImmutableCollection<Entry<K, V>>)super.entries();
   }

   UnmodifiableIterator<Entry<K, V>> entryIterator() {
      return new UnmodifiableIterator<Entry<K, V>>(this) {
         final Iterator<? extends Entry<K, ? extends ImmutableCollection<V>>> asMapItr;
         @CheckForNull
         K currentKey;
         final ImmutableMultimap this$0;
         Iterator<V> valueItr;

         {
            this.this$0 = var1;
            this.asMapItr = var1.map.entrySet().iterator();
            this.currentKey = null;
            this.valueItr = Iterators.emptyIterator();
         }

         @Override
         public boolean hasNext() {
            boolean var1;
            if (!this.valueItr.hasNext() && !this.asMapItr.hasNext()) {
               var1 = false;
            } else {
               var1 = true;
            }

            return var1;
         }

         public Entry<K, V> next() {
            if (!this.valueItr.hasNext()) {
               Entry var1 = this.asMapItr.next();
               this.currentKey = (K)var1.getKey();
               this.valueItr = ((ImmutableCollection)var1.getValue()).iterator();
            }

            Object var2 = this.currentKey;
            Objects.requireNonNull(var2);
            return Maps.immutableEntry((K)var2, this.valueItr.next());
         }
      };
   }

   public abstract ImmutableCollection<V> get(K var1);

   public abstract ImmutableMultimap<V, K> inverse();

   boolean isPartialView() {
      return this.map.isPartialView();
   }

   public ImmutableSet<K> keySet() {
      return this.map.keySet();
   }

   public ImmutableMultiset<K> keys() {
      return (ImmutableMultiset<K>)super.keys();
   }

   @Deprecated
   @Override
   public final boolean put(K var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean putAll(Multimap<? extends K, ? extends V> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean putAll(K var1, Iterable<? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean remove(@CheckForNull Object var1, @CheckForNull Object var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public ImmutableCollection<V> removeAll(@CheckForNull Object var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public ImmutableCollection<V> replaceValues(K var1, Iterable<? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public int size() {
      return this.size;
   }

   UnmodifiableIterator<V> valueIterator() {
      return new UnmodifiableIterator<V>(this) {
         final ImmutableMultimap this$0;
         Iterator<? extends ImmutableCollection<V>> valueCollectionItr;
         Iterator<V> valueItr;

         {
            this.this$0 = var1;
            this.valueCollectionItr = var1.map.values().iterator();
            this.valueItr = Iterators.emptyIterator();
         }

         @Override
         public boolean hasNext() {
            boolean var1;
            if (!this.valueItr.hasNext() && !this.valueCollectionItr.hasNext()) {
               var1 = false;
            } else {
               var1 = true;
            }

            return var1;
         }

         @Override
         public V next() {
            if (!this.valueItr.hasNext()) {
               this.valueItr = this.valueCollectionItr.next().iterator();
            }

            return this.valueItr.next();
         }
      };
   }

   public ImmutableCollection<V> values() {
      return (ImmutableCollection<V>)super.values();
   }

   @DoNotMock
   public static class Builder<K, V> {
      final Map<K, Collection<V>> builderMap = Platform.preservesInsertionOrderOnPutsMap();
      @CheckForNull
      Comparator<? super K> keyComparator;
      @CheckForNull
      Comparator<? super V> valueComparator;

      public ImmutableMultimap<K, V> build() {
         Set var2 = this.builderMap.entrySet();
         Comparator var3 = this.keyComparator;
         Object var1 = var2;
         if (var3 != null) {
            var1 = Ordering.from(var3).onKeys().immutableSortedCopy(var2);
         }

         return ImmutableListMultimap.fromMapEntries((Collection<? extends Entry<? extends K, ? extends Collection<? extends V>>>)var1, this.valueComparator);
      }

      ImmutableMultimap.Builder<K, V> combine(ImmutableMultimap.Builder<K, V> var1) {
         for (Entry var2 : var1.builderMap.entrySet()) {
            this.putAll((K)var2.getKey(), (Iterable<? extends V>)var2.getValue());
         }

         return this;
      }

      Collection<V> newMutableValueCollection() {
         return new ArrayList<>();
      }

      public ImmutableMultimap.Builder<K, V> orderKeysBy(Comparator<? super K> var1) {
         this.keyComparator = Preconditions.checkNotNull(var1);
         return this;
      }

      public ImmutableMultimap.Builder<K, V> orderValuesBy(Comparator<? super V> var1) {
         this.valueComparator = Preconditions.checkNotNull(var1);
         return this;
      }

      public ImmutableMultimap.Builder<K, V> put(K var1, V var2) {
         CollectPreconditions.checkEntryNotNull(var1, var2);
         Collection var4 = this.builderMap.get(var1);
         Collection var3 = var4;
         if (var4 == null) {
            Map var5 = this.builderMap;
            var3 = this.newMutableValueCollection();
            var5.put(var1, var3);
         }

         var3.add(var2);
         return this;
      }

      public ImmutableMultimap.Builder<K, V> put(Entry<? extends K, ? extends V> var1) {
         return this.put((K)var1.getKey(), (V)var1.getValue());
      }

      public ImmutableMultimap.Builder<K, V> putAll(Multimap<? extends K, ? extends V> var1) {
         for (Entry var3 : var1.asMap().entrySet()) {
            this.putAll((K)var3.getKey(), (Iterable<? extends V>)var3.getValue());
         }

         return this;
      }

      public ImmutableMultimap.Builder<K, V> putAll(Iterable<? extends Entry<? extends K, ? extends V>> var1) {
         Iterator var2 = var1.iterator();

         while (var2.hasNext()) {
            this.put((Entry<? extends K, ? extends V>)var2.next());
         }

         return this;
      }

      public ImmutableMultimap.Builder<K, V> putAll(K var1, Iterable<? extends V> var2) {
         if (var1 == null) {
            var1 = String.valueOf(Iterables.toString(var2));
            if (var1.length() != 0) {
               var1 = "null key in entry: null=".concat(var1);
            } else {
               var1 = new String("null key in entry: null=");
            }

            throw new NullPointerException(var1);
         } else {
            Collection var3 = this.builderMap.get(var1);
            if (var3 != null) {
               for (Object var8 : var2) {
                  CollectPreconditions.checkEntryNotNull(var1, var8);
                  var3.add(var8);
               }

               return this;
            } else {
               Iterator var9 = var2.iterator();
               if (!var9.hasNext()) {
                  return this;
               } else {
                  Collection var7 = this.newMutableValueCollection();

                  while (var9.hasNext()) {
                     Object var4 = var9.next();
                     CollectPreconditions.checkEntryNotNull(var1, var4);
                     var7.add(var4);
                  }

                  this.builderMap.put((K)var1, var7);
                  return this;
               }
            }
         }
      }

      public ImmutableMultimap.Builder<K, V> putAll(K var1, V... var2) {
         return this.putAll((K)var1, Arrays.asList((V[])var2));
      }
   }

   private static class EntryCollection<K, V> extends ImmutableCollection<Entry<K, V>> {
      private static final long serialVersionUID = 0L;
      final ImmutableMultimap<K, V> multimap;

      EntryCollection(ImmutableMultimap<K, V> var1) {
         this.multimap = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         if (var1 instanceof Entry) {
            var1 = var1;
            return this.multimap.containsEntry(var1.getKey(), var1.getValue());
         } else {
            return false;
         }
      }

      @Override
      boolean isPartialView() {
         return this.multimap.isPartialView();
      }

      @Override
      public UnmodifiableIterator<Entry<K, V>> iterator() {
         return this.multimap.entryIterator();
      }

      @Override
      public int size() {
         return this.multimap.size();
      }
   }

   static class FieldSettersHolder {
      static final Serialization.FieldSetter<ImmutableMultimap> MAP_FIELD_SETTER = Serialization.getFieldSetter(ImmutableMultimap.class, "map");
      static final Serialization.FieldSetter<ImmutableMultimap> SIZE_FIELD_SETTER = Serialization.getFieldSetter(ImmutableMultimap.class, "size");
   }

   class Keys extends ImmutableMultiset<K> {
      final ImmutableMultimap this$0;

      Keys(ImmutableMultimap var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.this$0.containsKey(var1);
      }

      @Override
      public int count(@CheckForNull Object var1) {
         var1 = this.this$0.map.get(var1);
         int var2;
         if (var1 == null) {
            var2 = 0;
         } else {
            var2 = var1.size();
         }

         return var2;
      }

      @Override
      public ImmutableSet<K> elementSet() {
         return this.this$0.keySet();
      }

      @Override
      Multiset.Entry<K> getEntry(int var1) {
         Map.Entry var2 = this.this$0.map.entrySet().asList().get(var1);
         return Multisets.immutableEntry((K)var2.getKey(), ((Collection)var2.getValue()).size());
      }

      @Override
      boolean isPartialView() {
         return true;
      }

      @Override
      public int size() {
         return this.this$0.size();
      }

      @Override
      Object writeReplace() {
         return new ImmutableMultimap.KeysSerializedForm(this.this$0);
      }
   }

   private static final class KeysSerializedForm implements Serializable {
      final ImmutableMultimap<?, ?> multimap;

      KeysSerializedForm(ImmutableMultimap<?, ?> var1) {
         this.multimap = var1;
      }

      Object readResolve() {
         return this.multimap.keys();
      }
   }

   private static final class Values<K, V> extends ImmutableCollection<V> {
      private static final long serialVersionUID = 0L;
      private final transient ImmutableMultimap<K, V> multimap;

      Values(ImmutableMultimap<K, V> var1) {
         this.multimap = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.multimap.containsValue(var1);
      }

      @Override
      int copyIntoArray(Object[] var1, int var2) {
         UnmodifiableIterator var3 = this.multimap.map.values().iterator();

         while (var3.hasNext()) {
            var2 = ((ImmutableCollection)var3.next()).copyIntoArray(var1, var2);
         }

         return var2;
      }

      @Override
      boolean isPartialView() {
         return true;
      }

      @Override
      public UnmodifiableIterator<V> iterator() {
         return this.multimap.valueIterator();
      }

      @Override
      public int size() {
         return this.multimap.size();
      }
   }
}
