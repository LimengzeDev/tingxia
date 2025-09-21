package com.google.common.collect;

import com.google.errorprone.annotations.Immutable;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@Immutable(
   containerOf = {"R", "C", "V"}
)
final class DenseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {
   private final int[] cellColumnIndices;
   private final int[] cellRowIndices;
   private final int[] columnCounts;
   private final ImmutableMap<C, Integer> columnKeyToIndex;
   private final ImmutableMap<C, ImmutableMap<R, V>> columnMap;
   private final int[] rowCounts;
   private final ImmutableMap<R, Integer> rowKeyToIndex;
   private final ImmutableMap<R, ImmutableMap<C, V>> rowMap;
   private final V[][] values;

   DenseImmutableTable(ImmutableList<Table.Cell<R, C, V>> var1, ImmutableSet<R> var2, ImmutableSet<C> var3) {
      int var5 = var2.size();
      int var6 = var3.size();
      int var4 = 0;
      this.values = (V[][])(new Object[var5][var6]);
      ImmutableMap var11 = Maps.indexMap(var2);
      this.rowKeyToIndex = var11;
      ImmutableMap var13 = Maps.indexMap(var3);
      this.columnKeyToIndex = var13;
      this.rowCounts = new int[var11.size()];
      this.columnCounts = new int[var13.size()];
      int[] var12 = new int[var1.size()];

      for (var14 = new int[var1.size()]; var4 < var1.size(); var4++) {
         Table.Cell var8 = (Table.Cell)var1.get(var4);
         Object var7 = var8.getRowKey();
         Object var9 = var8.getColumnKey();
         Integer var10 = this.rowKeyToIndex.get(var7);
         Objects.requireNonNull(var10);
         var6 = var10;
         var10 = this.columnKeyToIndex.get(var9);
         Objects.requireNonNull(var10);
         var5 = var10;
         this.checkNoDuplicate((R)var7, (C)var9, this.values[var6][var5], (V)var8.getValue());
         this.values[var6][var5] = (V)var8.getValue();
         var7 = this.rowCounts;
         ((Object[])var7)[var6]++;
         var7 = this.columnCounts;
         ((Object[])var7)[var5]++;
         var12[var4] = var6;
         var14[var4] = var5;
      }

      this.cellRowIndices = var12;
      this.cellColumnIndices = var14;
      this.rowMap = new DenseImmutableTable.RowMap(this);
      this.columnMap = new DenseImmutableTable.ColumnMap(this);
   }

   @Override
   public ImmutableMap<C, Map<R, V>> columnMap() {
      return ImmutableMap.copyOf(this.columnMap);
   }

   @Override
   ImmutableTable.SerializedForm createSerializedForm() {
      return ImmutableTable.SerializedForm.create(this, this.cellRowIndices, this.cellColumnIndices);
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1, @CheckForNull Object var2) {
      var1 = this.rowKeyToIndex.get(var1);
      var2 = this.columnKeyToIndex.get(var2);
      if (var1 != null && var2 != null) {
         var1 = this.values[var1][var2];
      } else {
         var1 = null;
      }

      return (V)var1;
   }

   @Override
   Table.Cell<R, C, V> getCell(int var1) {
      int var2 = this.cellRowIndices[var1];
      var1 = this.cellColumnIndices[var1];
      Object var5 = this.rowKeySet().asList().get(var2);
      Object var4 = this.columnKeySet().asList().get(var1);
      Object var3 = this.values[var2][var1];
      Objects.requireNonNull(var3);
      return cellOf((R)var5, (C)var4, (V)var3);
   }

   @Override
   V getValue(int var1) {
      Object var2 = this.values[this.cellRowIndices[var1]][this.cellColumnIndices[var1]];
      Objects.requireNonNull(var2);
      return (V)var2;
   }

   @Override
   public ImmutableMap<R, Map<C, V>> rowMap() {
      return ImmutableMap.copyOf(this.rowMap);
   }

   @Override
   public int size() {
      return this.cellRowIndices.length;
   }

   private final class Column extends DenseImmutableTable.ImmutableArrayMap<R, V> {
      private final int columnIndex;
      final DenseImmutableTable this$0;

      Column(DenseImmutableTable var1, int var2) {
         super(var1.columnCounts[var2]);
         this.this$0 = var1;
         this.columnIndex = var2;
      }

      @CheckForNull
      @Override
      V getValue(int var1) {
         return this.this$0.values[var1][this.columnIndex];
      }

      @Override
      boolean isPartialView() {
         return true;
      }

      @Override
      ImmutableMap<R, Integer> keyToIndex() {
         return this.this$0.rowKeyToIndex;
      }
   }

   private final class ColumnMap extends DenseImmutableTable.ImmutableArrayMap<C, ImmutableMap<R, V>> {
      final DenseImmutableTable this$0;

      private ColumnMap(DenseImmutableTable var1) {
         super(var1.columnCounts.length);
         this.this$0 = var1;
      }

      ImmutableMap<R, V> getValue(int var1) {
         return this.this$0.new Column(this.this$0, var1);
      }

      @Override
      boolean isPartialView() {
         return false;
      }

      @Override
      ImmutableMap<C, Integer> keyToIndex() {
         return this.this$0.columnKeyToIndex;
      }
   }

   private abstract static class ImmutableArrayMap<K, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {
      private final int size;

      ImmutableArrayMap(int var1) {
         this.size = var1;
      }

      private boolean isFull() {
         boolean var1;
         if (this.size == this.keyToIndex().size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      ImmutableSet<K> createKeySet() {
         ImmutableSet var1;
         if (this.isFull()) {
            var1 = this.keyToIndex().keySet();
         } else {
            var1 = super.createKeySet();
         }

         return var1;
      }

      @Override
      UnmodifiableIterator<Entry<K, V>> entryIterator() {
         return new AbstractIterator<Entry<K, V>>(this) {
            private int index;
            private final int maxIndex;
            final DenseImmutableTable.ImmutableArrayMap this$0;

            {
               this.this$0 = var1;
               this.index = -1;
               this.maxIndex = var1.keyToIndex().size();
            }

            @CheckForNull
            protected Entry<K, V> computeNext() {
               int var1 = this.index;

               while (true) {
                  this.index = var1 + 1;
                  var1 = this.index;
                  if (var1 >= this.maxIndex) {
                     return this.endOfData();
                  }

                  Object var2 = this.this$0.getValue(var1);
                  if (var2 != null) {
                     return Maps.immutableEntry((K)this.this$0.getKey(this.index), (V)var2);
                  }

                  var1 = this.index;
               }
            }
         };
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1) {
         var1 = this.keyToIndex().get(var1);
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = this.getValue(var1);
         }

         return (V)var1;
      }

      K getKey(int var1) {
         return this.keyToIndex().keySet().asList().get(var1);
      }

      @CheckForNull
      abstract V getValue(int var1);

      abstract ImmutableMap<K, Integer> keyToIndex();

      @Override
      public int size() {
         return this.size;
      }
   }

   private final class Row extends DenseImmutableTable.ImmutableArrayMap<C, V> {
      private final int rowIndex;
      final DenseImmutableTable this$0;

      Row(DenseImmutableTable var1, int var2) {
         super(var1.rowCounts[var2]);
         this.this$0 = var1;
         this.rowIndex = var2;
      }

      @CheckForNull
      @Override
      V getValue(int var1) {
         return this.this$0.values[this.rowIndex][var1];
      }

      @Override
      boolean isPartialView() {
         return true;
      }

      @Override
      ImmutableMap<C, Integer> keyToIndex() {
         return this.this$0.columnKeyToIndex;
      }
   }

   private final class RowMap extends DenseImmutableTable.ImmutableArrayMap<R, ImmutableMap<C, V>> {
      final DenseImmutableTable this$0;

      private RowMap(DenseImmutableTable var1) {
         super(var1.rowCounts.length);
         this.this$0 = var1;
      }

      ImmutableMap<C, V> getValue(int var1) {
         return this.this$0.new Row(this.this$0, var1);
      }

      @Override
      boolean isPartialView() {
         return false;
      }

      @Override
      ImmutableMap<R, Integer> keyToIndex() {
         return this.this$0.rowKeyToIndex;
      }
   }
}
