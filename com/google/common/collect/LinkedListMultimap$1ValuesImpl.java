package com.google.common.collect;

import java.util.AbstractSequentialList;
import java.util.ListIterator;
import java.util.Map.Entry;

class LinkedListMultimap$1ValuesImpl extends AbstractSequentialList<V> {
   final LinkedListMultimap this$0;

   LinkedListMultimap$1ValuesImpl(LinkedListMultimap var1) {
      this.this$0 = var1;
   }

   @Override
   public ListIterator<V> listIterator(int var1) {
      LinkedListMultimap.NodeIterator var2 = this.this$0.new NodeIterator(this.this$0, var1);
      return new TransformedListIterator<Entry<K, V>, V>(this, var2, var2) {
         final LinkedListMultimap.NodeIterator val$nodeItr;

         {
            this.val$nodeItr = var3;
         }

         @Override
         public void set(@ParametricNullness V var1) {
            this.val$nodeItr.setValue(var1);
         }

         @ParametricNullness
         V transform(Entry<K, V> var1) {
            return (V)var1.getValue();
         }
      };
   }

   @Override
   public int size() {
      return LinkedListMultimap.access$800(this.this$0);
   }
}
