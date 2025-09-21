package com.google.common.collect;

import java.util.Iterator;
import javax.annotation.CheckForNull;

class LinkedListMultimap$1KeySetImpl extends Sets.ImprovedAbstractSet<K> {
   final LinkedListMultimap this$0;

   LinkedListMultimap$1KeySetImpl(LinkedListMultimap var1) {
      this.this$0 = var1;
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      return this.this$0.containsKey(var1);
   }

   @Override
   public Iterator<K> iterator() {
      return this.this$0.new DistinctKeyIterator(this.this$0);
   }

   @Override
   public boolean remove(@CheckForNull Object var1) {
      return this.this$0.removeAll(var1).isEmpty() ^ true;
   }

   @Override
   public int size() {
      return LinkedListMultimap.access$500(this.this$0).size();
   }
}
