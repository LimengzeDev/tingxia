package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class StandardRowSortedTable<R, C, V> extends StandardTable<R, C, V> implements RowSortedTable<R, C, V> {
   private static final long serialVersionUID = 0L;

   StandardRowSortedTable(SortedMap<R, Map<C, V>> var1, Supplier<? extends Map<C, V>> var2) {
      super(var1, var2);
   }

   private SortedMap<R, Map<C, V>> sortedBackingMap() {
      return (SortedMap<R, Map<C, V>>)this.backingMap;
   }

   SortedMap<R, Map<C, V>> createRowMap() {
      return new StandardRowSortedTable.RowSortedMap(this);
   }

   @Override
   public SortedSet<R> rowKeySet() {
      return (SortedSet<R>)this.rowMap().keySet();
   }

   @Override
   public SortedMap<R, Map<C, V>> rowMap() {
      return (SortedMap<R, Map<C, V>>)super.rowMap();
   }

   private class RowSortedMap extends StandardTable<R, C, V>.RowMap implements SortedMap<R, Map<C, V>> {
      final StandardRowSortedTable this$0;

      private RowSortedMap(StandardRowSortedTable var1) {
         super(var1);
         this.this$0 = var1;
      }

      @CheckForNull
      @Override
      public Comparator<? super R> comparator() {
         return this.this$0.sortedBackingMap().comparator();
      }

      SortedSet<R> createKeySet() {
         return new Maps.SortedKeySet<>(this);
      }

      @Override
      public R firstKey() {
         return (R)this.this$0.sortedBackingMap().firstKey();
      }

      @Override
      public SortedMap<R, Map<C, V>> headMap(R var1) {
         Preconditions.checkNotNull(var1);
         return (SortedMap<R, Map<C, V>>)new StandardRowSortedTable<>(this.this$0.sortedBackingMap().headMap(var1), this.this$0.factory).rowMap();
      }

      public SortedSet<R> keySet() {
         return (SortedSet<R>)super.keySet();
      }

      @Override
      public R lastKey() {
         return (R)this.this$0.sortedBackingMap().lastKey();
      }

      @Override
      public SortedMap<R, Map<C, V>> subMap(R var1, R var2) {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var2);
         return (SortedMap<R, Map<C, V>>)new StandardRowSortedTable<>(this.this$0.sortedBackingMap().subMap(var1, var2), this.this$0.factory).rowMap();
      }

      @Override
      public SortedMap<R, Map<C, V>> tailMap(R var1) {
         Preconditions.checkNotNull(var1);
         return (SortedMap<R, Map<C, V>>)new StandardRowSortedTable<>(this.this$0.sortedBackingMap().tailMap(var1), this.this$0.factory).rowMap();
      }
   }
}
