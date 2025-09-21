package com.google.common.collect;

import java.util.Comparator;
import java.util.NavigableSet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class UnmodifiableSortedMultiset<E> extends Multisets.UnmodifiableMultiset<E> implements SortedMultiset<E> {
   private static final long serialVersionUID = 0L;
   @CheckForNull
   private transient UnmodifiableSortedMultiset<E> descendingMultiset;

   UnmodifiableSortedMultiset(SortedMultiset<E> var1) {
      super(var1);
   }

   @Override
   public Comparator<? super E> comparator() {
      return this.delegate().comparator();
   }

   NavigableSet<E> createElementSet() {
      return Sets.unmodifiableNavigableSet(this.delegate().elementSet());
   }

   protected SortedMultiset<E> delegate() {
      return (SortedMultiset<E>)super.delegate();
   }

   @Override
   public SortedMultiset<E> descendingMultiset() {
      UnmodifiableSortedMultiset var2 = this.descendingMultiset;
      UnmodifiableSortedMultiset var1 = var2;
      if (var2 == null) {
         var1 = new UnmodifiableSortedMultiset<>(this.delegate().descendingMultiset());
         var1.descendingMultiset = this;
         this.descendingMultiset = var1;
      }

      return var1;
   }

   @Override
   public NavigableSet<E> elementSet() {
      return (NavigableSet<E>)super.elementSet();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> firstEntry() {
      return this.delegate().firstEntry();
   }

   @Override
   public SortedMultiset<E> headMultiset(@ParametricNullness E var1, BoundType var2) {
      return Multisets.unmodifiableSortedMultiset(this.delegate().headMultiset((E)var1, var2));
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> lastEntry() {
      return this.delegate().lastEntry();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> pollFirstEntry() {
      throw new UnsupportedOperationException();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> pollLastEntry() {
      throw new UnsupportedOperationException();
   }

   @Override
   public SortedMultiset<E> subMultiset(@ParametricNullness E var1, BoundType var2, @ParametricNullness E var3, BoundType var4) {
      return Multisets.unmodifiableSortedMultiset(this.delegate().subMultiset((E)var1, var2, (E)var3, var4));
   }

   @Override
   public SortedMultiset<E> tailMultiset(@ParametricNullness E var1, BoundType var2) {
      return Multisets.unmodifiableSortedMultiset(this.delegate().tailMultiset((E)var1, var2));
   }
}
