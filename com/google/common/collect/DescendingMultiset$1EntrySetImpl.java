package com.google.common.collect;

import java.util.Iterator;

class DescendingMultiset$1EntrySetImpl extends Multisets.EntrySet<E> {
   final DescendingMultiset this$0;

   DescendingMultiset$1EntrySetImpl(DescendingMultiset var1) {
      this.this$0 = var1;
   }

   @Override
   public Iterator<Multiset.Entry<E>> iterator() {
      return this.this$0.entryIterator();
   }

   @Override
   Multiset<E> multiset() {
      return this.this$0;
   }

   @Override
   public int size() {
      return this.this$0.forwardMultiset().entrySet().size();
   }
}
