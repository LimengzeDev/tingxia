package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

@ElementTypesAreNonnullByDefault
public abstract class MultimapBuilder<K0, V0> {
   private static final int DEFAULT_EXPECTED_KEYS = 8;

   private MultimapBuilder() {
   }

   public static <K0 extends Enum<K0>> MultimapBuilder.MultimapBuilderWithKeys<K0> enumKeys(Class<K0> var0) {
      Preconditions.checkNotNull(var0);
      return new MultimapBuilder.MultimapBuilderWithKeys<K0>(var0) {
         final Class val$keyClass;

         {
            this.val$keyClass = var1;
         }

         @Override
         <K extends K0, V> Map<K, Collection<V>> createMap() {
            return new EnumMap<>(this.val$keyClass);
         }
      };
   }

   public static MultimapBuilder.MultimapBuilderWithKeys<Object> hashKeys() {
      return hashKeys(8);
   }

   public static MultimapBuilder.MultimapBuilderWithKeys<Object> hashKeys(int var0) {
      CollectPreconditions.checkNonnegative(var0, "expectedKeys");
      return new MultimapBuilder.MultimapBuilderWithKeys<Object>(var0) {
         final int val$expectedKeys;

         {
            this.val$expectedKeys = var1;
         }

         @Override
         <K, V> Map<K, Collection<V>> createMap() {
            return Platform.newHashMapWithExpectedSize(this.val$expectedKeys);
         }
      };
   }

   public static MultimapBuilder.MultimapBuilderWithKeys<Object> linkedHashKeys() {
      return linkedHashKeys(8);
   }

   public static MultimapBuilder.MultimapBuilderWithKeys<Object> linkedHashKeys(int var0) {
      CollectPreconditions.checkNonnegative(var0, "expectedKeys");
      return new MultimapBuilder.MultimapBuilderWithKeys<Object>(var0) {
         final int val$expectedKeys;

         {
            this.val$expectedKeys = var1;
         }

         @Override
         <K, V> Map<K, Collection<V>> createMap() {
            return Platform.newLinkedHashMapWithExpectedSize(this.val$expectedKeys);
         }
      };
   }

   public static MultimapBuilder.MultimapBuilderWithKeys<Comparable> treeKeys() {
      return treeKeys(Ordering.natural());
   }

   public static <K0> MultimapBuilder.MultimapBuilderWithKeys<K0> treeKeys(Comparator<K0> var0) {
      Preconditions.checkNotNull(var0);
      return new MultimapBuilder.MultimapBuilderWithKeys<K0>(var0) {
         final Comparator val$comparator;

         {
            this.val$comparator = var1;
         }

         @Override
         <K extends K0, V> Map<K, Collection<V>> createMap() {
            return new TreeMap<>(this.val$comparator);
         }
      };
   }

   public abstract <K extends K0, V extends V0> Multimap<K, V> build();

   public <K extends K0, V extends V0> Multimap<K, V> build(Multimap<? extends K, ? extends V> var1) {
      Multimap var2 = this.build();
      var2.putAll(var1);
      return var2;
   }

   private static final class ArrayListSupplier<V> implements Supplier<List<V>>, Serializable {
      private final int expectedValuesPerKey;

      ArrayListSupplier(int var1) {
         this.expectedValuesPerKey = CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
      }

      public List<V> get() {
         return new ArrayList<>(this.expectedValuesPerKey);
      }
   }

   private static final class EnumSetSupplier<V extends Enum<V>> implements Supplier<Set<V>>, Serializable {
      private final Class<V> clazz;

      EnumSetSupplier(Class<V> var1) {
         this.clazz = Preconditions.checkNotNull(var1);
      }

      public Set<V> get() {
         return EnumSet.noneOf(this.clazz);
      }
   }

   private static final class HashSetSupplier<V> implements Supplier<Set<V>>, Serializable {
      private final int expectedValuesPerKey;

      HashSetSupplier(int var1) {
         this.expectedValuesPerKey = CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
      }

      public Set<V> get() {
         return Platform.newHashSetWithExpectedSize(this.expectedValuesPerKey);
      }
   }

   private static final class LinkedHashSetSupplier<V> implements Supplier<Set<V>>, Serializable {
      private final int expectedValuesPerKey;

      LinkedHashSetSupplier(int var1) {
         this.expectedValuesPerKey = CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
      }

      public Set<V> get() {
         return Platform.newLinkedHashSetWithExpectedSize(this.expectedValuesPerKey);
      }
   }

   private static enum LinkedListSupplier implements Supplier<List<?>> {
      INSTANCE;
      private static final MultimapBuilder.LinkedListSupplier[] $VALUES = $values();

      public static <V> Supplier<List<V>> instance() {
         return INSTANCE;
      }

      public List<?> get() {
         return new LinkedList();
      }
   }

   public abstract static class ListMultimapBuilder<K0, V0> extends MultimapBuilder<K0, V0> {
      ListMultimapBuilder() {
      }

      public abstract <K extends K0, V extends V0> ListMultimap<K, V> build();

      public <K extends K0, V extends V0> ListMultimap<K, V> build(Multimap<? extends K, ? extends V> var1) {
         return (ListMultimap<K, V>)super.<K, V>build(var1);
      }
   }

   public abstract static class MultimapBuilderWithKeys<K0> {
      private static final int DEFAULT_EXPECTED_VALUES_PER_KEY = 2;

      MultimapBuilderWithKeys() {
      }

      public MultimapBuilder.ListMultimapBuilder<K0, Object> arrayListValues() {
         return this.arrayListValues(2);
      }

      public MultimapBuilder.ListMultimapBuilder<K0, Object> arrayListValues(int var1) {
         CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
         return new MultimapBuilder.ListMultimapBuilder<K0, Object>(this, var1) {
            final MultimapBuilder.MultimapBuilderWithKeys this$0;
            final int val$expectedValuesPerKey;

            {
               this.this$0 = var1;
               this.val$expectedValuesPerKey = var2;
            }

            @Override
            public <K extends K0, V> ListMultimap<K, V> build() {
               return Multimaps.newListMultimap(this.this$0.createMap(), new MultimapBuilder.ArrayListSupplier<>(this.val$expectedValuesPerKey));
            }
         };
      }

      abstract <K extends K0, V> Map<K, Collection<V>> createMap();

      public <V0 extends Enum<V0>> MultimapBuilder.SetMultimapBuilder<K0, V0> enumSetValues(Class<V0> var1) {
         Preconditions.checkNotNull(var1, "valueClass");
         return new MultimapBuilder.SetMultimapBuilder<K0, V0>(this, var1) {
            final MultimapBuilder.MultimapBuilderWithKeys this$0;
            final Class val$valueClass;

            {
               this.this$0 = var1;
               this.val$valueClass = var2;
            }

            @Override
            public <K extends K0, V extends V0> SetMultimap<K, V> build() {
               MultimapBuilder.EnumSetSupplier var1 = new MultimapBuilder.EnumSetSupplier(this.val$valueClass);
               return Multimaps.newSetMultimap(this.this$0.createMap(), var1);
            }
         };
      }

      public MultimapBuilder.SetMultimapBuilder<K0, Object> hashSetValues() {
         return this.hashSetValues(2);
      }

      public MultimapBuilder.SetMultimapBuilder<K0, Object> hashSetValues(int var1) {
         CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
         return new MultimapBuilder.SetMultimapBuilder<K0, Object>(this, var1) {
            final MultimapBuilder.MultimapBuilderWithKeys this$0;
            final int val$expectedValuesPerKey;

            {
               this.this$0 = var1;
               this.val$expectedValuesPerKey = var2;
            }

            @Override
            public <K extends K0, V> SetMultimap<K, V> build() {
               return Multimaps.newSetMultimap(this.this$0.createMap(), new MultimapBuilder.HashSetSupplier<>(this.val$expectedValuesPerKey));
            }
         };
      }

      public MultimapBuilder.SetMultimapBuilder<K0, Object> linkedHashSetValues() {
         return this.linkedHashSetValues(2);
      }

      public MultimapBuilder.SetMultimapBuilder<K0, Object> linkedHashSetValues(int var1) {
         CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
         return new MultimapBuilder.SetMultimapBuilder<K0, Object>(this, var1) {
            final MultimapBuilder.MultimapBuilderWithKeys this$0;
            final int val$expectedValuesPerKey;

            {
               this.this$0 = var1;
               this.val$expectedValuesPerKey = var2;
            }

            @Override
            public <K extends K0, V> SetMultimap<K, V> build() {
               return Multimaps.newSetMultimap(this.this$0.createMap(), new MultimapBuilder.LinkedHashSetSupplier<>(this.val$expectedValuesPerKey));
            }
         };
      }

      public MultimapBuilder.ListMultimapBuilder<K0, Object> linkedListValues() {
         return new MultimapBuilder.ListMultimapBuilder<K0, Object>(this) {
            final MultimapBuilder.MultimapBuilderWithKeys this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public <K extends K0, V> ListMultimap<K, V> build() {
               return Multimaps.newListMultimap(this.this$0.createMap(), MultimapBuilder.LinkedListSupplier.instance());
            }
         };
      }

      public MultimapBuilder.SortedSetMultimapBuilder<K0, Comparable> treeSetValues() {
         return this.treeSetValues(Ordering.natural());
      }

      public <V0> MultimapBuilder.SortedSetMultimapBuilder<K0, V0> treeSetValues(Comparator<V0> var1) {
         Preconditions.checkNotNull(var1, "comparator");
         return new MultimapBuilder.SortedSetMultimapBuilder<K0, V0>(this, var1) {
            final MultimapBuilder.MultimapBuilderWithKeys this$0;
            final Comparator val$comparator;

            {
               this.this$0 = var1;
               this.val$comparator = var2;
            }

            @Override
            public <K extends K0, V extends V0> SortedSetMultimap<K, V> build() {
               return Multimaps.newSortedSetMultimap(this.this$0.createMap(), new MultimapBuilder.TreeSetSupplier<>(this.val$comparator));
            }
         };
      }
   }

   public abstract static class SetMultimapBuilder<K0, V0> extends MultimapBuilder<K0, V0> {
      SetMultimapBuilder() {
      }

      public abstract <K extends K0, V extends V0> SetMultimap<K, V> build();

      public <K extends K0, V extends V0> SetMultimap<K, V> build(Multimap<? extends K, ? extends V> var1) {
         return (SetMultimap<K, V>)super.<K, V>build(var1);
      }
   }

   public abstract static class SortedSetMultimapBuilder<K0, V0> extends MultimapBuilder.SetMultimapBuilder<K0, V0> {
      SortedSetMultimapBuilder() {
      }

      public abstract <K extends K0, V extends V0> SortedSetMultimap<K, V> build();

      public <K extends K0, V extends V0> SortedSetMultimap<K, V> build(Multimap<? extends K, ? extends V> var1) {
         return (SortedSetMultimap<K, V>)super.<K, V>build(var1);
      }
   }

   private static final class TreeSetSupplier<V> implements Supplier<SortedSet<V>>, Serializable {
      private final Comparator<? super V> comparator;

      TreeSetSupplier(Comparator<? super V> var1) {
         this.comparator = Preconditions.checkNotNull(var1);
      }

      public SortedSet<V> get() {
         return new TreeSet<>(this.comparator);
      }
   }
}
