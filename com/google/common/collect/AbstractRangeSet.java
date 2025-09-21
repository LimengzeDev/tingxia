package com.google.common.collect;

import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractRangeSet<C extends Comparable> implements RangeSet<C> {
   @Override
   public void add(Range<C> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void addAll(RangeSet<C> var1) {
      this.addAll(var1.asRanges());
   }

   @Override
   public void addAll(Iterable<Range<C>> var1) {
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         this.add((Range<C>)var2.next());
      }
   }

   @Override
   public void clear() {
      this.remove(Range.all());
   }

   @Override
   public boolean contains(C var1) {
      boolean var2;
      if (this.rangeContaining((C)var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public abstract boolean encloses(Range<C> var1);

   @Override
   public boolean enclosesAll(RangeSet<C> var1) {
      return this.enclosesAll(var1.asRanges());
   }

   @Override
   public boolean enclosesAll(Iterable<Range<C>> var1) {
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         if (!this.encloses((Range<C>)var2.next())) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof RangeSet) {
         var1 = var1;
         return this.asRanges().equals(var1.asRanges());
      } else {
         return false;
      }
   }

   @Override
   public final int hashCode() {
      return this.asRanges().hashCode();
   }

   @Override
   public boolean intersects(Range<C> var1) {
      return this.subRangeSet(var1).isEmpty() ^ true;
   }

   @Override
   public boolean isEmpty() {
      return this.asRanges().isEmpty();
   }

   @CheckForNull
   @Override
   public abstract Range<C> rangeContaining(C var1);

   @Override
   public void remove(Range<C> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void removeAll(RangeSet<C> var1) {
      this.removeAll(var1.asRanges());
   }

   @Override
   public void removeAll(Iterable<Range<C>> var1) {
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         this.remove((Range<C>)var2.next());
      }
   }

   @Override
   public final String toString() {
      return this.asRanges().toString();
   }
}
