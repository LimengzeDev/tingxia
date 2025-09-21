package com.google.common.collect;

import java.util.AbstractSequentialList;
import java.util.ListIterator;
import java.util.Map.Entry;

class LinkedListMultimap$1EntriesImpl extends AbstractSequentialList<Entry<K, V>> {
   final LinkedListMultimap this$0;

   LinkedListMultimap$1EntriesImpl(LinkedListMultimap var1) {
      this.this$0 = var1;
   }

   @Override
   public ListIterator<Entry<K, V>> listIterator(int var1) {
      return this.this$0.new NodeIterator(this.this$0, var1);
   }

   @Override
   public int size() {
      return LinkedListMultimap.access$800(this.this$0);
   }
}
