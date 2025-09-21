package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class ImmutableRangeMap<K extends Comparable<?>, V> implements RangeMap<K, V>, Serializable {
   private static final ImmutableRangeMap<Comparable<?>, Object> EMPTY = new ImmutableRangeMap<>(ImmutableList.of(), ImmutableList.of());
   private static final long serialVersionUID = 0L;
   private final transient ImmutableList<Range<K>> ranges;
   private final transient ImmutableList<V> values;

   ImmutableRangeMap(ImmutableList<Range<K>> var1, ImmutableList<V> var2) {
      this.ranges = var1;
      this.values = var2;
   }

   public static <K extends Comparable<?>, V> ImmutableRangeMap.Builder<K, V> builder() {
      return new ImmutableRangeMap.Builder<>();
   }

   public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> copyOf(RangeMap<K, ? extends V> var0) {
      if (var0 instanceof ImmutableRangeMap) {
         return (ImmutableRangeMap<K, V>)var0;
      } else {
         Map var2 = var0.asMapOfRanges();
         ImmutableList.Builder var4 = new ImmutableList.Builder(var2.size());
         ImmutableList.Builder var1 = new ImmutableList.Builder(var2.size());

         for (Entry var3 : var2.entrySet()) {
            var4.add((Range)var3.getKey());
            var1.add(var3.getValue());
         }

         return new ImmutableRangeMap<>(var4.build(), var1.build());
      }
   }

   public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of() {
      return (ImmutableRangeMap<K, V>)EMPTY;
   }

   public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of(Range<K> var0, V var1) {
      return new ImmutableRangeMap<>(ImmutableList.of(var0), ImmutableList.of((V)var1));
   }

   public ImmutableMap<Range<K>, V> asDescendingMapOfRanges() {
      return (ImmutableMap<Range<K>, V>)(this.ranges.isEmpty()
         ? ImmutableMap.of()
         : new ImmutableSortedMap<>(new RegularImmutableSortedSet<>(this.ranges.reverse(), Range.rangeLexOrdering().reverse()), this.values.reverse()));
   }

   public ImmutableMap<Range<K>, V> asMapOfRanges() {
      return (ImmutableMap<Range<K>, V>)(this.ranges.isEmpty()
         ? ImmutableMap.of()
         : new ImmutableSortedMap<>(new RegularImmutableSortedSet<>(this.ranges, Range.rangeLexOrdering()), this.values));
   }

   @Deprecated
   @Override
   public final void clear() {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 instanceof RangeMap) {
         var1 = var1;
         return this.asMapOfRanges().equals(var1.asMapOfRanges());
      } else {
         return false;
      }
   }

   @CheckForNull
   @Override
   public V get(K var1) {
      int var2 = SortedLists.binarySearch(
         this.ranges, Range.lowerBoundFn(), Cut.belowValue((K)var1), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER
      );
      Object var3 = null;
      if (var2 == -1) {
         return null;
      } else {
         if (this.ranges.get(var2).contains((K)var1)) {
            var3 = this.values.get(var2);
         }

         return (V)var3;
      }
   }

   @CheckForNull
   @Override
   public Entry<Range<K>, V> getEntry(K var1) {
      int var2 = SortedLists.binarySearch(
         this.ranges, Range.lowerBoundFn(), Cut.belowValue((K)var1), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER
      );
      Entry var3 = null;
      if (var2 == -1) {
         return null;
      } else {
         Range var4 = this.ranges.get(var2);
         if (var4.contains(var1)) {
            var3 = Maps.immutableEntry(var4, this.values.get(var2));
         }

         return var3;
      }
   }

   @Override
   public int hashCode() {
      return this.asMapOfRanges().hashCode();
   }

   @Deprecated
   @Override
   public final void put(Range<K> var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void putAll(RangeMap<K, V> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void putCoalescing(Range<K> var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void remove(Range<K> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public Range<K> span() {
      if (!this.ranges.isEmpty()) {
         Range var1 = this.ranges.get(0);
         ImmutableList var2 = this.ranges;
         Range var3 = (Range)var2.get(var2.size() - 1);
         return Range.create(var1.lowerBound, var3.upperBound);
      } else {
         throw new NoSuchElementException();
      }
   }

   public ImmutableRangeMap<K, V> subRangeMap(Range<K> var1) {
      if (Preconditions.checkNotNull(var1).isEmpty()) {
         return of();
      } else if (!this.ranges.isEmpty() && !var1.encloses(this.span())) {
         int var3 = SortedLists.binarySearch(
            this.ranges, Range.upperBoundFn(), var1.lowerBound, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER
         );
         int var2 = SortedLists.binarySearch(
            this.ranges, Range.lowerBoundFn(), var1.upperBound, SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER
         );
         return var3 >= var2
            ? of()
            : new ImmutableRangeMap<K, V>(
               this,
               new ImmutableList<Range<K>>(this, var2 - var3, var3, var1) {
                  final ImmutableRangeMap this$0;
                  final int val$len;
                  final int val$off;
                  final Range val$range;

                  {
                     this.this$0 = var1;
                     this.val$len = var2;
                     this.val$off = var3;
                     this.val$range = var4;
                  }

                  public Range<K> get(int var1) {
                     Preconditions.checkElementIndex(var1, this.val$len);
                     return var1 != 0 && var1 != this.val$len - 1
                        ? this.this$0.ranges.get(var1 + this.val$off)
                        : this.this$0.ranges.get(var1 + this.val$off).intersection(this.val$range);
                  }

                  @Override
                  boolean isPartialView() {
                     return true;
                  }

                  @Override
                  public int size() {
                     return this.val$len;
                  }
               },
               this.values.subList(var3, var2),
               var1,
               this
            ) {
               final ImmutableRangeMap val$outer;
               final Range val$range;

               {
                  this.val$range = var4;
                  this.val$outer = var5;
               }

               @Override
               public ImmutableRangeMap<K, V> subRangeMap(Range<K> var1) {
                  return this.val$range.isConnected(var1) ? this.val$outer.subRangeMap(var1.intersection(this.val$range)) : ImmutableRangeMap.of();
               }
            };
      } else {
         return this;
      }
   }

   @Override
   public String toString() {
      return this.asMapOfRanges().toString();
   }

   Object writeReplace() {
      return new ImmutableRangeMap.SerializedForm<>(this.asMapOfRanges());
   }

   @DoNotMock
   public static final class Builder<K extends Comparable<?>, V> {
      private final List<Entry<Range<K>, V>> entries = Lists.newArrayList();

      public ImmutableRangeMap<K, V> build() {
         Collections.sort(this.entries, Range.rangeLexOrdering().onKeys());
         ImmutableList.Builder var3 = new ImmutableList.Builder(this.entries.size());
         ImmutableList.Builder var5 = new ImmutableList.Builder(this.entries.size());

         for (int var1 = 0; var1 < this.entries.size(); var1++) {
            Range var2 = this.entries.get(var1).getKey();
            if (var1 > 0) {
               Range var4 = this.entries.get(var1 - 1).getKey();
               if (var2.isConnected(var4) && !var2.intersection(var4).isEmpty()) {
                  String var7 = String.valueOf(var4);
                  String var6 = String.valueOf(var2);
                  StringBuilder var8 = new StringBuilder(String.valueOf(var7).length() + 47 + String.valueOf(var6).length());
                  var8.append("Overlapping ranges: range ");
                  var8.append(var7);
                  var8.append(" overlaps with entry ");
                  var8.append(var6);
                  throw new IllegalArgumentException(var8.toString());
               }
            }

            var3.add(var2);
            var5.add(this.entries.get(var1).getValue());
         }

         return new ImmutableRangeMap<>(var3.build(), var5.build());
      }

      ImmutableRangeMap.Builder<K, V> combine(ImmutableRangeMap.Builder<K, V> var1) {
         this.entries.addAll(var1.entries);
         return this;
      }

      public ImmutableRangeMap.Builder<K, V> put(Range<K> var1, V var2) {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var2);
         Preconditions.checkArgument(var1.isEmpty() ^ true, "Range must not be empty, but was %s", var1);
         this.entries.add(Maps.immutableEntry(var1, (V)var2));
         return this;
      }

      public ImmutableRangeMap.Builder<K, V> putAll(RangeMap<K, ? extends V> var1) {
         for (Entry var3 : var1.asMapOfRanges().entrySet()) {
            this.put((Range<K>)var3.getKey(), (V)var3.getValue());
         }

         return this;
      }
   }

   private static class SerializedForm<K extends Comparable<?>, V> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final ImmutableMap<Range<K>, V> mapOfRanges;

      SerializedForm(ImmutableMap<Range<K>, V> var1) {
         this.mapOfRanges = var1;
      }

      Object createRangeMap() {
         ImmutableRangeMap.Builder var1 = new ImmutableRangeMap.Builder();

         for (Entry var2 : this.mapOfRanges.entrySet()) {
            var1.put((Range<K>)var2.getKey(), var2.getValue());
         }

         return var1.build();
      }

      Object readResolve() {
         return this.mapOfRanges.isEmpty() ? ImmutableRangeMap.of() : this.createRangeMap();
      }
   }
}
