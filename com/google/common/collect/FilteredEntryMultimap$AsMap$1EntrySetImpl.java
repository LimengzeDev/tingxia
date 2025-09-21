package com.google.common.collect;

import com.google.common.base.Predicates;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

class FilteredEntryMultimap$AsMap$1EntrySetImpl extends Maps.EntrySet<K, Collection<V>> {
   final FilteredEntryMultimap.AsMap this$1;

   FilteredEntryMultimap$AsMap$1EntrySetImpl(FilteredEntryMultimap.AsMap var1) {
      this.this$1 = var1;
   }

   @Override
   public Iterator<Entry<K, Collection<V>>> iterator() {
      return new AbstractIterator<Entry<K, Collection<V>>>(this) {
         final Iterator<Entry<K, Collection<V>>> backingIterator;
         final FilteredEntryMultimap$AsMap$1EntrySetImpl this$2;

         {
            this.this$2 = var1;
            this.backingIterator = var1.this$1.this$0.unfiltered.asMap().entrySet().iterator();
         }

         @CheckForNull
         protected Entry<K, Collection<V>> computeNext() {
            while (this.backingIterator.hasNext()) {
               Entry var2 = (Entry)this.backingIterator.next();
               Object var1 = var2.getKey();
               Collection var3 = FilteredEntryMultimap.filterCollection(
                  (Collection)var2.getValue(), this.this$2.this$1.this$0.new ValuePredicate(this.this$2.this$1.this$0, var1)
               );
               if (!var3.isEmpty()) {
                  return Maps.immutableEntry(var1, var3);
               }
            }

            return (Entry<K, Collection<V>>)this.endOfData();
         }
      };
   }

   @Override
   Map<K, Collection<V>> map() {
      return this.this$1;
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      return this.this$1.this$0.removeEntriesIf(Predicates.in(var1));
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      return this.this$1.this$0.removeEntriesIf(Predicates.not(Predicates.in(var1)));
   }

   @Override
   public int size() {
      return Iterators.size(this.iterator());
   }
}
