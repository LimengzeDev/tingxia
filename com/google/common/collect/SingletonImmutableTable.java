package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Map;

@ElementTypesAreNonnullByDefault
class SingletonImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {
   final C singleColumnKey;
   final R singleRowKey;
   final V singleValue;

   SingletonImmutableTable(Table.Cell<R, C, V> var1) {
      this((R)var1.getRowKey(), (C)var1.getColumnKey(), (V)var1.getValue());
   }

   SingletonImmutableTable(R var1, C var2, V var3) {
      this.singleRowKey = Preconditions.checkNotNull((R)var1);
      this.singleColumnKey = Preconditions.checkNotNull((C)var2);
      this.singleValue = Preconditions.checkNotNull((V)var3);
   }

   @Override
   public ImmutableMap<R, V> column(C var1) {
      Preconditions.checkNotNull(var1);
      if (this.containsColumn(var1)) {
         var1 = ImmutableMap.of(this.singleRowKey, this.singleValue);
      } else {
         var1 = ImmutableMap.of();
      }

      return var1;
   }

   @Override
   public ImmutableMap<C, Map<R, V>> columnMap() {
      return ImmutableMap.of(this.singleColumnKey, ImmutableMap.of(this.singleRowKey, this.singleValue));
   }

   @Override
   ImmutableSet<Table.Cell<R, C, V>> createCellSet() {
      return ImmutableSet.of(cellOf(this.singleRowKey, this.singleColumnKey, this.singleValue));
   }

   @Override
   ImmutableTable.SerializedForm createSerializedForm() {
      return ImmutableTable.SerializedForm.create(this, new int[]{0}, new int[]{0});
   }

   @Override
   ImmutableCollection<V> createValues() {
      return ImmutableSet.of(this.singleValue);
   }

   @Override
   public ImmutableMap<R, Map<C, V>> rowMap() {
      return ImmutableMap.of(this.singleRowKey, ImmutableMap.of(this.singleColumnKey, this.singleValue));
   }

   @Override
   public int size() {
      return 1;
   }
}
