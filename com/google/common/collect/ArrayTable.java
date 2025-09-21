package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class ArrayTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {
   private static final long serialVersionUID = 0L;
   private final V[][] array;
   private final ImmutableMap<C, Integer> columnKeyToIndex;
   private final ImmutableList<C> columnList;
   @CheckForNull
   private transient ArrayTable<R, C, V>.ColumnMap columnMap;
   private final ImmutableMap<R, Integer> rowKeyToIndex;
   private final ImmutableList<R> rowList;
   @CheckForNull
   private transient ArrayTable<R, C, V>.RowMap rowMap;

   private ArrayTable(ArrayTable<R, C, V> var1) {
      ImmutableList var3 = var1.rowList;
      this.rowList = var3;
      ImmutableList var4 = var1.columnList;
      this.columnList = var4;
      this.rowKeyToIndex = var1.rowKeyToIndex;
      this.columnKeyToIndex = var1.columnKeyToIndex;
      Object[][] var5 = new Object[var3.size()][var4.size()];
      this.array = (V[][])var5;

      for (int var2 = 0; var2 < this.rowList.size(); var2++) {
         Object[][] var6 = var1.array;
         System.arraycopy(var6[var2], 0, var5[var2], 0, var6[var2].length);
      }
   }

   private ArrayTable(Table<R, C, ? extends V> var1) {
      this(var1.rowKeySet(), var1.columnKeySet());
      this.putAll(var1);
   }

   private ArrayTable(Iterable<? extends R> var1, Iterable<? extends C> var2) {
      ImmutableList var4 = ImmutableList.copyOf(var1);
      this.rowList = var4;
      ImmutableList var5 = ImmutableList.copyOf(var2);
      this.columnList = var5;
      boolean var3;
      if (var4.isEmpty() == var5.isEmpty()) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      this.rowKeyToIndex = Maps.indexMap(var4);
      this.columnKeyToIndex = Maps.indexMap(var5);
      this.array = (V[][])(new Object[var4.size()][var5.size()]);
      this.eraseAll();
   }

   public static <R, C, V> ArrayTable<R, C, V> create(Table<R, C, ? extends V> var0) {
      ArrayTable var1;
      if (var0 instanceof ArrayTable) {
         var1 = new ArrayTable((ArrayTable<R, C, V>)var0);
      } else {
         var1 = new ArrayTable(var0);
      }

      return var1;
   }

   public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> var0, Iterable<? extends C> var1) {
      return new ArrayTable<>(var0, var1);
   }

   private Table.Cell<R, C, V> getCell(int var1) {
      return new Tables.AbstractCell<R, C, V>(this, var1) {
         final int columnIndex;
         final int rowIndex;
         final ArrayTable this$0;
         final int val$index;

         {
            this.this$0 = var1;
            this.val$index = var2;
            this.rowIndex = var2 / var1.columnList.size();
            this.columnIndex = var2 % var1.columnList.size();
         }

         @Override
         public C getColumnKey() {
            return this.this$0.columnList.get(this.columnIndex);
         }

         @Override
         public R getRowKey() {
            return this.this$0.rowList.get(this.rowIndex);
         }

         @CheckForNull
         @Override
         public V getValue() {
            return (V)this.this$0.at(this.rowIndex, this.columnIndex);
         }
      };
   }

   @CheckForNull
   private V getValue(int var1) {
      return this.at(var1 / this.columnList.size(), var1 % this.columnList.size());
   }

   @CheckForNull
   public V at(int var1, int var2) {
      Preconditions.checkElementIndex(var1, this.rowList.size());
      Preconditions.checkElementIndex(var2, this.columnList.size());
      return this.array[var1][var2];
   }

   @Override
   Iterator<Table.Cell<R, C, V>> cellIterator() {
      return new AbstractIndexedListIterator<Table.Cell<R, C, V>>(this, this.size()) {
         final ArrayTable this$0;

         {
            this.this$0 = var1;
         }

         protected Table.Cell<R, C, V> get(int var1) {
            return this.this$0.getCell(var1);
         }
      };
   }

   @Override
   public Set<Table.Cell<R, C, V>> cellSet() {
      return super.cellSet();
   }

   @Deprecated
   @Override
   public void clear() {
      throw new UnsupportedOperationException();
   }

   @Override
   public Map<R, V> column(C var1) {
      Preconditions.checkNotNull(var1);
      var1 = this.columnKeyToIndex.get(var1);
      return (Map<R, V>)(var1 == null ? Collections.emptyMap() : new ArrayTable.Column(this, var1));
   }

   public ImmutableList<C> columnKeyList() {
      return this.columnList;
   }

   public ImmutableSet<C> columnKeySet() {
      return this.columnKeyToIndex.keySet();
   }

   @Override
   public Map<C, Map<R, V>> columnMap() {
      ArrayTable.ColumnMap var2 = this.columnMap;
      ArrayTable.ColumnMap var1 = var2;
      if (var2 == null) {
         var1 = new ArrayTable.ColumnMap(this);
         this.columnMap = var1;
      }

      return var1;
   }

   @Override
   public boolean contains(@CheckForNull Object var1, @CheckForNull Object var2) {
      boolean var3;
      if (this.containsRow(var1) && this.containsColumn(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public boolean containsColumn(@CheckForNull Object var1) {
      return this.columnKeyToIndex.containsKey(var1);
   }

   @Override
   public boolean containsRow(@CheckForNull Object var1) {
      return this.rowKeyToIndex.containsKey(var1);
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      for (Object[] var7 : this.array) {
         int var5 = var7.length;

         for (int var3 = 0; var3 < var5; var3++) {
            if (Objects.equal(var1, var7[var3])) {
               return true;
            }
         }
      }

      return false;
   }

   @CheckForNull
   public V erase(@CheckForNull Object var1, @CheckForNull Object var2) {
      var1 = this.rowKeyToIndex.get(var1);
      var2 = this.columnKeyToIndex.get(var2);
      return var1 != null && var2 != null ? this.set(var1, var2, null) : null;
   }

   public void eraseAll() {
      Object[][] var3 = this.array;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         Arrays.fill(var3[var1], null);
      }
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1, @CheckForNull Object var2) {
      var1 = this.rowKeyToIndex.get(var1);
      var2 = this.columnKeyToIndex.get(var2);
      if (var1 != null && var2 != null) {
         var1 = this.at(var1, var2);
      } else {
         var1 = null;
      }

      return (V)var1;
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (!this.rowList.isEmpty() && !this.columnList.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @CheckForNull
   @Override
   public V put(R var1, C var2, @CheckForNull V var3) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Integer var6 = this.rowKeyToIndex.get(var1);
      boolean var5 = true;
      boolean var4;
      if (var6 != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Row %s not in %s", var1, this.rowList);
      var1 = this.columnKeyToIndex.get(var2);
      if (var1 != null) {
         var4 = var5;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Column %s not in %s", var2, this.columnList);
      return this.set(var6, var1, (V)var3);
   }

   @Override
   public void putAll(Table<? extends R, ? extends C, ? extends V> var1) {
      super.putAll(var1);
   }

   @Deprecated
   @CheckForNull
   @Override
   public V remove(@CheckForNull Object var1, @CheckForNull Object var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public Map<C, V> row(R var1) {
      Preconditions.checkNotNull(var1);
      var1 = this.rowKeyToIndex.get(var1);
      return (Map<C, V>)(var1 == null ? Collections.emptyMap() : new ArrayTable.Row(this, var1));
   }

   public ImmutableList<R> rowKeyList() {
      return this.rowList;
   }

   public ImmutableSet<R> rowKeySet() {
      return this.rowKeyToIndex.keySet();
   }

   @Override
   public Map<R, Map<C, V>> rowMap() {
      ArrayTable.RowMap var2 = this.rowMap;
      ArrayTable.RowMap var1 = var2;
      if (var2 == null) {
         var1 = new ArrayTable.RowMap(this);
         this.rowMap = var1;
      }

      return var1;
   }

   @CheckForNull
   public V set(int var1, int var2, @CheckForNull V var3) {
      Preconditions.checkElementIndex(var1, this.rowList.size());
      Preconditions.checkElementIndex(var2, this.columnList.size());
      Object[][] var4 = this.array;
      Object var5 = var4[var1][var2];
      var4[var1][var2] = var3;
      return (V)var5;
   }

   @Override
   public int size() {
      return this.rowList.size() * this.columnList.size();
   }

   public V[][] toArray(Class<V> var1) {
      Object[][] var4 = (Object[][])Array.newInstance(var1, this.rowList.size(), this.columnList.size());

      for (int var2 = 0; var2 < this.rowList.size(); var2++) {
         Object[][] var3 = this.array;
         System.arraycopy(var3[var2], 0, var4[var2], 0, var3[var2].length);
      }

      return (V[][])var4;
   }

   @Override
   public Collection<V> values() {
      return super.values();
   }

   @Override
   Iterator<V> valuesIterator() {
      return new AbstractIndexedListIterator<V>(this, this.size()) {
         final ArrayTable this$0;

         {
            this.this$0 = var1;
         }

         @CheckForNull
         @Override
         protected V get(int var1) {
            return (V)this.this$0.getValue(var1);
         }
      };
   }

   private abstract static class ArrayMap<K, V> extends Maps.IteratorBasedAbstractMap<K, V> {
      private final ImmutableMap<K, Integer> keyIndex;

      private ArrayMap(ImmutableMap<K, Integer> var1) {
         this.keyIndex = var1;
      }

      @Override
      public void clear() {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return this.keyIndex.containsKey(var1);
      }

      @Override
      Iterator<Entry<K, V>> entryIterator() {
         return new AbstractIndexedListIterator<Entry<K, V>>(this, this.size()) {
            final ArrayTable.ArrayMap this$0;

            {
               this.this$0 = var1;
            }

            protected Entry<K, V> get(int var1) {
               return this.this$0.getEntry(var1);
            }
         };
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1) {
         var1 = this.keyIndex.get(var1);
         return var1 == null ? null : this.getValue(var1);
      }

      Entry<K, V> getEntry(int var1) {
         Preconditions.checkElementIndex(var1, this.size());
         return new AbstractMapEntry<K, V>(this, var1) {
            final ArrayTable.ArrayMap this$0;
            final int val$index;

            {
               this.this$0 = var1;
               this.val$index = var2;
            }

            @Override
            public K getKey() {
               return (K)this.this$0.getKey(this.val$index);
            }

            @ParametricNullness
            @Override
            public V getValue() {
               return (V)this.this$0.getValue(this.val$index);
            }

            @ParametricNullness
            @Override
            public V setValue(@ParametricNullness V var1) {
               return (V)this.this$0.setValue(this.val$index, var1);
            }
         };
      }

      K getKey(int var1) {
         return this.keyIndex.keySet().asList().get(var1);
      }

      abstract String getKeyRole();

      @ParametricNullness
      abstract V getValue(int var1);

      @Override
      public boolean isEmpty() {
         return this.keyIndex.isEmpty();
      }

      @Override
      public Set<K> keySet() {
         return this.keyIndex.keySet();
      }

      @CheckForNull
      @Override
      public V put(K var1, @ParametricNullness V var2) {
         Integer var3 = this.keyIndex.get(var1);
         if (var3 != null) {
            return this.setValue(var3, (V)var2);
         } else {
            var2 = this.getKeyRole();
            String var7 = String.valueOf(var1);
            var1 = String.valueOf(this.keyIndex.keySet());
            StringBuilder var4 = new StringBuilder(String.valueOf(var2).length() + 9 + String.valueOf(var7).length() + String.valueOf(var1).length());
            var4.append(var2);
            var4.append(" ");
            var4.append(var7);
            var4.append(" not in ");
            var4.append(var1);
            throw new IllegalArgumentException(var4.toString());
         }
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object var1) {
         throw new UnsupportedOperationException();
      }

      @ParametricNullness
      abstract V setValue(int var1, @ParametricNullness V var2);

      @Override
      public int size() {
         return this.keyIndex.size();
      }
   }

   private class Column extends ArrayTable.ArrayMap<R, V> {
      final int columnIndex;
      final ArrayTable this$0;

      Column(ArrayTable var1, int var2) {
         super(var1.rowKeyToIndex);
         this.this$0 = var1;
         this.columnIndex = var2;
      }

      @Override
      String getKeyRole() {
         return "Row";
      }

      @CheckForNull
      @Override
      V getValue(int var1) {
         return (V)this.this$0.at(var1, this.columnIndex);
      }

      @CheckForNull
      @Override
      V setValue(int var1, @CheckForNull V var2) {
         return (V)this.this$0.set(var1, this.columnIndex, var2);
      }
   }

   private class ColumnMap extends ArrayTable.ArrayMap<C, Map<R, V>> {
      final ArrayTable this$0;

      private ColumnMap(ArrayTable var1) {
         super(var1.columnKeyToIndex);
         this.this$0 = var1;
      }

      @Override
      String getKeyRole() {
         return "Column";
      }

      Map<R, V> getValue(int var1) {
         return this.this$0.new Column(this.this$0, var1);
      }

      @CheckForNull
      public Map<R, V> put(C var1, Map<R, V> var2) {
         throw new UnsupportedOperationException();
      }

      Map<R, V> setValue(int var1, Map<R, V> var2) {
         throw new UnsupportedOperationException();
      }
   }

   private class Row extends ArrayTable.ArrayMap<C, V> {
      final int rowIndex;
      final ArrayTable this$0;

      Row(ArrayTable var1, int var2) {
         super(var1.columnKeyToIndex);
         this.this$0 = var1;
         this.rowIndex = var2;
      }

      @Override
      String getKeyRole() {
         return "Column";
      }

      @CheckForNull
      @Override
      V getValue(int var1) {
         return (V)this.this$0.at(this.rowIndex, var1);
      }

      @CheckForNull
      @Override
      V setValue(int var1, @CheckForNull V var2) {
         return (V)this.this$0.set(this.rowIndex, var1, var2);
      }
   }

   private class RowMap extends ArrayTable.ArrayMap<R, Map<C, V>> {
      final ArrayTable this$0;

      private RowMap(ArrayTable var1) {
         super(var1.rowKeyToIndex);
         this.this$0 = var1;
      }

      @Override
      String getKeyRole() {
         return "Row";
      }

      Map<C, V> getValue(int var1) {
         return this.this$0.new Row(this.this$0, var1);
      }

      @CheckForNull
      public Map<C, V> put(R var1, Map<C, V> var2) {
         throw new UnsupportedOperationException();
      }

      Map<C, V> setValue(int var1, Map<C, V> var2) {
         throw new UnsupportedOperationException();
      }
   }
}
