package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class DescendingMultiset<E> extends ForwardingMultiset<E> implements SortedMultiset<E> {
   @CheckForNull
   private transient Comparator<? super E> comparator;
   @CheckForNull
   private transient NavigableSet<E> elementSet;
   @CheckForNull
   private transient Set<Multiset.Entry<E>> entrySet;

   @Override
   public Comparator<? super E> comparator() {
      Comparator var2 = this.comparator;
      Object var1 = var2;
      if (var2 == null) {
         var1 = Ordering.from(this.forwardMultiset().comparator()).reverse();
         this.comparator = (Comparator<? super E>)var1;
      }

      return (Comparator<? super E>)var1;
   }

   Set<Multiset.Entry<E>> createEntrySet() {
      return new DescendingMultiset$1EntrySetImpl(this);
   }

   @Override
   protected Multiset<E> delegate() {
      return this.forwardMultiset();
   }

   @Override
   public SortedMultiset<E> descendingMultiset() {
      return this.forwardMultiset();
   }

   @Override
   public NavigableSet<E> elementSet() {
      NavigableSet var2 = this.elementSet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new SortedMultisets.NavigableElementSet<>(this);
         this.elementSet = (NavigableSet<E>)var1;
      }

      return (NavigableSet<E>)var1;
   }

   abstract Iterator<Multiset.Entry<E>> entryIterator();

   @Override
   public Set<Multiset.Entry<E>> entrySet() {
      Set var2 = this.entrySet;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createEntrySet();
         this.entrySet = var1;
      }

      return var1;
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> firstEntry() {
      return this.forwardMultiset().lastEntry();
   }

   abstract SortedMultiset<E> forwardMultiset();

   @Override
   public SortedMultiset<E> headMultiset(@ParametricNullness E var1, BoundType var2) {
      return this.forwardMultiset().tailMultiset((E)var1, var2).descendingMultiset();
   }

   @Override
   public Iterator<E> iterator() {
      return Multisets.iteratorImpl(this);
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> lastEntry() {
      return this.forwardMultiset().firstEntry();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> pollFirstEntry() {
      return this.forwardMultiset().pollLastEntry();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> pollLastEntry() {
      return this.forwardMultiset().pollFirstEntry();
   }

   @Override
   public SortedMultiset<E> subMultiset(@ParametricNullness E var1, BoundType var2, @ParametricNullness E var3, BoundType var4) {
      return this.forwardMultiset().subMultiset((E)var3, var4, (E)var1, var2).descendingMultiset();
   }

   @Override
   public SortedMultiset<E> tailMultiset(@ParametricNullness E var1, BoundType var2) {
      return this.forwardMultiset().headMultiset((E)var1, var2).descendingMultiset();
   }

   @Override
   public Object[] toArray() {
      return this.standardToArray();
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      return (T[])this.standardToArray(var1);
   }

   @Override
   public String toString() {
      return this.entrySet().toString();
   }
}
