package com.google.common.collect;

import com.google.common.base.Converter;
import com.google.common.base.Equivalence;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Maps {
   private Maps() {
   }

   public static <A, B> Converter<A, B> asConverter(BiMap<A, B> var0) {
      return new Maps.BiMapConverter<>(var0);
   }

   static <K, V1, V2> Function<Entry<K, V1>, Entry<K, V2>> asEntryToEntryFunction(Maps.EntryTransformer<? super K, ? super V1, V2> var0) {
      Preconditions.checkNotNull(var0);
      return new Function<Entry<K, V1>, Entry<K, V2>>(var0) {
         final Maps.EntryTransformer val$transformer;

         {
            this.val$transformer = var1;
         }

         public Entry<K, V2> apply(Entry<K, V1> var1) {
            return Maps.transformEntry(this.val$transformer, var1);
         }
      };
   }

   static <K, V1, V2> Function<Entry<K, V1>, V2> asEntryToValueFunction(Maps.EntryTransformer<? super K, ? super V1, V2> var0) {
      Preconditions.checkNotNull(var0);
      return new Function<Entry<K, V1>, V2>(var0) {
         final Maps.EntryTransformer val$transformer;

         {
            this.val$transformer = var1;
         }

         @ParametricNullness
         public V2 apply(Entry<K, V1> var1) {
            return (V2)this.val$transformer.transformEntry(var1.getKey(), var1.getValue());
         }
      };
   }

   static <K, V1, V2> Maps.EntryTransformer<K, V1, V2> asEntryTransformer(Function<? super V1, V2> var0) {
      Preconditions.checkNotNull(var0);
      return new Maps.EntryTransformer<K, V1, V2>(var0) {
         final Function val$function;

         {
            this.val$function = var1;
         }

         @ParametricNullness
         @Override
         public V2 transformEntry(@ParametricNullness K var1, @ParametricNullness V1 var2) {
            return (V2)this.val$function.apply(var2);
         }
      };
   }

   public static <K, V> Map<K, V> asMap(Set<K> var0, Function<? super K, V> var1) {
      return new Maps.AsMapView<>(var0, var1);
   }

   public static <K, V> NavigableMap<K, V> asMap(NavigableSet<K> var0, Function<? super K, V> var1) {
      return new Maps.NavigableAsMapView<>(var0, var1);
   }

   public static <K, V> SortedMap<K, V> asMap(SortedSet<K> var0, Function<? super K, V> var1) {
      return new Maps.SortedAsMapView<>(var0, var1);
   }

   static <K, V> Iterator<Entry<K, V>> asMapEntryIterator(Set<K> var0, Function<? super K, V> var1) {
      return new TransformedIterator<K, Entry<K, V>>(var0.iterator(), var1) {
         final Function val$function;

         {
            this.val$function = var2;
         }

         Entry<K, V> transform(@ParametricNullness K var1) {
            return Maps.immutableEntry((K)var1, (V)this.val$function.apply(var1));
         }
      };
   }

   static <K, V1, V2> Function<V1, V2> asValueToValueFunction(Maps.EntryTransformer<? super K, V1, V2> var0, @ParametricNullness K var1) {
      Preconditions.checkNotNull(var0);
      return new Function<V1, V2>(var0, var1) {
         final Object val$key;
         final Maps.EntryTransformer val$transformer;

         {
            this.val$transformer = var1;
            this.val$key = var2;
         }

         @ParametricNullness
         @Override
         public V2 apply(@ParametricNullness V1 var1) {
            return (V2)this.val$transformer.transformEntry(this.val$key, var1);
         }
      };
   }

   static int capacity(int var0) {
      if (var0 < 3) {
         CollectPreconditions.checkNonnegative(var0, "expectedSize");
         return var0 + 1;
      } else {
         return var0 < 1073741824 ? (int)((float)var0 / 0.75F + 1.0F) : Integer.MAX_VALUE;
      }
   }

   static <K, V> boolean containsEntryImpl(Collection<Entry<K, V>> var0, @CheckForNull Object var1) {
      return !(var1 instanceof Entry) ? false : var0.contains(unmodifiableEntry((Entry<? extends K, ? extends V>)var1));
   }

   static boolean containsKeyImpl(Map<?, ?> var0, @CheckForNull Object var1) {
      return Iterators.contains(keyIterator(var0.entrySet().iterator()), var1);
   }

   static boolean containsValueImpl(Map<?, ?> var0, @CheckForNull Object var1) {
      return Iterators.contains(valueIterator(var0.entrySet().iterator()), var1);
   }

   public static <K, V> MapDifference<K, V> difference(Map<? extends K, ? extends V> var0, Map<? extends K, ? extends V> var1) {
      return (MapDifference<K, V>)(var0 instanceof SortedMap ? difference((SortedMap<K, ? extends V>)var0, var1) : difference(var0, var1, Equivalence.equals()));
   }

   public static <K, V> MapDifference<K, V> difference(Map<? extends K, ? extends V> var0, Map<? extends K, ? extends V> var1, Equivalence<? super V> var2) {
      Preconditions.checkNotNull(var2);
      LinkedHashMap var4 = newLinkedHashMap();
      LinkedHashMap var5 = new LinkedHashMap(var1);
      LinkedHashMap var3 = newLinkedHashMap();
      LinkedHashMap var6 = newLinkedHashMap();
      doDifference(var0, var1, var2, var4, var5, var3, var6);
      return new Maps.MapDifferenceImpl<>(var4, var5, var3, var6);
   }

   public static <K, V> SortedMapDifference<K, V> difference(SortedMap<K, ? extends V> var0, Map<? extends K, ? extends V> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Comparator var5 = orNaturalOrder(var0.comparator());
      TreeMap var3 = newTreeMap(var5);
      TreeMap var2 = newTreeMap(var5);
      var2.putAll(var1);
      TreeMap var4 = newTreeMap(var5);
      TreeMap var6 = newTreeMap(var5);
      doDifference(var0, var1, Equivalence.equals(), var3, var2, var4, var6);
      return new Maps.SortedMapDifferenceImpl<>(var3, var2, var4, var6);
   }

   private static <K, V> void doDifference(
      Map<? extends K, ? extends V> var0,
      Map<? extends K, ? extends V> var1,
      Equivalence<? super V> var2,
      Map<K, V> var3,
      Map<K, V> var4,
      Map<K, V> var5,
      Map<K, MapDifference.ValueDifference<V>> var6
   ) {
      for (Entry var8 : var0.entrySet()) {
         Object var10 = var8.getKey();
         Object var11 = var8.getValue();
         if (var1.containsKey(var10)) {
            Object var9 = NullnessCasts.uncheckedCastNullableTToT(var4.remove(var10));
            if (var2.equivalent(var11, var9)) {
               var5.put(var10, var11);
            } else {
               var6.put(var10, Maps.ValueDifferenceImpl.create(var11, var9));
            }
         } else {
            var3.put(var10, var11);
         }
      }
   }

   static boolean equalsImpl(Map<?, ?> var0, @CheckForNull Object var1) {
      if (var0 == var1) {
         return true;
      } else if (var1 instanceof Map) {
         var1 = var1;
         return var0.entrySet().equals(var1.entrySet());
      } else {
         return false;
      }
   }

   public static <K, V> BiMap<K, V> filterEntries(BiMap<K, V> var0, Predicate<? super Entry<K, V>> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      if (var0 instanceof Maps.FilteredEntryBiMap) {
         var0 = filterFiltered((Maps.FilteredEntryBiMap<K, V>)var0, var1);
      } else {
         var0 = new Maps.FilteredEntryBiMap(var0, var1);
      }

      return var0;
   }

   public static <K, V> Map<K, V> filterEntries(Map<K, V> var0, Predicate<? super Entry<K, V>> var1) {
      Preconditions.checkNotNull(var1);
      if (var0 instanceof Maps.AbstractFilteredMap) {
         var0 = filterFiltered((Maps.AbstractFilteredMap<K, V>)var0, var1);
      } else {
         var0 = new Maps.FilteredEntryMap(Preconditions.checkNotNull(var0), var1);
      }

      return var0;
   }

   public static <K, V> NavigableMap<K, V> filterEntries(NavigableMap<K, V> var0, Predicate<? super Entry<K, V>> var1) {
      Preconditions.checkNotNull(var1);
      if (var0 instanceof Maps.FilteredEntryNavigableMap) {
         var0 = filterFiltered((Maps.FilteredEntryNavigableMap<K, V>)var0, var1);
      } else {
         var0 = new Maps.FilteredEntryNavigableMap(Preconditions.checkNotNull(var0), var1);
      }

      return var0;
   }

   public static <K, V> SortedMap<K, V> filterEntries(SortedMap<K, V> var0, Predicate<? super Entry<K, V>> var1) {
      Preconditions.checkNotNull(var1);
      if (var0 instanceof Maps.FilteredEntrySortedMap) {
         var0 = filterFiltered((Maps.FilteredEntrySortedMap<K, V>)var0, var1);
      } else {
         var0 = new Maps.FilteredEntrySortedMap(Preconditions.checkNotNull(var0), var1);
      }

      return var0;
   }

   private static <K, V> BiMap<K, V> filterFiltered(Maps.FilteredEntryBiMap<K, V> var0, Predicate<? super Entry<K, V>> var1) {
      var1 = Predicates.and(var0.predicate, var1);
      return new Maps.FilteredEntryBiMap<>(var0.unfiltered(), var1);
   }

   private static <K, V> Map<K, V> filterFiltered(Maps.AbstractFilteredMap<K, V> var0, Predicate<? super Entry<K, V>> var1) {
      return new Maps.FilteredEntryMap<>(var0.unfiltered, Predicates.and(var0.predicate, var1));
   }

   private static <K, V> NavigableMap<K, V> filterFiltered(Maps.FilteredEntryNavigableMap<K, V> var0, Predicate<? super Entry<K, V>> var1) {
      var1 = Predicates.and(var0.entryPredicate, var1);
      return new Maps.FilteredEntryNavigableMap<>(var0.unfiltered, var1);
   }

   private static <K, V> SortedMap<K, V> filterFiltered(Maps.FilteredEntrySortedMap<K, V> var0, Predicate<? super Entry<K, V>> var1) {
      var1 = Predicates.and(var0.predicate, var1);
      return new Maps.FilteredEntrySortedMap<>(var0.sortedMap(), var1);
   }

   public static <K, V> BiMap<K, V> filterKeys(BiMap<K, V> var0, Predicate<? super K> var1) {
      Preconditions.checkNotNull(var1);
      return filterEntries(var0, keyPredicateOnEntries(var1));
   }

   public static <K, V> Map<K, V> filterKeys(Map<K, V> var0, Predicate<? super K> var1) {
      Preconditions.checkNotNull(var1);
      Predicate var2 = keyPredicateOnEntries(var1);
      if (var0 instanceof Maps.AbstractFilteredMap) {
         var0 = filterFiltered((Maps.AbstractFilteredMap<K, V>)var0, var2);
      } else {
         var0 = new Maps.FilteredKeyMap(Preconditions.checkNotNull(var0), var1, var2);
      }

      return var0;
   }

   public static <K, V> NavigableMap<K, V> filterKeys(NavigableMap<K, V> var0, Predicate<? super K> var1) {
      return filterEntries(var0, keyPredicateOnEntries(var1));
   }

   public static <K, V> SortedMap<K, V> filterKeys(SortedMap<K, V> var0, Predicate<? super K> var1) {
      return filterEntries(var0, keyPredicateOnEntries(var1));
   }

   public static <K, V> BiMap<K, V> filterValues(BiMap<K, V> var0, Predicate<? super V> var1) {
      return filterEntries(var0, valuePredicateOnEntries(var1));
   }

   public static <K, V> Map<K, V> filterValues(Map<K, V> var0, Predicate<? super V> var1) {
      return filterEntries(var0, valuePredicateOnEntries(var1));
   }

   public static <K, V> NavigableMap<K, V> filterValues(NavigableMap<K, V> var0, Predicate<? super V> var1) {
      return filterEntries(var0, valuePredicateOnEntries(var1));
   }

   public static <K, V> SortedMap<K, V> filterValues(SortedMap<K, V> var0, Predicate<? super V> var1) {
      return filterEntries(var0, valuePredicateOnEntries(var1));
   }

   public static ImmutableMap<String, String> fromProperties(Properties var0) {
      ImmutableMap.Builder var1 = ImmutableMap.builder();
      Enumeration var2 = var0.propertyNames();

      while (var2.hasMoreElements()) {
         Object var3 = var2.nextElement();
         Objects.requireNonNull(var3);
         String var4 = (String)var3;
         var3 = var0.getProperty(var4);
         Objects.requireNonNull(var3);
         var1.put(var4, (String)var3);
      }

      return var1.build();
   }

   public static <K, V> Entry<K, V> immutableEntry(@ParametricNullness K var0, @ParametricNullness V var1) {
      return new ImmutableEntry<>((K)var0, (V)var1);
   }

   public static <K extends Enum<K>, V> ImmutableMap<K, V> immutableEnumMap(Map<K, ? extends V> var0) {
      if (var0 instanceof ImmutableEnumMap) {
         return (ImmutableEnumMap)var0;
      } else {
         Iterator var4 = var0.entrySet().iterator();
         if (!var4.hasNext()) {
            return ImmutableMap.of();
         } else {
            Entry var1 = (Entry)var4.next();
            Enum var2 = (Enum)var1.getKey();
            Entry var3 = (Entry)var1.getValue();
            CollectPreconditions.checkEntryNotNull(var2, var3);
            EnumMap var5 = new EnumMap(var2.getDeclaringClass());
            var5.put((K)var2, var3);

            while (var4.hasNext()) {
               var3 = (Entry)var4.next();
               var2 = (Enum)var3.getKey();
               var3 = (Entry)var3.getValue();
               CollectPreconditions.checkEntryNotNull(var2, var3);
               var5.put((K)var2, var3);
            }

            return ImmutableEnumMap.asImmutable(var5);
         }
      }
   }

   static <E> ImmutableMap<E, Integer> indexMap(Collection<E> var0) {
      ImmutableMap.Builder var2 = new ImmutableMap.Builder(var0.size());
      Iterator var3 = var0.iterator();

      for (int var1 = 0; var3.hasNext(); var1++) {
         var2.put(var3.next(), var1);
      }

      return var2.build();
   }

   static <K> Function<Entry<K, ?>, K> keyFunction() {
      return Maps.EntryFunction.KEY;
   }

   static <K, V> Iterator<K> keyIterator(Iterator<Entry<K, V>> var0) {
      return new TransformedIterator<Entry<K, V>, K>(var0) {
         @ParametricNullness
         K transform(Entry<K, V> var1) {
            return (K)var1.getKey();
         }
      };
   }

   @CheckForNull
   static <K> K keyOrNull(@CheckForNull Entry<K, ?> var0) {
      Object var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = var0.getKey();
      }

      return (K)var1;
   }

   static <K> Predicate<Entry<K, ?>> keyPredicateOnEntries(Predicate<? super K> var0) {
      return Predicates.compose(var0, keyFunction());
   }

   public static <K, V> ConcurrentMap<K, V> newConcurrentMap() {
      return new ConcurrentHashMap<>();
   }

   public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Class<K> var0) {
      return new EnumMap<>(Preconditions.checkNotNull(var0));
   }

   public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Map<K, ? extends V> var0) {
      return new EnumMap<>(var0);
   }

   public static <K, V> HashMap<K, V> newHashMap() {
      return new HashMap<>();
   }

   public static <K, V> HashMap<K, V> newHashMap(Map<? extends K, ? extends V> var0) {
      return new HashMap<>(var0);
   }

   public static <K, V> HashMap<K, V> newHashMapWithExpectedSize(int var0) {
      return new HashMap<>(capacity(var0));
   }

   public static <K, V> IdentityHashMap<K, V> newIdentityHashMap() {
      return new IdentityHashMap<>();
   }

   public static <K, V> LinkedHashMap<K, V> newLinkedHashMap() {
      return new LinkedHashMap<>();
   }

   public static <K, V> LinkedHashMap<K, V> newLinkedHashMap(Map<? extends K, ? extends V> var0) {
      return new LinkedHashMap<>(var0);
   }

   public static <K, V> LinkedHashMap<K, V> newLinkedHashMapWithExpectedSize(int var0) {
      return new LinkedHashMap<>(capacity(var0));
   }

   public static <K extends Comparable, V> TreeMap<K, V> newTreeMap() {
      return new TreeMap<>();
   }

   public static <C, K extends C, V> TreeMap<K, V> newTreeMap(@CheckForNull Comparator<C> var0) {
      return new TreeMap<>(var0);
   }

   public static <K, V> TreeMap<K, V> newTreeMap(SortedMap<K, ? extends V> var0) {
      return new TreeMap<>(var0);
   }

   static <E> Comparator<? super E> orNaturalOrder(@CheckForNull Comparator<? super E> var0) {
      return (Comparator<? super E>)(var0 != null ? var0 : Ordering.natural());
   }

   static <K, V> void putAllImpl(Map<K, V> var0, Map<? extends K, ? extends V> var1) {
      for (Entry var2 : var1.entrySet()) {
         var0.put(var2.getKey(), var2.getValue());
      }
   }

   static <K, V> boolean removeEntryImpl(Collection<Entry<K, V>> var0, @CheckForNull Object var1) {
      return !(var1 instanceof Entry) ? false : var0.remove(unmodifiableEntry((Entry<? extends K, ? extends V>)var1));
   }

   private static <E> NavigableSet<E> removeOnlyNavigableSet(NavigableSet<E> var0) {
      return new ForwardingNavigableSet<E>(var0) {
         final NavigableSet val$set;

         {
            this.val$set = var1;
         }

         @Override
         public boolean add(@ParametricNullness E var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         protected NavigableSet<E> delegate() {
            return this.val$set;
         }

         @Override
         public NavigableSet<E> descendingSet() {
            return Maps.removeOnlyNavigableSet(super.descendingSet());
         }

         @Override
         public NavigableSet<E> headSet(@ParametricNullness E var1, boolean var2) {
            return Maps.removeOnlyNavigableSet((NavigableSet<E>)super.headSet(var1, var2));
         }

         @Override
         public SortedSet<E> headSet(@ParametricNullness E var1) {
            return Maps.removeOnlySortedSet((SortedSet<E>)super.headSet(var1));
         }

         @Override
         public NavigableSet<E> subSet(@ParametricNullness E var1, boolean var2, @ParametricNullness E var3, boolean var4) {
            return Maps.removeOnlyNavigableSet((NavigableSet<E>)super.subSet(var1, var2, var3, var4));
         }

         @Override
         public SortedSet<E> subSet(@ParametricNullness E var1, @ParametricNullness E var2) {
            return Maps.removeOnlySortedSet((SortedSet<E>)super.subSet(var1, var2));
         }

         @Override
         public NavigableSet<E> tailSet(@ParametricNullness E var1, boolean var2) {
            return Maps.removeOnlyNavigableSet((NavigableSet<E>)super.tailSet(var1, var2));
         }

         @Override
         public SortedSet<E> tailSet(@ParametricNullness E var1) {
            return Maps.removeOnlySortedSet((SortedSet<E>)super.tailSet(var1));
         }
      };
   }

   private static <E> Set<E> removeOnlySet(Set<E> var0) {
      return new ForwardingSet<E>(var0) {
         final Set val$set;

         {
            this.val$set = var1;
         }

         @Override
         public boolean add(@ParametricNullness E var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         protected Set<E> delegate() {
            return this.val$set;
         }
      };
   }

   private static <E> SortedSet<E> removeOnlySortedSet(SortedSet<E> var0) {
      return new ForwardingSortedSet<E>(var0) {
         final SortedSet val$set;

         {
            this.val$set = var1;
         }

         @Override
         public boolean add(@ParametricNullness E var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         protected SortedSet<E> delegate() {
            return this.val$set;
         }

         @Override
         public SortedSet<E> headSet(@ParametricNullness E var1) {
            return Maps.removeOnlySortedSet((SortedSet<E>)super.headSet(var1));
         }

         @Override
         public SortedSet<E> subSet(@ParametricNullness E var1, @ParametricNullness E var2) {
            return Maps.removeOnlySortedSet((SortedSet<E>)super.subSet(var1, var2));
         }

         @Override
         public SortedSet<E> tailSet(@ParametricNullness E var1) {
            return Maps.removeOnlySortedSet((SortedSet<E>)super.tailSet(var1));
         }
      };
   }

   static boolean safeContainsKey(Map<?, ?> var0, @CheckForNull Object var1) {
      Preconditions.checkNotNull(var0);

      try {
         return var0.containsKey(var1);
      } catch (NullPointerException | ClassCastException var3) {
         return false;
      }
   }

   @CheckForNull
   static <V> V safeGet(Map<?, V> var0, @CheckForNull Object var1) {
      Preconditions.checkNotNull(var0);

      try {
         return (V)var0.get(var1);
      } catch (NullPointerException | ClassCastException var2) {
         return null;
      }
   }

   @CheckForNull
   static <V> V safeRemove(Map<?, V> var0, @CheckForNull Object var1) {
      Preconditions.checkNotNull(var0);

      try {
         return (V)var0.remove(var1);
      } catch (NullPointerException | ClassCastException var2) {
         return null;
      }
   }

   public static <K extends Comparable<? super K>, V> NavigableMap<K, V> subMap(NavigableMap<K, V> var0, Range<K> var1) {
      Comparator var6 = var0.comparator();
      boolean var4 = true;
      boolean var5 = true;
      boolean var3 = true;
      if (var6 != null && var0.comparator() != Ordering.natural() && var1.hasLowerBound() && var1.hasUpperBound()) {
         boolean var2;
         if (var0.comparator().compare(var1.lowerEndpoint(), var1.upperEndpoint()) <= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "map is using a custom comparator which is inconsistent with the natural ordering.");
      }

      if (var1.hasLowerBound() && var1.hasUpperBound()) {
         Comparable var13 = var1.lowerEndpoint();
         boolean var10;
         if (var1.lowerBoundType() == BoundType.CLOSED) {
            var10 = true;
         } else {
            var10 = false;
         }

         Comparable var7 = var1.upperEndpoint();
         if (var1.upperBoundType() != BoundType.CLOSED) {
            var3 = false;
         }

         return (NavigableMap<K, V>)var0.subMap(var13, var10, var7, var3);
      } else if (var1.hasLowerBound()) {
         Comparable var12 = var1.lowerEndpoint();
         boolean var9;
         if (var1.lowerBoundType() == BoundType.CLOSED) {
            var9 = var4;
         } else {
            var9 = false;
         }

         return (NavigableMap<K, V>)var0.tailMap(var12, var9);
      } else if (var1.hasUpperBound()) {
         Comparable var11 = var1.upperEndpoint();
         boolean var8;
         if (var1.upperBoundType() == BoundType.CLOSED) {
            var8 = var5;
         } else {
            var8 = false;
         }

         return (NavigableMap<K, V>)var0.headMap(var11, var8);
      } else {
         return Preconditions.checkNotNull(var0);
      }
   }

   public static <K, V> BiMap<K, V> synchronizedBiMap(BiMap<K, V> var0) {
      return Synchronized.biMap(var0, null);
   }

   public static <K, V> NavigableMap<K, V> synchronizedNavigableMap(NavigableMap<K, V> var0) {
      return Synchronized.navigableMap(var0);
   }

   public static <K, V> ImmutableMap<K, V> toMap(Iterable<K> var0, Function<? super K, V> var1) {
      return toMap(var0.iterator(), var1);
   }

   public static <K, V> ImmutableMap<K, V> toMap(Iterator<K> var0, Function<? super K, V> var1) {
      Preconditions.checkNotNull(var1);
      LinkedHashMap var3 = newLinkedHashMap();

      while (var0.hasNext()) {
         Object var2 = var0.next();
         var3.put(var2, var1.apply(var2));
      }

      return ImmutableMap.copyOf(var3);
   }

   static String toStringImpl(Map<?, ?> var0) {
      StringBuilder var2 = Collections2.newStringBuilderForCollection(var0.size());
      var2.append('{');
      Iterator var3 = var0.entrySet().iterator();
      boolean var1 = true;

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         if (!var1) {
            var2.append(", ");
         }

         var1 = false;
         var2.append(var4.getKey());
         var2.append('=');
         var2.append(var4.getValue());
      }

      var2.append('}');
      return var2.toString();
   }

   public static <K, V1, V2> Map<K, V2> transformEntries(Map<K, V1> var0, Maps.EntryTransformer<? super K, ? super V1, V2> var1) {
      return new Maps.TransformedEntriesMap<>(var0, var1);
   }

   public static <K, V1, V2> NavigableMap<K, V2> transformEntries(NavigableMap<K, V1> var0, Maps.EntryTransformer<? super K, ? super V1, V2> var1) {
      return new Maps.TransformedEntriesNavigableMap<>(var0, var1);
   }

   public static <K, V1, V2> SortedMap<K, V2> transformEntries(SortedMap<K, V1> var0, Maps.EntryTransformer<? super K, ? super V1, V2> var1) {
      return new Maps.TransformedEntriesSortedMap<>(var0, var1);
   }

   static <V2, K, V1> Entry<K, V2> transformEntry(Maps.EntryTransformer<? super K, ? super V1, V2> var0, Entry<K, V1> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new AbstractMapEntry<K, V2>(var1, var0) {
         final Entry val$entry;
         final Maps.EntryTransformer val$transformer;

         {
            this.val$entry = var1;
            this.val$transformer = var2;
         }

         @ParametricNullness
         @Override
         public K getKey() {
            return (K)this.val$entry.getKey();
         }

         @ParametricNullness
         @Override
         public V2 getValue() {
            return (V2)this.val$transformer.transformEntry(this.val$entry.getKey(), this.val$entry.getValue());
         }
      };
   }

   public static <K, V1, V2> Map<K, V2> transformValues(Map<K, V1> var0, Function<? super V1, V2> var1) {
      return transformEntries(var0, asEntryTransformer(var1));
   }

   public static <K, V1, V2> NavigableMap<K, V2> transformValues(NavigableMap<K, V1> var0, Function<? super V1, V2> var1) {
      return transformEntries(var0, asEntryTransformer(var1));
   }

   public static <K, V1, V2> SortedMap<K, V2> transformValues(SortedMap<K, V1> var0, Function<? super V1, V2> var1) {
      return transformEntries(var0, asEntryTransformer(var1));
   }

   public static <K, V> ImmutableMap<K, V> uniqueIndex(Iterable<V> var0, Function<? super V, K> var1) {
      return uniqueIndex(var0.iterator(), var1);
   }

   public static <K, V> ImmutableMap<K, V> uniqueIndex(Iterator<V> var0, Function<? super V, K> var1) {
      Preconditions.checkNotNull(var1);
      ImmutableMap.Builder var3 = ImmutableMap.builder();

      while (var0.hasNext()) {
         Object var2 = var0.next();
         var3.put(var1.apply(var2), var2);
      }

      try {
         return var3.build();
      } catch (IllegalArgumentException var4) {
         throw new IllegalArgumentException(String.valueOf(var4.getMessage()).concat(". To index multiple values under a key, use Multimaps.index."));
      }
   }

   public static <K, V> BiMap<K, V> unmodifiableBiMap(BiMap<? extends K, ? extends V> var0) {
      return new Maps.UnmodifiableBiMap<>(var0, null);
   }

   static <K, V> Entry<K, V> unmodifiableEntry(Entry<? extends K, ? extends V> var0) {
      Preconditions.checkNotNull(var0);
      return new AbstractMapEntry<K, V>(var0) {
         final Entry val$entry;

         {
            this.val$entry = var1;
         }

         @ParametricNullness
         @Override
         public K getKey() {
            return (K)this.val$entry.getKey();
         }

         @ParametricNullness
         @Override
         public V getValue() {
            return (V)this.val$entry.getValue();
         }
      };
   }

   static <K, V> UnmodifiableIterator<Entry<K, V>> unmodifiableEntryIterator(Iterator<Entry<K, V>> var0) {
      return new UnmodifiableIterator<Entry<K, V>>(var0) {
         final Iterator val$entryIterator;

         {
            this.val$entryIterator = var1;
         }

         @Override
         public boolean hasNext() {
            return this.val$entryIterator.hasNext();
         }

         public Entry<K, V> next() {
            return Maps.unmodifiableEntry((Entry<? extends K, ? extends V>)this.val$entryIterator.next());
         }
      };
   }

   static <K, V> Set<Entry<K, V>> unmodifiableEntrySet(Set<Entry<K, V>> var0) {
      return new Maps.UnmodifiableEntrySet<>(Collections.unmodifiableSet(var0));
   }

   private static <K, V> Map<K, V> unmodifiableMap(Map<K, ? extends V> var0) {
      return (Map<K, V>)(var0 instanceof SortedMap ? Collections.unmodifiableSortedMap((SortedMap<K, ? extends V>)var0) : Collections.unmodifiableMap(var0));
   }

   public static <K, V> NavigableMap<K, V> unmodifiableNavigableMap(NavigableMap<K, ? extends V> var0) {
      Preconditions.checkNotNull(var0);
      return (NavigableMap<K, V>)(var0 instanceof Maps.UnmodifiableNavigableMap ? var0 : new Maps.UnmodifiableNavigableMap<>(var0));
   }

   @CheckForNull
   private static <K, V> Entry<K, V> unmodifiableOrNull(@CheckForNull Entry<K, ? extends V> var0) {
      if (var0 == null) {
         var0 = null;
      } else {
         var0 = unmodifiableEntry(var0);
      }

      return var0;
   }

   static <V> Function<Entry<?, V>, V> valueFunction() {
      return Maps.EntryFunction.VALUE;
   }

   static <K, V> Iterator<V> valueIterator(Iterator<Entry<K, V>> var0) {
      return new TransformedIterator<Entry<K, V>, V>(var0) {
         @ParametricNullness
         V transform(Entry<K, V> var1) {
            return (V)var1.getValue();
         }
      };
   }

   @CheckForNull
   static <V> V valueOrNull(@CheckForNull Entry<?, V> var0) {
      Object var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = var0.getValue();
      }

      return (V)var1;
   }

   static <V> Predicate<Entry<?, V>> valuePredicateOnEntries(Predicate<? super V> var0) {
      return Predicates.compose(var0, valueFunction());
   }

   private abstract static class AbstractFilteredMap<K, V> extends Maps.ViewCachingAbstractMap<K, V> {
      final Predicate<? super Entry<K, V>> predicate;
      final Map<K, V> unfiltered;

      AbstractFilteredMap(Map<K, V> var1, Predicate<? super Entry<K, V>> var2) {
         this.unfiltered = var1;
         this.predicate = var2;
      }

      boolean apply(@CheckForNull Object var1, @ParametricNullness V var2) {
         return this.predicate.apply(Maps.immutableEntry((K)var1, (V)var2));
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         boolean var2;
         if (this.unfiltered.containsKey(var1) && this.apply(var1, this.unfiltered.get(var1))) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      Collection<V> createValues() {
         return new Maps.FilteredMapValues<>(this, this.unfiltered, this.predicate);
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1) {
         Object var2 = this.unfiltered.get(var1);
         if (var2 != null && this.apply(var1, (V)var2)) {
            var1 = var2;
         } else {
            var1 = null;
         }

         return (V)var1;
      }

      @Override
      public boolean isEmpty() {
         return this.entrySet().isEmpty();
      }

      @CheckForNull
      @Override
      public V put(@ParametricNullness K var1, @ParametricNullness V var2) {
         Preconditions.checkArgument(this.apply(var1, (V)var2));
         return this.unfiltered.put((K)var1, (V)var2);
      }

      @Override
      public void putAll(Map<? extends K, ? extends V> var1) {
         for (Entry var2 : var1.entrySet()) {
            Preconditions.checkArgument(this.apply(var2.getKey(), (V)var2.getValue()));
         }

         this.unfiltered.putAll(var1);
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object var1) {
         if (this.containsKey(var1)) {
            var1 = this.unfiltered.remove(var1);
         } else {
            var1 = null;
         }

         return (V)var1;
      }
   }

   private static class AsMapView<K, V> extends Maps.ViewCachingAbstractMap<K, V> {
      final Function<? super K, V> function;
      private final Set<K> set;

      AsMapView(Set<K> var1, Function<? super K, V> var2) {
         this.set = Preconditions.checkNotNull(var1);
         this.function = Preconditions.checkNotNull(var2);
      }

      Set<K> backingSet() {
         return this.set;
      }

      @Override
      public void clear() {
         this.backingSet().clear();
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return this.backingSet().contains(var1);
      }

      @Override
      protected Set<Entry<K, V>> createEntrySet() {
         return new Maps$AsMapView$1EntrySetImpl(this);
      }

      @Override
      public Set<K> createKeySet() {
         return Maps.removeOnlySet(this.backingSet());
      }

      @Override
      Collection<V> createValues() {
         return Collections2.transform(this.set, this.function);
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1) {
         return Collections2.safeContains(this.backingSet(), var1) ? this.function.apply((K)var1) : null;
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object var1) {
         return this.backingSet().remove(var1) ? this.function.apply((K)var1) : null;
      }

      @Override
      public int size() {
         return this.backingSet().size();
      }
   }

   private static final class BiMapConverter<A, B> extends Converter<A, B> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final BiMap<A, B> bimap;

      BiMapConverter(BiMap<A, B> var1) {
         this.bimap = Preconditions.checkNotNull(var1);
      }

      private static <X, Y> Y convert(BiMap<X, Y> var0, X var1) {
         Object var3 = var0.get(var1);
         boolean var2;
         if (var3 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "No non-null mapping present for input: %s", var1);
         return (Y)var3;
      }

      @Override
      protected A doBackward(B var1) {
         return convert(this.bimap.inverse(), (B)var1);
      }

      @Override
      protected B doForward(A var1) {
         return convert(this.bimap, (A)var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Maps.BiMapConverter) {
            var1 = var1;
            return this.bimap.equals(var1.bimap);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.bimap.hashCode();
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.bimap);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 18);
         var2.append("Maps.asConverter(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }

   abstract static class DescendingMap<K, V> extends ForwardingMap<K, V> implements NavigableMap<K, V> {
      @CheckForNull
      private transient Comparator<? super K> comparator;
      @CheckForNull
      private transient Set<Entry<K, V>> entrySet;
      @CheckForNull
      private transient NavigableSet<K> navigableKeySet;

      private static <T> Ordering<T> reverse(Comparator<T> var0) {
         return Ordering.from(var0).reverse();
      }

      @CheckForNull
      @Override
      public Entry<K, V> ceilingEntry(@ParametricNullness K var1) {
         return this.forward().floorEntry((K)var1);
      }

      @CheckForNull
      @Override
      public K ceilingKey(@ParametricNullness K var1) {
         return this.forward().floorKey((K)var1);
      }

      @Override
      public Comparator<? super K> comparator() {
         Comparator var2 = this.comparator;
         Object var1 = var2;
         if (var2 == null) {
            var2 = this.forward().comparator();
            var1 = var2;
            if (var2 == null) {
               var1 = Ordering.natural();
            }

            var1 = reverse((Comparator)var1);
            this.comparator = (Comparator<? super K>)var1;
         }

         return (Comparator<? super K>)var1;
      }

      Set<Entry<K, V>> createEntrySet() {
         return new Maps$DescendingMap$1EntrySetImpl(this);
      }

      @Override
      protected final Map<K, V> delegate() {
         return this.forward();
      }

      @Override
      public NavigableSet<K> descendingKeySet() {
         return this.forward().navigableKeySet();
      }

      @Override
      public NavigableMap<K, V> descendingMap() {
         return this.forward();
      }

      abstract Iterator<Entry<K, V>> entryIterator();

      @Override
      public Set<Entry<K, V>> entrySet() {
         Set var2 = this.entrySet;
         Set var1 = var2;
         if (var2 == null) {
            var1 = this.createEntrySet();
            this.entrySet = var1;
         }

         return var1;
      }

      @CheckForNull
      @Override
      public Entry<K, V> firstEntry() {
         return this.forward().lastEntry();
      }

      @ParametricNullness
      @Override
      public K firstKey() {
         return this.forward().lastKey();
      }

      @CheckForNull
      @Override
      public Entry<K, V> floorEntry(@ParametricNullness K var1) {
         return this.forward().ceilingEntry((K)var1);
      }

      @CheckForNull
      @Override
      public K floorKey(@ParametricNullness K var1) {
         return this.forward().ceilingKey((K)var1);
      }

      abstract NavigableMap<K, V> forward();

      @Override
      public NavigableMap<K, V> headMap(@ParametricNullness K var1, boolean var2) {
         return this.forward().tailMap((K)var1, var2).descendingMap();
      }

      @Override
      public SortedMap<K, V> headMap(@ParametricNullness K var1) {
         return this.headMap((K)var1, false);
      }

      @CheckForNull
      @Override
      public Entry<K, V> higherEntry(@ParametricNullness K var1) {
         return this.forward().lowerEntry((K)var1);
      }

      @CheckForNull
      @Override
      public K higherKey(@ParametricNullness K var1) {
         return this.forward().lowerKey((K)var1);
      }

      @Override
      public Set<K> keySet() {
         return this.navigableKeySet();
      }

      @CheckForNull
      @Override
      public Entry<K, V> lastEntry() {
         return this.forward().firstEntry();
      }

      @ParametricNullness
      @Override
      public K lastKey() {
         return this.forward().firstKey();
      }

      @CheckForNull
      @Override
      public Entry<K, V> lowerEntry(@ParametricNullness K var1) {
         return this.forward().higherEntry((K)var1);
      }

      @CheckForNull
      @Override
      public K lowerKey(@ParametricNullness K var1) {
         return this.forward().higherKey((K)var1);
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         NavigableSet var2 = this.navigableKeySet;
         Object var1 = var2;
         if (var2 == null) {
            var1 = new Maps.NavigableKeySet<>(this);
            this.navigableKeySet = (NavigableSet<K>)var1;
         }

         return (NavigableSet<K>)var1;
      }

      @CheckForNull
      @Override
      public Entry<K, V> pollFirstEntry() {
         return this.forward().pollLastEntry();
      }

      @CheckForNull
      @Override
      public Entry<K, V> pollLastEntry() {
         return this.forward().pollFirstEntry();
      }

      @Override
      public NavigableMap<K, V> subMap(@ParametricNullness K var1, boolean var2, @ParametricNullness K var3, boolean var4) {
         return this.forward().subMap((K)var3, var4, (K)var1, var2).descendingMap();
      }

      @Override
      public SortedMap<K, V> subMap(@ParametricNullness K var1, @ParametricNullness K var2) {
         return this.subMap((K)var1, true, (K)var2, false);
      }

      @Override
      public NavigableMap<K, V> tailMap(@ParametricNullness K var1, boolean var2) {
         return this.forward().headMap((K)var1, var2).descendingMap();
      }

      @Override
      public SortedMap<K, V> tailMap(@ParametricNullness K var1) {
         return this.tailMap((K)var1, true);
      }

      @Override
      public String toString() {
         return this.standardToString();
      }

      @Override
      public Collection<V> values() {
         return new Maps.Values<>(this);
      }
   }

   private static enum EntryFunction implements Function<Entry<?, ?>, Object> {
      KEY {
         @CheckForNull
         public Object apply(Entry<?, ?> var1) {
            return var1.getKey();
         }
      },
      VALUE {
         @CheckForNull
         public Object apply(Entry<?, ?> var1) {
            return var1.getValue();
         }
      };
      private static final Maps.EntryFunction[] $VALUES = $values();

      private EntryFunction() {
      }
   }

   abstract static class EntrySet<K, V> extends Sets.ImprovedAbstractSet<Entry<K, V>> {
      @Override
      public void clear() {
         this.map().clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Entry;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            Object var5 = var1.getKey();
            Object var6 = Maps.safeGet(this.map(), var5);
            var2 = var3;
            if (com.google.common.base.Objects.equal(var6, var1.getValue())) {
               if (var6 == null && !this.map().containsKey(var5)) {
                  return var3;
               }

               var2 = true;
            }
         }

         return var2;
      }

      @Override
      public boolean isEmpty() {
         return this.map().isEmpty();
      }

      abstract Map<K, V> map();

      @Override
      public boolean remove(@CheckForNull Object var1) {
         if (this.contains(var1) && var1 instanceof Entry) {
            var1 = var1;
            return this.map().keySet().remove(var1.getKey());
         } else {
            return false;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         try {
            return super.removeAll(Preconditions.checkNotNull(var1));
         } catch (UnsupportedOperationException var4) {
            return Sets.removeAllImpl(this, var1.iterator());
         }
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         try {
            return super.retainAll(Preconditions.checkNotNull(var1));
         } catch (UnsupportedOperationException var5) {
            HashSet var3 = Sets.newHashSetWithExpectedSize(var1.size());

            for (Object var4 : var1) {
               if (this.contains(var4) && var4 instanceof Entry) {
                  var3.add(((Entry)var4).getKey());
               }
            }

            return this.map().keySet().retainAll(var3);
         }
      }

      @Override
      public int size() {
         return this.map().size();
      }
   }

   public interface EntryTransformer<K, V1, V2> {
      V2 transformEntry(@ParametricNullness K var1, @ParametricNullness V1 var2);
   }

   static final class FilteredEntryBiMap<K, V> extends Maps.FilteredEntryMap<K, V> implements BiMap<K, V> {
      private final BiMap<V, K> inverse;

      FilteredEntryBiMap(BiMap<K, V> var1, Predicate<? super Entry<K, V>> var2) {
         super(var1, var2);
         this.inverse = new Maps.FilteredEntryBiMap<>(var1.inverse(), inversePredicate(var2), this);
      }

      private FilteredEntryBiMap(BiMap<K, V> var1, Predicate<? super Entry<K, V>> var2, BiMap<V, K> var3) {
         super(var1, var2);
         this.inverse = var3;
      }

      private static <K, V> Predicate<Entry<V, K>> inversePredicate(Predicate<? super Entry<K, V>> var0) {
         return new Predicate<Entry<V, K>>(var0) {
            final Predicate val$forwardPredicate;

            {
               this.val$forwardPredicate = var1;
            }

            public boolean apply(Entry<V, K> var1) {
               return this.val$forwardPredicate.apply(Maps.immutableEntry(var1.getValue(), var1.getKey()));
            }
         };
      }

      @CheckForNull
      @Override
      public V forcePut(@ParametricNullness K var1, @ParametricNullness V var2) {
         Preconditions.checkArgument(this.apply(var1, (V)var2));
         return this.unfiltered().forcePut((K)var1, (V)var2);
      }

      @Override
      public BiMap<V, K> inverse() {
         return this.inverse;
      }

      BiMap<K, V> unfiltered() {
         return (BiMap<K, V>)this.unfiltered;
      }

      @Override
      public Set<V> values() {
         return this.inverse.keySet();
      }
   }

   static class FilteredEntryMap<K, V> extends Maps.AbstractFilteredMap<K, V> {
      final Set<Entry<K, V>> filteredEntrySet;

      FilteredEntryMap(Map<K, V> var1, Predicate<? super Entry<K, V>> var2) {
         super(var1, var2);
         this.filteredEntrySet = Sets.filter(var1.entrySet(), this.predicate);
      }

      static <K, V> boolean removeAllKeys(Map<K, V> var0, Predicate<? super Entry<K, V>> var1, Collection<?> var2) {
         Iterator var5 = var0.entrySet().iterator();
         boolean var3 = false;

         while (var5.hasNext()) {
            Entry var4 = (Entry)var5.next();
            if (var1.apply(var4) && var2.contains(var4.getKey())) {
               var5.remove();
               var3 = true;
            }
         }

         return var3;
      }

      static <K, V> boolean retainAllKeys(Map<K, V> var0, Predicate<? super Entry<K, V>> var1, Collection<?> var2) {
         Iterator var4 = var0.entrySet().iterator();
         boolean var3 = false;

         while (var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            if (var1.apply(var5) && !var2.contains(var5.getKey())) {
               var4.remove();
               var3 = true;
            }
         }

         return var3;
      }

      @Override
      protected Set<Entry<K, V>> createEntrySet() {
         return new Maps.FilteredEntryMap.EntrySet(this);
      }

      @Override
      Set<K> createKeySet() {
         return new Maps.FilteredEntryMap.KeySet(this);
      }

      private class EntrySet extends ForwardingSet<Entry<K, V>> {
         final Maps.FilteredEntryMap this$0;

         private EntrySet(Maps.FilteredEntryMap var1) {
            this.this$0 = var1;
         }

         @Override
         protected Set<Entry<K, V>> delegate() {
            return this.this$0.filteredEntrySet;
         }

         @Override
         public Iterator<Entry<K, V>> iterator() {
            return new TransformedIterator<Entry<K, V>, Entry<K, V>>(this, this.this$0.filteredEntrySet.iterator()) {
               final Maps.FilteredEntryMap.EntrySet this$1;

               {
                  this.this$1 = var1;
               }

               Entry<K, V> transform(Entry<K, V> var1) {
                  return new ForwardingMapEntry<K, V>(this, var1) {
                     final <unrepresentable> this$2;
                     final Entry val$entry;

                     {
                        this.this$2 = var1;
                        this.val$entry = var2;
                     }

                     @Override
                     protected Entry<K, V> delegate() {
                        return this.val$entry;
                     }

                     @ParametricNullness
                     @Override
                     public V setValue(@ParametricNullness V var1) {
                        Preconditions.checkArgument(this.this$2.this$1.this$0.apply(this.getKey(), var1));
                        return (V)super.setValue(var1);
                     }
                  };
               }
            };
         }
      }

      class KeySet extends Maps.KeySet<K, V> {
         final Maps.FilteredEntryMap this$0;

         KeySet(Maps.FilteredEntryMap var1) {
            super(var1);
            this.this$0 = var1;
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            if (this.this$0.containsKey(var1)) {
               this.this$0.unfiltered.remove(var1);
               return true;
            } else {
               return false;
            }
         }

         @Override
         public boolean removeAll(Collection<?> var1) {
            return Maps.FilteredEntryMap.removeAllKeys(this.this$0.unfiltered, this.this$0.predicate, var1);
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            return Maps.FilteredEntryMap.retainAllKeys(this.this$0.unfiltered, this.this$0.predicate, var1);
         }

         @Override
         public Object[] toArray() {
            return Lists.newArrayList(this.iterator()).toArray();
         }

         @Override
         public <T> T[] toArray(T[] var1) {
            return (T[])Lists.newArrayList(this.iterator()).toArray(var1);
         }
      }
   }

   private static class FilteredEntryNavigableMap<K, V> extends AbstractNavigableMap<K, V> {
      private final Predicate<? super Entry<K, V>> entryPredicate;
      private final Map<K, V> filteredDelegate;
      private final NavigableMap<K, V> unfiltered;

      FilteredEntryNavigableMap(NavigableMap<K, V> var1, Predicate<? super Entry<K, V>> var2) {
         this.unfiltered = Preconditions.checkNotNull(var1);
         this.entryPredicate = var2;
         this.filteredDelegate = new Maps.FilteredEntryMap<>(var1, var2);
      }

      @Override
      public void clear() {
         this.filteredDelegate.clear();
      }

      @CheckForNull
      @Override
      public Comparator<? super K> comparator() {
         return this.unfiltered.comparator();
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return this.filteredDelegate.containsKey(var1);
      }

      @Override
      Iterator<Entry<K, V>> descendingEntryIterator() {
         return Iterators.filter(this.unfiltered.descendingMap().entrySet().iterator(), this.entryPredicate);
      }

      @Override
      public NavigableMap<K, V> descendingMap() {
         return Maps.filterEntries(this.unfiltered.descendingMap(), this.entryPredicate);
      }

      @Override
      Iterator<Entry<K, V>> entryIterator() {
         return Iterators.filter(this.unfiltered.entrySet().iterator(), this.entryPredicate);
      }

      @Override
      public Set<Entry<K, V>> entrySet() {
         return this.filteredDelegate.entrySet();
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1) {
         return this.filteredDelegate.get(var1);
      }

      @Override
      public NavigableMap<K, V> headMap(@ParametricNullness K var1, boolean var2) {
         return Maps.filterEntries(this.unfiltered.headMap((K)var1, var2), this.entryPredicate);
      }

      @Override
      public boolean isEmpty() {
         return Iterables.any(this.unfiltered.entrySet(), this.entryPredicate) ^ true;
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return new Maps.NavigableKeySet<K, V>(this, this) {
            final Maps.FilteredEntryNavigableMap this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public boolean removeAll(Collection<?> var1) {
               return Maps.FilteredEntryMap.removeAllKeys(this.this$0.unfiltered, this.this$0.entryPredicate, var1);
            }

            @Override
            public boolean retainAll(Collection<?> var1) {
               return Maps.FilteredEntryMap.retainAllKeys(this.this$0.unfiltered, this.this$0.entryPredicate, var1);
            }
         };
      }

      @CheckForNull
      @Override
      public Entry<K, V> pollFirstEntry() {
         return Iterables.removeFirstMatching(this.unfiltered.entrySet(), this.entryPredicate);
      }

      @CheckForNull
      @Override
      public Entry<K, V> pollLastEntry() {
         return Iterables.removeFirstMatching(this.unfiltered.descendingMap().entrySet(), this.entryPredicate);
      }

      @CheckForNull
      @Override
      public V put(@ParametricNullness K var1, @ParametricNullness V var2) {
         return this.filteredDelegate.put((K)var1, (V)var2);
      }

      @Override
      public void putAll(Map<? extends K, ? extends V> var1) {
         this.filteredDelegate.putAll(var1);
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object var1) {
         return this.filteredDelegate.remove(var1);
      }

      @Override
      public int size() {
         return this.filteredDelegate.size();
      }

      @Override
      public NavigableMap<K, V> subMap(@ParametricNullness K var1, boolean var2, @ParametricNullness K var3, boolean var4) {
         return Maps.filterEntries(this.unfiltered.subMap((K)var1, var2, (K)var3, var4), this.entryPredicate);
      }

      @Override
      public NavigableMap<K, V> tailMap(@ParametricNullness K var1, boolean var2) {
         return Maps.filterEntries(this.unfiltered.tailMap((K)var1, var2), this.entryPredicate);
      }

      @Override
      public Collection<V> values() {
         return new Maps.FilteredMapValues<>(this, this.unfiltered, this.entryPredicate);
      }
   }

   private static class FilteredEntrySortedMap<K, V> extends Maps.FilteredEntryMap<K, V> implements SortedMap<K, V> {
      FilteredEntrySortedMap(SortedMap<K, V> var1, Predicate<? super Entry<K, V>> var2) {
         super(var1, var2);
      }

      @CheckForNull
      @Override
      public Comparator<? super K> comparator() {
         return this.sortedMap().comparator();
      }

      SortedSet<K> createKeySet() {
         return new Maps.FilteredEntrySortedMap.SortedKeySet(this);
      }

      @ParametricNullness
      @Override
      public K firstKey() {
         return this.keySet().iterator().next();
      }

      @Override
      public SortedMap<K, V> headMap(@ParametricNullness K var1) {
         return new Maps.FilteredEntrySortedMap<>(this.sortedMap().headMap((K)var1), this.predicate);
      }

      public SortedSet<K> keySet() {
         return (SortedSet<K>)super.keySet();
      }

      @ParametricNullness
      @Override
      public K lastKey() {
         SortedMap var1 = this.sortedMap();

         while (true) {
            Object var2 = var1.lastKey();
            if (this.apply(var2, NullnessCasts.uncheckedCastNullableTToT(this.unfiltered.get(var2)))) {
               return (K)var2;
            }

            var1 = this.sortedMap().headMap((K)var2);
         }
      }

      SortedMap<K, V> sortedMap() {
         return (SortedMap<K, V>)this.unfiltered;
      }

      @Override
      public SortedMap<K, V> subMap(@ParametricNullness K var1, @ParametricNullness K var2) {
         return new Maps.FilteredEntrySortedMap<>(this.sortedMap().subMap((K)var1, (K)var2), this.predicate);
      }

      @Override
      public SortedMap<K, V> tailMap(@ParametricNullness K var1) {
         return new Maps.FilteredEntrySortedMap<>(this.sortedMap().tailMap((K)var1), this.predicate);
      }

      class SortedKeySet extends Maps.FilteredEntryMap<K, V>.KeySet implements SortedSet<K> {
         final Maps.FilteredEntrySortedMap this$0;

         SortedKeySet(Maps.FilteredEntrySortedMap var1) {
            super(var1);
            this.this$0 = var1;
         }

         @CheckForNull
         @Override
         public Comparator<? super K> comparator() {
            return this.this$0.sortedMap().comparator();
         }

         @ParametricNullness
         @Override
         public K first() {
            return (K)this.this$0.firstKey();
         }

         @Override
         public SortedSet<K> headSet(@ParametricNullness K var1) {
            return (SortedSet<K>)this.this$0.headMap(var1).keySet();
         }

         @ParametricNullness
         @Override
         public K last() {
            return (K)this.this$0.lastKey();
         }

         @Override
         public SortedSet<K> subSet(@ParametricNullness K var1, @ParametricNullness K var2) {
            return (SortedSet<K>)this.this$0.subMap(var1, var2).keySet();
         }

         @Override
         public SortedSet<K> tailSet(@ParametricNullness K var1) {
            return (SortedSet<K>)this.this$0.tailMap(var1).keySet();
         }
      }
   }

   private static class FilteredKeyMap<K, V> extends Maps.AbstractFilteredMap<K, V> {
      final Predicate<? super K> keyPredicate;

      FilteredKeyMap(Map<K, V> var1, Predicate<? super K> var2, Predicate<? super Entry<K, V>> var3) {
         super(var1, var3);
         this.keyPredicate = var2;
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         boolean var2;
         if (this.unfiltered.containsKey(var1) && this.keyPredicate.apply((K)var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      protected Set<Entry<K, V>> createEntrySet() {
         return Sets.filter(this.unfiltered.entrySet(), this.predicate);
      }

      @Override
      Set<K> createKeySet() {
         return Sets.filter(this.unfiltered.keySet(), this.keyPredicate);
      }
   }

   private static final class FilteredMapValues<K, V> extends Maps.Values<K, V> {
      final Predicate<? super Entry<K, V>> predicate;
      final Map<K, V> unfiltered;

      FilteredMapValues(Map<K, V> var1, Map<K, V> var2, Predicate<? super Entry<K, V>> var3) {
         super(var1);
         this.unfiltered = var2;
         this.predicate = var3;
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         Iterator var3 = this.unfiltered.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var2 = (Entry)var3.next();
            if (this.predicate.apply(var2) && com.google.common.base.Objects.equal(var2.getValue(), var1)) {
               var3.remove();
               return true;
            }
         }

         return false;
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         Iterator var3 = this.unfiltered.entrySet().iterator();
         boolean var2 = false;

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            if (this.predicate.apply(var4) && var1.contains(var4.getValue())) {
               var3.remove();
               var2 = true;
            }
         }

         return var2;
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         Iterator var4 = this.unfiltered.entrySet().iterator();
         boolean var2 = false;

         while (var4.hasNext()) {
            Entry var3 = (Entry)var4.next();
            if (this.predicate.apply(var3) && !var1.contains(var3.getValue())) {
               var4.remove();
               var2 = true;
            }
         }

         return var2;
      }

      @Override
      public Object[] toArray() {
         return Lists.newArrayList(this.iterator()).toArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])Lists.newArrayList(this.iterator()).toArray(var1);
      }
   }

   abstract static class IteratorBasedAbstractMap<K, V> extends AbstractMap<K, V> {
      @Override
      public void clear() {
         Iterators.clear(this.entryIterator());
      }

      abstract Iterator<Entry<K, V>> entryIterator();

      @Override
      public Set<Entry<K, V>> entrySet() {
         return new Maps.EntrySet<K, V>(this) {
            final Maps.IteratorBasedAbstractMap this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public Iterator<Entry<K, V>> iterator() {
               return this.this$0.entryIterator();
            }

            @Override
            Map<K, V> map() {
               return this.this$0;
            }
         };
      }

      @Override
      public abstract int size();
   }

   static class KeySet<K, V> extends Sets.ImprovedAbstractSet<K> {
      final Map<K, V> map;

      KeySet(Map<K, V> var1) {
         this.map = Preconditions.checkNotNull(var1);
      }

      @Override
      public void clear() {
         this.map().clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.map().containsKey(var1);
      }

      @Override
      public boolean isEmpty() {
         return this.map().isEmpty();
      }

      @Override
      public Iterator<K> iterator() {
         return Maps.keyIterator(this.map().entrySet().iterator());
      }

      Map<K, V> map() {
         return this.map;
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         if (this.contains(var1)) {
            this.map().remove(var1);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public int size() {
         return this.map().size();
      }
   }

   static class MapDifferenceImpl<K, V> implements MapDifference<K, V> {
      final Map<K, MapDifference.ValueDifference<V>> differences;
      final Map<K, V> onBoth;
      final Map<K, V> onlyOnLeft;
      final Map<K, V> onlyOnRight;

      MapDifferenceImpl(Map<K, V> var1, Map<K, V> var2, Map<K, V> var3, Map<K, MapDifference.ValueDifference<V>> var4) {
         this.onlyOnLeft = Maps.unmodifiableMap(var1);
         this.onlyOnRight = Maps.unmodifiableMap(var2);
         this.onBoth = Maps.unmodifiableMap(var3);
         this.differences = Maps.unmodifiableMap(var4);
      }

      @Override
      public boolean areEqual() {
         boolean var1;
         if (this.onlyOnLeft.isEmpty() && this.onlyOnRight.isEmpty() && this.differences.isEmpty()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public Map<K, MapDifference.ValueDifference<V>> entriesDiffering() {
         return this.differences;
      }

      @Override
      public Map<K, V> entriesInCommon() {
         return this.onBoth;
      }

      @Override
      public Map<K, V> entriesOnlyOnLeft() {
         return this.onlyOnLeft;
      }

      @Override
      public Map<K, V> entriesOnlyOnRight() {
         return this.onlyOnRight;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof MapDifference)) {
            return false;
         } else {
            var1 = var1;
            if (!this.entriesOnlyOnLeft().equals(var1.entriesOnlyOnLeft())
               || !this.entriesOnlyOnRight().equals(var1.entriesOnlyOnRight())
               || !this.entriesInCommon().equals(var1.entriesInCommon())
               || !this.entriesDiffering().equals(var1.entriesDiffering())) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         return com.google.common.base.Objects.hashCode(this.entriesOnlyOnLeft(), this.entriesOnlyOnRight(), this.entriesInCommon(), this.entriesDiffering());
      }

      @Override
      public String toString() {
         if (this.areEqual()) {
            return "equal";
         } else {
            StringBuilder var1 = new StringBuilder("not equal");
            if (!this.onlyOnLeft.isEmpty()) {
               var1.append(": only on left=");
               var1.append(this.onlyOnLeft);
            }

            if (!this.onlyOnRight.isEmpty()) {
               var1.append(": only on right=");
               var1.append(this.onlyOnRight);
            }

            if (!this.differences.isEmpty()) {
               var1.append(": value differences=");
               var1.append(this.differences);
            }

            return var1.toString();
         }
      }
   }

   private static final class NavigableAsMapView<K, V> extends AbstractNavigableMap<K, V> {
      private final Function<? super K, V> function;
      private final NavigableSet<K> set;

      NavigableAsMapView(NavigableSet<K> var1, Function<? super K, V> var2) {
         this.set = Preconditions.checkNotNull(var1);
         this.function = Preconditions.checkNotNull(var2);
      }

      @Override
      public void clear() {
         this.set.clear();
      }

      @CheckForNull
      @Override
      public Comparator<? super K> comparator() {
         return this.set.comparator();
      }

      @Override
      Iterator<Entry<K, V>> descendingEntryIterator() {
         return this.descendingMap().entrySet().iterator();
      }

      @Override
      public NavigableMap<K, V> descendingMap() {
         return Maps.asMap(this.set.descendingSet(), this.function);
      }

      @Override
      Iterator<Entry<K, V>> entryIterator() {
         return Maps.asMapEntryIterator(this.set, this.function);
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1) {
         return Collections2.safeContains(this.set, var1) ? this.function.apply((K)var1) : null;
      }

      @Override
      public NavigableMap<K, V> headMap(@ParametricNullness K var1, boolean var2) {
         return Maps.asMap(this.set.headSet((K)var1, var2), this.function);
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return Maps.removeOnlyNavigableSet(this.set);
      }

      @Override
      public int size() {
         return this.set.size();
      }

      @Override
      public NavigableMap<K, V> subMap(@ParametricNullness K var1, boolean var2, @ParametricNullness K var3, boolean var4) {
         return Maps.asMap(this.set.subSet((K)var1, var2, (K)var3, var4), this.function);
      }

      @Override
      public NavigableMap<K, V> tailMap(@ParametricNullness K var1, boolean var2) {
         return Maps.asMap(this.set.tailSet((K)var1, var2), this.function);
      }
   }

   static class NavigableKeySet<K, V> extends Maps.SortedKeySet<K, V> implements NavigableSet<K> {
      NavigableKeySet(NavigableMap<K, V> var1) {
         super(var1);
      }

      @CheckForNull
      @Override
      public K ceiling(@ParametricNullness K var1) {
         return this.map().ceilingKey((K)var1);
      }

      @Override
      public Iterator<K> descendingIterator() {
         return this.descendingSet().iterator();
      }

      @Override
      public NavigableSet<K> descendingSet() {
         return this.map().descendingKeySet();
      }

      @CheckForNull
      @Override
      public K floor(@ParametricNullness K var1) {
         return this.map().floorKey((K)var1);
      }

      @Override
      public NavigableSet<K> headSet(@ParametricNullness K var1, boolean var2) {
         return this.map().headMap((K)var1, var2).navigableKeySet();
      }

      @Override
      public SortedSet<K> headSet(@ParametricNullness K var1) {
         return this.headSet((K)var1, false);
      }

      @CheckForNull
      @Override
      public K higher(@ParametricNullness K var1) {
         return this.map().higherKey((K)var1);
      }

      @CheckForNull
      @Override
      public K lower(@ParametricNullness K var1) {
         return this.map().lowerKey((K)var1);
      }

      NavigableMap<K, V> map() {
         return (NavigableMap<K, V>)this.map;
      }

      @CheckForNull
      @Override
      public K pollFirst() {
         return Maps.keyOrNull(this.map().pollFirstEntry());
      }

      @CheckForNull
      @Override
      public K pollLast() {
         return Maps.keyOrNull(this.map().pollLastEntry());
      }

      @Override
      public NavigableSet<K> subSet(@ParametricNullness K var1, boolean var2, @ParametricNullness K var3, boolean var4) {
         return this.map().subMap((K)var1, var2, (K)var3, var4).navigableKeySet();
      }

      @Override
      public SortedSet<K> subSet(@ParametricNullness K var1, @ParametricNullness K var2) {
         return this.subSet((K)var1, true, (K)var2, false);
      }

      @Override
      public NavigableSet<K> tailSet(@ParametricNullness K var1, boolean var2) {
         return this.map().tailMap((K)var1, var2).navigableKeySet();
      }

      @Override
      public SortedSet<K> tailSet(@ParametricNullness K var1) {
         return this.tailSet((K)var1, true);
      }
   }

   private static class SortedAsMapView<K, V> extends Maps.AsMapView<K, V> implements SortedMap<K, V> {
      SortedAsMapView(SortedSet<K> var1, Function<? super K, V> var2) {
         super(var1, var2);
      }

      SortedSet<K> backingSet() {
         return (SortedSet<K>)super.backingSet();
      }

      @CheckForNull
      @Override
      public Comparator<? super K> comparator() {
         return this.backingSet().comparator();
      }

      @ParametricNullness
      @Override
      public K firstKey() {
         return this.backingSet().first();
      }

      @Override
      public SortedMap<K, V> headMap(@ParametricNullness K var1) {
         return Maps.asMap(this.backingSet().headSet((K)var1), this.function);
      }

      @Override
      public Set<K> keySet() {
         return Maps.removeOnlySortedSet(this.backingSet());
      }

      @ParametricNullness
      @Override
      public K lastKey() {
         return this.backingSet().last();
      }

      @Override
      public SortedMap<K, V> subMap(@ParametricNullness K var1, @ParametricNullness K var2) {
         return Maps.asMap(this.backingSet().subSet((K)var1, (K)var2), this.function);
      }

      @Override
      public SortedMap<K, V> tailMap(@ParametricNullness K var1) {
         return Maps.asMap(this.backingSet().tailSet((K)var1), this.function);
      }
   }

   static class SortedKeySet<K, V> extends Maps.KeySet<K, V> implements SortedSet<K> {
      SortedKeySet(SortedMap<K, V> var1) {
         super(var1);
      }

      @CheckForNull
      @Override
      public Comparator<? super K> comparator() {
         return this.map().comparator();
      }

      @ParametricNullness
      @Override
      public K first() {
         return this.map().firstKey();
      }

      @Override
      public SortedSet<K> headSet(@ParametricNullness K var1) {
         return new Maps.SortedKeySet<>(this.map().headMap((K)var1));
      }

      @ParametricNullness
      @Override
      public K last() {
         return this.map().lastKey();
      }

      SortedMap<K, V> map() {
         return (SortedMap<K, V>)super.map();
      }

      @Override
      public SortedSet<K> subSet(@ParametricNullness K var1, @ParametricNullness K var2) {
         return new Maps.SortedKeySet<>(this.map().subMap((K)var1, (K)var2));
      }

      @Override
      public SortedSet<K> tailSet(@ParametricNullness K var1) {
         return new Maps.SortedKeySet<>(this.map().tailMap((K)var1));
      }
   }

   static class SortedMapDifferenceImpl<K, V> extends Maps.MapDifferenceImpl<K, V> implements SortedMapDifference<K, V> {
      SortedMapDifferenceImpl(SortedMap<K, V> var1, SortedMap<K, V> var2, SortedMap<K, V> var3, SortedMap<K, MapDifference.ValueDifference<V>> var4) {
         super(var1, var2, var3, var4);
      }

      @Override
      public SortedMap<K, MapDifference.ValueDifference<V>> entriesDiffering() {
         return (SortedMap<K, MapDifference.ValueDifference<V>>)super.entriesDiffering();
      }

      @Override
      public SortedMap<K, V> entriesInCommon() {
         return (SortedMap<K, V>)super.entriesInCommon();
      }

      @Override
      public SortedMap<K, V> entriesOnlyOnLeft() {
         return (SortedMap<K, V>)super.entriesOnlyOnLeft();
      }

      @Override
      public SortedMap<K, V> entriesOnlyOnRight() {
         return (SortedMap<K, V>)super.entriesOnlyOnRight();
      }
   }

   static class TransformedEntriesMap<K, V1, V2> extends Maps.IteratorBasedAbstractMap<K, V2> {
      final Map<K, V1> fromMap;
      final Maps.EntryTransformer<? super K, ? super V1, V2> transformer;

      TransformedEntriesMap(Map<K, V1> var1, Maps.EntryTransformer<? super K, ? super V1, V2> var2) {
         this.fromMap = Preconditions.checkNotNull(var1);
         this.transformer = Preconditions.checkNotNull(var2);
      }

      @Override
      public void clear() {
         this.fromMap.clear();
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return this.fromMap.containsKey(var1);
      }

      @Override
      Iterator<Entry<K, V2>> entryIterator() {
         return Iterators.transform(this.fromMap.entrySet().iterator(), Maps.asEntryToEntryFunction(this.transformer));
      }

      @CheckForNull
      @Override
      public V2 get(@CheckForNull Object var1) {
         Object var2 = this.fromMap.get(var1);
         return var2 == null && !this.fromMap.containsKey(var1)
            ? null
            : this.transformer.transformEntry((K)var1, NullnessCasts.uncheckedCastNullableTToT((V1)var2));
      }

      @Override
      public Set<K> keySet() {
         return this.fromMap.keySet();
      }

      @CheckForNull
      @Override
      public V2 remove(@CheckForNull Object var1) {
         if (this.fromMap.containsKey(var1)) {
            var1 = this.transformer.transformEntry((K)var1, NullnessCasts.uncheckedCastNullableTToT(this.fromMap.remove(var1)));
         } else {
            var1 = null;
         }

         return (V2)var1;
      }

      @Override
      public int size() {
         return this.fromMap.size();
      }

      @Override
      public Collection<V2> values() {
         return new Maps.Values<>(this);
      }
   }

   private static class TransformedEntriesNavigableMap<K, V1, V2> extends Maps.TransformedEntriesSortedMap<K, V1, V2> implements NavigableMap<K, V2> {
      TransformedEntriesNavigableMap(NavigableMap<K, V1> var1, Maps.EntryTransformer<? super K, ? super V1, V2> var2) {
         super(var1, var2);
      }

      @CheckForNull
      private Entry<K, V2> transformEntry(@CheckForNull Entry<K, V1> var1) {
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = Maps.transformEntry(this.transformer, var1);
         }

         return var1;
      }

      @CheckForNull
      @Override
      public Entry<K, V2> ceilingEntry(@ParametricNullness K var1) {
         return this.transformEntry(this.fromMap().ceilingEntry((K)var1));
      }

      @CheckForNull
      @Override
      public K ceilingKey(@ParametricNullness K var1) {
         return this.fromMap().ceilingKey((K)var1);
      }

      @Override
      public NavigableSet<K> descendingKeySet() {
         return this.fromMap().descendingKeySet();
      }

      @Override
      public NavigableMap<K, V2> descendingMap() {
         return Maps.transformEntries(this.fromMap().descendingMap(), this.transformer);
      }

      @CheckForNull
      @Override
      public Entry<K, V2> firstEntry() {
         return this.transformEntry(this.fromMap().firstEntry());
      }

      @CheckForNull
      @Override
      public Entry<K, V2> floorEntry(@ParametricNullness K var1) {
         return this.transformEntry(this.fromMap().floorEntry((K)var1));
      }

      @CheckForNull
      @Override
      public K floorKey(@ParametricNullness K var1) {
         return this.fromMap().floorKey((K)var1);
      }

      protected NavigableMap<K, V1> fromMap() {
         return (NavigableMap<K, V1>)super.fromMap();
      }

      public NavigableMap<K, V2> headMap(@ParametricNullness K var1) {
         return this.headMap((K)var1, false);
      }

      @Override
      public NavigableMap<K, V2> headMap(@ParametricNullness K var1, boolean var2) {
         return Maps.transformEntries(this.fromMap().headMap((K)var1, var2), this.transformer);
      }

      @CheckForNull
      @Override
      public Entry<K, V2> higherEntry(@ParametricNullness K var1) {
         return this.transformEntry(this.fromMap().higherEntry((K)var1));
      }

      @CheckForNull
      @Override
      public K higherKey(@ParametricNullness K var1) {
         return this.fromMap().higherKey((K)var1);
      }

      @CheckForNull
      @Override
      public Entry<K, V2> lastEntry() {
         return this.transformEntry(this.fromMap().lastEntry());
      }

      @CheckForNull
      @Override
      public Entry<K, V2> lowerEntry(@ParametricNullness K var1) {
         return this.transformEntry(this.fromMap().lowerEntry((K)var1));
      }

      @CheckForNull
      @Override
      public K lowerKey(@ParametricNullness K var1) {
         return this.fromMap().lowerKey((K)var1);
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return this.fromMap().navigableKeySet();
      }

      @CheckForNull
      @Override
      public Entry<K, V2> pollFirstEntry() {
         return this.transformEntry(this.fromMap().pollFirstEntry());
      }

      @CheckForNull
      @Override
      public Entry<K, V2> pollLastEntry() {
         return this.transformEntry(this.fromMap().pollLastEntry());
      }

      public NavigableMap<K, V2> subMap(@ParametricNullness K var1, @ParametricNullness K var2) {
         return this.subMap((K)var1, true, (K)var2, false);
      }

      @Override
      public NavigableMap<K, V2> subMap(@ParametricNullness K var1, boolean var2, @ParametricNullness K var3, boolean var4) {
         return Maps.transformEntries(this.fromMap().subMap((K)var1, var2, (K)var3, var4), this.transformer);
      }

      public NavigableMap<K, V2> tailMap(@ParametricNullness K var1) {
         return this.tailMap((K)var1, true);
      }

      @Override
      public NavigableMap<K, V2> tailMap(@ParametricNullness K var1, boolean var2) {
         return Maps.transformEntries(this.fromMap().tailMap((K)var1, var2), this.transformer);
      }
   }

   static class TransformedEntriesSortedMap<K, V1, V2> extends Maps.TransformedEntriesMap<K, V1, V2> implements SortedMap<K, V2> {
      TransformedEntriesSortedMap(SortedMap<K, V1> var1, Maps.EntryTransformer<? super K, ? super V1, V2> var2) {
         super(var1, var2);
      }

      @CheckForNull
      @Override
      public Comparator<? super K> comparator() {
         return this.fromMap().comparator();
      }

      @ParametricNullness
      @Override
      public K firstKey() {
         return this.fromMap().firstKey();
      }

      protected SortedMap<K, V1> fromMap() {
         return (SortedMap<K, V1>)this.fromMap;
      }

      @Override
      public SortedMap<K, V2> headMap(@ParametricNullness K var1) {
         return Maps.transformEntries(this.fromMap().headMap((K)var1), this.transformer);
      }

      @ParametricNullness
      @Override
      public K lastKey() {
         return this.fromMap().lastKey();
      }

      @Override
      public SortedMap<K, V2> subMap(@ParametricNullness K var1, @ParametricNullness K var2) {
         return Maps.transformEntries(this.fromMap().subMap((K)var1, (K)var2), this.transformer);
      }

      @Override
      public SortedMap<K, V2> tailMap(@ParametricNullness K var1) {
         return Maps.transformEntries(this.fromMap().tailMap((K)var1), this.transformer);
      }
   }

   private static class UnmodifiableBiMap<K, V> extends ForwardingMap<K, V> implements BiMap<K, V>, Serializable {
      private static final long serialVersionUID = 0L;
      final BiMap<? extends K, ? extends V> delegate;
      @CheckForNull
      BiMap<V, K> inverse;
      final Map<K, V> unmodifiableMap;
      @CheckForNull
      transient Set<V> values;

      UnmodifiableBiMap(BiMap<? extends K, ? extends V> var1, @CheckForNull BiMap<V, K> var2) {
         this.unmodifiableMap = Collections.unmodifiableMap(var1);
         this.delegate = var1;
         this.inverse = var2;
      }

      @Override
      protected Map<K, V> delegate() {
         return this.unmodifiableMap;
      }

      @CheckForNull
      @Override
      public V forcePut(@ParametricNullness K var1, @ParametricNullness V var2) {
         throw new UnsupportedOperationException();
      }

      @Override
      public BiMap<V, K> inverse() {
         BiMap var2 = this.inverse;
         Object var1 = var2;
         if (var2 == null) {
            var1 = new Maps.UnmodifiableBiMap<>(this.delegate.inverse(), this);
            this.inverse = (BiMap<V, K>)var1;
         }

         return (BiMap<V, K>)var1;
      }

      @Override
      public Set<V> values() {
         Set var2 = this.values;
         Set var1 = var2;
         if (var2 == null) {
            var1 = Collections.unmodifiableSet(this.delegate.values());
            this.values = var1;
         }

         return var1;
      }
   }

   static class UnmodifiableEntries<K, V> extends ForwardingCollection<Entry<K, V>> {
      private final Collection<Entry<K, V>> entries;

      UnmodifiableEntries(Collection<Entry<K, V>> var1) {
         this.entries = var1;
      }

      @Override
      protected Collection<Entry<K, V>> delegate() {
         return this.entries;
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return Maps.unmodifiableEntryIterator(this.entries.iterator());
      }

      @Override
      public Object[] toArray() {
         return this.standardToArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.standardToArray(var1);
      }
   }

   static class UnmodifiableEntrySet<K, V> extends Maps.UnmodifiableEntries<K, V> implements Set<Entry<K, V>> {
      UnmodifiableEntrySet(Set<Entry<K, V>> var1) {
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

   static class UnmodifiableNavigableMap<K, V> extends ForwardingSortedMap<K, V> implements NavigableMap<K, V>, Serializable {
      private final NavigableMap<K, ? extends V> delegate;
      @CheckForNull
      private transient Maps.UnmodifiableNavigableMap<K, V> descendingMap;

      UnmodifiableNavigableMap(NavigableMap<K, ? extends V> var1) {
         this.delegate = var1;
      }

      UnmodifiableNavigableMap(NavigableMap<K, ? extends V> var1, Maps.UnmodifiableNavigableMap<K, V> var2) {
         this.delegate = var1;
         this.descendingMap = var2;
      }

      @CheckForNull
      @Override
      public Entry<K, V> ceilingEntry(@ParametricNullness K var1) {
         return Maps.unmodifiableOrNull(this.delegate.ceilingEntry((K)var1));
      }

      @CheckForNull
      @Override
      public K ceilingKey(@ParametricNullness K var1) {
         return this.delegate.ceilingKey((K)var1);
      }

      @Override
      protected SortedMap<K, V> delegate() {
         return Collections.unmodifiableSortedMap(this.delegate);
      }

      @Override
      public NavigableSet<K> descendingKeySet() {
         return Sets.unmodifiableNavigableSet(this.delegate.descendingKeySet());
      }

      @Override
      public NavigableMap<K, V> descendingMap() {
         Maps.UnmodifiableNavigableMap var2 = this.descendingMap;
         Maps.UnmodifiableNavigableMap var1 = var2;
         if (var2 == null) {
            var1 = new Maps.UnmodifiableNavigableMap<>(this.delegate.descendingMap(), this);
            this.descendingMap = var1;
         }

         return var1;
      }

      @CheckForNull
      @Override
      public Entry<K, V> firstEntry() {
         return Maps.unmodifiableOrNull(this.delegate.firstEntry());
      }

      @CheckForNull
      @Override
      public Entry<K, V> floorEntry(@ParametricNullness K var1) {
         return Maps.unmodifiableOrNull(this.delegate.floorEntry((K)var1));
      }

      @CheckForNull
      @Override
      public K floorKey(@ParametricNullness K var1) {
         return this.delegate.floorKey((K)var1);
      }

      @Override
      public NavigableMap<K, V> headMap(@ParametricNullness K var1, boolean var2) {
         return Maps.unmodifiableNavigableMap(this.delegate.headMap((K)var1, var2));
      }

      @Override
      public SortedMap<K, V> headMap(@ParametricNullness K var1) {
         return this.headMap((K)var1, false);
      }

      @CheckForNull
      @Override
      public Entry<K, V> higherEntry(@ParametricNullness K var1) {
         return Maps.unmodifiableOrNull(this.delegate.higherEntry((K)var1));
      }

      @CheckForNull
      @Override
      public K higherKey(@ParametricNullness K var1) {
         return this.delegate.higherKey((K)var1);
      }

      @Override
      public Set<K> keySet() {
         return this.navigableKeySet();
      }

      @CheckForNull
      @Override
      public Entry<K, V> lastEntry() {
         return Maps.unmodifiableOrNull(this.delegate.lastEntry());
      }

      @CheckForNull
      @Override
      public Entry<K, V> lowerEntry(@ParametricNullness K var1) {
         return Maps.unmodifiableOrNull(this.delegate.lowerEntry((K)var1));
      }

      @CheckForNull
      @Override
      public K lowerKey(@ParametricNullness K var1) {
         return this.delegate.lowerKey((K)var1);
      }

      @Override
      public NavigableSet<K> navigableKeySet() {
         return Sets.unmodifiableNavigableSet(this.delegate.navigableKeySet());
      }

      @CheckForNull
      @Override
      public final Entry<K, V> pollFirstEntry() {
         throw new UnsupportedOperationException();
      }

      @CheckForNull
      @Override
      public final Entry<K, V> pollLastEntry() {
         throw new UnsupportedOperationException();
      }

      @Override
      public NavigableMap<K, V> subMap(@ParametricNullness K var1, boolean var2, @ParametricNullness K var3, boolean var4) {
         return Maps.unmodifiableNavigableMap(this.delegate.subMap((K)var1, var2, (K)var3, var4));
      }

      @Override
      public SortedMap<K, V> subMap(@ParametricNullness K var1, @ParametricNullness K var2) {
         return this.subMap((K)var1, true, (K)var2, false);
      }

      @Override
      public NavigableMap<K, V> tailMap(@ParametricNullness K var1, boolean var2) {
         return Maps.unmodifiableNavigableMap(this.delegate.tailMap((K)var1, var2));
      }

      @Override
      public SortedMap<K, V> tailMap(@ParametricNullness K var1) {
         return this.tailMap((K)var1, true);
      }
   }

   static class ValueDifferenceImpl<V> implements MapDifference.ValueDifference<V> {
      @ParametricNullness
      private final V left;
      @ParametricNullness
      private final V right;

      private ValueDifferenceImpl(@ParametricNullness V var1, @ParametricNullness V var2) {
         this.left = (V)var1;
         this.right = (V)var2;
      }

      static <V> MapDifference.ValueDifference<V> create(@ParametricNullness V var0, @ParametricNullness V var1) {
         return new Maps.ValueDifferenceImpl<>((V)var0, (V)var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof MapDifference.ValueDifference;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (com.google.common.base.Objects.equal(this.left, var1.leftValue())) {
               var2 = var3;
               if (com.google.common.base.Objects.equal(this.right, var1.rightValue())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return com.google.common.base.Objects.hashCode(this.left, this.right);
      }

      @ParametricNullness
      @Override
      public V leftValue() {
         return this.left;
      }

      @ParametricNullness
      @Override
      public V rightValue() {
         return this.right;
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.left);
         String var1 = String.valueOf(this.right);
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 4 + String.valueOf(var1).length());
         var3.append("(");
         var3.append(var2);
         var3.append(", ");
         var3.append(var1);
         var3.append(")");
         return var3.toString();
      }
   }

   static class Values<K, V> extends AbstractCollection<V> {
      final Map<K, V> map;

      Values(Map<K, V> var1) {
         this.map = Preconditions.checkNotNull(var1);
      }

      @Override
      public void clear() {
         this.map().clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.map().containsValue(var1);
      }

      @Override
      public boolean isEmpty() {
         return this.map().isEmpty();
      }

      @Override
      public Iterator<V> iterator() {
         return Maps.valueIterator(this.map().entrySet().iterator());
      }

      final Map<K, V> map() {
         return this.map;
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         try {
            return super.remove(var1);
         } catch (UnsupportedOperationException var5) {
            for (Entry var3 : this.map().entrySet()) {
               if (com.google.common.base.Objects.equal(var1, var3.getValue())) {
                  this.map().remove(var3.getKey());
                  return true;
               }
            }

            return false;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         try {
            return super.removeAll(Preconditions.checkNotNull(var1));
         } catch (UnsupportedOperationException var6) {
            HashSet var5 = Sets.newHashSet();

            for (Entry var3 : this.map().entrySet()) {
               if (var1.contains(var3.getValue())) {
                  var5.add(var3.getKey());
               }
            }

            return this.map().keySet().removeAll(var5);
         }
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         try {
            return super.retainAll(Preconditions.checkNotNull(var1));
         } catch (UnsupportedOperationException var6) {
            HashSet var3 = Sets.newHashSet();

            for (Entry var5 : this.map().entrySet()) {
               if (var1.contains(var5.getValue())) {
                  var3.add(var5.getKey());
               }
            }

            return this.map().keySet().retainAll(var3);
         }
      }

      @Override
      public int size() {
         return this.map().size();
      }
   }

   abstract static class ViewCachingAbstractMap<K, V> extends AbstractMap<K, V> {
      @CheckForNull
      private transient Set<Entry<K, V>> entrySet;
      @CheckForNull
      private transient Set<K> keySet;
      @CheckForNull
      private transient Collection<V> values;

      abstract Set<Entry<K, V>> createEntrySet();

      Set<K> createKeySet() {
         return new Maps.KeySet<>(this);
      }

      Collection<V> createValues() {
         return new Maps.Values<>(this);
      }

      @Override
      public Set<Entry<K, V>> entrySet() {
         Set var2 = this.entrySet;
         Set var1 = var2;
         if (var2 == null) {
            var1 = this.createEntrySet();
            this.entrySet = var1;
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
      public Collection<V> values() {
         Collection var2 = this.values;
         Collection var1 = var2;
         if (var2 == null) {
            var1 = this.createValues();
            this.values = var1;
         }

         return var1;
      }
   }
}
