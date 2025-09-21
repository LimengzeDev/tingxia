package com.google.common.collect;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class DescendingImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
   private final transient ImmutableSortedMultiset<E> forward;

   DescendingImmutableSortedMultiset(ImmutableSortedMultiset<E> var1) {
      this.forward = var1;
   }

   @Override
   public int count(@CheckForNull Object var1) {
      return this.forward.count(var1);
   }

   @Override
   public ImmutableSortedMultiset<E> descendingMultiset() {
      return this.forward;
   }

   @Override
   public ImmutableSortedSet<E> elementSet() {
      return this.forward.elementSet().descendingSet();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> firstEntry() {
      return this.forward.lastEntry();
   }

   @Override
   Multiset.Entry<E> getEntry(int var1) {
      return this.forward.entrySet().asList().reverse().get(var1);
   }

   @Override
   public ImmutableSortedMultiset<E> headMultiset(E var1, BoundType var2) {
      return this.forward.tailMultiset((E)var1, var2).descendingMultiset();
   }

   @Override
   boolean isPartialView() {
      return this.forward.isPartialView();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> lastEntry() {
      return this.forward.firstEntry();
   }

   @Override
   public int size() {
      return this.forward.size();
   }

   @Override
   public ImmutableSortedMultiset<E> tailMultiset(E var1, BoundType var2) {
      return this.forward.headMultiset((E)var1, var2).descendingMultiset();
   }
}
