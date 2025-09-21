package com.google.common.collect;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Map;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@DoNotMock("Use Maps.difference")
public interface MapDifference<K, V> {
   boolean areEqual();

   Map<K, MapDifference.ValueDifference<V>> entriesDiffering();

   Map<K, V> entriesInCommon();

   Map<K, V> entriesOnlyOnLeft();

   Map<K, V> entriesOnlyOnRight();

   @Override
   boolean equals(@CheckForNull Object var1);

   @Override
   int hashCode();

   @DoNotMock("Use Maps.difference")
   public interface ValueDifference<V> {
      @Override
      boolean equals(@CheckForNull Object var1);

      @Override
      int hashCode();

      @ParametricNullness
      V leftValue();

      @ParametricNullness
      V rightValue();
   }
}
