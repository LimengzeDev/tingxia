package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class TreeBasedTable<R, C, V> extends StandardRowSortedTable<R, C, V> {
   private static final long serialVersionUID = 0L;
   private final Comparator<? super C> columnComparator;

   TreeBasedTable(Comparator<? super R> var1, Comparator<? super C> var2) {
      super(new TreeMap<>(var1), new TreeBasedTable.Factory<>(var2));
      this.columnComparator = var2;
   }

   public static <R extends Comparable, C extends Comparable, V> TreeBasedTable<R, C, V> create() {
      return new TreeBasedTable<>(Ordering.natural(), Ordering.natural());
   }

   public static <R, C, V> TreeBasedTable<R, C, V> create(TreeBasedTable<R, C, ? extends V> var0) {
      TreeBasedTable var1 = new TreeBasedTable(var0.rowComparator(), var0.columnComparator());
      var1.putAll(var0);
      return var1;
   }

   public static <R, C, V> TreeBasedTable<R, C, V> create(Comparator<? super R> var0, Comparator<? super C> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new TreeBasedTable<>(var0, var1);
   }

   @Deprecated
   public Comparator<? super C> columnComparator() {
      return this.columnComparator;
   }

   @Override
   Iterator<C> createColumnKeyIterator() {
      Comparator var1 = this.columnComparator();
      return new AbstractIterator<C>(this, Iterators.mergeSorted(Iterables.transform(this.backingMap.values(), new Function<Map<C, V>, Iterator<C>>(this) {
         public Iterator<C> apply(Map<C, V> var1) {
            return var1.keySet().iterator();
         }
      }), var1), var1) {
         @CheckForNull
         C lastValue;
         final Comparator val$comparator;
         final Iterator val$merged;

         {
            this.val$merged = var2;
            this.val$comparator = var3;
         }

         @CheckForNull
         @Override
         protected C computeNext() {
            while (this.val$merged.hasNext()) {
               Object var3 = this.val$merged.next();
               Object var2 = this.lastValue;
               boolean var1;
               if (var2 != null && this.val$comparator.compare(var3, var2) == 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  this.lastValue = (C)var3;
                  return (C)var3;
               }
            }

            this.lastValue = null;
            return (C)this.endOfData();
         }
      };
   }

   public SortedMap<C, V> row(R var1) {
      return new TreeBasedTable.TreeRow(this, var1);
   }

   @Deprecated
   public Comparator<? super R> rowComparator() {
      Comparator var1 = this.rowKeySet().comparator();
      Objects.requireNonNull(var1);
      return var1;
   }

   @Override
   public SortedSet<R> rowKeySet() {
      return super.rowKeySet();
   }

   @Override
   public SortedMap<R, Map<C, V>> rowMap() {
      return super.rowMap();
   }

   private static class Factory<C, V> implements Supplier<TreeMap<C, V>>, Serializable {
      private static final long serialVersionUID = 0L;
      final Comparator<? super C> comparator;

      Factory(Comparator<? super C> var1) {
         this.comparator = var1;
      }

      public TreeMap<C, V> get() {
         return new TreeMap<>(this.comparator);
      }
   }

   private class TreeRow extends StandardTable<R, C, V>.Row implements SortedMap<C, V> {
      @CheckForNull
      final C lowerBound;
      final TreeBasedTable this$0;
      @CheckForNull
      final C upperBound;
      @CheckForNull
      transient SortedMap<C, V> wholeRow;

      TreeRow(R var1, Object var2) {
         this(var1, var2, null, null);
      }

      TreeRow(R var1, @CheckForNull C var2, @CheckForNull C var3, Object var4) {
         super(var1, var2);
         this.this$0 = var1;
         this.lowerBound = (C)var3;
         this.upperBound = (C)var4;
         boolean var5;
         if (var3 != null && var4 != null && this.compare(var3, var4) > 0) {
            var5 = false;
         } else {
            var5 = true;
         }

         Preconditions.checkArgument(var5);
      }

      @Override
      public Comparator<? super C> comparator() {
         return this.this$0.columnComparator();
      }

      int compare(Object var1, Object var2) {
         return this.comparator().compare(var1, var2);
      }

      @CheckForNull
      SortedMap<C, V> computeBackingRowMap() {
         this.updateWholeRowField();
         SortedMap var2 = this.wholeRow;
         if (var2 != null) {
            Object var3 = this.lowerBound;
            SortedMap var1 = var2;
            if (var3 != null) {
               var1 = var2.tailMap(var3);
            }

            var3 = this.upperBound;
            var2 = var1;
            if (var3 != null) {
               var2 = var1.headMap(var3);
            }

            return var2;
         } else {
            return null;
         }
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         boolean var2;
         if (this.rangeContains(var1) && super.containsKey(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public C firstKey() {
         this.updateBackingRowMapField();
         if (this.backingRowMap != null) {
            return ((SortedMap)this.backingRowMap).firstKey();
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public SortedMap<C, V> headMap(C var1) {
         Preconditions.checkArgument(this.rangeContains(Preconditions.checkNotNull(var1)));
         return this.this$0.new TreeRow(this.this$0, this.rowKey, (R)this.lowerBound, var1);
      }

      public SortedSet<C> keySet() {
         return new Maps.SortedKeySet<>(this);
      }

      @Override
      public C lastKey() {
         this.updateBackingRowMapField();
         if (this.backingRowMap != null) {
            return ((SortedMap)this.backingRowMap).lastKey();
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      void maintainEmptyInvariant() {
         this.updateWholeRowField();
         SortedMap var1 = this.wholeRow;
         if (var1 != null && var1.isEmpty()) {
            this.this$0.backingMap.remove(this.rowKey);
            this.wholeRow = null;
            this.backingRowMap = null;
         }
      }

      @CheckForNull
      @Override
      public V put(C var1, V var2) {
         Preconditions.checkArgument(this.rangeContains(Preconditions.checkNotNull(var1)));
         return (V)super.put(var1, (V)var2);
      }

      boolean rangeContains(@CheckForNull Object var1) {
         if (var1 != null) {
            Object var3 = this.lowerBound;
            if (var3 == null || this.compare(var3, var1) <= 0) {
               var3 = this.upperBound;
               if (var3 == null || this.compare(var3, var1) > 0) {
                  return true;
               }
            }
         }

         return false;
      }

      @Override
      public SortedMap<C, V> subMap(C var1, C var2) {
         boolean var3;
         if (this.rangeContains(Preconditions.checkNotNull(var1)) && this.rangeContains(Preconditions.checkNotNull(var2))) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3);
         return this.this$0.new TreeRow(this.this$0, this.rowKey, (R)var1, var2);
      }

      @Override
      public SortedMap<C, V> tailMap(C var1) {
         Preconditions.checkArgument(this.rangeContains(Preconditions.checkNotNull(var1)));
         return this.this$0.new TreeRow(this.this$0, this.rowKey, (R)var1, this.upperBound);
      }

      void updateWholeRowField() {
         SortedMap var1 = this.wholeRow;
         if (var1 == null || var1.isEmpty() && this.this$0.backingMap.containsKey(this.rowKey)) {
            this.wholeRow = (SortedMap<C, V>)this.this$0.backingMap.get(this.rowKey);
         }
      }
   }
}
