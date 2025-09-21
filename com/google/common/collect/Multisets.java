package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Multisets {
   private Multisets() {
   }

   private static <E> boolean addAllImpl(Multiset<E> var0, AbstractMapBasedMultiset<? extends E> var1) {
      if (var1.isEmpty()) {
         return false;
      } else {
         var1.addTo(var0);
         return true;
      }
   }

   private static <E> boolean addAllImpl(Multiset<E> var0, Multiset<? extends E> var1) {
      if (var1 instanceof AbstractMapBasedMultiset) {
         return addAllImpl(var0, (AbstractMapBasedMultiset<? extends E>)var1);
      } else if (var1.isEmpty()) {
         return false;
      } else {
         for (Multiset.Entry var2 : var1.entrySet()) {
            var0.add(var2.getElement(), var2.getCount());
         }

         return true;
      }
   }

   static <E> boolean addAllImpl(Multiset<E> var0, Collection<? extends E> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      if (var1 instanceof Multiset) {
         return addAllImpl(var0, cast(var1));
      } else {
         return var1.isEmpty() ? false : Iterators.addAll(var0, var1.iterator());
      }
   }

   static <T> Multiset<T> cast(Iterable<T> var0) {
      return (Multiset<T>)var0;
   }

   public static boolean containsOccurrences(Multiset<?> var0, Multiset<?> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);

      for (Multiset.Entry var2 : var1.entrySet()) {
         if (var0.count(var2.getElement()) < var2.getCount()) {
            return false;
         }
      }

      return true;
   }

   public static <E> ImmutableMultiset<E> copyHighestCountFirst(Multiset<E> var0) {
      Multiset.Entry[] var1 = var0.entrySet().toArray(new Multiset.Entry[0]);
      Arrays.sort(var1, Multisets.DecreasingCount.INSTANCE);
      return ImmutableMultiset.copyFromEntries(Arrays.asList(var1));
   }

   public static <E> Multiset<E> difference(Multiset<E> var0, Multiset<?> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new Multisets.ViewMultiset<E>(var0, var1) {
         final Multiset val$multiset1;
         final Multiset val$multiset2;

         {
            this.val$multiset1 = var1;
            this.val$multiset2 = var2;
         }

         @Override
         public void clear() {
            throw new UnsupportedOperationException();
         }

         @Override
         public int count(@CheckForNull Object var1) {
            int var3 = this.val$multiset1.count(var1);
            int var2 = 0;
            if (var3 != 0) {
               var2 = Math.max(0, var3 - this.val$multiset2.count(var1));
            }

            return var2;
         }

         @Override
         int distinctElements() {
            return Iterators.size(this.entryIterator());
         }

         @Override
         Iterator<E> elementIterator() {
            return new AbstractIterator<E>(this, this.val$multiset1.entrySet().iterator()) {
               final <unrepresentable> this$0;
               final Iterator val$iterator1;

               {
                  this.this$0 = var1;
                  this.val$iterator1 = var2;
               }

               @CheckForNull
               @Override
               protected E computeNext() {
                  while (this.val$iterator1.hasNext()) {
                     Multiset.Entry var2 = (Multiset.Entry)this.val$iterator1.next();
                     Object var1 = var2.getElement();
                     if (var2.getCount() > this.this$0.val$multiset2.count(var1)) {
                        return (E)var1;
                     }
                  }

                  return (E)this.endOfData();
               }
            };
         }

         @Override
         Iterator<Multiset.Entry<E>> entryIterator() {
            return new AbstractIterator<Multiset.Entry<E>>(this, this.val$multiset1.entrySet().iterator()) {
               final <unrepresentable> this$0;
               final Iterator val$iterator1;

               {
                  this.this$0 = var1;
                  this.val$iterator1 = var2;
               }

               @CheckForNull
               protected Multiset.Entry<E> computeNext() {
                  while (this.val$iterator1.hasNext()) {
                     Multiset.Entry var2 = (Multiset.Entry)this.val$iterator1.next();
                     Object var3 = var2.getElement();
                     int var1 = var2.getCount() - this.this$0.val$multiset2.count(var3);
                     if (var1 > 0) {
                        return Multisets.immutableEntry((E)var3, var1);
                     }
                  }

                  return this.endOfData();
               }
            };
         }
      };
   }

   static <E> Iterator<E> elementIterator(Iterator<Multiset.Entry<E>> var0) {
      return new TransformedIterator<Multiset.Entry<E>, E>(var0) {
         @ParametricNullness
         E transform(Multiset.Entry<E> var1) {
            return (E)var1.getElement();
         }
      };
   }

   static boolean equalsImpl(Multiset<?> var0, @CheckForNull Object var1) {
      if (var1 == var0) {
         return true;
      } else {
         if (var1 instanceof Multiset) {
            var1 = var1;
            if (var0.size() == var1.size() && var0.entrySet().size() == var1.entrySet().size()) {
               for (Multiset.Entry var4 : var1.entrySet()) {
                  if (var0.count(var4.getElement()) != var4.getCount()) {
                     return false;
                  }
               }

               return true;
            }
         }

         return false;
      }
   }

   public static <E> Multiset<E> filter(Multiset<E> var0, Predicate<? super E> var1) {
      if (var0 instanceof Multisets.FilteredMultiset) {
         Multisets.FilteredMultiset var2 = (Multisets.FilteredMultiset)var0;
         var1 = Predicates.and(var2.predicate, var1);
         return new Multisets.FilteredMultiset<>(var2.unfiltered, var1);
      } else {
         return new Multisets.FilteredMultiset<>(var0, var1);
      }
   }

   public static <E> Multiset.Entry<E> immutableEntry(@ParametricNullness E var0, int var1) {
      return new Multisets.ImmutableEntry<>((E)var0, var1);
   }

   static int inferDistinctElements(Iterable<?> var0) {
      return var0 instanceof Multiset ? ((Multiset)var0).elementSet().size() : 11;
   }

   public static <E> Multiset<E> intersection(Multiset<E> var0, Multiset<?> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new Multisets.ViewMultiset<E>(var0, var1) {
         final Multiset val$multiset1;
         final Multiset val$multiset2;

         {
            this.val$multiset1 = var1;
            this.val$multiset2 = var2;
         }

         @Override
         public int count(@CheckForNull Object var1) {
            int var2 = this.val$multiset1.count(var1);
            if (var2 == 0) {
               var2 = 0;
            } else {
               var2 = Math.min(var2, this.val$multiset2.count(var1));
            }

            return var2;
         }

         @Override
         Set<E> createElementSet() {
            return Sets.intersection(this.val$multiset1.elementSet(), this.val$multiset2.elementSet());
         }

         @Override
         Iterator<E> elementIterator() {
            throw new AssertionError("should never be called");
         }

         @Override
         Iterator<Multiset.Entry<E>> entryIterator() {
            return new AbstractIterator<Multiset.Entry<E>>(this, this.val$multiset1.entrySet().iterator()) {
               final <unrepresentable> this$0;
               final Iterator val$iterator1;

               {
                  this.this$0 = var1;
                  this.val$iterator1 = var2;
               }

               @CheckForNull
               protected Multiset.Entry<E> computeNext() {
                  while (this.val$iterator1.hasNext()) {
                     Multiset.Entry var2 = (Multiset.Entry)this.val$iterator1.next();
                     Object var3 = var2.getElement();
                     int var1 = Math.min(var2.getCount(), this.this$0.val$multiset2.count(var3));
                     if (var1 > 0) {
                        return Multisets.immutableEntry((E)var3, var1);
                     }
                  }

                  return this.endOfData();
               }
            };
         }
      };
   }

   static <E> Iterator<E> iteratorImpl(Multiset<E> var0) {
      return new Multisets.MultisetIteratorImpl<>(var0, var0.entrySet().iterator());
   }

   static int linearTimeSizeImpl(Multiset<?> var0) {
      Iterator var3 = var0.entrySet().iterator();
      long var1 = 0L;

      while (var3.hasNext()) {
         var1 += (long)((Multiset.Entry)var3.next()).getCount();
      }

      return Ints.saturatedCast(var1);
   }

   static boolean removeAllImpl(Multiset<?> var0, Collection<?> var1) {
      Object var2 = var1;
      if (var1 instanceof Multiset) {
         var2 = ((Multiset)var1).elementSet();
      }

      return var0.elementSet().removeAll((Collection<?>)var2);
   }

   public static boolean removeOccurrences(Multiset<?> var0, Multiset<?> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Iterator var5 = var0.entrySet().iterator();
      boolean var3 = false;

      while (var5.hasNext()) {
         Multiset.Entry var4 = (Multiset.Entry)var5.next();
         int var2 = var1.count(var4.getElement());
         if (var2 >= var4.getCount()) {
            var5.remove();
         } else {
            if (var2 <= 0) {
               continue;
            }

            var0.remove(var4.getElement(), var2);
         }

         var3 = true;
      }

      return var3;
   }

   public static boolean removeOccurrences(Multiset<?> var0, Iterable<?> var1) {
      if (var1 instanceof Multiset) {
         return removeOccurrences(var0, (Multiset<?>)var1);
      } else {
         Preconditions.checkNotNull(var0);
         Preconditions.checkNotNull(var1);
         boolean var2 = false;
         Iterator var3 = var1.iterator();

         while (var3.hasNext()) {
            var2 |= var0.remove(var3.next());
         }

         return var2;
      }
   }

   static boolean retainAllImpl(Multiset<?> var0, Collection<?> var1) {
      Preconditions.checkNotNull(var1);
      Object var2 = var1;
      if (var1 instanceof Multiset) {
         var2 = ((Multiset)var1).elementSet();
      }

      return var0.elementSet().retainAll((Collection<?>)var2);
   }

   public static boolean retainOccurrences(Multiset<?> var0, Multiset<?> var1) {
      return retainOccurrencesImpl(var0, var1);
   }

   private static <E> boolean retainOccurrencesImpl(Multiset<E> var0, Multiset<?> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Iterator var4 = var0.entrySet().iterator();
      boolean var3 = false;

      while (var4.hasNext()) {
         Multiset.Entry var5 = (Multiset.Entry)var4.next();
         int var2 = var1.count(var5.getElement());
         if (var2 == 0) {
            var4.remove();
         } else {
            if (var2 >= var5.getCount()) {
               continue;
            }

            var0.setCount(var5.getElement(), var2);
         }

         var3 = true;
      }

      return var3;
   }

   static <E> int setCountImpl(Multiset<E> var0, @ParametricNullness E var1, int var2) {
      CollectPreconditions.checkNonnegative(var2, "count");
      int var3 = var0.count(var1);
      var2 -= var3;
      if (var2 > 0) {
         var0.add(var1, var2);
      } else if (var2 < 0) {
         var0.remove(var1, -var2);
      }

      return var3;
   }

   static <E> boolean setCountImpl(Multiset<E> var0, @ParametricNullness E var1, int var2, int var3) {
      CollectPreconditions.checkNonnegative(var2, "oldCount");
      CollectPreconditions.checkNonnegative(var3, "newCount");
      if (var0.count(var1) == var2) {
         var0.setCount(var1, var3);
         return true;
      } else {
         return false;
      }
   }

   public static <E> Multiset<E> sum(Multiset<? extends E> var0, Multiset<? extends E> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new Multisets.ViewMultiset<E>(var0, var1) {
         final Multiset val$multiset1;
         final Multiset val$multiset2;

         {
            this.val$multiset1 = var1;
            this.val$multiset2 = var2;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            boolean var2;
            if (!this.val$multiset1.contains(var1) && !this.val$multiset2.contains(var1)) {
               var2 = false;
            } else {
               var2 = true;
            }

            return var2;
         }

         @Override
         public int count(@CheckForNull Object var1) {
            return this.val$multiset1.count(var1) + this.val$multiset2.count(var1);
         }

         @Override
         Set<E> createElementSet() {
            return Sets.union(this.val$multiset1.elementSet(), this.val$multiset2.elementSet());
         }

         @Override
         Iterator<E> elementIterator() {
            throw new AssertionError("should never be called");
         }

         @Override
         Iterator<Multiset.Entry<E>> entryIterator() {
            return new AbstractIterator<Multiset.Entry<E>>(this, this.val$multiset1.entrySet().iterator(), this.val$multiset2.entrySet().iterator()) {
               final <unrepresentable> this$0;
               final Iterator val$iterator1;
               final Iterator val$iterator2;

               {
                  this.this$0 = var1;
                  this.val$iterator1 = var2;
                  this.val$iterator2 = var3;
               }

               @CheckForNull
               protected Multiset.Entry<E> computeNext() {
                  if (this.val$iterator1.hasNext()) {
                     Multiset.Entry var4 = (Multiset.Entry)this.val$iterator1.next();
                     Object var3 = var4.getElement();
                     return Multisets.immutableEntry((E)var3, var4.getCount() + this.this$0.val$multiset2.count(var3));
                  } else {
                     while (this.val$iterator2.hasNext()) {
                        Multiset.Entry var2 = (Multiset.Entry)this.val$iterator2.next();
                        Object var1 = var2.getElement();
                        if (!this.this$0.val$multiset1.contains(var1)) {
                           return Multisets.immutableEntry((E)var1, var2.getCount());
                        }
                     }

                     return this.endOfData();
                  }
               }
            };
         }

         @Override
         public boolean isEmpty() {
            boolean var1;
            if (this.val$multiset1.isEmpty() && this.val$multiset2.isEmpty()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public int size() {
            return IntMath.saturatedAdd(this.val$multiset1.size(), this.val$multiset2.size());
         }
      };
   }

   public static <E> Multiset<E> union(Multiset<? extends E> var0, Multiset<? extends E> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new Multisets.ViewMultiset<E>(var0, var1) {
         final Multiset val$multiset1;
         final Multiset val$multiset2;

         {
            this.val$multiset1 = var1;
            this.val$multiset2 = var2;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            boolean var2;
            if (!this.val$multiset1.contains(var1) && !this.val$multiset2.contains(var1)) {
               var2 = false;
            } else {
               var2 = true;
            }

            return var2;
         }

         @Override
         public int count(@CheckForNull Object var1) {
            return Math.max(this.val$multiset1.count(var1), this.val$multiset2.count(var1));
         }

         @Override
         Set<E> createElementSet() {
            return Sets.union(this.val$multiset1.elementSet(), this.val$multiset2.elementSet());
         }

         @Override
         Iterator<E> elementIterator() {
            throw new AssertionError("should never be called");
         }

         @Override
         Iterator<Multiset.Entry<E>> entryIterator() {
            return new AbstractIterator<Multiset.Entry<E>>(this, this.val$multiset1.entrySet().iterator(), this.val$multiset2.entrySet().iterator()) {
               final <unrepresentable> this$0;
               final Iterator val$iterator1;
               final Iterator val$iterator2;

               {
                  this.this$0 = var1;
                  this.val$iterator1 = var2;
                  this.val$iterator2 = var3;
               }

               @CheckForNull
               protected Multiset.Entry<E> computeNext() {
                  if (this.val$iterator1.hasNext()) {
                     Multiset.Entry var4 = (Multiset.Entry)this.val$iterator1.next();
                     Object var3 = var4.getElement();
                     return Multisets.immutableEntry((E)var3, Math.max(var4.getCount(), this.this$0.val$multiset2.count(var3)));
                  } else {
                     while (this.val$iterator2.hasNext()) {
                        Multiset.Entry var1 = (Multiset.Entry)this.val$iterator2.next();
                        Object var2 = var1.getElement();
                        if (!this.this$0.val$multiset1.contains(var2)) {
                           return Multisets.immutableEntry((E)var2, var1.getCount());
                        }
                     }

                     return this.endOfData();
                  }
               }
            };
         }

         @Override
         public boolean isEmpty() {
            boolean var1;
            if (this.val$multiset1.isEmpty() && this.val$multiset2.isEmpty()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }
      };
   }

   @Deprecated
   public static <E> Multiset<E> unmodifiableMultiset(ImmutableMultiset<E> var0) {
      return Preconditions.checkNotNull(var0);
   }

   public static <E> Multiset<E> unmodifiableMultiset(Multiset<? extends E> var0) {
      return (Multiset<E>)(!(var0 instanceof Multisets.UnmodifiableMultiset) && !(var0 instanceof ImmutableMultiset)
         ? new Multisets.UnmodifiableMultiset<>(Preconditions.checkNotNull(var0))
         : var0);
   }

   public static <E> SortedMultiset<E> unmodifiableSortedMultiset(SortedMultiset<E> var0) {
      return new UnmodifiableSortedMultiset<>(Preconditions.checkNotNull(var0));
   }

   abstract static class AbstractEntry<E> implements Multiset.Entry<E> {
      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Multiset.Entry;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.getCount() == var1.getCount()) {
               var2 = var3;
               if (Objects.equal(this.getElement(), var1.getElement())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         Object var2 = this.getElement();
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.hashCode();
         }

         return var1 ^ this.getCount();
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.getElement());
         int var1 = this.getCount();
         if (var1 != 1) {
            StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 14);
            var3.append(var2);
            var3.append(" x ");
            var3.append(var1);
            var2 = var3.toString();
         }

         return var2;
      }
   }

   private static final class DecreasingCount implements Comparator<Multiset.Entry<?>> {
      static final Multisets.DecreasingCount INSTANCE = new Multisets.DecreasingCount();

      public int compare(Multiset.Entry<?> var1, Multiset.Entry<?> var2) {
         return var2.getCount() - var1.getCount();
      }
   }

   abstract static class ElementSet<E> extends Sets.ImprovedAbstractSet<E> {
      @Override
      public void clear() {
         this.multiset().clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.multiset().contains(var1);
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return this.multiset().containsAll(var1);
      }

      @Override
      public boolean isEmpty() {
         return this.multiset().isEmpty();
      }

      @Override
      public abstract Iterator<E> iterator();

      abstract Multiset<E> multiset();

      @Override
      public boolean remove(@CheckForNull Object var1) {
         boolean var2;
         if (this.multiset().remove(var1, Integer.MAX_VALUE) > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public int size() {
         return this.multiset().entrySet().size();
      }
   }

   abstract static class EntrySet<E> extends Sets.ImprovedAbstractSet<Multiset.Entry<E>> {
      @Override
      public void clear() {
         this.multiset().clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Multiset.Entry;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            if (var1.getCount() <= 0) {
               return false;
            }

            var2 = var3;
            if (this.multiset().count(var1.getElement()) == var1.getCount()) {
               var2 = true;
            }
         }

         return var2;
      }

      abstract Multiset<E> multiset();

      @Override
      public boolean remove(@CheckForNull Object var1) {
         if (var1 instanceof Multiset.Entry) {
            Multiset.Entry var3 = (Multiset.Entry)var1;
            var1 = var3.getElement();
            int var2 = var3.getCount();
            if (var2 != 0) {
               return this.multiset().setCount((E)var1, var2, 0);
            }
         }

         return false;
      }
   }

   private static final class FilteredMultiset<E> extends Multisets.ViewMultiset<E> {
      final Predicate<? super E> predicate;
      final Multiset<E> unfiltered;

      FilteredMultiset(Multiset<E> var1, Predicate<? super E> var2) {
         this.unfiltered = Preconditions.checkNotNull(var1);
         this.predicate = Preconditions.checkNotNull(var2);
      }

      @Override
      public int add(@ParametricNullness E var1, int var2) {
         Preconditions.checkArgument(this.predicate.apply((E)var1), "Element %s does not match predicate %s", var1, this.predicate);
         return this.unfiltered.add((E)var1, var2);
      }

      @Override
      public int count(@CheckForNull Object var1) {
         int var2 = this.unfiltered.count(var1);
         if (var2 > 0) {
            if (!this.predicate.apply((E)var1)) {
               var2 = 0;
            }

            return var2;
         } else {
            return 0;
         }
      }

      @Override
      Set<E> createElementSet() {
         return Sets.filter(this.unfiltered.elementSet(), this.predicate);
      }

      @Override
      Set<Multiset.Entry<E>> createEntrySet() {
         return Sets.filter(this.unfiltered.entrySet(), new Predicate<Multiset.Entry<E>>(this) {
            final Multisets.FilteredMultiset this$0;

            {
               this.this$0 = var1;
            }

            public boolean apply(Multiset.Entry<E> var1) {
               return this.this$0.predicate.apply((E)var1.getElement());
            }
         });
      }

      @Override
      Iterator<E> elementIterator() {
         throw new AssertionError("should never be called");
      }

      @Override
      Iterator<Multiset.Entry<E>> entryIterator() {
         throw new AssertionError("should never be called");
      }

      public UnmodifiableIterator<E> iterator() {
         return Iterators.filter(this.unfiltered.iterator(), this.predicate);
      }

      @Override
      public int remove(@CheckForNull Object var1, int var2) {
         CollectPreconditions.checkNonnegative(var2, "occurrences");
         if (var2 == 0) {
            return this.count(var1);
         } else {
            if (this.contains(var1)) {
               var2 = this.unfiltered.remove(var1, var2);
            } else {
               var2 = 0;
            }

            return var2;
         }
      }
   }

   static class ImmutableEntry<E> extends Multisets.AbstractEntry<E> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final int count;
      @ParametricNullness
      private final E element;

      ImmutableEntry(@ParametricNullness E var1, int var2) {
         this.element = (E)var1;
         this.count = var2;
         CollectPreconditions.checkNonnegative(var2, "count");
      }

      @Override
      public final int getCount() {
         return this.count;
      }

      @ParametricNullness
      @Override
      public final E getElement() {
         return this.element;
      }

      @CheckForNull
      public Multisets.ImmutableEntry<E> nextInBucket() {
         return null;
      }
   }

   static final class MultisetIteratorImpl<E> implements Iterator<E> {
      private boolean canRemove;
      @CheckForNull
      private Multiset.Entry<E> currentEntry;
      private final Iterator<Multiset.Entry<E>> entryIterator;
      private int laterCount;
      private final Multiset<E> multiset;
      private int totalCount;

      MultisetIteratorImpl(Multiset<E> var1, Iterator<Multiset.Entry<E>> var2) {
         this.multiset = var1;
         this.entryIterator = var2;
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.laterCount <= 0 && !this.entryIterator.hasNext()) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      @ParametricNullness
      @Override
      public E next() {
         if (this.hasNext()) {
            if (this.laterCount == 0) {
               Multiset.Entry var2 = this.entryIterator.next();
               this.currentEntry = var2;
               int var1 = var2.getCount();
               this.laterCount = var1;
               this.totalCount = var1;
            }

            this.laterCount--;
            this.canRemove = true;
            Multiset.Entry var3 = this.currentEntry;
            java.util.Objects.requireNonNull(var3);
            return (E)var3.getElement();
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public void remove() {
         CollectPreconditions.checkRemove(this.canRemove);
         if (this.totalCount == 1) {
            this.entryIterator.remove();
         } else {
            Multiset var2 = this.multiset;
            Multiset.Entry var1 = this.currentEntry;
            java.util.Objects.requireNonNull(var1);
            var2.remove(var1.getElement());
         }

         this.totalCount--;
         this.canRemove = false;
      }
   }

   static class UnmodifiableMultiset<E> extends ForwardingMultiset<E> implements Serializable {
      private static final long serialVersionUID = 0L;
      final Multiset<? extends E> delegate;
      @CheckForNull
      transient Set<E> elementSet;
      @CheckForNull
      transient Set<Multiset.Entry<E>> entrySet;

      UnmodifiableMultiset(Multiset<? extends E> var1) {
         this.delegate = var1;
      }

      @Override
      public int add(@ParametricNullness E var1, int var2) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean add(@ParametricNullness E var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean addAll(Collection<? extends E> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void clear() {
         throw new UnsupportedOperationException();
      }

      Set<E> createElementSet() {
         return Collections.unmodifiableSet(this.delegate.elementSet());
      }

      @Override
      protected Multiset<E> delegate() {
         return (Multiset<E>)this.delegate;
      }

      @Override
      public Set<E> elementSet() {
         Set var2 = this.elementSet;
         Set var1 = var2;
         if (var2 == null) {
            var1 = this.createElementSet();
            this.elementSet = var1;
         }

         return var1;
      }

      @Override
      public Set<Multiset.Entry<E>> entrySet() {
         Set var2 = this.entrySet;
         Set var1 = var2;
         if (var2 == null) {
            var1 = Collections.unmodifiableSet(this.delegate.entrySet());
            this.entrySet = var1;
         }

         return var1;
      }

      @Override
      public Iterator<E> iterator() {
         return Iterators.unmodifiableIterator(this.delegate.iterator());
      }

      @Override
      public int remove(@CheckForNull Object var1, int var2) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public int setCount(@ParametricNullness E var1, int var2) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean setCount(@ParametricNullness E var1, int var2, int var3) {
         throw new UnsupportedOperationException();
      }
   }

   private abstract static class ViewMultiset<E> extends AbstractMultiset<E> {
      private ViewMultiset() {
      }

      @Override
      public void clear() {
         this.elementSet().clear();
      }

      @Override
      int distinctElements() {
         return this.elementSet().size();
      }

      @Override
      public Iterator<E> iterator() {
         return Multisets.iteratorImpl(this);
      }

      @Override
      public int size() {
         return Multisets.linearTimeSizeImpl(this);
      }
   }
}
