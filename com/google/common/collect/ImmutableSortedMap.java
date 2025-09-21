package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.SortedMap;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class ImmutableSortedMap<K, V> extends ImmutableSortedMapFauxverideShim<K, V> implements NavigableMap<K, V> {
   private static final ImmutableSortedMap<Comparable, Object> NATURAL_EMPTY_MAP = new ImmutableSortedMap<>(
      ImmutableSortedSet.emptySet(Ordering.natural()), ImmutableList.of()
   );
   private static final Comparator<Comparable> NATURAL_ORDER = Ordering.natural();
   private static final long serialVersionUID = 0L;
   @CheckForNull
   private transient ImmutableSortedMap<K, V> descendingMap;
   private final transient RegularImmutableSortedSet<K> keySet;
   private final transient ImmutableList<V> valueList;

   ImmutableSortedMap(RegularImmutableSortedSet<K> var1, ImmutableList<V> var2) {
      this(var1, var2, null);
   }

   ImmutableSortedMap(RegularImmutableSortedSet<K> var1, ImmutableList<V> var2, @CheckForNull ImmutableSortedMap<K, V> var3) {
      this.keySet = var1;
      this.valueList = var2;
      this.descendingMap = var3;
   }

   public static <K, V> ImmutableSortedMap<K, V> copyOf(Iterable<? extends Entry<? extends K, ? extends V>> var0) {
      return copyOf(var0, NATURAL_ORDER);
   }

   public static <K, V> ImmutableSortedMap<K, V> copyOf(Iterable<? extends Entry<? extends K, ? extends V>> var0, Comparator<? super K> var1) {
      return fromEntries(Preconditions.checkNotNull(var1), false, var0);
   }

   public static <K, V> ImmutableSortedMap<K, V> copyOf(Map<? extends K, ? extends V> var0) {
      return copyOfInternal(var0, NATURAL_ORDER);
   }

   public static <K, V> ImmutableSortedMap<K, V> copyOf(Map<? extends K, ? extends V> var0, Comparator<? super K> var1) {
      return copyOfInternal(var0, Preconditions.checkNotNull(var1));
   }

   private static <K, V> ImmutableSortedMap<K, V> copyOfInternal(Map<? extends K, ? extends V> var0, Comparator<? super K> var1) {
      boolean var4 = var0 instanceof SortedMap;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         Comparator var5 = ((SortedMap)var0).comparator();
         if (var5 == null) {
            var2 = var3;
            if (var1 == NATURAL_ORDER) {
               var2 = true;
            }
         } else {
            var2 = var1.equals(var5);
         }
      }

      if (var2 && var0 instanceof ImmutableSortedMap) {
         ImmutableSortedMap var6 = (ImmutableSortedMap)var0;
         if (!var6.isPartialView()) {
            return var6;
         }
      }

      return fromEntries(var1, var2, var0.entrySet());
   }

   public static <K, V> ImmutableSortedMap<K, V> copyOfSorted(SortedMap<K, ? extends V> var0) {
      Comparator var2 = var0.comparator();
      Comparator var1 = var2;
      if (var2 == null) {
         var1 = NATURAL_ORDER;
      }

      if (var0 instanceof ImmutableSortedMap) {
         ImmutableSortedMap var3 = (ImmutableSortedMap)var0;
         if (!var3.isPartialView()) {
            return var3;
         }
      }

      return fromEntries(var1, true, var0.entrySet());
   }

   static <K, V> ImmutableSortedMap<K, V> emptyMap(Comparator<? super K> var0) {
      return Ordering.natural().equals(var0) ? of() : new ImmutableSortedMap<>(ImmutableSortedSet.emptySet(var0), ImmutableList.of());
   }

   private static <K, V> ImmutableSortedMap<K, V> fromEntries(
      Comparator<? super K> var0, boolean var1, Iterable<? extends Entry<? extends K, ? extends V>> var2
   ) {
      Entry[] var3 = Iterables.toArray(var2, EMPTY_ENTRY_ARRAY);
      return fromEntries(var0, var1, var3, var3.length);
   }

   private static <K, V> ImmutableSortedMap<K, V> fromEntries(Comparator<? super K> var0, boolean var1, Entry<K, V>[] var2, int var3) {
      if (var3 != 0) {
         int var4 = 0;
         if (var3 == 1) {
            Entry var13 = var2[0];
            Objects.requireNonNull(var13);
            Entry var14 = var13;
            return of(var0, (K)var14.getKey(), (V)var14.getValue());
         } else {
            Object[] var7 = new Object[var3];
            Object[] var8 = new Object[var3];
            if (var1) {
               while (var4 < var3) {
                  Entry var17 = var2[var4];
                  Objects.requireNonNull(var17);
                  Entry var22 = var17;
                  var17 = (Entry)var22.getKey();
                  Object var23 = var22.getValue();
                  CollectPreconditions.checkEntryNotNull(var17, var23);
                  var7[var4] = var17;
                  var8[var4] = var23;
                  var4++;
               }
            } else {
               Arrays.sort(var2, 0, var3, new Comparator<Entry<K, V>>(var0) {
                  final Comparator val$comparator;

                  {
                     this.val$comparator = var1;
                  }

                  public int compare(@CheckForNull Entry<K, V> var1, @CheckForNull Entry<K, V> var2) {
                     Objects.requireNonNull(var1);
                     Objects.requireNonNull(var2);
                     return this.val$comparator.compare(var1.getKey(), var2.getKey());
                  }
               });
               Entry var5 = var2[0];
               Objects.requireNonNull(var5);
               Entry var6 = var5;
               var5 = (Entry)var6.getKey();
               var7[0] = var5;
               var8[0] = var6.getValue();
               CollectPreconditions.checkEntryNotNull(var7[0], var8[0]);
               var4 = 1;

               while (var4 < var3) {
                  var6 = var2[var4 - 1];
                  Objects.requireNonNull(var6);
                  Entry var9 = var6;
                  var6 = var2[var4];
                  Objects.requireNonNull(var6);
                  Entry var10 = var6;
                  Object var21 = var10.getKey();
                  Object var11 = var10.getValue();
                  CollectPreconditions.checkEntryNotNull(var21, var11);
                  var7[var4] = var21;
                  var8[var4] = var11;
                  if (var0.compare(var5, (Entry)var21) != 0) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  checkNoConflict(var1, "key", var9, var10);
                  var4++;
                  var5 = (Entry)var21;
               }
            }

            return new ImmutableSortedMap<>(new RegularImmutableSortedSet<>(ImmutableList.asImmutableList(var7), var0), ImmutableList.asImmutableList(var8));
         }
      } else {
         return emptyMap(var0);
      }
   }

   private static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> fromEntries(Entry<K, V>... var0) {
      return fromEntries(Ordering.natural(), false, var0, var0.length);
   }

   private ImmutableSortedMap<K, V> getSubMap(int var1, int var2) {
      if (var1 == 0 && var2 == this.size()) {
         return this;
      } else {
         return var1 == var2 ? emptyMap(this.comparator()) : new ImmutableSortedMap<>(this.keySet.getSubSet(var1, var2), this.valueList.subList(var1, var2));
      }
   }

   public static <K extends Comparable<?>, V> ImmutableSortedMap.Builder<K, V> naturalOrder() {
      return new ImmutableSortedMap.Builder<>(Ordering.natural());
   }

   public static <K, V> ImmutableSortedMap<K, V> of() {
      return (ImmutableSortedMap<K, V>)NATURAL_EMPTY_MAP;
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(K var0, V var1) {
      return of(Ordering.natural(), (K)var0, (V)var1);
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(K var0, V var1, K var2, V var3) {
      return fromEntries(entryOf(var0, var1), entryOf(var2, var3));
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5) {
      return fromEntries(entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5));
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      return fromEntries(entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5), entryOf(var6, var7));
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9
   ) {
      return fromEntries(entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5), entryOf(var6, var7), entryOf(var8, var9));
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11
   ) {
      return fromEntries(entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5), entryOf(var6, var7), entryOf(var8, var9), entryOf(var10, var11));
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13
   ) {
      return fromEntries(
         entryOf(var0, var1), entryOf(var2, var3), entryOf(var4, var5), entryOf(var6, var7), entryOf(var8, var9), entryOf(var10, var11), entryOf(var12, var13)
      );
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13, K var14, V var15
   ) {
      return fromEntries(
         entryOf(var0, var1),
         entryOf(var2, var3),
         entryOf(var4, var5),
         entryOf(var6, var7),
         entryOf(var8, var9),
         entryOf(var10, var11),
         entryOf(var12, var13),
         entryOf(var14, var15)
      );
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13, K var14, V var15, K var16, V var17
   ) {
      return fromEntries(
         entryOf(var0, var1),
         entryOf(var2, var3),
         entryOf(var4, var5),
         entryOf(var6, var7),
         entryOf(var8, var9),
         entryOf(var10, var11),
         entryOf(var12, var13),
         entryOf(var14, var15),
         entryOf(var16, var17)
      );
   }

   public static <K extends Comparable<? super K>, V> ImmutableSortedMap<K, V> of(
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
      return fromEntries(
         entryOf(var0, var1),
         entryOf(var2, var3),
         entryOf(var4, var5),
         entryOf(var6, var7),
         entryOf(var8, var9),
         entryOf(var10, var11),
         entryOf(var12, var13),
         entryOf(var14, var15),
         entryOf(var16, var17),
         entryOf(var18, var19)
      );
   }

   private static <K, V> ImmutableSortedMap<K, V> of(Comparator<? super K> var0, K var1, V var2) {
      return new ImmutableSortedMap<>(new RegularImmutableSortedSet<>(ImmutableList.of((K)var1), Preconditions.checkNotNull(var0)), ImmutableList.of((V)var2));
   }

   public static <K, V> ImmutableSortedMap.Builder<K, V> orderedBy(Comparator<K> var0) {
      return new ImmutableSortedMap.Builder<>(var0);
   }

   public static <K extends Comparable<?>, V> ImmutableSortedMap.Builder<K, V> reverseOrder() {
      return new ImmutableSortedMap.Builder<>(Ordering.natural().reverse());
   }

   @CheckForNull
   @Override
   public Entry<K, V> ceilingEntry(K var1) {
      return this.tailMap((K)var1, true).firstEntry();
   }

   @CheckForNull
   @Override
   public K ceilingKey(K var1) {
      return Maps.keyOrNull(this.ceilingEntry((K)var1));
   }

   @Override
   public Comparator<? super K> comparator() {
      return this.keySet().comparator();
   }

   @Override
   ImmutableSet<Entry<K, V>> createEntrySet() {
      Object var1;
      if (this.isEmpty()) {
         var1 = ImmutableSet.of();
      } else {
         var1 = new ImmutableSortedMap$1EntrySet(this);
      }

      return (ImmutableSet<Entry<K, V>>)var1;
   }

   @Override
   ImmutableSet<K> createKeySet() {
      throw new AssertionError("should never be called");
   }

   @Override
   ImmutableCollection<V> createValues() {
      throw new AssertionError("should never be called");
   }

   public ImmutableSortedSet<K> descendingKeySet() {
      return this.keySet.descendingSet();
   }

   public ImmutableSortedMap<K, V> descendingMap() {
      ImmutableSortedMap var2 = this.descendingMap;
      ImmutableSortedMap var1 = var2;
      if (var2 == null) {
         if (this.isEmpty()) {
            return emptyMap(Ordering.from(this.comparator()).reverse());
         }

         var1 = new ImmutableSortedMap<>((RegularImmutableSortedSet<K>)this.keySet.descendingSet(), this.valueList.reverse(), this);
      }

      return var1;
   }

   @Override
   public ImmutableSet<Entry<K, V>> entrySet() {
      return super.entrySet();
   }

   @CheckForNull
   @Override
   public Entry<K, V> firstEntry() {
      Entry var1;
      if (this.isEmpty()) {
         var1 = null;
      } else {
         var1 = this.entrySet().asList().get(0);
      }

      return var1;
   }

   @Override
   public K firstKey() {
      return this.keySet().first();
   }

   @CheckForNull
   @Override
   public Entry<K, V> floorEntry(K var1) {
      return this.headMap((K)var1, true).lastEntry();
   }

   @CheckForNull
   @Override
   public K floorKey(K var1) {
      return Maps.keyOrNull(this.floorEntry((K)var1));
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1) {
      int var2 = this.keySet.indexOf(var1);
      if (var2 == -1) {
         var1 = null;
      } else {
         var1 = this.valueList.get(var2);
      }

      return (V)var1;
   }

   public ImmutableSortedMap<K, V> headMap(K var1) {
      return this.headMap((K)var1, false);
   }

   public ImmutableSortedMap<K, V> headMap(K var1, boolean var2) {
      return this.getSubMap(0, this.keySet.headIndex(Preconditions.checkNotNull((K)var1), var2));
   }

   @CheckForNull
   @Override
   public Entry<K, V> higherEntry(K var1) {
      return this.tailMap((K)var1, false).firstEntry();
   }

   @CheckForNull
   @Override
   public K higherKey(K var1) {
      return Maps.keyOrNull(this.higherEntry((K)var1));
   }

   @Override
   boolean isPartialView() {
      boolean var1;
      if (!this.keySet.isPartialView() && !this.valueList.isPartialView()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public ImmutableSortedSet<K> keySet() {
      return this.keySet;
   }

   @CheckForNull
   @Override
   public Entry<K, V> lastEntry() {
      Entry var1;
      if (this.isEmpty()) {
         var1 = null;
      } else {
         var1 = this.entrySet().asList().get(this.size() - 1);
      }

      return var1;
   }

   @Override
   public K lastKey() {
      return this.keySet().last();
   }

   @CheckForNull
   @Override
   public Entry<K, V> lowerEntry(K var1) {
      return this.headMap((K)var1, false).lastEntry();
   }

   @CheckForNull
   @Override
   public K lowerKey(K var1) {
      return Maps.keyOrNull(this.lowerEntry((K)var1));
   }

   public ImmutableSortedSet<K> navigableKeySet() {
      return this.keySet;
   }

   @Deprecated
   @CheckForNull
   @Override
   public final Entry<K, V> pollFirstEntry() {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CheckForNull
   @Override
   public final Entry<K, V> pollLastEntry() {
      throw new UnsupportedOperationException();
   }

   @Override
   public int size() {
      return this.valueList.size();
   }

   public ImmutableSortedMap<K, V> subMap(K var1, K var2) {
      return this.subMap((K)var1, true, (K)var2, false);
   }

   public ImmutableSortedMap<K, V> subMap(K var1, boolean var2, K var3, boolean var4) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var3);
      boolean var5;
      if (this.comparator().compare((K)var1, (K)var3) <= 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5, "expected fromKey <= toKey but %s > %s", var1, var3);
      return this.headMap((K)var3, var4).tailMap((K)var1, var2);
   }

   public ImmutableSortedMap<K, V> tailMap(K var1) {
      return this.tailMap((K)var1, true);
   }

   public ImmutableSortedMap<K, V> tailMap(K var1, boolean var2) {
      return this.getSubMap(this.keySet.tailIndex(Preconditions.checkNotNull((K)var1), var2), this.size());
   }

   @Override
   public ImmutableCollection<V> values() {
      return this.valueList;
   }

   @Override
   Object writeReplace() {
      return new ImmutableSortedMap.SerializedForm<>(this);
   }

   public static class Builder<K, V> extends ImmutableMap.Builder<K, V> {
      private final Comparator<? super K> comparator;
      private transient Object[] keys;
      private transient Object[] values;

      public Builder(Comparator<? super K> var1) {
         this(var1, 4);
      }

      private Builder(Comparator<? super K> var1, int var2) {
         this.comparator = Preconditions.checkNotNull(var1);
         this.keys = new Object[var2];
         this.values = new Object[var2];
      }

      private void ensureCapacity(int var1) {
         Object[] var2 = this.keys;
         if (var1 > var2.length) {
            var1 = ImmutableCollection.Builder.expandedCapacity(var2.length, var1);
            this.keys = Arrays.copyOf(this.keys, var1);
            this.values = Arrays.copyOf(this.values, var1);
         }
      }

      public ImmutableSortedMap<K, V> build() {
         return this.buildOrThrow();
      }

      public ImmutableSortedMap<K, V> buildOrThrow() {
         int var2 = this.size;
         if (var2 != 0) {
            int var1 = 0;
            if (var2 != 1) {
               Object[] var8 = Arrays.copyOf(this.keys, this.size);
               Arrays.sort(var8, this.comparator);

               Object[] var10;
               for (var10 = new Object[this.size]; var1 < this.size; var1++) {
                  if (var1 > 0) {
                     Comparator var12 = this.comparator;
                     var2 = var1 - 1;
                     if (var12.compare(var8[var2], var8[var1]) == 0) {
                        String var11 = String.valueOf(var8[var2]);
                        String var9 = String.valueOf(var8[var1]);
                        StringBuilder var15 = new StringBuilder(String.valueOf(var11).length() + 57 + String.valueOf(var9).length());
                        var15.append("keys required to be distinct but compared as equal: ");
                        var15.append(var11);
                        var15.append(" and ");
                        var15.append(var9);
                        throw new IllegalArgumentException(var15.toString());
                     }
                  }

                  Object var13 = this.keys[var1];
                  Objects.requireNonNull(var13);
                  var2 = Arrays.binarySearch(var8, var13, this.comparator);
                  var13 = this.values[var1];
                  Objects.requireNonNull(var13);
                  var10[var2] = var13;
               }

               return new ImmutableSortedMap<>(
                  new RegularImmutableSortedSet<>(ImmutableList.asImmutableList(var8), this.comparator), ImmutableList.asImmutableList(var10)
               );
            } else {
               Comparator var3 = this.comparator;
               Object var5 = this.keys[0];
               Objects.requireNonNull(var5);
               Object var4 = this.values[0];
               Objects.requireNonNull(var4);
               return ImmutableSortedMap.of(var3, (K)var5, (V)var4);
            }
         } else {
            return ImmutableSortedMap.emptyMap(this.comparator);
         }
      }

      ImmutableSortedMap.Builder<K, V> combine(ImmutableSortedMap.Builder<K, V> var1) {
         this.ensureCapacity(this.size + var1.size);
         System.arraycopy(var1.keys, 0, this.keys, this.size, var1.size);
         System.arraycopy(var1.values, 0, this.values, this.size, var1.size);
         this.size = this.size + var1.size;
         return this;
      }

      @Deprecated
      public final ImmutableSortedMap.Builder<K, V> orderEntriesByValue(Comparator<? super V> var1) {
         throw new UnsupportedOperationException("Not available on ImmutableSortedMap.Builder");
      }

      public ImmutableSortedMap.Builder<K, V> put(K var1, V var2) {
         this.ensureCapacity(this.size + 1);
         CollectPreconditions.checkEntryNotNull(var1, var2);
         this.keys[this.size] = var1;
         this.values[this.size] = var2;
         this.size++;
         return this;
      }

      public ImmutableSortedMap.Builder<K, V> put(Entry<? extends K, ? extends V> var1) {
         super.put(var1);
         return this;
      }

      public ImmutableSortedMap.Builder<K, V> putAll(Iterable<? extends Entry<? extends K, ? extends V>> var1) {
         super.putAll(var1);
         return this;
      }

      public ImmutableSortedMap.Builder<K, V> putAll(Map<? extends K, ? extends V> var1) {
         super.putAll(var1);
         return this;
      }
   }

   private static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
      private static final long serialVersionUID = 0L;
      private final Comparator<? super K> comparator;

      SerializedForm(ImmutableSortedMap<K, V> var1) {
         super(var1);
         this.comparator = var1.comparator();
      }

      ImmutableSortedMap.Builder<K, V> makeBuilder(int var1) {
         return new ImmutableSortedMap.Builder<>(this.comparator);
      }
   }
}
