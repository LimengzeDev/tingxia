package com.google.common.collect;

import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractTable<R, C, V> implements Table<R, C, V> {
   @LazyInit
   @CheckForNull
   private transient Set<Table.Cell<R, C, V>> cellSet;
   @LazyInit
   @CheckForNull
   private transient Collection<V> values;

   abstract Iterator<Table.Cell<R, C, V>> cellIterator();

   @Override
   public Set<Table.Cell<R, C, V>> cellSet() {
      Set var2 = this.cellSet;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createCellSet();
         this.cellSet = var1;
      }

      return var1;
   }

   @Override
   public void clear() {
      Iterators.clear(this.cellSet().iterator());
   }

   @Override
   public Set<C> columnKeySet() {
      return this.columnMap().keySet();
   }

   @Override
   public boolean contains(@CheckForNull Object var1, @CheckForNull Object var2) {
      var1 = Maps.safeGet(this.rowMap(), var1);
      boolean var3;
      if (var1 != null && Maps.safeContainsKey(var1, var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public boolean containsColumn(@CheckForNull Object var1) {
      return Maps.safeContainsKey(this.columnMap(), var1);
   }

   @Override
   public boolean containsRow(@CheckForNull Object var1) {
      return Maps.safeContainsKey(this.rowMap(), var1);
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      Iterator var2 = this.rowMap().values().iterator();

      while (var2.hasNext()) {
         if (((Map)var2.next()).containsValue(var1)) {
            return true;
         }
      }

      return false;
   }

   Set<Table.Cell<R, C, V>> createCellSet() {
      return new AbstractTable.CellSet(this);
   }

   Collection<V> createValues() {
      return new AbstractTable.Values(this);
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      return Tables.equalsImpl(this, var1);
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1, @CheckForNull Object var2) {
      var1 = Maps.safeGet(this.rowMap(), var1);
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = Maps.safeGet(var1, var2);
      }

      return (V)var1;
   }

   @Override
   public int hashCode() {
      return this.cellSet().hashCode();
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

   @CheckForNull
   @Override
   public V put(@ParametricNullness R var1, @ParametricNullness C var2, @ParametricNullness V var3) {
      return this.row((R)var1).put((C)var2, (V)var3);
   }

   @Override
   public void putAll(Table<? extends R, ? extends C, ? extends V> var1) {
      for (Table.Cell var2 : var1.cellSet()) {
         this.put((R)var2.getRowKey(), (C)var2.getColumnKey(), (V)var2.getValue());
      }
   }

   @CheckForNull
   @Override
   public V remove(@CheckForNull Object var1, @CheckForNull Object var2) {
      var1 = Maps.safeGet(this.rowMap(), var1);
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = Maps.safeRemove(var1, var2);
      }

      return (V)var1;
   }

   @Override
   public Set<R> rowKeySet() {
      return this.rowMap().keySet();
   }

   @Override
   public String toString() {
      return this.rowMap().toString();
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

   Iterator<V> valuesIterator() {
      return new TransformedIterator<Table.Cell<R, C, V>, V>(this, this.cellSet().iterator()) {
         @ParametricNullness
         V transform(Table.Cell<R, C, V> var1) {
            return (V)var1.getValue();
         }
      };
   }

   class CellSet extends AbstractSet<Table.Cell<R, C, V>> {
      final AbstractTable this$0;

      CellSet(AbstractTable var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Table.Cell;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            Table.Cell var5 = (Table.Cell)var1;
            var1 = Maps.safeGet(this.this$0.rowMap(), var5.getRowKey());
            var2 = var3;
            if (var1 != null) {
               var2 = var3;
               if (Collections2.safeContains(var1.entrySet(), Maps.immutableEntry(var5.getColumnKey(), var5.getValue()))) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public Iterator<Table.Cell<R, C, V>> iterator() {
         return this.this$0.cellIterator();
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Table.Cell;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            Table.Cell var5 = (Table.Cell)var1;
            var1 = Maps.safeGet(this.this$0.rowMap(), var5.getRowKey());
            var2 = var3;
            if (var1 != null) {
               var2 = var3;
               if (Collections2.safeRemove(var1.entrySet(), Maps.immutableEntry(var5.getColumnKey(), var5.getValue()))) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int size() {
         return this.this$0.size();
      }
   }

   class Values extends AbstractCollection<V> {
      final AbstractTable this$0;

      Values(AbstractTable var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.this$0.containsValue(var1);
      }

      @Override
      public Iterator<V> iterator() {
         return this.this$0.valuesIterator();
      }

      @Override
      public int size() {
         return this.this$0.size();
      }
   }
}
