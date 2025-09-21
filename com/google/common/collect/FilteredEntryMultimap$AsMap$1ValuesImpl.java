package com.google.common.collect;

import com.google.common.base.Predicates;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

class FilteredEntryMultimap$AsMap$1ValuesImpl extends Maps.Values<K, Collection<V>> {
   final FilteredEntryMultimap.AsMap this$1;

   FilteredEntryMultimap$AsMap$1ValuesImpl(FilteredEntryMultimap.AsMap var1) {
      super(var1);
      this.this$1 = var1;
   }

   @Override
   public boolean remove(@CheckForNull Object var1) {
      if (var1 instanceof Collection) {
         Collection var2 = (Collection)var1;
         Iterator var3 = this.this$1.this$0.unfiltered.asMap().entrySet().iterator();

         while (var3.hasNext()) {
            var1 = (Entry)var3.next();
            Collection var4 = (Collection)var1.getKey();
            var4 = FilteredEntryMultimap.filterCollection((Collection)var1.getValue(), this.this$1.this$0.new ValuePredicate(this.this$1.this$0, var4));
            if (!var4.isEmpty() && var2.equals(var4)) {
               if (var4.size() == ((Collection)var1.getValue()).size()) {
                  var3.remove();
               } else {
                  var4.clear();
               }

               return true;
            }
         }
      }

      return false;
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      return this.this$1.this$0.removeEntriesIf(Maps.valuePredicateOnEntries(Predicates.in(var1)));
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      return this.this$1.this$0.removeEntriesIf(Maps.valuePredicateOnEntries(Predicates.not(Predicates.in(var1))));
   }
}
