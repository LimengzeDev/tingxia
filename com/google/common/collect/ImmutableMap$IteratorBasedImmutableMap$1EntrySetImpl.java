package com.google.common.collect;

import java.util.Map.Entry;

class ImmutableMap$IteratorBasedImmutableMap$1EntrySetImpl extends ImmutableMapEntrySet<K, V> {
   final ImmutableMap.IteratorBasedImmutableMap this$0;

   ImmutableMap$IteratorBasedImmutableMap$1EntrySetImpl(ImmutableMap.IteratorBasedImmutableMap var1) {
      this.this$0 = var1;
   }

   @Override
   public UnmodifiableIterator<Entry<K, V>> iterator() {
      return this.this$0.entryIterator();
   }

   @Override
   ImmutableMap<K, V> map() {
      return this.this$0;
   }
}
