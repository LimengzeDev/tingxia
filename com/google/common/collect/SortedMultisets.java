package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class SortedMultisets {
   private SortedMultisets() {
   }

   @CheckForNull
   private static <E> E getElementOrNull(@CheckForNull Multiset.Entry<E> var0) {
      Object var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = var0.getElement();
      }

      return (E)var1;
   }

   private static <E> E getElementOrThrow(@CheckForNull Multiset.Entry<E> var0) {
      if (var0 != null) {
         return (E)var0.getElement();
      } else {
         throw new NoSuchElementException();
      }
   }

   static class ElementSet<E> extends Multisets.ElementSet<E> implements SortedSet<E> {
      private final SortedMultiset<E> multiset;

      ElementSet(SortedMultiset<E> var1) {
         this.multiset = var1;
      }

      @Override
      public Comparator<? super E> comparator() {
         return this.multiset().comparator();
      }

      @ParametricNullness
      @Override
      public E first() {
         return SortedMultisets.getElementOrThrow(this.multiset().firstEntry());
      }

      @Override
      public SortedSet<E> headSet(@ParametricNullness E var1) {
         return this.multiset().headMultiset((E)var1, BoundType.OPEN).elementSet();
      }

      @Override
      public Iterator<E> iterator() {
         return Multisets.elementIterator(this.multiset().entrySet().iterator());
      }

      @ParametricNullness
      @Override
      public E last() {
         return SortedMultisets.getElementOrThrow(this.multiset().lastEntry());
      }

      final SortedMultiset<E> multiset() {
         return this.multiset;
      }

      @Override
      public SortedSet<E> subSet(@ParametricNullness E var1, @ParametricNullness E var2) {
         return this.multiset().subMultiset((E)var1, BoundType.CLOSED, (E)var2, BoundType.OPEN).elementSet();
      }

      @Override
      public SortedSet<E> tailSet(@ParametricNullness E var1) {
         return this.multiset().tailMultiset((E)var1, BoundType.CLOSED).elementSet();
      }
   }

   static class NavigableElementSet<E> extends SortedMultisets.ElementSet<E> implements NavigableSet<E> {
      NavigableElementSet(SortedMultiset<E> var1) {
         super(var1);
      }

      @CheckForNull
      @Override
      public E ceiling(@ParametricNullness E var1) {
         return SortedMultisets.getElementOrNull(this.multiset().tailMultiset((E)var1, BoundType.CLOSED).firstEntry());
      }

      @Override
      public Iterator<E> descendingIterator() {
         return this.descendingSet().iterator();
      }

      @Override
      public NavigableSet<E> descendingSet() {
         return new SortedMultisets.NavigableElementSet<>(this.multiset().descendingMultiset());
      }

      @CheckForNull
      @Override
      public E floor(@ParametricNullness E var1) {
         return SortedMultisets.getElementOrNull(this.multiset().headMultiset((E)var1, BoundType.CLOSED).lastEntry());
      }

      @Override
      public NavigableSet<E> headSet(@ParametricNullness E var1, boolean var2) {
         return new SortedMultisets.NavigableElementSet<>(this.multiset().headMultiset((E)var1, BoundType.forBoolean(var2)));
      }

      @CheckForNull
      @Override
      public E higher(@ParametricNullness E var1) {
         return SortedMultisets.getElementOrNull(this.multiset().tailMultiset((E)var1, BoundType.OPEN).firstEntry());
      }

      @CheckForNull
      @Override
      public E lower(@ParametricNullness E var1) {
         return SortedMultisets.getElementOrNull(this.multiset().headMultiset((E)var1, BoundType.OPEN).lastEntry());
      }

      @CheckForNull
      @Override
      public E pollFirst() {
         return SortedMultisets.getElementOrNull(this.multiset().pollFirstEntry());
      }

      @CheckForNull
      @Override
      public E pollLast() {
         return SortedMultisets.getElementOrNull(this.multiset().pollLastEntry());
      }

      @Override
      public NavigableSet<E> subSet(@ParametricNullness E var1, boolean var2, @ParametricNullness E var3, boolean var4) {
         return new SortedMultisets.NavigableElementSet<>(this.multiset().subMultiset((E)var1, BoundType.forBoolean(var2), (E)var3, BoundType.forBoolean(var4)));
      }

      @Override
      public NavigableSet<E> tailSet(@ParametricNullness E var1, boolean var2) {
         return new SortedMultisets.NavigableElementSet<>(this.multiset().tailMultiset((E)var1, BoundType.forBoolean(var2)));
      }
   }
}
