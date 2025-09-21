package com.google.common.collect;

import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;

class ImmutableSortedMap$1EntrySet extends ImmutableMapEntrySet<K, V> {
   final ImmutableSortedMap this$0;

   ImmutableSortedMap$1EntrySet(ImmutableSortedMap var1) {
      this.this$0 = var1;
   }

   @Override
   ImmutableList<Entry<K, V>> createAsList() {
      return new ImmutableList<Entry<K, V>>(this) {
         final ImmutableSortedMap$1EntrySet this$1;

         {
            this.this$1 = var1;
         }

         public Entry<K, V> get(int var1) {
            return (Entry<K, V>)(new SimpleImmutableEntry<>(
               ImmutableSortedMap.access$100(this.this$1.this$0).asList().get(var1), ImmutableSortedMap.access$200(this.this$1.this$0).get(var1)
            ));
         }

         @Override
         boolean isPartialView() {
            return true;
         }

         @Override
         public int size() {
            return this.this$1.this$0.size();
         }
      };
   }

   @Override
   public UnmodifiableIterator<Entry<K, V>> iterator() {
      return this.asList().iterator();
   }

   @Override
   ImmutableMap<K, V> map() {
      return this.this$0;
   }
}
