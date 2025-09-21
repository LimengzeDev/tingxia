package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class RegularContiguousSet<C extends Comparable> extends ContiguousSet<C> {
   private static final long serialVersionUID = 0L;
   private final Range<C> range;

   RegularContiguousSet(Range<C> var1, DiscreteDomain<C> var2) {
      super(var2);
      this.range = var1;
   }

   private static boolean equalsOrThrow(Comparable<?> var0, @CheckForNull Comparable<?> var1) {
      boolean var2;
      if (var1 != null && Range.compareOrThrow(var0, var1) == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private ContiguousSet<C> intersectionInCurrentDomain(Range<C> var1) {
      Object var2;
      if (this.range.isConnected(var1)) {
         var2 = ContiguousSet.create(this.range.intersection(var1), this.domain);
      } else {
         var2 = new EmptyContiguousSet<>(this.domain);
      }

      return (ContiguousSet<C>)var2;
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      if (var1 == null) {
         return false;
      } else {
         try {
            return this.range.contains((C)var1);
         } catch (ClassCastException var3) {
            return false;
         }
      }
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      return Collections2.containsAllImpl(this, var1);
   }

   @Override
   ImmutableList<C> createAsList() {
      return (ImmutableList<C>)(this.domain.supportsFastOffset ? new ImmutableAsList<C>(this) {
         final RegularContiguousSet this$0;

         {
            this.this$0 = var1;
         }

         ImmutableSortedSet<C> delegateCollection() {
            return this.this$0;
         }

         public C get(int var1) {
            Preconditions.checkElementIndex(var1, this.size());
            return this.this$0.domain.offset((C)this.this$0.first(), (long)var1);
         }
      } : super.createAsList());
   }

   @Override
   public UnmodifiableIterator<C> descendingIterator() {
      return new AbstractSequentialIterator<C>(this, this.last()) {
         final C first;
         final RegularContiguousSet this$0;

         {
            this.this$0 = var1;
            this.first = (C)var1.first();
         }

         @CheckForNull
         protected C computeNext(C var1) {
            if (RegularContiguousSet.equalsOrThrow(var1, this.first)) {
               var1 = null;
            } else {
               var1 = this.this$0.domain.previous((C)var1);
            }

            return (C)var1;
         }
      };
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else {
         if (var1 instanceof RegularContiguousSet) {
            RegularContiguousSet var3 = (RegularContiguousSet)var1;
            if (this.domain.equals(var3.domain)) {
               if (!this.first().equals(var3.first()) || !this.last().equals(var3.last())) {
                  var2 = false;
               }

               return var2;
            }
         }

         return super.equals(var1);
      }
   }

   public C first() {
      Comparable var1 = this.range.lowerBound.leastValueAbove(this.domain);
      Objects.requireNonNull(var1);
      return (C)var1;
   }

   @Override
   public int hashCode() {
      return Sets.hashCodeImpl(this);
   }

   @Override
   ContiguousSet<C> headSetImpl(C var1, boolean var2) {
      return this.intersectionInCurrentDomain(Range.upTo((C)var1, BoundType.forBoolean(var2)));
   }

   @Override
   int indexOf(@CheckForNull Object var1) {
      int var2;
      if (this.contains(var1)) {
         DiscreteDomain var3 = this.domain;
         Comparable var4 = this.first();
         Objects.requireNonNull(var1);
         var2 = (int)var3.distance(var4, (Comparable)var1);
      } else {
         var2 = -1;
      }

      return var2;
   }

   @Override
   public ContiguousSet<C> intersection(ContiguousSet<C> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(this.domain.equals(var1.domain));
      if (var1.isEmpty()) {
         return var1;
      } else {
         Comparable var2 = Ordering.natural().max(this.first(), (Comparable)var1.first());
         Comparable var3 = Ordering.natural().min(this.last(), (Comparable)var1.last());
         if (var2.compareTo(var3) <= 0) {
            var1 = ContiguousSet.create(Range.closed((C)var2, (C)var3), this.domain);
         } else {
            var1 = new EmptyContiguousSet<>(this.domain);
         }

         return var1;
      }
   }

   @Override
   public boolean isEmpty() {
      return false;
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public UnmodifiableIterator<C> iterator() {
      return new AbstractSequentialIterator<C>(this, this.first()) {
         final C last;
         final RegularContiguousSet this$0;

         {
            this.this$0 = var1;
            this.last = (C)var1.last();
         }

         @CheckForNull
         protected C computeNext(C var1) {
            if (RegularContiguousSet.equalsOrThrow(var1, this.last)) {
               var1 = null;
            } else {
               var1 = this.this$0.domain.next((C)var1);
            }

            return (C)var1;
         }
      };
   }

   public C last() {
      Comparable var1 = this.range.upperBound.greatestValueBelow(this.domain);
      Objects.requireNonNull(var1);
      return (C)var1;
   }

   @Override
   public Range<C> range() {
      return this.range(BoundType.CLOSED, BoundType.CLOSED);
   }

   @Override
   public Range<C> range(BoundType var1, BoundType var2) {
      return Range.create(this.range.lowerBound.withLowerBoundType(var1, this.domain), this.range.upperBound.withUpperBoundType(var2, this.domain));
   }

   @Override
   public int size() {
      long var2 = this.domain.distance(this.first(), this.last());
      int var1;
      if (var2 >= 2147483647L) {
         var1 = Integer.MAX_VALUE;
      } else {
         var1 = (int)var2 + 1;
      }

      return var1;
   }

   @Override
   ContiguousSet<C> subSetImpl(C var1, boolean var2, C var3, boolean var4) {
      return (ContiguousSet<C>)(var1.compareTo(var3) == 0 && !var2 && !var4
         ? new EmptyContiguousSet<>(this.domain)
         : this.intersectionInCurrentDomain(Range.range((C)var1, BoundType.forBoolean(var2), (C)var3, BoundType.forBoolean(var4))));
   }

   @Override
   ContiguousSet<C> tailSetImpl(C var1, boolean var2) {
      return this.intersectionInCurrentDomain(Range.downTo((C)var1, BoundType.forBoolean(var2)));
   }

   @Override
   Object writeReplace() {
      return new RegularContiguousSet.SerializedForm(this.range, this.domain);
   }

   private static final class SerializedForm<C extends Comparable> implements Serializable {
      final DiscreteDomain<C> domain;
      final Range<C> range;

      private SerializedForm(Range<C> var1, DiscreteDomain<C> var2) {
         this.range = var1;
         this.domain = var2;
      }

      private Object readResolve() {
         return new RegularContiguousSet<>(this.range, this.domain);
      }
   }
}
