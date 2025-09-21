package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.DoNotMock;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@DoNotMock("Use ImmutableMap.of or another implementation")
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
   static final Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Entry[0];
   @LazyInit
   @CheckForNull
   private transient ImmutableSet<Entry<K, V>> entrySet;
   @LazyInit
   @CheckForNull
   private transient ImmutableSet<K> keySet;
   @LazyInit
   @CheckForNull
   private transient ImmutableSetMultimap<K, V> multimapView;
   @LazyInit
   @CheckForNull
   private transient ImmutableCollection<V> values;

   ImmutableMap() {
   }

   public static <K, V> ImmutableMap.Builder<K, V> builder() {
      return new ImmutableMap.Builder<>();
   }

   public static <K, V> ImmutableMap.Builder<K, V> builderWithExpectedSize(int var0) {
      CollectPreconditions.checkNonnegative(var0, "expectedSize");
      return new ImmutableMap.Builder<>(var0);
   }

   static void checkNoConflict(boolean var0, String var1, Entry<?, ?> var2, Entry<?, ?> var3) {
      if (!var0) {
         throw conflictException(var1, var2, var3);
      }
   }

   static IllegalArgumentException conflictException(String var0, Object var1, Object var2) {
      var1 = String.valueOf(var1);
      var2 = String.valueOf(var2);
      StringBuilder var3 = new StringBuilder(String.valueOf(var0).length() + 34 + String.valueOf(var1).length() + String.valueOf(var2).length());
      var3.append("Multiple entries with same ");
      var3.append(var0);
      var3.append(": ");
      var3.append(var1);
      var3.append(" and ");
      var3.append(var2);
      return new IllegalArgumentException(var3.toString());
   }

   public static <K, V> ImmutableMap<K, V> copyOf(Iterable<? extends Entry<? extends K, ? extends V>> var0) {
      int var1;
      if (var0 instanceof Collection) {
         var1 = ((Collection)var0).size();
      } else {
         var1 = 4;
      }

      ImmutableMap.Builder var2 = new ImmutableMap.Builder(var1);
      var2.putAll(var0);
      return var2.build();
   }

   public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> var0) {
      if (var0 instanceof ImmutableMap && !(var0 instanceof SortedMap)) {
         ImmutableMap var1 = (ImmutableMap)var0;
         if (!var1.isPartialView()) {
            return var1;
         }
      }

      return copyOf(var0.entrySet());
   }

   static <K, V> Entry<K, V> entryOf(K var0, V var1) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      return new SimpleImmutableEntry<>((K)var0, (V)var1);
   }

   public static <K, V> ImmutableMap<K, V> of() {
      return (ImmutableMap<K, V>)RegularImmutableMap.EMPTY;
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      return RegularImmutableMap.create(1, new Object[]{var0, var1});
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1, K var2, V var3) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      return RegularImmutableMap.create(2, new Object[]{var0, var1, var2, var3});
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      return RegularImmutableMap.create(3, new Object[]{var0, var1, var2, var3, var4, var5});
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      return RegularImmutableMap.create(4, new Object[]{var0, var1, var2, var3, var4, var5, var6, var7});
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      return RegularImmutableMap.create(5, new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9});
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      return RegularImmutableMap.create(6, new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11});
   }

   public static <K, V> ImmutableMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13
   ) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      CollectPreconditions.checkEntryNotNull(var12, var13);
      return RegularImmutableMap.create(7, new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13});
   }

   public static <K, V> ImmutableMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13, K var14, V var15
   ) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      CollectPreconditions.checkEntryNotNull(var12, var13);
      CollectPreconditions.checkEntryNotNull(var14, var15);
      return RegularImmutableMap.create(8, new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15});
   }

   public static <K, V> ImmutableMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13, K var14, V var15, K var16, V var17
   ) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      CollectPreconditions.checkEntryNotNull(var12, var13);
      CollectPreconditions.checkEntryNotNull(var14, var15);
      CollectPreconditions.checkEntryNotNull(var16, var17);
      return RegularImmutableMap.create(
         9, new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17}
      );
   }

   public static <K, V> ImmutableMap<K, V> of(
      K var0,
      V var1,
      K var2,
      V var3,
      K var4,
      V var5,
      K var6,
      V var7,
      K var8,
      V var9,
      K var10,
      V var11,
      K var12,
      V var13,
      K var14,
      V var15,
      K var16,
      V var17,
      K var18,
      V var19
   ) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      CollectPreconditions.checkEntryNotNull(var12, var13);
      CollectPreconditions.checkEntryNotNull(var14, var15);
      CollectPreconditions.checkEntryNotNull(var16, var17);
      CollectPreconditions.checkEntryNotNull(var18, var19);
      return RegularImmutableMap.create(
         10, new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19}
      );
   }

   @SafeVarargs
   public static <K, V> ImmutableMap<K, V> ofEntries(Entry<? extends K, ? extends V>... var0) {
      return copyOf(Arrays.asList(var0));
   }

   public ImmutableSetMultimap<K, V> asMultimap() {
      if (this.isEmpty()) {
         return ImmutableSetMultimap.of();
      } else {
         ImmutableSetMultimap var2 = this.multimapView;
         ImmutableSetMultimap var1 = var2;
         if (var2 == null) {
            var1 = new ImmutableSetMultimap<>(new ImmutableMap.MapViewOfValuesAsSingletonSets(this), this.size(), null);
            this.multimapView = var1;
         }

         return var1;
      }
   }

   @Deprecated
   @Override
   public final void clear() {
      throw new UnsupportedOperationException();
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
   public boolean containsValue(@CheckForNull Object var1) {
      return this.values().contains(var1);
   }

   abstract ImmutableSet<Entry<K, V>> createEntrySet();

   abstract ImmutableSet<K> createKeySet();

   abstract ImmutableCollection<V> createValues();

   public ImmutableSet<Entry<K, V>> entrySet() {
      ImmutableSet var2 = this.entrySet;
      ImmutableSet var1 = var2;
      if (var2 == null) {
         var1 = this.createEntrySet();
         this.entrySet = var1;
      }

      return var1;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      return Maps.equalsImpl(this, var1);
   }

   @CheckForNull
   @Override
   public abstract V get(@CheckForNull Object var1);

   @CheckForNull
   @Override
   public final V getOrDefault(@CheckForNull Object var1, @CheckForNull V var2) {
      var1 = this.get(var1);
      return (V)(var1 != null ? var1 : var2);
   }

   @Override
   public int hashCode() {
      return Sets.hashCodeImpl(this.entrySet());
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

   boolean isHashCodeFast() {
      return false;
   }

   abstract boolean isPartialView();

   UnmodifiableIterator<K> keyIterator() {
      return new UnmodifiableIterator<K>(this, this.entrySet().iterator()) {
         final UnmodifiableIterator val$entryIterator;

         {
            this.val$entryIterator = var2;
         }

         @Override
         public boolean hasNext() {
            return this.val$entryIterator.hasNext();
         }

         @Override
         public K next() {
            return (K)((Entry)this.val$entryIterator.next()).getKey();
         }
      };
   }

   public ImmutableSet<K> keySet() {
      ImmutableSet var2 = this.keySet;
      ImmutableSet var1 = var2;
      if (var2 == null) {
         var1 = this.createKeySet();
         this.keySet = var1;
      }

      return var1;
   }

   @Deprecated
   @CheckForNull
   @Override
   public final V put(K var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void putAll(Map<? extends K, ? extends V> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CheckForNull
   @Override
   public final V remove(@CheckForNull Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public String toString() {
      return Maps.toStringImpl(this);
   }

   public ImmutableCollection<V> values() {
      ImmutableCollection var2 = this.values;
      ImmutableCollection var1 = var2;
      if (var2 == null) {
         var1 = this.createValues();
         this.values = var1;
      }

      return var1;
   }

   Object writeReplace() {
      return new ImmutableMap.SerializedForm<>(this);
   }

   @DoNotMock
   public static class Builder<K, V> {
      Object[] alternatingKeysAndValues;
      boolean entriesUsed;
      int size;
      @CheckForNull
      Comparator<? super V> valueComparator;

      public Builder() {
         this(4);
      }

      Builder(int var1) {
         this.alternatingKeysAndValues = new Object[var1 * 2];
         this.size = 0;
         this.entriesUsed = false;
      }

      private void ensureCapacity(int var1) {
         var1 *= 2;
         Object[] var2 = this.alternatingKeysAndValues;
         if (var1 > var2.length) {
            this.alternatingKeysAndValues = Arrays.copyOf(var2, ImmutableCollection.Builder.expandedCapacity(var2.length, var1));
            this.entriesUsed = false;
         }
      }

      public ImmutableMap<K, V> build() {
         return this.buildOrThrow();
      }

      public ImmutableMap<K, V> buildOrThrow() {
         this.sortEntries();
         this.entriesUsed = true;
         return RegularImmutableMap.create(this.size, this.alternatingKeysAndValues);
      }

      ImmutableMap.Builder<K, V> combine(ImmutableMap.Builder<K, V> var1) {
         Preconditions.checkNotNull(var1);
         this.ensureCapacity(this.size + var1.size);
         System.arraycopy(var1.alternatingKeysAndValues, 0, this.alternatingKeysAndValues, this.size * 2, var1.size * 2);
         this.size = this.size + var1.size;
         return this;
      }

      public ImmutableMap.Builder<K, V> orderEntriesByValue(Comparator<? super V> var1) {
         boolean var2;
         if (this.valueComparator == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2, "valueComparator was already set");
         this.valueComparator = Preconditions.checkNotNull(var1, "valueComparator");
         return this;
      }

      public ImmutableMap.Builder<K, V> put(K var1, V var2) {
         this.ensureCapacity(this.size + 1);
         CollectPreconditions.checkEntryNotNull(var1, var2);
         Object[] var4 = this.alternatingKeysAndValues;
         int var3 = this.size;
         var4[var3 * 2] = var1;
         var4[var3 * 2 + 1] = var2;
         this.size = var3 + 1;
         return this;
      }

      public ImmutableMap.Builder<K, V> put(Entry<? extends K, ? extends V> var1) {
         return this.put((K)var1.getKey(), (V)var1.getValue());
      }

      public ImmutableMap.Builder<K, V> putAll(Iterable<? extends Entry<? extends K, ? extends V>> var1) {
         if (var1 instanceof Collection) {
            this.ensureCapacity(this.size + ((Collection)var1).size());
         }

         Iterator var2 = var1.iterator();

         while (var2.hasNext()) {
            this.put((Entry<? extends K, ? extends V>)var2.next());
         }

         return this;
      }

      public ImmutableMap.Builder<K, V> putAll(Map<? extends K, ? extends V> var1) {
         return this.putAll(var1.entrySet());
      }

      void sortEntries() {
         if (this.valueComparator != null) {
            if (this.entriesUsed) {
               this.alternatingKeysAndValues = Arrays.copyOf(this.alternatingKeysAndValues, this.size * 2);
            }

            Entry[] var4 = new Entry[this.size];
            int var2 = 0;
            int var1 = 0;

            while (true) {
               int var3 = this.size;
               if (var1 >= var3) {
                  Arrays.sort(var4, 0, var3, Ordering.from(this.valueComparator).onResultOf(Maps.valueFunction()));

                  for (int var7 = var2; var7 < this.size; var7++) {
                     Object[] var11 = this.alternatingKeysAndValues;
                     var2 = var7 * 2;
                     var11[var2] = var4[var7].getKey();
                     this.alternatingKeysAndValues[var2 + 1] = var4[var7].getValue();
                  }
                  break;
               }

               Object[] var5 = this.alternatingKeysAndValues;
               var3 = var1 * 2;
               var5 = (Object[])var5[var3];
               Objects.requireNonNull(var5);
               Object var6 = this.alternatingKeysAndValues[var3 + 1];
               Objects.requireNonNull(var6);
               var4[var1] = new SimpleImmutableEntry<>(var5, var6);
               var1++;
            }
         }
      }
   }

   abstract static class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
      @Override
      ImmutableSet<Entry<K, V>> createEntrySet() {
         return new ImmutableMap$IteratorBasedImmutableMap$1EntrySetImpl(this);
      }

      @Override
      ImmutableSet<K> createKeySet() {
         return new ImmutableMapKeySet<>(this);
      }

      @Override
      ImmutableCollection<V> createValues() {
         return new ImmutableMapValues<>(this);
      }

      abstract UnmodifiableIterator<Entry<K, V>> entryIterator();
   }

   private final class MapViewOfValuesAsSingletonSets extends ImmutableMap.IteratorBasedImmutableMap<K, ImmutableSet<V>> {
      final ImmutableMap this$0;

      private MapViewOfValuesAsSingletonSets(ImmutableMap var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return this.this$0.containsKey(var1);
      }

      @Override
      ImmutableSet<K> createKeySet() {
         return this.this$0.keySet();
      }

      @Override
      UnmodifiableIterator<Entry<K, ImmutableSet<V>>> entryIterator() {
         return new UnmodifiableIterator<Entry<K, ImmutableSet<V>>>(this, this.this$0.entrySet().iterator()) {
            final Iterator val$backingIterator;

            {
               this.val$backingIterator = var2;
            }

            @Override
            public boolean hasNext() {
               return this.val$backingIterator.hasNext();
            }

            public Entry<K, ImmutableSet<V>> next() {
               return new AbstractMapEntry<K, ImmutableSet<V>>(this, (Entry)this.val$backingIterator.next()) {
                  final Entry val$backingEntry;

                  {
                     this.val$backingEntry = var2;
                  }

                  @Override
                  public K getKey() {
                     return (K)this.val$backingEntry.getKey();
                  }

                  public ImmutableSet<V> getValue() {
                     return ImmutableSet.of((V)this.val$backingEntry.getValue());
                  }
               };
            }
         };
      }

      @CheckForNull
      public ImmutableSet<V> get(@CheckForNull Object var1) {
         var1 = this.this$0.get(var1);
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = ImmutableSet.of(var1);
         }

         return var1;
      }

      @Override
      public int hashCode() {
         return this.this$0.hashCode();
      }

      @Override
      boolean isHashCodeFast() {
         return this.this$0.isHashCodeFast();
      }

      @Override
      boolean isPartialView() {
         return this.this$0.isPartialView();
      }

      @Override
      public int size() {
         return this.this$0.size();
      }
   }

   static class SerializedForm<K, V> implements Serializable {
      private static final boolean USE_LEGACY_SERIALIZATION = true;
      private static final long serialVersionUID = 0L;
      private final Object keys;
      private final Object values;

      SerializedForm(ImmutableMap<K, V> var1) {
         Object[] var3 = new Object[var1.size()];
         Object[] var4 = new Object[var1.size()];
         UnmodifiableIterator var6 = var1.entrySet().iterator();

         for (int var2 = 0; var6.hasNext(); var2++) {
            Entry var5 = (Entry)var6.next();
            var3[var2] = var5.getKey();
            var4[var2] = var5.getValue();
         }

         this.keys = var3;
         this.values = var4;
      }

      final Object legacyReadResolve() {
         Object[] var2 = (Object[])this.keys;
         Object[] var4 = (Object[])this.values;
         ImmutableMap.Builder var3 = this.makeBuilder(var2.length);

         for (int var1 = 0; var1 < var2.length; var1++) {
            var3.put(var2[var1], var4[var1]);
         }

         return var3.build();
      }

      ImmutableMap.Builder<K, V> makeBuilder(int var1) {
         return new ImmutableMap.Builder<>(var1);
      }

      final Object readResolve() {
         ImmutableMap.Builder var1 = (ImmutableMap.Builder)this.keys;
         if (!(var1 instanceof ImmutableSet)) {
            return this.legacyReadResolve();
         } else {
            ImmutableSet var2 = (ImmutableSet)var1;
            ImmutableCollection var3 = (ImmutableCollection)this.values;
            var1 = this.makeBuilder(var2.size());
            UnmodifiableIterator var5 = var2.iterator();
            UnmodifiableIterator var6 = var3.iterator();

            while (var5.hasNext()) {
               var1.put(var5.next(), var6.next());
            }

            return var1.build();
         }
      }
   }
}
