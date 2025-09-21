package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.Map.Entry;

class StandardTable$Column$EntrySetIterator$1EntryImpl extends AbstractMapEntry<R, V> {
   final StandardTable.Column.EntrySetIterator this$2;
   final Entry val$entry;

   StandardTable$Column$EntrySetIterator$1EntryImpl(StandardTable.Column.EntrySetIterator var1, Entry var2) {
      this.this$2 = var1;
      this.val$entry = var2;
   }

   @Override
   public R getKey() {
      return (R)this.val$entry.getKey();
   }

   @Override
   public V getValue() {
      return (V)((Map)this.val$entry.getValue()).get(this.this$2.this$1.columnKey);
   }

   @Override
   public V setValue(V var1) {
      return (V)NullnessCasts.uncheckedCastNullableTToT(((Map)this.val$entry.getValue()).put(this.this$2.this$1.columnKey, Preconditions.checkNotNull(var1)));
   }
}
