package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class StandardTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {
   private static final long serialVersionUID = 0L;
   @GwtTransient
   final Map<R, Map<C, V>> backingMap;
   @CheckForNull
   private transient Set<C> columnKeySet;
   @CheckForNull
   private transient StandardTable<R, C, V>.ColumnMap columnMap;
   @GwtTransient
   final Supplier<? extends Map<C, V>> factory;
   @CheckForNull
   private transient Map<R, Map<C, V>> rowMap;

   StandardTable(Map<R, Map<C, V>> var1, Supplier<? extends Map<C, V>> var2) {
      this.backingMap = var1;
      this.factory = var2;
   }

   private boolean containsMapping(@CheckForNull Object var1, @CheckForNull Object var2, @CheckForNull Object var3) {
      boolean var4;
      if (var3 != null && var3.equals(this.get(var1, var2))) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private Map<C, V> getOrCreate(R var1) {
      Map var3 = this.backingMap.get(var1);
      Map var2 = var3;
      if (var3 == null) {
         var2 = this.factory.get();
         this.backingMap.put((R)var1, var2);
      }

      return var2;
   }

   private Map<R, V> removeColumn(@CheckForNull Object var1) {
      LinkedHashMap var3 = new LinkedHashMap();
      Iterator var2 = this.backingMap.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var4 = (Entry)var2.next();
         Object var5 = ((Map)var4.getValue()).remove(var1);
         if (var5 != null) {
            var3.put(var4.getKey(), var5);
            if (((Map)var4.getValue()).isEmpty()) {
               var2.remove();
            }
         }
      }

      return var3;
   }

   private boolean removeMapping(@CheckForNull Object var1, @CheckForNull Object var2, @CheckForNull Object var3) {
      if (this.containsMapping(var1, var2, var3)) {
         this.remove(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   @Override
   Iterator<Table.Cell<R, C, V>> cellIterator() {
      return new StandardTable.CellIterator(this);
   }

   @Override
   public Set<Table.Cell<R, C, V>> cellSet() {
      return super.cellSet();
   }

   @Override
   public void clear() {
      this.backingMap.clear();
   }

   @Override
   public Map<R, V> column(C var1) {
      return new StandardTable.Column(this, var1);
   }

   @Override
   public Set<C> columnKeySet() {
      Set var2 = this.columnKeySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new StandardTable.ColumnKeySet(this);
         this.columnKeySet = (Set<C>)var1;
      }

      return (Set<C>)var1;
   }

   @Override
   public Map<C, Map<R, V>> columnMap() {
      StandardTable.ColumnMap var2 = this.columnMap;
      StandardTable.ColumnMap var1 = var2;
      if (var2 == null) {
         var1 = new StandardTable.ColumnMap(this);
         this.columnMap = var1;
      }

      return var1;
   }

   @Override
   public boolean contains(@CheckForNull Object var1, @CheckForNull Object var2) {
      boolean var3;
      if (var1 != null && var2 != null && super.contains(var1, var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public boolean containsColumn(@CheckForNull Object var1) {
      if (var1 == null) {
         return false;
      } else {
         Iterator var2 = this.backingMap.values().iterator();

         while (var2.hasNext()) {
            if (Maps.safeContainsKey((Map<?, ?>)var2.next(), var1)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean containsRow(@CheckForNull Object var1) {
      boolean var2;
      if (var1 != null && Maps.safeContainsKey(this.backingMap, var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      boolean var2;
      if (var1 != null && super.containsValue(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   Iterator<C> createColumnKeyIterator() {
      return new StandardTable.ColumnKeyIterator(this);
   }

   Map<R, Map<C, V>> createRowMap() {
      return new StandardTable.RowMap(this);
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1, @CheckForNull Object var2) {
      if (var1 != null && var2 != null) {
         var1 = super.get(var1, var2);
      } else {
         var1 = null;
      }

      return (V)var1;
   }

   @Override
   public boolean isEmpty() {
      return this.backingMap.isEmpty();
   }

   @CheckForNull
   @Override
   public V put(R var1, C var2, V var3) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Preconditions.checkNotNull(var3);
      return this.getOrCreate((R)var1).put((C)var2, (V)var3);
   }

   @CheckForNull
   @Override
   public V remove(@CheckForNull Object var1, @CheckForNull Object var2) {
      if (var1 != null && var2 != null) {
         Map var3 = Maps.safeGet(this.backingMap, var1);
         if (var3 == null) {
            return null;
         } else {
            var2 = var3.remove(var2);
            if (var3.isEmpty()) {
               this.backingMap.remove(var1);
            }

            return (V)var2;
         }
      } else {
         return null;
      }
   }

   @Override
   public Map<C, V> row(R var1) {
      return new StandardTable.Row(this, var1);
   }

   @Override
   public Set<R> rowKeySet() {
      return this.rowMap().keySet();
   }

   @Override
   public Map<R, Map<C, V>> rowMap() {
      Map var2 = this.rowMap;
      Map var1 = var2;
      if (var2 == null) {
         var1 = this.createRowMap();
         this.rowMap = var1;
      }

      return var1;
   }

   @Override
   public int size() {
      Iterator var2 = this.backingMap.values().iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((Map)var2.next()).size();
      }

      return var1;
   }

   @Override
   public Collection<V> values() {
      return super.values();
   }

   private class CellIterator implements Iterator<Table.Cell<R, C, V>> {
      Iterator<Entry<C, V>> columnIterator;
      @CheckForNull
      Entry<R, Map<C, V>> rowEntry;
      final Iterator<Entry<R, Map<C, V>>> rowIterator;
      final StandardTable this$0;

      private CellIterator(StandardTable var1) {
         this.this$0 = var1;
         this.rowIterator = var1.backingMap.entrySet().iterator();
         this.columnIterator = Iterators.emptyModifiableIterator();
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (!this.rowIterator.hasNext() && !this.columnIterator.hasNext()) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public Table.Cell<R, C, V> next() {
         if (!this.columnIterator.hasNext()) {
            Entry var1 = this.rowIterator.next();
            this.rowEntry = var1;
            this.columnIterator = ((Map)var1.getValue()).entrySet().iterator();
         }

         Objects.requireNonNull(this.rowEntry);
         Entry var2 = this.columnIterator.next();
         return Tables.immutableCell(this.rowEntry.getKey(), (C)var2.getKey(), (V)var2.getValue());
      }

      @Override
      public void remove() {
         this.columnIterator.remove();
         Entry var1 = this.rowEntry;
         Objects.requireNonNull(var1);
         if (((Map)var1.getValue()).isEmpty()) {
            this.rowIterator.remove();
            this.rowEntry = null;
         }
      }
   }

   private class Column extends Maps.ViewCachingAbstractMap<R, V> {
      final C columnKey;
      final StandardTable this$0;

      Column(C var1, Object var2) {
         this.this$0 = var1;
         this.columnKey = Preconditions.checkNotNull((C)var2);
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return this.this$0.contains(var1, this.columnKey);
      }

      @Override
      Set<Entry<R, V>> createEntrySet() {
         return new StandardTable.Column.EntrySet(this);
      }

      @Override
      Set<R> createKeySet() {
         return new StandardTable.Column.KeySet(this);
      }

      @Override
      Collection<V> createValues() {
         return new StandardTable.Column.Values(this);
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1) {
         return (V)this.this$0.get(var1, this.columnKey);
      }

      @CheckForNull
      @Override
      public V put(R var1, V var2) {
         return (V)this.this$0.put(var1, this.columnKey, var2);
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object var1) {
         return (V)this.this$0.remove(var1, this.columnKey);
      }

      boolean removeFromColumnIf(Predicate<? super Entry<R, V>> var1) {
         Iterator var5 = this.this$0.backingMap.entrySet().iterator();
         boolean var2 = false;

         while (var5.hasNext()) {
            Entry var6 = (Entry)var5.next();
            Map var4 = (Map)var6.getValue();
            Object var7 = var4.get(this.columnKey);
            if (var7 != null && var1.apply(Maps.immutableEntry(var6.getKey(), var7))) {
               var4.remove(this.columnKey);
               boolean var3 = true;
               var2 = var3;
               if (var4.isEmpty()) {
                  var5.remove();
                  var2 = var3;
               }
            }
         }

         return var2;
      }

      private class EntrySet extends Sets.ImprovedAbstractSet<Entry<R, V>> {
         final StandardTable.Column this$1;

         private EntrySet(StandardTable.Column var1) {
            this.this$1 = var1;
         }

         @Override
         public void clear() {
            this.this$1.removeFromColumnIf(Predicates.alwaysTrue());
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            if (var1 instanceof Entry) {
               var1 = var1;
               return this.this$1.this$0.containsMapping(var1.getKey(), this.this$1.columnKey, var1.getValue());
            } else {
               return false;
            }
         }

         @Override
         public boolean isEmpty() {
            return this.this$1.this$0.containsColumn(this.this$1.columnKey) ^ true;
         }

         @Override
         public Iterator<Entry<R, V>> iterator() {
            return this.this$1.new EntrySetIterator(this.this$1);
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            if (var1 instanceof Entry) {
               var1 = var1;
               return this.this$1.this$0.removeMapping(var1.getKey(), this.this$1.columnKey, var1.getValue());
            } else {
               return false;
            }
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            return this.this$1.removeFromColumnIf(Predicates.not(Predicates.in(var1)));
         }

         @Override
         public int size() {
            Iterator var2 = this.this$1.this$0.backingMap.values().iterator();
            int var1 = 0;

            while (var2.hasNext()) {
               if (((Map)var2.next()).containsKey(this.this$1.columnKey)) {
                  var1++;
               }
            }

            return var1;
         }
      }

      private class EntrySetIterator extends AbstractIterator<Entry<R, V>> {
         final Iterator<Entry<R, Map<C, V>>> iterator;
         final StandardTable.Column this$1;

         private EntrySetIterator(StandardTable.Column var1) {
            this.this$1 = var1;
            this.iterator = var1.this$0.backingMap.entrySet().iterator();
         }

         @CheckForNull
         protected Entry<R, V> computeNext() {
            while (this.iterator.hasNext()) {
               Entry var1 = this.iterator.next();
               if (((Map)var1.getValue()).containsKey(this.this$1.columnKey)) {
                  return new StandardTable$Column$EntrySetIterator$1EntryImpl(this, var1);
               }
            }

            return this.endOfData();
         }
      }

      private class KeySet extends Maps.KeySet<R, V> {
         final StandardTable.Column this$1;

         KeySet(StandardTable.Column var1) {
            super(var1);
            this.this$1 = var1;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            return this.this$1.this$0.contains(var1, this.this$1.columnKey);
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            boolean var2;
            if (this.this$1.this$0.remove(var1, this.this$1.columnKey) != null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            return this.this$1.removeFromColumnIf(Maps.keyPredicateOnEntries(Predicates.not(Predicates.in(var1))));
         }
      }

      private class Values extends Maps.Values<R, V> {
         final StandardTable.Column this$1;

         Values(StandardTable.Column var1) {
            super(var1);
            this.this$1 = var1;
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            boolean var2;
            if (var1 != null && this.this$1.removeFromColumnIf(Maps.valuePredicateOnEntries(Predicates.equalTo((V)var1)))) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @Override
         public boolean removeAll(Collection<?> var1) {
            return this.this$1.removeFromColumnIf(Maps.valuePredicateOnEntries(Predicates.in(var1)));
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            return this.this$1.removeFromColumnIf(Maps.valuePredicateOnEntries(Predicates.not(Predicates.in(var1))));
         }
      }
   }

   private class ColumnKeyIterator extends AbstractIterator<C> {
      Iterator<Entry<C, V>> entryIterator;
      final Iterator<Map<C, V>> mapIterator;
      final Map<C, V> seen;
      final StandardTable this$0;

      private ColumnKeyIterator(StandardTable var1) {
         this.this$0 = var1;
         this.seen = (Map<C, V>)var1.factory.get();
         this.mapIterator = var1.backingMap.values().iterator();
         this.entryIterator = Iterators.emptyIterator();
      }

      @CheckForNull
      @Override
      protected C computeNext() {
         while (true) {
            if (this.entryIterator.hasNext()) {
               Entry var1 = this.entryIterator.next();
               if (!this.seen.containsKey(var1.getKey())) {
                  this.seen.put((C)var1.getKey(), (V)var1.getValue());
                  return (C)var1.getKey();
               }
            } else {
               if (!this.mapIterator.hasNext()) {
                  return (C)this.endOfData();
               }

               this.entryIterator = this.mapIterator.next().entrySet().iterator();
            }
         }
      }
   }

   private class ColumnKeySet extends StandardTable<R, C, V>.TableSet<C> {
      final StandardTable this$0;

      private ColumnKeySet(StandardTable var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.this$0.containsColumn(var1);
      }

      @Override
      public Iterator<C> iterator() {
         return this.this$0.createColumnKeyIterator();
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         boolean var2 = false;
         if (var1 == null) {
            return false;
         } else {
            Iterator var4 = this.this$0.backingMap.values().iterator();

            while (var4.hasNext()) {
               Map var5 = (Map)var4.next();
               if (var5.keySet().remove(var1)) {
                  boolean var3 = true;
                  var2 = var3;
                  if (var5.isEmpty()) {
                     var4.remove();
                     var2 = var3;
                  }
               }
            }

            return var2;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         Preconditions.checkNotNull(var1);
         Iterator var4 = this.this$0.backingMap.values().iterator();
         boolean var2 = false;

         while (var4.hasNext()) {
            Map var5 = (Map)var4.next();
            if (Iterators.removeAll(var5.keySet().iterator(), var1)) {
               boolean var3 = true;
               var2 = var3;
               if (var5.isEmpty()) {
                  var4.remove();
                  var2 = var3;
               }
            }
         }

         return var2;
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         Preconditions.checkNotNull(var1);
         Iterator var4 = this.this$0.backingMap.values().iterator();
         boolean var2 = false;

         while (var4.hasNext()) {
            Map var5 = (Map)var4.next();
            if (var5.keySet().retainAll(var1)) {
               boolean var3 = true;
               var2 = var3;
               if (var5.isEmpty()) {
                  var4.remove();
                  var2 = var3;
               }
            }
         }

         return var2;
      }

      @Override
      public int size() {
         return Iterators.size(this.iterator());
      }
   }

   private class ColumnMap extends Maps.ViewCachingAbstractMap<C, Map<R, V>> {
      final StandardTable this$0;

      private ColumnMap(StandardTable var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return this.this$0.containsColumn(var1);
      }

      @Override
      public Set<Entry<C, Map<R, V>>> createEntrySet() {
         return new StandardTable.ColumnMap.ColumnMapEntrySet(this);
      }

      @Override
      Collection<Map<R, V>> createValues() {
         return new StandardTable.ColumnMap.ColumnMapValues(this);
      }

      @CheckForNull
      public Map<R, V> get(@CheckForNull Object var1) {
         if (this.this$0.containsColumn(var1)) {
            StandardTable var2 = this.this$0;
            Objects.requireNonNull(var1);
            var1 = var2.column(var1);
         } else {
            var1 = null;
         }

         return var1;
      }

      @Override
      public Set<C> keySet() {
         return this.this$0.columnKeySet();
      }

      @CheckForNull
      public Map<R, V> remove(@CheckForNull Object var1) {
         if (this.this$0.containsColumn(var1)) {
            var1 = this.this$0.removeColumn(var1);
         } else {
            var1 = null;
         }

         return var1;
      }

      class ColumnMapEntrySet extends StandardTable<R, C, V>.TableSet<Entry<C, Map<R, V>>> {
         final StandardTable.ColumnMap this$1;

         ColumnMapEntrySet(StandardTable.ColumnMap var1) {
            super(var1.this$0);
            this.this$1 = var1;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            if (var1 instanceof Entry) {
               var1 = var1;
               if (this.this$1.this$0.containsColumn(var1.getKey())) {
                  Map var2 = this.this$1.get(var1.getKey());
                  Objects.requireNonNull(var2);
                  return var2.equals(var1.getValue());
               }
            }

            return false;
         }

         @Override
         public Iterator<Entry<C, Map<R, V>>> iterator() {
            return Maps.asMapEntryIterator(this.this$1.this$0.columnKeySet(), new Function<C, Map<R, V>>(this) {
               final StandardTable.ColumnMap.ColumnMapEntrySet this$2;

               {
                  this.this$2 = var1;
               }

               public Map<R, V> apply(C var1) {
                  return this.this$2.this$1.this$0.column(var1);
               }
            });
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            if (this.contains(var1) && var1 instanceof Entry) {
               var1 = var1;
               this.this$1.this$0.removeColumn(var1.getKey());
               return true;
            } else {
               return false;
            }
         }

         @Override
         public boolean removeAll(Collection<?> var1) {
            Preconditions.checkNotNull(var1);
            return Sets.removeAllImpl(this, var1.iterator());
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            Preconditions.checkNotNull(var1);
            Iterator var4 = Lists.newArrayList(this.this$1.this$0.columnKeySet().iterator()).iterator();
            boolean var2 = false;

            while (var4.hasNext()) {
               Object var3 = var4.next();
               if (!var1.contains(Maps.immutableEntry(var3, this.this$1.this$0.column(var3)))) {
                  this.this$1.this$0.removeColumn(var3);
                  var2 = true;
               }
            }

            return var2;
         }

         @Override
         public int size() {
            return this.this$1.this$0.columnKeySet().size();
         }
      }

      private class ColumnMapValues extends Maps.Values<C, Map<R, V>> {
         final StandardTable.ColumnMap this$1;

         ColumnMapValues(StandardTable.ColumnMap var1) {
            super(var1);
            this.this$1 = var1;
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            for (Entry var2 : this.this$1.entrySet()) {
               if (((Map)var2.getValue()).equals(var1)) {
                  this.this$1.this$0.removeColumn(var2.getKey());
                  return true;
               }
            }

            return false;
         }

         @Override
         public boolean removeAll(Collection<?> var1) {
            Preconditions.checkNotNull(var1);
            Iterator var3 = Lists.newArrayList(this.this$1.this$0.columnKeySet().iterator()).iterator();
            boolean var2 = false;

            while (var3.hasNext()) {
               Object var4 = var3.next();
               if (var1.contains(this.this$1.this$0.column(var4))) {
                  this.this$1.this$0.removeColumn(var4);
                  var2 = true;
               }
            }

            return var2;
         }

         @Override
         public boolean retainAll(Collection<?> var1) {
            Preconditions.checkNotNull(var1);
            Iterator var3 = Lists.newArrayList(this.this$1.this$0.columnKeySet().iterator()).iterator();
            boolean var2 = false;

            while (var3.hasNext()) {
               Object var4 = var3.next();
               if (!var1.contains(this.this$1.this$0.column(var4))) {
                  this.this$1.this$0.removeColumn(var4);
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }

   class Row extends Maps.IteratorBasedAbstractMap<C, V> {
      @CheckForNull
      Map<C, V> backingRowMap;
      final R rowKey;
      final StandardTable this$0;

      Row(R var1, Object var2) {
         this.this$0 = var1;
         this.rowKey = Preconditions.checkNotNull((R)var2);
      }

      @Override
      public void clear() {
         this.updateBackingRowMapField();
         Map var1 = this.backingRowMap;
         if (var1 != null) {
            var1.clear();
         }

         this.maintainEmptyInvariant();
      }

      @CheckForNull
      Map<C, V> computeBackingRowMap() {
         return this.this$0.backingMap.get(this.rowKey);
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         this.updateBackingRowMapField();
         if (var1 != null) {
            Map var3 = this.backingRowMap;
            if (var3 != null && Maps.safeContainsKey(var3, var1)) {
               return true;
            }
         }

         return false;
      }

      @Override
      Iterator<Entry<C, V>> entryIterator() {
         this.updateBackingRowMapField();
         Map var1 = this.backingRowMap;
         return var1 == null ? Iterators.emptyModifiableIterator() : new Iterator<Entry<C, V>>(this, var1.entrySet().iterator()) {
            final StandardTable.Row this$1;
            final Iterator val$iterator;

            {
               this.this$1 = var1;
               this.val$iterator = var2;
            }

            @Override
            public boolean hasNext() {
               return this.val$iterator.hasNext();
            }

            public Entry<C, V> next() {
               return this.this$1.wrapEntry((Entry<C, V>)this.val$iterator.next());
            }

            @Override
            public void remove() {
               this.val$iterator.remove();
               this.this$1.maintainEmptyInvariant();
            }
         };
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1) {
         this.updateBackingRowMapField();
         if (var1 != null) {
            Map var2 = this.backingRowMap;
            if (var2 != null) {
               return Maps.safeGet(var2, var1);
            }
         }

         return null;
      }

      void maintainEmptyInvariant() {
         this.updateBackingRowMapField();
         Map var1 = this.backingRowMap;
         if (var1 != null && var1.isEmpty()) {
            this.this$0.backingMap.remove(this.rowKey);
            this.backingRowMap = null;
         }
      }

      @CheckForNull
      @Override
      public V put(C var1, V var2) {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var2);
         Map var3 = this.backingRowMap;
         return (V)(var3 != null && !var3.isEmpty() ? this.backingRowMap.put((C)var1, (V)var2) : this.this$0.put(this.rowKey, var1, var2));
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object var1) {
         this.updateBackingRowMapField();
         Map var2 = this.backingRowMap;
         if (var2 == null) {
            return null;
         } else {
            var1 = Maps.safeRemove(var2, var1);
            this.maintainEmptyInvariant();
            return (V)var1;
         }
      }

      @Override
      public int size() {
         this.updateBackingRowMapField();
         Map var2 = this.backingRowMap;
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.size();
         }

         return var1;
      }

      final void updateBackingRowMapField() {
         Map var1 = this.backingRowMap;
         if (var1 == null || var1.isEmpty() && this.this$0.backingMap.containsKey(this.rowKey)) {
            this.backingRowMap = this.computeBackingRowMap();
         }
      }

      Entry<C, V> wrapEntry(Entry<C, V> var1) {
         return new ForwardingMapEntry<C, V>(this, var1) {
            final Entry val$entry;

            {
               this.val$entry = var2;
            }

            @Override
            protected Entry<C, V> delegate() {
               return this.val$entry;
            }

            @Override
            public boolean equals(@CheckForNull Object var1) {
               return this.standardEquals(var1);
            }

            @Override
            public V setValue(V var1) {
               return (V)super.setValue(Preconditions.checkNotNull((V)var1));
            }
         };
      }
   }

   class RowMap extends Maps.ViewCachingAbstractMap<R, Map<C, V>> {
      final StandardTable this$0;

      RowMap(StandardTable var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return this.this$0.containsRow(var1);
      }

      @Override
      protected Set<Entry<R, Map<C, V>>> createEntrySet() {
         return new StandardTable.RowMap.EntrySet(this);
      }

      @CheckForNull
      public Map<C, V> get(@CheckForNull Object var1) {
         if (this.this$0.containsRow(var1)) {
            StandardTable var2 = this.this$0;
            Objects.requireNonNull(var1);
            var1 = var2.row(var1);
         } else {
            var1 = null;
         }

         return var1;
      }

      @CheckForNull
      public Map<C, V> remove(@CheckForNull Object var1) {
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = this.this$0.backingMap.remove(var1);
         }

         return var1;
      }

      class EntrySet extends StandardTable<R, C, V>.TableSet<Entry<R, Map<C, V>>> {
         final StandardTable.RowMap this$1;

         EntrySet(StandardTable.RowMap var1) {
            super(var1.this$0);
            this.this$1 = var1;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            boolean var4 = var1 instanceof Entry;
            boolean var3 = false;
            boolean var2 = var3;
            if (var4) {
               var1 = var1;
               var2 = var3;
               if (var1.getKey() != null) {
                  var2 = var3;
                  if (var1.getValue() instanceof Map) {
                     var2 = var3;
                     if (Collections2.safeContains(this.this$1.this$0.backingMap.entrySet(), var1)) {
                        var2 = true;
                     }
                  }
               }
            }

            return var2;
         }

         @Override
         public Iterator<Entry<R, Map<C, V>>> iterator() {
            return Maps.asMapEntryIterator(this.this$1.this$0.backingMap.keySet(), new Function<R, Map<C, V>>(this) {
               final StandardTable.RowMap.EntrySet this$2;

               {
                  this.this$2 = var1;
               }

               public Map<C, V> apply(R var1) {
                  return this.this$2.this$1.this$0.row(var1);
               }
            });
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            boolean var4 = var1 instanceof Entry;
            boolean var3 = false;
            boolean var2 = var3;
            if (var4) {
               var1 = var1;
               var2 = var3;
               if (var1.getKey() != null) {
                  var2 = var3;
                  if (var1.getValue() instanceof Map) {
                     var2 = var3;
                     if (this.this$1.this$0.backingMap.entrySet().remove(var1)) {
                        var2 = true;
                     }
                  }
               }
            }

            return var2;
         }

         @Override
         public int size() {
            return this.this$1.this$0.backingMap.size();
         }
      }
   }

   private abstract class TableSet<T> extends Sets.ImprovedAbstractSet<T> {
      final StandardTable this$0;

      private TableSet(StandardTable var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.backingMap.clear();
      }

      @Override
      public boolean isEmpty() {
         return this.this$0.backingMap.isEmpty();
      }
   }
}
