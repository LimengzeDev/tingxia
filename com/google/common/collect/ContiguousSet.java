package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;
import java.util.Objects;

@ElementTypesAreNonnullByDefault
public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {
   final DiscreteDomain<C> domain;

   ContiguousSet(DiscreteDomain<C> var1) {
      super(Ordering.natural());
      this.domain = var1;
   }

   @Deprecated
   public static <E> ImmutableSortedSet.Builder<E> builder() {
      throw new UnsupportedOperationException();
   }

   public static ContiguousSet<Integer> closed(int var0, int var1) {
      return create(Range.closed(var0, var1), DiscreteDomain.integers());
   }

   public static ContiguousSet<Long> closed(long var0, long var2) {
      return create(Range.closed(var0, var2), DiscreteDomain.longs());
   }

   public static ContiguousSet<Integer> closedOpen(int var0, int var1) {
      return create(Range.closedOpen(var0, var1), DiscreteDomain.integers());
   }

   public static ContiguousSet<Long> closedOpen(long var0, long var2) {
      return create(Range.closedOpen(var0, var2), DiscreteDomain.longs());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static <C extends Comparable> ContiguousSet<C> create(Range<C> var0, DiscreteDomain<C> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);

      Range var5;
      label47: {
         NoSuchElementException var10000;
         label51: {
            Range var4;
            label45: {
               try {
                  if (!var0.hasLowerBound()) {
                     var4 = var0.intersection(Range.atLeast((C)var1.minValue()));
                     break label45;
                  }
               } catch (NoSuchElementException var7) {
                  var10000 = var7;
                  boolean var10001 = false;
                  break label51;
               }

               var4 = var0;
            }

            var5 = var4;

            try {
               if (!var0.hasUpperBound()) {
                  var5 = var4.intersection(Range.atMost((C)var1.maxValue()));
               }
               break label47;
            } catch (NoSuchElementException var6) {
               var10000 = var6;
               boolean var13 = false;
            }
         }

         NoSuchElementException var8 = var10000;
         throw new IllegalArgumentException(var8);
      }

      boolean var3 = var5.isEmpty();
      boolean var2 = true;
      if (!var3) {
         Comparable var11 = var0.lowerBound.leastValueAbove(var1);
         Objects.requireNonNull(var11);
         var11 = var11;
         Comparable var9 = var0.upperBound.greatestValueBelow(var1);
         Objects.requireNonNull(var9);
         if (Range.compareOrThrow(var11, var9) <= 0) {
            var2 = false;
         }
      }

      Object var10;
      if (var2) {
         var10 = new EmptyContiguousSet(var1);
      } else {
         var10 = new RegularContiguousSet(var5, var1);
      }

      return (ContiguousSet<C>)var10;
   }

   @Override
   ImmutableSortedSet<C> createDescendingSet() {
      return new DescendingImmutableSortedSet<>(this);
   }

   public ContiguousSet<C> headSet(C var1) {
      return this.headSetImpl(Preconditions.checkNotNull((C)var1), false);
   }

   public ContiguousSet<C> headSet(C var1, boolean var2) {
      return this.headSetImpl(Preconditions.checkNotNull((C)var1), var2);
   }

   abstract ContiguousSet<C> headSetImpl(C var1, boolean var2);

   public abstract ContiguousSet<C> intersection(ContiguousSet<C> var1);

   public abstract Range<C> range();

   public abstract Range<C> range(BoundType var1, BoundType var2);

   public ContiguousSet<C> subSet(C var1, C var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      boolean var3;
      if (this.comparator().compare((C)var1, (C)var2) <= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      return this.subSetImpl((C)var1, true, (C)var2, false);
   }

   public ContiguousSet<C> subSet(C var1, boolean var2, C var3, boolean var4) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var3);
      boolean var5;
      if (this.comparator().compare((C)var1, (C)var3) <= 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);
      return this.subSetImpl((C)var1, var2, (C)var3, var4);
   }

   abstract ContiguousSet<C> subSetImpl(C var1, boolean var2, C var3, boolean var4);

   public ContiguousSet<C> tailSet(C var1) {
      return this.tailSetImpl(Preconditions.checkNotNull((C)var1), true);
   }

   public ContiguousSet<C> tailSet(C var1, boolean var2) {
      return this.tailSetImpl(Preconditions.checkNotNull((C)var1), var2);
   }

   abstract ContiguousSet<C> tailSetImpl(C var1, boolean var2);

   @Override
   public String toString() {
      return this.range().toString();
   }
}
