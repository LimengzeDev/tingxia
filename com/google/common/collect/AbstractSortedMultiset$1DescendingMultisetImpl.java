package com.google.common.collect;

import java.util.Iterator;

class AbstractSortedMultiset$1DescendingMultisetImpl extends DescendingMultiset<E> {
   final AbstractSortedMultiset this$0;

   AbstractSortedMultiset$1DescendingMultisetImpl(AbstractSortedMultiset var1) {
      this.this$0 = var1;
   }

   @Override
   Iterator<Multiset.Entry<E>> entryIterator() {
      return this.this$0.descendingEntryIterator();
   }

   @Override
   SortedMultiset<E> forwardMultiset() {
      return this.this$0;
   }

   @Override
   public Iterator<E> iterator() {
      return this.this$0.descendingIterator();
   }
}
