package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ImmutableSortedMultiset<E> extends ImmutableSortedMultisetFauxverideShim<E> implements SortedMultiset<E> {
   @LazyInit
   @CheckForNull
   transient ImmutableSortedMultiset<E> descendingMultiset;

   ImmutableSortedMultiset() {
   }

   public static <E> ImmutableSortedMultiset<E> copyOf(Iterable<? extends E> var0) {
      return copyOf(Ordering.natural(), var0);
   }

   public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> var0, Iterable<? extends E> var1) {
      if (var1 instanceof ImmutableSortedMultiset) {
         ImmutableSortedMultiset var2 = (ImmutableSortedMultiset)var1;
         if (var0.equals(var2.comparator())) {
            if (var2.isPartialView()) {
               return copyOfSortedEntries(var0, var2.entrySet().asList());
            }

            return var2;
         }
      }

      return new ImmutableSortedMultiset.Builder<E>(var0).addAll(var1).build();
   }

   public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> var0, Iterator<? extends E> var1) {
      Preconditions.checkNotNull(var0);
      return new ImmutableSortedMultiset.Builder<E>(var0).addAll(var1).build();
   }

   public static <E> ImmutableSortedMultiset<E> copyOf(Iterator<? extends E> var0) {
      return copyOf(Ordering.natural(), var0);
   }

   public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> copyOf(E[] var0) {
      return copyOf(Ordering.natural(), Arrays.asList((E[])var0));
   }

   public static <E> ImmutableSortedMultiset<E> copyOfSorted(SortedMultiset<E> var0) {
      return copyOfSortedEntries(var0.comparator(), Lists.newArrayList(var0.entrySet()));
   }

   private static <E> ImmutableSortedMultiset<E> copyOfSortedEntries(Comparator<? super E> var0, Collection<Multiset.Entry<E>> var1) {
      if (var1.isEmpty()) {
         return emptyMultiset(var0);
      } else {
         ImmutableList.Builder var5 = new ImmutableList.Builder(var1.size());
         long[] var7 = new long[var1.size() + 1];
         Iterator var4 = var1.iterator();
         int var2 = 0;

         while (var4.hasNext()) {
            Multiset.Entry var6 = (Multiset.Entry)var4.next();
            var5.add(var6.getElement());
            int var3 = var2 + 1;
            var7[var3] = var7[var2] + (long)var6.getCount();
            var2 = var3;
         }

         return new RegularImmutableSortedMultiset<>(new RegularImmutableSortedSet<>(var5.build(), var0), var7, 0, var1.size());
      }
   }

   static <E> ImmutableSortedMultiset<E> emptyMultiset(Comparator<? super E> var0) {
      return (ImmutableSortedMultiset<E>)(Ordering.natural().equals(var0)
         ? RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET
         : new RegularImmutableSortedMultiset<>(var0));
   }

   public static <E extends Comparable<?>> ImmutableSortedMultiset.Builder<E> naturalOrder() {
      return new ImmutableSortedMultiset.Builder<>(Ordering.natural());
   }

   public static <E> ImmutableSortedMultiset<E> of() {
      return (ImmutableSortedMultiset<E>)RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
   }

   public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E var0) {
      return new RegularImmutableSortedMultiset<>((RegularImmutableSortedSet<E>)ImmutableSortedSet.<E>of((E)var0), new long[]{0L, 1L}, 0, 1);
   }

   public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E var0, E var1) {
      return copyOf(Ordering.natural(), Arrays.asList((E[])(new Comparable[]{var0, var1})));
   }

   public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E var0, E var1, E var2) {
      return copyOf(Ordering.natural(), Arrays.asList((E[])(new Comparable[]{var0, var1, var2})));
   }

   public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E var0, E var1, E var2, E var3) {
      return copyOf(Ordering.natural(), Arrays.asList((E[])(new Comparable[]{var0, var1, var2, var3})));
   }

   public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E var0, E var1, E var2, E var3, E var4) {
      return copyOf(Ordering.natural(), Arrays.asList((E[])(new Comparable[]{var0, var1, var2, var3, var4})));
   }

   public static <E extends Comparable<? super E>> ImmutableSortedMultiset<E> of(E var0, E var1, E var2, E var3, E var4, E var5, E... var6) {
      ArrayList var7 = Lists.newArrayListWithCapacity(var6.length + 6);
      Collections.addAll(var7, (E[])(new Comparable[]{var0, var1, var2, var3, var4, var5}));
      Collections.addAll(var7, (E[])var6);
      return copyOf(Ordering.natural(), var7);
   }

   public static <E> ImmutableSortedMultiset.Builder<E> orderedBy(Comparator<E> var0) {
      return new ImmutableSortedMultiset.Builder<>(var0);
   }

   public static <E extends Comparable<?>> ImmutableSortedMultiset.Builder<E> reverseOrder() {
      return new ImmutableSortedMultiset.Builder<>(Ordering.natural().reverse());
   }

   @Override
   public final Comparator<? super E> comparator() {
      return this.elementSet().comparator();
   }

   public ImmutableSortedMultiset<E> descendingMultiset() {
      ImmutableSortedMultiset var2 = this.descendingMultiset;
      Object var1 = var2;
      if (var2 == null) {
         if (this.isEmpty()) {
            var1 = emptyMultiset(Ordering.from(this.comparator()).reverse());
         } else {
            var1 = new DescendingImmutableSortedMultiset<>(this);
         }

         this.descendingMultiset = (ImmutableSortedMultiset<E>)var1;
      }

      return (ImmutableSortedMultiset<E>)var1;
   }

   public abstract ImmutableSortedSet<E> elementSet();

   public abstract ImmutableSortedMultiset<E> headMultiset(E var1, BoundType var2);

   @Deprecated
   @CheckForNull
   @Override
   public final Multiset.Entry<E> pollFirstEntry() {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @CheckForNull
   @Override
   public final Multiset.Entry<E> pollLastEntry() {
      throw new UnsupportedOperationException();
   }

   public ImmutableSortedMultiset<E> subMultiset(E var1, BoundType var2, E var3, BoundType var4) {
      boolean var5;
      if (this.comparator().compare((E)var1, (E)var3) <= 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5, "Expected lowerBound <= upperBound but %s > %s", var1, var3);
      return this.tailMultiset((E)var1, var2).headMultiset((E)var3, var4);
   }

   public abstract ImmutableSortedMultiset<E> tailMultiset(E var1, BoundType var2);

   @Override
   Object writeReplace() {
      return new ImmutableSortedMultiset.SerializedForm<>(this);
   }

   public static class Builder<E> extends ImmutableMultiset.Builder<E> {
      private final Comparator<? super E> comparator;
      private int[] counts;
      E[] elements;
      private boolean forceCopyElements;
      private int length;

      public Builder(Comparator<? super E> var1) {
         super(true);
         this.comparator = Preconditions.checkNotNull(var1);
         this.elements = (E[])(new Object[4]);
         this.counts = new int[4];
      }

      private void dedupAndCoalesce(boolean var1) {
         int var2 = this.length;
         if (var2 != 0) {
            Object[] var6 = Arrays.copyOf(this.elements, var2);
            Arrays.sort(var6, this.comparator);
            int var4 = 1;
            var2 = 1;

            while (var4 < var6.length) {
               int var3 = var2;
               if (this.comparator.compare((E)var6[var2 - 1], (E)var6[var4]) < 0) {
                  var6[var2] = var6[var4];
                  var3 = var2 + 1;
               }

               var4++;
               var2 = var3;
            }

            Arrays.fill(var6, var2, this.length, null);
            Object[] var5 = var6;
            if (var1) {
               int var9 = this.length;
               var5 = var6;
               if (var2 * 4 > var9 * 3) {
                  var5 = Arrays.copyOf(var6, IntMath.saturatedAdd(var9, var9 / 2 + 1));
               }
            }

            int[] var7 = new int[var5.length];

            for (int var10 = 0; var10 < this.length; var10++) {
               var4 = Arrays.binarySearch(var5, 0, var2, this.elements[var10], this.comparator);
               int[] var12 = this.counts;
               if (var12[var10] >= 0) {
                  var7[var4] += var12[var10];
               } else {
                  var7[var4] = ~var12[var10];
               }
            }

            this.elements = (E[])var5;
            this.counts = var7;
            this.length = var2;
         }
      }

      private void dedupAndCoalesceAndDeleteEmpty() {
         this.dedupAndCoalesce(false);
         int var2 = 0;
         int var1 = 0;

         while (true) {
            int var3 = this.length;
            if (var2 >= var3) {
               Arrays.fill(this.elements, var1, var3, null);
               Arrays.fill(this.counts, var1, this.length, 0);
               this.length = var1;
               return;
            }

            int[] var4 = this.counts;
            var3 = var1;
            if (var4[var2] > 0) {
               Object[] var5 = this.elements;
               var5[var1] = var5[var2];
               var4[var1] = var4[var2];
               var3 = var1 + 1;
            }

            var2++;
            var1 = var3;
         }
      }

      private void maintenance() {
         int var1 = this.length;
         Object[] var2 = this.elements;
         if (var1 == var2.length) {
            this.dedupAndCoalesce(true);
         } else if (this.forceCopyElements) {
            this.elements = (E[])Arrays.copyOf(var2, var2.length);
         }

         this.forceCopyElements = false;
      }

      public ImmutableSortedMultiset.Builder<E> add(E var1) {
         return this.addCopies((E)var1, 1);
      }

      public ImmutableSortedMultiset.Builder<E> add(E... var1) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.add((E)var1[var2]);
         }

         return this;
      }

      public ImmutableSortedMultiset.Builder<E> addAll(Iterable<? extends E> var1) {
         if (var1 instanceof Multiset) {
            for (Multiset.Entry var3 : ((Multiset)var1).entrySet()) {
               this.addCopies((E)var3.getElement(), var3.getCount());
            }
         } else {
            Iterator var4 = var1.iterator();

            while (var4.hasNext()) {
               this.add((E)var4.next());
            }
         }

         return this;
      }

      public ImmutableSortedMultiset.Builder<E> addAll(Iterator<? extends E> var1) {
         while (var1.hasNext()) {
            this.add((E)var1.next());
         }

         return this;
      }

      public ImmutableSortedMultiset.Builder<E> addCopies(E var1, int var2) {
         Preconditions.checkNotNull(var1);
         CollectPreconditions.checkNonnegative(var2, "occurrences");
         if (var2 == 0) {
            return this;
         } else {
            this.maintenance();
            Object[] var4 = this.elements;
            int var3 = this.length;
            var4[var3] = var1;
            this.counts[var3] = var2;
            this.length = var3 + 1;
            return this;
         }
      }

      public ImmutableSortedMultiset<E> build() {
         this.dedupAndCoalesceAndDeleteEmpty();
         int var1 = this.length;
         if (var1 == 0) {
            return ImmutableSortedMultiset.emptyMultiset(this.comparator);
         } else {
            RegularImmutableSortedSet var3 = (RegularImmutableSortedSet)ImmutableSortedSet.<E>construct(this.comparator, var1, this.elements);
            long[] var4 = new long[this.length + 1];
            var1 = 0;

            while (var1 < this.length) {
               int var2 = var1 + 1;
               var4[var2] = var4[var1] + (long)this.counts[var1];
               var1 = var2;
            }

            this.forceCopyElements = true;
            return new RegularImmutableSortedMultiset<>(var3, var4, 0, this.length);
         }
      }

      public ImmutableSortedMultiset.Builder<E> setCount(E var1, int var2) {
         Preconditions.checkNotNull(var1);
         CollectPreconditions.checkNonnegative(var2, "count");
         this.maintenance();
         Object[] var4 = this.elements;
         int var3 = this.length;
         var4[var3] = var1;
         this.counts[var3] = ~var2;
         this.length = var3 + 1;
         return this;
      }
   }

   private static final class SerializedForm<E> implements Serializable {
      final Comparator<? super E> comparator;
      final int[] counts;
      final E[] elements;

      SerializedForm(SortedMultiset<E> var1) {
         this.comparator = var1.comparator();
         int var2 = var1.entrySet().size();
         this.elements = (E[])(new Object[var2]);
         this.counts = new int[var2];
         Iterator var3 = var1.entrySet().iterator();

         for (int var5 = 0; var3.hasNext(); var5++) {
            Multiset.Entry var4 = (Multiset.Entry)var3.next();
            this.elements[var5] = (E)var4.getElement();
            this.counts[var5] = var4.getCount();
         }
      }

      Object readResolve() {
         int var2 = this.elements.length;
         ImmutableSortedMultiset.Builder var3 = new ImmutableSortedMultiset.Builder<>(this.comparator);

         for (int var1 = 0; var1 < var2; var1++) {
            var3.addCopies(this.elements[var1], this.counts[var1]);
         }

         return var3.build();
      }
   }
}
