package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class FilteredMultimapValues<K, V> extends AbstractCollection<V> {
   private final FilteredMultimap<K, V> multimap;

   FilteredMultimapValues(FilteredMultimap<K, V> var1) {
      this.multimap = Preconditions.checkNotNull(var1);
   }

   @Override
   public void clear() {
      this.multimap.clear();
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      return this.multimap.containsValue(var1);
   }

   @Override
   public Iterator<V> iterator() {
      return Maps.valueIterator(this.multimap.entries().iterator());
   }

   @Override
   public boolean remove(@CheckForNull Object var1) {
      Predicate var3 = this.multimap.entryPredicate();
      Iterator var4 = this.multimap.unfiltered().entries().iterator();

      while (var4.hasNext()) {
         Entry var2 = (Entry)var4.next();
         if (var3.apply(var2) && Objects.equal(var2.getValue(), var1)) {
            var4.remove();
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      return Iterables.removeIf(
         this.multimap.unfiltered().entries(), Predicates.and(this.multimap.entryPredicate(), Maps.valuePredicateOnEntries(Predicates.in(var1)))
      );
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      return Iterables.removeIf(
         this.multimap.unfiltered().entries(),
         Predicates.and(this.multimap.entryPredicate(), Maps.valuePredicateOnEntries(Predicates.not(Predicates.in(var1))))
      );
   }

   @Override
   public int size() {
      return this.multimap.size();
   }
}
