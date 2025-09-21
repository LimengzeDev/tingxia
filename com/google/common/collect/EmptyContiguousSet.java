package com.google.common.collect;

import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class EmptyContiguousSet<C extends Comparable> extends ContiguousSet<C> {
   EmptyContiguousSet(DiscreteDomain<C> var1) {
      super(var1);
   }

   @Override
   public ImmutableList<C> asList() {
      return ImmutableList.of();
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      return false;
   }

   @Override
   ImmutableSortedSet<C> createDescendingSet() {
      return ImmutableSortedSet.emptySet(Ordering.natural().reverse());
   }

   @Override
   public UnmodifiableIterator<C> descendingIterator() {
      return Iterators.emptyIterator();
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      return var1 instanceof Set ? ((Set)var1).isEmpty() : false;
   }

   public C first() {
      throw new NoSuchElementException();
   }

   @Override
   public int hashCode() {
      return 0;
   }

   @Override
   ContiguousSet<C> headSetImpl(C var1, boolean var2) {
      return this;
   }

   @Override
   int indexOf(@CheckForNull Object var1) {
      return -1;
   }

   @Override
   public ContiguousSet<C> intersection(ContiguousSet<C> var1) {
      return this;
   }

   @Override
   public boolean isEmpty() {
      return true;
   }

   @Override
   boolean isHashCodeFast() {
      return true;
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public UnmodifiableIterator<C> iterator() {
      return Iterators.emptyIterator();
   }

   public C last() {
      throw new NoSuchElementException();
   }

   @Override
   public Range<C> range() {
      throw new NoSuchElementException();
   }

   @Override
   public Range<C> range(BoundType var1, BoundType var2) {
      throw new NoSuchElementException();
   }

   @Override
   public int size() {
      return 0;
   }

   @Override
   ContiguousSet<C> subSetImpl(C var1, boolean var2, C var3, boolean var4) {
      return this;
   }

   @Override
   ContiguousSet<C> tailSetImpl(C var1, boolean var2) {
      return this;
   }

   @Override
   public String toString() {
      return "[]";
   }

   @Override
   Object writeReplace() {
      return new EmptyContiguousSet.SerializedForm(this.domain);
   }

   private static final class SerializedForm<C extends Comparable> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final DiscreteDomain<C> domain;

      private SerializedForm(DiscreteDomain<C> var1) {
         this.domain = var1;
      }

      private Object readResolve() {
         return new EmptyContiguousSet<>(this.domain);
      }
   }
}
