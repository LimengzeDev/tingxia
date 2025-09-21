package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Collections2 {
   private Collections2() {
   }

   static boolean containsAllImpl(Collection<?> var0, Collection<?> var1) {
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         if (!var0.contains(var2.next())) {
            return false;
         }
      }

      return true;
   }

   private static <E> ObjectCountHashMap<E> counts(Collection<E> var0) {
      ObjectCountHashMap var1 = new ObjectCountHashMap();

      for (Object var2 : var0) {
         var1.put(var2, var1.get(var2) + 1);
      }

      return var1;
   }

   public static <E> Collection<E> filter(Collection<E> var0, Predicate<? super E> var1) {
      return var0 instanceof Collections2.FilteredCollection
         ? ((Collections2.FilteredCollection)var0).createCombined(var1)
         : new Collections2.FilteredCollection<>(Preconditions.checkNotNull(var0), Preconditions.checkNotNull(var1));
   }

   private static boolean isPermutation(List<?> var0, List<?> var1) {
      if (var0.size() != var1.size()) {
         return false;
      } else {
         ObjectCountHashMap var3 = counts(var0);
         ObjectCountHashMap var4 = counts(var1);
         if (var0.size() != var1.size()) {
            return false;
         } else {
            for (int var2 = 0; var2 < var0.size(); var2++) {
               if (var3.getValue(var2) != var4.get(var3.getKey(var2))) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   static StringBuilder newStringBuilderForCollection(int var0) {
      CollectPreconditions.checkNonnegative(var0, "size");
      return new StringBuilder((int)Math.min((long)var0 * 8L, 1073741824L));
   }

   public static <E extends Comparable<? super E>> Collection<List<E>> orderedPermutations(Iterable<E> var0) {
      return orderedPermutations(var0, Ordering.natural());
   }

   public static <E> Collection<List<E>> orderedPermutations(Iterable<E> var0, Comparator<? super E> var1) {
      return new Collections2.OrderedPermutationCollection<>(var0, var1);
   }

   public static <E> Collection<List<E>> permutations(Collection<E> var0) {
      return new Collections2.PermutationCollection<>(ImmutableList.copyOf(var0));
   }

   static boolean safeContains(Collection<?> var0, @CheckForNull Object var1) {
      Preconditions.checkNotNull(var0);

      try {
         return var0.contains(var1);
      } catch (NullPointerException | ClassCastException var3) {
         return false;
      }
   }

   static boolean safeRemove(Collection<?> var0, @CheckForNull Object var1) {
      Preconditions.checkNotNull(var0);

      try {
         return var0.remove(var1);
      } catch (NullPointerException | ClassCastException var3) {
         return false;
      }
   }

   static String toStringImpl(Collection<?> var0) {
      StringBuilder var2 = newStringBuilderForCollection(var0.size());
      var2.append('[');
      Iterator var3 = var0.iterator();
      boolean var1 = true;

      while (var3.hasNext()) {
         Object var4 = var3.next();
         if (!var1) {
            var2.append(", ");
         }

         var1 = false;
         if (var4 == var0) {
            var2.append("(this Collection)");
         } else {
            var2.append(var4);
         }
      }

      var2.append(']');
      return var2.toString();
   }

   public static <F, T> Collection<T> transform(Collection<F> var0, Function<? super F, T> var1) {
      return new Collections2.TransformedCollection<>(var0, var1);
   }

   static class FilteredCollection<E> extends AbstractCollection<E> {
      final Predicate<? super E> predicate;
      final Collection<E> unfiltered;

      FilteredCollection(Collection<E> var1, Predicate<? super E> var2) {
         this.unfiltered = var1;
         this.predicate = var2;
      }

      @Override
      public boolean add(@ParametricNullness E var1) {
         Preconditions.checkArgument(this.predicate.apply((E)var1));
         return this.unfiltered.add((E)var1);
      }

      @Override
      public boolean addAll(Collection<? extends E> var1) {
         for (Object var2 : var1) {
            Preconditions.checkArgument(this.predicate.apply((E)var2));
         }

         return this.unfiltered.addAll(var1);
      }

      @Override
      public void clear() {
         Iterables.removeIf(this.unfiltered, this.predicate);
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return Collections2.safeContains(this.unfiltered, var1) ? this.predicate.apply((E)var1) : false;
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return Collections2.containsAllImpl(this, var1);
      }

      Collections2.FilteredCollection<E> createCombined(Predicate<? super E> var1) {
         return new Collections2.FilteredCollection<>(this.unfiltered, Predicates.and(this.predicate, var1));
      }

      @Override
      public boolean isEmpty() {
         return Iterables.any(this.unfiltered, this.predicate) ^ true;
      }

      @Override
      public Iterator<E> iterator() {
         return Iterators.filter(this.unfiltered.iterator(), this.predicate);
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         boolean var2;
         if (this.contains(var1) && this.unfiltered.remove(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         Iterator var3 = this.unfiltered.iterator();
         boolean var2 = false;

         while (var3.hasNext()) {
            Object var4 = var3.next();
            if (this.predicate.apply((E)var4) && var1.contains(var4)) {
               var3.remove();
               var2 = true;
            }
         }

         return var2;
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         Iterator var3 = this.unfiltered.iterator();
         boolean var2 = false;

         while (var3.hasNext()) {
            Object var4 = var3.next();
            if (this.predicate.apply((E)var4) && !var1.contains(var4)) {
               var3.remove();
               var2 = true;
            }
         }

         return var2;
      }

      @Override
      public int size() {
         Iterator var3 = this.unfiltered.iterator();
         int var1 = 0;

         while (var3.hasNext()) {
            Object var2 = var3.next();
            if (this.predicate.apply((E)var2)) {
               var1++;
            }
         }

         return var1;
      }

      @Override
      public Object[] toArray() {
         return Lists.newArrayList(this.iterator()).toArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])Lists.newArrayList(this.iterator()).toArray(var1);
      }
   }

   private static final class OrderedPermutationCollection<E> extends AbstractCollection<List<E>> {
      final Comparator<? super E> comparator;
      final ImmutableList<E> inputList;
      final int size;

      OrderedPermutationCollection(Iterable<E> var1, Comparator<? super E> var2) {
         ImmutableList var3 = ImmutableList.sortedCopyOf(var2, var1);
         this.inputList = var3;
         this.comparator = var2;
         this.size = calculateSize(var3, var2);
      }

      private static <E> int calculateSize(List<E> var0, Comparator<? super E> var1) {
         int var4 = 1;
         int var6 = 1;
         int var2 = 1;

         while (var4 < var0.size()) {
            int var3 = var6;
            int var5 = var2;
            if (var1.compare(var0.get(var4 - 1), var0.get(var4)) < 0) {
               var2 = IntMath.saturatedMultiply(var6, IntMath.binomial(var4, var2));
               var5 = 0;
               var3 = var2;
               if (var2 == Integer.MAX_VALUE) {
                  return Integer.MAX_VALUE;
               }
            }

            var4++;
            var2 = var5 + 1;
            var6 = var3;
         }

         return IntMath.saturatedMultiply(var6, IntMath.binomial(var4, var2));
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         if (var1 instanceof List) {
            var1 = var1;
            return Collections2.isPermutation(this.inputList, var1);
         } else {
            return false;
         }
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      @Override
      public Iterator<List<E>> iterator() {
         return new Collections2.OrderedPermutationIterator<>(this.inputList, this.comparator);
      }

      @Override
      public int size() {
         return this.size;
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.inputList);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 30);
         var2.append("orderedPermutationCollection(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }

   private static final class OrderedPermutationIterator<E> extends AbstractIterator<List<E>> {
      final Comparator<? super E> comparator;
      @CheckForNull
      List<E> nextPermutation;

      OrderedPermutationIterator(List<E> var1, Comparator<? super E> var2) {
         this.nextPermutation = Lists.newArrayList(var1);
         this.comparator = var2;
      }

      void calculateNextPermutation() {
         int var1 = this.findNextJ();
         if (var1 == -1) {
            this.nextPermutation = null;
         } else {
            Objects.requireNonNull(this.nextPermutation);
            int var2 = this.findNextL(var1);
            Collections.swap(this.nextPermutation, var1, var2);
            var2 = this.nextPermutation.size();
            Collections.reverse(this.nextPermutation.subList(var1 + 1, var2));
         }
      }

      @CheckForNull
      protected List<E> computeNext() {
         List var1 = this.nextPermutation;
         if (var1 == null) {
            return this.endOfData();
         } else {
            ImmutableList var2 = ImmutableList.copyOf(var1);
            this.calculateNextPermutation();
            return var2;
         }
      }

      int findNextJ() {
         Objects.requireNonNull(this.nextPermutation);

         for (int var1 = this.nextPermutation.size() - 2; var1 >= 0; var1--) {
            if (this.comparator.compare(this.nextPermutation.get(var1), this.nextPermutation.get(var1 + 1)) < 0) {
               return var1;
            }
         }

         return -1;
      }

      int findNextL(int var1) {
         Objects.requireNonNull(this.nextPermutation);
         Object var3 = this.nextPermutation.get(var1);

         for (int var2 = this.nextPermutation.size() - 1; var2 > var1; var2--) {
            if (this.comparator.compare((E)var3, this.nextPermutation.get(var2)) < 0) {
               return var2;
            }
         }

         throw new AssertionError("this statement should be unreachable");
      }
   }

   private static final class PermutationCollection<E> extends AbstractCollection<List<E>> {
      final ImmutableList<E> inputList;

      PermutationCollection(ImmutableList<E> var1) {
         this.inputList = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         if (var1 instanceof List) {
            var1 = var1;
            return Collections2.isPermutation(this.inputList, var1);
         } else {
            return false;
         }
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      @Override
      public Iterator<List<E>> iterator() {
         return new Collections2.PermutationIterator<>(this.inputList);
      }

      @Override
      public int size() {
         return IntMath.factorial(this.inputList.size());
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.inputList);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 14);
         var2.append("permutations(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }

   private static class PermutationIterator<E> extends AbstractIterator<List<E>> {
      final int[] c;
      int j;
      final List<E> list;
      final int[] o;

      PermutationIterator(List<E> var1) {
         this.list = new ArrayList<>(var1);
         int var2 = var1.size();
         int[] var3 = new int[var2];
         this.c = var3;
         int[] var4 = new int[var2];
         this.o = var4;
         Arrays.fill(var3, 0);
         Arrays.fill(var4, 1);
         this.j = Integer.MAX_VALUE;
      }

      void calculateNextPermutation() {
         int var1 = this.list.size() - 1;
         this.j = var1;
         if (var1 != -1) {
            var1 = 0;

            while (true) {
               int[] var4 = this.c;
               int var3 = this.j;
               int var2 = var4[var3] + this.o[var3];
               if (var2 >= 0) {
                  if (var2 != var3 + 1) {
                     Collections.swap(this.list, var3 - var4[var3] + var1, var3 - var2 + var1);
                     this.c[this.j] = var2;
                     break;
                  }

                  if (var3 == 0) {
                     break;
                  }

                  var1++;
                  this.switchDirection();
               } else {
                  this.switchDirection();
               }
            }
         }
      }

      @CheckForNull
      protected List<E> computeNext() {
         if (this.j <= 0) {
            return this.endOfData();
         } else {
            ImmutableList var1 = ImmutableList.copyOf(this.list);
            this.calculateNextPermutation();
            return var1;
         }
      }

      void switchDirection() {
         int[] var2 = this.o;
         int var1 = this.j;
         var2[var1] = -var2[var1];
         this.j = var1 - 1;
      }
   }

   static class TransformedCollection<F, T> extends AbstractCollection<T> {
      final Collection<F> fromCollection;
      final Function<? super F, ? extends T> function;

      TransformedCollection(Collection<F> var1, Function<? super F, ? extends T> var2) {
         this.fromCollection = Preconditions.checkNotNull(var1);
         this.function = Preconditions.checkNotNull(var2);
      }

      @Override
      public void clear() {
         this.fromCollection.clear();
      }

      @Override
      public boolean isEmpty() {
         return this.fromCollection.isEmpty();
      }

      @Override
      public Iterator<T> iterator() {
         return Iterators.transform(this.fromCollection.iterator(), this.function);
      }

      @Override
      public int size() {
         return this.fromCollection.size();
      }
   }
}
