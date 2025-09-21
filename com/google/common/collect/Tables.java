package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Tables {
   private static final Function<? extends Map<?, ?>, ? extends Map<?, ?>> UNMODIFIABLE_WRAPPER = new Function<Map<Object, Object>, Map<Object, Object>>() {
      public Map<Object, Object> apply(Map<Object, Object> var1) {
         return Collections.unmodifiableMap(var1);
      }
   };

   private Tables() {
   }

   static boolean equalsImpl(Table<?, ?, ?> var0, @CheckForNull Object var1) {
      if (var1 == var0) {
         return true;
      } else if (var1 instanceof Table) {
         var1 = var1;
         return var0.cellSet().equals(var1.cellSet());
      } else {
         return false;
      }
   }

   public static <R, C, V> Table.Cell<R, C, V> immutableCell(@ParametricNullness R var0, @ParametricNullness C var1, @ParametricNullness V var2) {
      return new Tables.ImmutableCell<>((R)var0, (C)var1, (V)var2);
   }

   public static <R, C, V> Table<R, C, V> newCustomTable(Map<R, Map<C, V>> var0, Supplier<? extends Map<C, V>> var1) {
      Preconditions.checkArgument(var0.isEmpty());
      Preconditions.checkNotNull(var1);
      return new StandardTable<>(var0, var1);
   }

   public static <R, C, V> Table<R, C, V> synchronizedTable(Table<R, C, V> var0) {
      return Synchronized.table(var0, null);
   }

   public static <R, C, V1, V2> Table<R, C, V2> transformValues(Table<R, C, V1> var0, Function<? super V1, V2> var1) {
      return new Tables.TransformedTable<>(var0, var1);
   }

   public static <R, C, V> Table<C, R, V> transpose(Table<R, C, V> var0) {
      if (var0 instanceof Tables.TransposeTable) {
         var0 = ((Tables.TransposeTable)var0).original;
      } else {
         var0 = new Tables.TransposeTable(var0);
      }

      return var0;
   }

   public static <R, C, V> RowSortedTable<R, C, V> unmodifiableRowSortedTable(RowSortedTable<R, ? extends C, ? extends V> var0) {
      return new Tables.UnmodifiableRowSortedMap<>(var0);
   }

   public static <R, C, V> Table<R, C, V> unmodifiableTable(Table<? extends R, ? extends C, ? extends V> var0) {
      return new Tables.UnmodifiableTable<>(var0);
   }

   private static <K, V> Function<Map<K, V>, Map<K, V>> unmodifiableWrapper() {
      return (Function<Map<K, V>, Map<K, V>>)UNMODIFIABLE_WRAPPER;
   }

   abstract static class AbstractCell<R, C, V> implements Table.Cell<R, C, V> {
      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof Table.Cell)) {
            return false;
         } else {
            var1 = var1;
            if (!Objects.equal(this.getRowKey(), var1.getRowKey())
               || !Objects.equal(this.getColumnKey(), var1.getColumnKey())
               || !Objects.equal(this.getValue(), var1.getValue())) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(this.getRowKey(), this.getColumnKey(), this.getValue());
      }

      @Override
      public String toString() {
         String var4 = String.valueOf(this.getRowKey());
         String var1 = String.valueOf(this.getColumnKey());
         String var2 = String.valueOf(this.getValue());
         StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 4 + String.valueOf(var1).length() + String.valueOf(var2).length());
         var3.append("(");
         var3.append(var4);
         var3.append(",");
         var3.append(var1);
         var3.append(")=");
         var3.append(var2);
         return var3.toString();
      }
   }

   static final class ImmutableCell<R, C, V> extends Tables.AbstractCell<R, C, V> implements Serializable {
      private static final long serialVersionUID = 0L;
      @ParametricNullness
      private final C columnKey;
      @ParametricNullness
      private final R rowKey;
      @ParametricNullness
      private final V value;

      ImmutableCell(@ParametricNullness R var1, @ParametricNullness C var2, @ParametricNullness V var3) {
         this.rowKey = (R)var1;
         this.columnKey = (C)var2;
         this.value = (V)var3;
      }

      @ParametricNullness
      @Override
      public C getColumnKey() {
         return this.columnKey;
      }

      @ParametricNullness
      @Override
      public R getRowKey() {
         return this.rowKey;
      }

      @ParametricNullness
      @Override
      public V getValue() {
         return this.value;
      }
   }

   private static class TransformedTable<R, C, V1, V2> extends AbstractTable<R, C, V2> {
      final Table<R, C, V1> fromTable;
      final Function<? super V1, V2> function;

      TransformedTable(Table<R, C, V1> var1, Function<? super V1, V2> var2) {
         this.fromTable = Preconditions.checkNotNull(var1);
         this.function = Preconditions.checkNotNull(var2);
      }

      Function<Table.Cell<R, C, V1>, Table.Cell<R, C, V2>> cellFunction() {
         return new Function<Table.Cell<R, C, V1>, Table.Cell<R, C, V2>>(this) {
            final Tables.TransformedTable this$0;

            {
               this.this$0 = var1;
            }

            public Table.Cell<R, C, V2> apply(Table.Cell<R, C, V1> var1) {
               return Tables.immutableCell((R)var1.getRowKey(), (C)var1.getColumnKey(), this.this$0.function.apply((V1)var1.getValue()));
            }
         };
      }

      @Override
      Iterator<Table.Cell<R, C, V2>> cellIterator() {
         return Iterators.transform(this.fromTable.cellSet().iterator(), this.cellFunction());
      }

      @Override
      public void clear() {
         this.fromTable.clear();
      }

      @Override
      public Map<R, V2> column(@ParametricNullness C var1) {
         return Maps.transformValues(this.fromTable.column((C)var1), this.function);
      }

      @Override
      public Set<C> columnKeySet() {
         return this.fromTable.columnKeySet();
      }

      @Override
      public Map<C, Map<R, V2>> columnMap() {
         Function var1 = new Function<Map<R, V1>, Map<R, V2>>(this) {
            final Tables.TransformedTable this$0;

            {
               this.this$0 = var1;
            }

            public Map<R, V2> apply(Map<R, V1> var1) {
               return Maps.transformValues(var1, this.this$0.function);
            }
         };
         return Maps.transformValues(this.fromTable.columnMap(), var1);
      }

      @Override
      public boolean contains(@CheckForNull Object var1, @CheckForNull Object var2) {
         return this.fromTable.contains(var1, var2);
      }

      @Override
      Collection<V2> createValues() {
         return Collections2.transform(this.fromTable.values(), this.function);
      }

      @CheckForNull
      @Override
      public V2 get(@CheckForNull Object var1, @CheckForNull Object var2) {
         if (this.contains(var1, var2)) {
            var1 = this.function.apply(NullnessCasts.uncheckedCastNullableTToT(this.fromTable.get(var1, var2)));
         } else {
            var1 = null;
         }

         return (V2)var1;
      }

      @CheckForNull
      @Override
      public V2 put(@ParametricNullness R var1, @ParametricNullness C var2, @ParametricNullness V2 var3) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void putAll(Table<? extends R, ? extends C, ? extends V2> var1) {
         throw new UnsupportedOperationException();
      }

      @CheckForNull
      @Override
      public V2 remove(@CheckForNull Object var1, @CheckForNull Object var2) {
         if (this.contains(var1, var2)) {
            var1 = this.function.apply(NullnessCasts.uncheckedCastNullableTToT(this.fromTable.remove(var1, var2)));
         } else {
            var1 = null;
         }

         return (V2)var1;
      }

      @Override
      public Map<C, V2> row(@ParametricNullness R var1) {
         return Maps.transformValues(this.fromTable.row((R)var1), this.function);
      }

      @Override
      public Set<R> rowKeySet() {
         return this.fromTable.rowKeySet();
      }

      @Override
      public Map<R, Map<C, V2>> rowMap() {
         Function var1 = new Function<Map<C, V1>, Map<C, V2>>(this) {
            final Tables.TransformedTable this$0;

            {
               this.this$0 = var1;
            }

            public Map<C, V2> apply(Map<C, V1> var1) {
               return Maps.transformValues(var1, this.this$0.function);
            }
         };
         return Maps.transformValues(this.fromTable.rowMap(), var1);
      }

      @Override
      public int size() {
         return this.fromTable.size();
      }
   }

   private static class TransposeTable<C, R, V> extends AbstractTable<C, R, V> {
      private static final Function<Table.Cell<?, ?, ?>, Table.Cell<?, ?, ?>> TRANSPOSE_CELL = new Function<Table.Cell<?, ?, ?>, Table.Cell<?, ?, ?>>() {
         public Table.Cell<?, ?, ?> apply(Table.Cell<?, ?, ?> var1) {
            return Tables.immutableCell(var1.getColumnKey(), var1.getRowKey(), var1.getValue());
         }
      };
      final Table<R, C, V> original;

      TransposeTable(Table<R, C, V> var1) {
         this.original = Preconditions.checkNotNull(var1);
      }

      @Override
      Iterator<Table.Cell<C, R, V>> cellIterator() {
         return Iterators.transform(this.original.cellSet().iterator(), TRANSPOSE_CELL);
      }

      @Override
      public void clear() {
         this.original.clear();
      }

      @Override
      public Map<C, V> column(@ParametricNullness R var1) {
         return this.original.row((R)var1);
      }

      @Override
      public Set<R> columnKeySet() {
         return this.original.rowKeySet();
      }

      @Override
      public Map<R, Map<C, V>> columnMap() {
         return this.original.rowMap();
      }

      @Override
      public boolean contains(@CheckForNull Object var1, @CheckForNull Object var2) {
         return this.original.contains(var2, var1);
      }

      @Override
      public boolean containsColumn(@CheckForNull Object var1) {
         return this.original.containsRow(var1);
      }

      @Override
      public boolean containsRow(@CheckForNull Object var1) {
         return this.original.containsColumn(var1);
      }

      @Override
      public boolean containsValue(@CheckForNull Object var1) {
         return this.original.containsValue(var1);
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1, @CheckForNull Object var2) {
         return this.original.get(var2, var1);
      }

      @CheckForNull
      @Override
      public V put(@ParametricNullness C var1, @ParametricNullness R var2, @ParametricNullness V var3) {
         return this.original.put((R)var2, (C)var1, (V)var3);
      }

      @Override
      public void putAll(Table<? extends C, ? extends R, ? extends V> var1) {
         this.original.putAll(Tables.transpose(var1));
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object var1, @CheckForNull Object var2) {
         return this.original.remove(var2, var1);
      }

      @Override
      public Map<R, V> row(@ParametricNullness C var1) {
         return this.original.column((C)var1);
      }

      @Override
      public Set<C> rowKeySet() {
         return this.original.columnKeySet();
      }

      @Override
      public Map<C, Map<R, V>> rowMap() {
         return this.original.columnMap();
      }

      @Override
      public int size() {
         return this.original.size();
      }

      @Override
      public Collection<V> values() {
         return this.original.values();
      }
   }

   static final class UnmodifiableRowSortedMap<R, C, V> extends Tables.UnmodifiableTable<R, C, V> implements RowSortedTable<R, C, V> {
      private static final long serialVersionUID = 0L;

      public UnmodifiableRowSortedMap(RowSortedTable<R, ? extends C, ? extends V> var1) {
         super(var1);
      }

      protected RowSortedTable<R, C, V> delegate() {
         return (RowSortedTable<R, C, V>)super.delegate();
      }

      @Override
      public SortedSet<R> rowKeySet() {
         return Collections.unmodifiableSortedSet(this.delegate().rowKeySet());
      }

      @Override
      public SortedMap<R, Map<C, V>> rowMap() {
         Function var1 = Tables.unmodifiableWrapper();
         return Collections.unmodifiableSortedMap(Maps.transformValues(this.delegate().rowMap(), var1));
      }
   }

   private static class UnmodifiableTable<R, C, V> extends ForwardingTable<R, C, V> implements Serializable {
      private static final long serialVersionUID = 0L;
      final Table<? extends R, ? extends C, ? extends V> delegate;

      UnmodifiableTable(Table<? extends R, ? extends C, ? extends V> var1) {
         this.delegate = Preconditions.checkNotNull(var1);
      }

      @Override
      public Set<Table.Cell<R, C, V>> cellSet() {
         return Collections.unmodifiableSet(super.cellSet());
      }

      @Override
      public void clear() {
         throw new UnsupportedOperationException();
      }

      @Override
      public Map<R, V> column(@ParametricNullness C var1) {
         return Collections.unmodifiableMap(super.column((C)var1));
      }

      @Override
      public Set<C> columnKeySet() {
         return Collections.unmodifiableSet(super.columnKeySet());
      }

      @Override
      public Map<C, Map<R, V>> columnMap() {
         Function var1 = Tables.unmodifiableWrapper();
         return Collections.unmodifiableMap(Maps.transformValues(super.columnMap(), var1));
      }

      @Override
      protected Table<R, C, V> delegate() {
         return (Table<R, C, V>)this.delegate;
      }

      @CheckForNull
      @Override
      public V put(@ParametricNullness R var1, @ParametricNullness C var2, @ParametricNullness V var3) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void putAll(Table<? extends R, ? extends C, ? extends V> var1) {
         throw new UnsupportedOperationException();
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object var1, @CheckForNull Object var2) {
         throw new UnsupportedOperationException();
      }

      @Override
      public Map<C, V> row(@ParametricNullness R var1) {
         return Collections.unmodifiableMap(super.row((R)var1));
      }

      @Override
      public Set<R> rowKeySet() {
         return Collections.unmodifiableSet(super.rowKeySet());
      }

      @Override
      public Map<R, Map<C, V>> rowMap() {
         Function var1 = Tables.unmodifiableWrapper();
         return Collections.unmodifiableMap(Maps.transformValues(super.rowMap(), var1));
      }

      @Override
      public Collection<V> values() {
         return Collections.unmodifiableCollection(super.values());
      }
   }
}
