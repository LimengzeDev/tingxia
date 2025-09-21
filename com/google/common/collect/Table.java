package com.google.common.collect;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@DoNotMock("Use ImmutableTable, HashBasedTable, or another implementation")
public interface Table<R, C, V> {
   Set<Table.Cell<R, C, V>> cellSet();

   void clear();

   Map<R, V> column(@ParametricNullness C var1);

   Set<C> columnKeySet();

   Map<C, Map<R, V>> columnMap();

   boolean contains(@CheckForNull Object var1, @CheckForNull Object var2);

   boolean containsColumn(@CheckForNull Object var1);

   boolean containsRow(@CheckForNull Object var1);

   boolean containsValue(@CheckForNull Object var1);

   @Override
   boolean equals(@CheckForNull Object var1);

   @CheckForNull
   V get(@CheckForNull Object var1, @CheckForNull Object var2);

   @Override
   int hashCode();

   boolean isEmpty();

   @CheckForNull
   V put(@ParametricNullness R var1, @ParametricNullness C var2, @ParametricNullness V var3);

   void putAll(Table<? extends R, ? extends C, ? extends V> var1);

   @CheckForNull
   V remove(@CheckForNull Object var1, @CheckForNull Object var2);

   Map<C, V> row(@ParametricNullness R var1);

   Set<R> rowKeySet();

   Map<R, Map<C, V>> rowMap();

   int size();

   Collection<V> values();

   public interface Cell<R, C, V> {
      @Override
      boolean equals(@CheckForNull Object var1);

      @ParametricNullness
      C getColumnKey();

      @ParametricNullness
      R getRowKey();

      @ParametricNullness
      V getValue();

      @Override
      int hashCode();
   }
}
