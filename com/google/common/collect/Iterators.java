package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.primitives.Ints;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Iterators {
   private Iterators() {
   }

   public static <T> boolean addAll(Collection<T> var0, Iterator<? extends T> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      boolean var2 = false;

      while (var1.hasNext()) {
         var2 |= var0.add(var1.next());
      }

      return var2;
   }

   public static int advance(Iterator<?> var0, int var1) {
      Preconditions.checkNotNull(var0);
      int var2 = 0;
      boolean var3;
      if (var1 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3, "numberToAdvance must be nonnegative");

      while (var2 < var1 && var0.hasNext()) {
         var0.next();
         var2++;
      }

      return var2;
   }

   public static <T> boolean all(Iterator<T> var0, Predicate<? super T> var1) {
      Preconditions.checkNotNull(var1);

      while (var0.hasNext()) {
         if (!var1.apply(var0.next())) {
            return false;
         }
      }

      return true;
   }

   public static <T> boolean any(Iterator<T> var0, Predicate<? super T> var1) {
      boolean var2;
      if (indexOf(var0, var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static <T> Enumeration<T> asEnumeration(Iterator<T> var0) {
      Preconditions.checkNotNull(var0);
      return new Enumeration<T>(var0) {
         final Iterator val$iterator;

         {
            this.val$iterator = var1;
         }

         @Override
         public boolean hasMoreElements() {
            return this.val$iterator.hasNext();
         }

         @ParametricNullness
         @Override
         public T nextElement() {
            return (T)this.val$iterator.next();
         }
      };
   }

   static <T> ListIterator<T> cast(Iterator<T> var0) {
      return (ListIterator<T>)var0;
   }

   static void checkNonnegative(int var0) {
      if (var0 < 0) {
         StringBuilder var1 = new StringBuilder(43);
         var1.append("position (");
         var1.append(var0);
         var1.append(") must not be negative");
         throw new IndexOutOfBoundsException(var1.toString());
      }
   }

   static void clear(Iterator<?> var0) {
      Preconditions.checkNotNull(var0);

      while (var0.hasNext()) {
         var0.next();
         var0.remove();
      }
   }

   public static <T> Iterator<T> concat(Iterator<? extends Iterator<? extends T>> var0) {
      return new Iterators.ConcatenatedIterator<>(var0);
   }

   public static <T> Iterator<T> concat(Iterator<? extends T> var0, Iterator<? extends T> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return concat(consumingForArray(var0, var1));
   }

   public static <T> Iterator<T> concat(Iterator<? extends T> var0, Iterator<? extends T> var1, Iterator<? extends T> var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      return concat(consumingForArray(var0, var1, var2));
   }

   public static <T> Iterator<T> concat(Iterator<? extends T> var0, Iterator<? extends T> var1, Iterator<? extends T> var2, Iterator<? extends T> var3) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Preconditions.checkNotNull(var3);
      return concat(consumingForArray(var0, var1, var2, var3));
   }

   public static <T> Iterator<T> concat(Iterator<? extends T>... var0) {
      return concatNoDefensiveCopy(Arrays.copyOf(var0, var0.length));
   }

   static <T> Iterator<T> concatNoDefensiveCopy(Iterator<? extends T>... var0) {
      Iterator[] var3 = Preconditions.checkNotNull(var0);
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         Preconditions.checkNotNull(var3[var1]);
      }

      return concat(consumingForArray(var0));
   }

   private static <I extends Iterator<?>> Iterator<I> consumingForArray(I... var0) {
      return new UnmodifiableIterator<I>(var0) {
         int index;
         final Iterator[] val$elements;

         {
            this.val$elements = var1;
            this.index = 0;
         }

         @Override
         public boolean hasNext() {
            boolean var1;
            if (this.index < this.val$elements.length) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public I next() {
            if (this.hasNext()) {
               Iterator var2 = this.val$elements[this.index];
               Objects.requireNonNull(var2);
               Iterator var3 = var2;
               Iterator[] var4 = this.val$elements;
               int var1 = this.index;
               var4[var1] = null;
               this.index = var1 + 1;
               return (I)var3;
            } else {
               throw new NoSuchElementException();
            }
         }
      };
   }

   public static <T> Iterator<T> consumingIterator(Iterator<T> var0) {
      Preconditions.checkNotNull(var0);
      return new UnmodifiableIterator<T>(var0) {
         final Iterator val$iterator;

         {
            this.val$iterator = var1;
         }

         @Override
         public boolean hasNext() {
            return this.val$iterator.hasNext();
         }

         @ParametricNullness
         @Override
         public T next() {
            Object var1 = this.val$iterator.next();
            this.val$iterator.remove();
            return (T)var1;
         }

         @Override
         public String toString() {
            return "Iterators.consumingIterator(...)";
         }
      };
   }

   public static boolean contains(Iterator<?> var0, @CheckForNull Object var1) {
      if (var1 == null) {
         while (var0.hasNext()) {
            if (var0.next() == null) {
               return true;
            }
         }
      } else {
         while (var0.hasNext()) {
            if (var1.equals(var0.next())) {
               return true;
            }
         }
      }

      return false;
   }

   public static <T> Iterator<T> cycle(Iterable<T> var0) {
      Preconditions.checkNotNull(var0);
      return new Iterator<T>(var0) {
         Iterator<T> iterator;
         final Iterable val$iterable;

         {
            this.val$iterable = var1;
            this.iterator = Iterators.emptyModifiableIterator();
         }

         @Override
         public boolean hasNext() {
            boolean var1;
            if (!this.iterator.hasNext() && !this.val$iterable.iterator().hasNext()) {
               var1 = false;
            } else {
               var1 = true;
            }

            return var1;
         }

         @ParametricNullness
         @Override
         public T next() {
            if (!this.iterator.hasNext()) {
               Iterator var1 = this.val$iterable.iterator();
               this.iterator = var1;
               if (!var1.hasNext()) {
                  throw new NoSuchElementException();
               }
            }

            return this.iterator.next();
         }

         @Override
         public void remove() {
            this.iterator.remove();
         }
      };
   }

   @SafeVarargs
   public static <T> Iterator<T> cycle(T... var0) {
      return cycle(Lists.newArrayList((T[])var0));
   }

   public static boolean elementsEqual(Iterator<?> var0, Iterator<?> var1) {
      while (var0.hasNext()) {
         if (!var1.hasNext()) {
            return false;
         }

         if (!com.google.common.base.Objects.equal(var0.next(), var1.next())) {
            return false;
         }
      }

      return var1.hasNext() ^ true;
   }

   static <T> UnmodifiableIterator<T> emptyIterator() {
      return emptyListIterator();
   }

   static <T> UnmodifiableListIterator<T> emptyListIterator() {
      return (UnmodifiableListIterator<T>)Iterators.ArrayItr.EMPTY;
   }

   static <T> Iterator<T> emptyModifiableIterator() {
      return Iterators.EmptyModifiableIterator.INSTANCE;
   }

   public static <T> UnmodifiableIterator<T> filter(Iterator<T> var0, Predicate<? super T> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new AbstractIterator<T>(var0, var1) {
         final Predicate val$retainIfTrue;
         final Iterator val$unfiltered;

         {
            this.val$unfiltered = var1;
            this.val$retainIfTrue = var2;
         }

         @CheckForNull
         @Override
         protected T computeNext() {
            while (this.val$unfiltered.hasNext()) {
               Object var1 = this.val$unfiltered.next();
               if (this.val$retainIfTrue.apply(var1)) {
                  return (T)var1;
               }
            }

            return (T)this.endOfData();
         }
      };
   }

   public static <T> UnmodifiableIterator<T> filter(Iterator<?> var0, Class<T> var1) {
      return filter(var0, Predicates.instanceOf(var1));
   }

   @ParametricNullness
   public static <T> T find(Iterator<T> var0, Predicate<? super T> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);

      while (var0.hasNext()) {
         Object var2 = var0.next();
         if (var1.apply(var2)) {
            return (T)var2;
         }
      }

      throw new NoSuchElementException();
   }

   @CheckForNull
   public static <T> T find(Iterator<? extends T> var0, Predicate<? super T> var1, @CheckForNull T var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);

      while (var0.hasNext()) {
         Object var3 = var0.next();
         if (var1.apply(var3)) {
            return (T)var3;
         }
      }

      return (T)var2;
   }

   @SafeVarargs
   public static <T> UnmodifiableIterator<T> forArray(T... var0) {
      return forArray((T[])var0, 0, var0.length, 0);
   }

   static <T> UnmodifiableListIterator<T> forArray(T[] var0, int var1, int var2, int var3) {
      boolean var4;
      if (var2 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4);
      Preconditions.checkPositionIndexes(var1, var1 + var2, var0.length);
      Preconditions.checkPositionIndex(var3, var2);
      return (UnmodifiableListIterator<T>)(var2 == 0 ? emptyListIterator() : new Iterators.ArrayItr<>((T[])var0, var1, var2, var3));
   }

   public static <T> UnmodifiableIterator<T> forEnumeration(Enumeration<T> var0) {
      Preconditions.checkNotNull(var0);
      return new UnmodifiableIterator<T>(var0) {
         final Enumeration val$enumeration;

         {
            this.val$enumeration = var1;
         }

         @Override
         public boolean hasNext() {
            return this.val$enumeration.hasMoreElements();
         }

         @ParametricNullness
         @Override
         public T next() {
            return (T)this.val$enumeration.nextElement();
         }
      };
   }

   public static int frequency(Iterator<?> var0, @CheckForNull Object var1) {
      int var2 = 0;

      while (contains(var0, var1)) {
         var2++;
      }

      return var2;
   }

   @ParametricNullness
   public static <T> T get(Iterator<T> var0, int var1) {
      checkNonnegative(var1);
      int var2 = advance(var0, var1);
      if (var0.hasNext()) {
         return (T)var0.next();
      } else {
         StringBuilder var3 = new StringBuilder(91);
         var3.append("position (");
         var3.append(var1);
         var3.append(") must be less than the number of elements that remained (");
         var3.append(var2);
         var3.append(")");
         throw new IndexOutOfBoundsException(var3.toString());
      }
   }

   @ParametricNullness
   public static <T> T get(Iterator<? extends T> var0, int var1, @ParametricNullness T var2) {
      checkNonnegative(var1);
      advance(var0, var1);
      return getNext(var0, (T)var2);
   }

   @ParametricNullness
   public static <T> T getLast(Iterator<T> var0) {
      Object var1;
      do {
         var1 = var0.next();
      } while (var0.hasNext());

      return (T)var1;
   }

   @ParametricNullness
   public static <T> T getLast(Iterator<? extends T> var0, @ParametricNullness T var1) {
      if (var0.hasNext()) {
         var1 = getLast(var0);
      }

      return (T)var1;
   }

   @ParametricNullness
   public static <T> T getNext(Iterator<? extends T> var0, @ParametricNullness T var1) {
      if (var0.hasNext()) {
         var1 = var0.next();
      }

      return (T)var1;
   }

   @ParametricNullness
   public static <T> T getOnlyElement(Iterator<T> var0) {
      Object var2 = var0.next();
      if (!var0.hasNext()) {
         return (T)var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("expected one element but was: <");
         var3.append(var2);

         for (int var1 = 0; var1 < 4 && var0.hasNext(); var1++) {
            var3.append(", ");
            var3.append(var0.next());
         }

         if (var0.hasNext()) {
            var3.append(", ...");
         }

         var3.append('>');
         throw new IllegalArgumentException(var3.toString());
      }
   }

   @ParametricNullness
   public static <T> T getOnlyElement(Iterator<? extends T> var0, @ParametricNullness T var1) {
      if (var0.hasNext()) {
         var1 = getOnlyElement(var0);
      }

      return (T)var1;
   }

   public static <T> int indexOf(Iterator<T> var0, Predicate<? super T> var1) {
      Preconditions.checkNotNull(var1, "predicate");

      for (int var2 = 0; var0.hasNext(); var2++) {
         if (var1.apply(var0.next())) {
            return var2;
         }
      }

      return -1;
   }

   public static <T> Iterator<T> limit(Iterator<T> var0, int var1) {
      Preconditions.checkNotNull(var0);
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "limit is negative");
      return new Iterator<T>(var1, var0) {
         private int count;
         final Iterator val$iterator;
         final int val$limitSize;

         {
            this.val$limitSize = var1;
            this.val$iterator = var2;
         }

         @Override
         public boolean hasNext() {
            boolean var1;
            if (this.count < this.val$limitSize && this.val$iterator.hasNext()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @ParametricNullness
         @Override
         public T next() {
            if (this.hasNext()) {
               this.count++;
               return (T)this.val$iterator.next();
            } else {
               throw new NoSuchElementException();
            }
         }

         @Override
         public void remove() {
            this.val$iterator.remove();
         }
      };
   }

   public static <T> UnmodifiableIterator<T> mergeSorted(Iterable<? extends Iterator<? extends T>> var0, Comparator<? super T> var1) {
      Preconditions.checkNotNull(var0, "iterators");
      Preconditions.checkNotNull(var1, "comparator");
      return new Iterators.MergingIterator<>(var0, var1);
   }

   public static <T> UnmodifiableIterator<List<T>> paddedPartition(Iterator<T> var0, int var1) {
      return partitionImpl(var0, var1, true);
   }

   public static <T> UnmodifiableIterator<List<T>> partition(Iterator<T> var0, int var1) {
      return partitionImpl(var0, var1, false);
   }

   private static <T> UnmodifiableIterator<List<T>> partitionImpl(Iterator<T> var0, int var1, boolean var2) {
      Preconditions.checkNotNull(var0);
      boolean var3;
      if (var1 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      return new UnmodifiableIterator<List<T>>(var0, var1, var2) {
         final Iterator val$iterator;
         final boolean val$pad;
         final int val$size;

         {
            this.val$iterator = var1;
            this.val$size = var2;
            this.val$pad = var3;
         }

         @Override
         public boolean hasNext() {
            return this.val$iterator.hasNext();
         }

         public List<T> next() {
            if (!this.hasNext()) {
               throw new NoSuchElementException();
            } else {
               Object[] var3 = new Object[this.val$size];

               int var1;
               for (var1 = 0; var1 < this.val$size && this.val$iterator.hasNext(); var1++) {
                  var3[var1] = this.val$iterator.next();
               }

               for (int var2 = var1; var2 < this.val$size; var2++) {
                  var3[var2] = null;
               }

               List var4 = Collections.unmodifiableList(Arrays.asList(var3));
               List var5 = var4;
               if (!this.val$pad) {
                  if (var1 == this.val$size) {
                     var5 = var4;
                  } else {
                     var5 = var4.subList(0, var1);
                  }
               }

               return var5;
            }
         }
      };
   }

   @Deprecated
   public static <T> PeekingIterator<T> peekingIterator(PeekingIterator<T> var0) {
      return Preconditions.checkNotNull(var0);
   }

   public static <T> PeekingIterator<T> peekingIterator(Iterator<? extends T> var0) {
      return var0 instanceof Iterators.PeekingImpl ? (Iterators.PeekingImpl)var0 : new Iterators.PeekingImpl<>(var0);
   }

   @CheckForNull
   static <T> T pollNext(Iterator<T> var0) {
      if (var0.hasNext()) {
         Object var1 = var0.next();
         var0.remove();
         return (T)var1;
      } else {
         return null;
      }
   }

   public static boolean removeAll(Iterator<?> var0, Collection<?> var1) {
      Preconditions.checkNotNull(var1);
      boolean var2 = false;

      while (var0.hasNext()) {
         if (var1.contains(var0.next())) {
            var0.remove();
            var2 = true;
         }
      }

      return var2;
   }

   public static <T> boolean removeIf(Iterator<T> var0, Predicate<? super T> var1) {
      Preconditions.checkNotNull(var1);
      boolean var2 = false;

      while (var0.hasNext()) {
         if (var1.apply(var0.next())) {
            var0.remove();
            var2 = true;
         }
      }

      return var2;
   }

   public static boolean retainAll(Iterator<?> var0, Collection<?> var1) {
      Preconditions.checkNotNull(var1);
      boolean var2 = false;

      while (var0.hasNext()) {
         if (!var1.contains(var0.next())) {
            var0.remove();
            var2 = true;
         }
      }

      return var2;
   }

   public static <T> UnmodifiableIterator<T> singletonIterator(@ParametricNullness T var0) {
      return new UnmodifiableIterator<T>(var0) {
         boolean done;
         final Object val$value;

         {
            this.val$value = var1;
         }

         @Override
         public boolean hasNext() {
            return this.done ^ true;
         }

         @ParametricNullness
         @Override
         public T next() {
            if (!this.done) {
               this.done = true;
               return (T)this.val$value;
            } else {
               throw new NoSuchElementException();
            }
         }
      };
   }

   public static int size(Iterator<?> var0) {
      long var1;
      for (var1 = 0L; var0.hasNext(); var1++) {
         var0.next();
      }

      return Ints.saturatedCast(var1);
   }

   public static <T> T[] toArray(Iterator<? extends T> var0, Class<T> var1) {
      return (T[])Iterables.toArray(Lists.newArrayList(var0), var1);
   }

   public static String toString(Iterator<?> var0) {
      StringBuilder var2 = new StringBuilder();
      var2.append('[');
      boolean var1 = true;

      while (var0.hasNext()) {
         if (!var1) {
            var2.append(", ");
         }

         var1 = false;
         var2.append(var0.next());
      }

      var2.append(']');
      return var2.toString();
   }

   public static <F, T> Iterator<T> transform(Iterator<F> var0, Function<? super F, ? extends T> var1) {
      Preconditions.checkNotNull(var1);
      return new TransformedIterator<F, T>(var0, var1) {
         final Function val$function;

         {
            this.val$function = var2;
         }

         @ParametricNullness
         @Override
         T transform(@ParametricNullness F var1) {
            return (T)this.val$function.apply(var1);
         }
      };
   }

   public static <T> Optional<T> tryFind(Iterator<T> var0, Predicate<? super T> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);

      while (var0.hasNext()) {
         Object var2 = var0.next();
         if (var1.apply(var2)) {
            return Optional.of((T)var2);
         }
      }

      return Optional.absent();
   }

   @Deprecated
   public static <T> UnmodifiableIterator<T> unmodifiableIterator(UnmodifiableIterator<T> var0) {
      return Preconditions.checkNotNull(var0);
   }

   public static <T> UnmodifiableIterator<T> unmodifiableIterator(Iterator<? extends T> var0) {
      Preconditions.checkNotNull(var0);
      return var0 instanceof UnmodifiableIterator ? (UnmodifiableIterator)var0 : new UnmodifiableIterator<T>(var0) {
         final Iterator val$iterator;

         {
            this.val$iterator = var1;
         }

         @Override
         public boolean hasNext() {
            return this.val$iterator.hasNext();
         }

         @ParametricNullness
         @Override
         public T next() {
            return (T)this.val$iterator.next();
         }
      };
   }

   private static final class ArrayItr<T> extends AbstractIndexedListIterator<T> {
      static final UnmodifiableListIterator<Object> EMPTY = new Iterators.ArrayItr<>(new Object[0], 0, 0, 0);
      private final T[] array;
      private final int offset;

      ArrayItr(T[] var1, int var2, int var3, int var4) {
         super(var3, var4);
         this.array = (T[])var1;
         this.offset = var2;
      }

      @ParametricNullness
      @Override
      protected T get(int var1) {
         return this.array[this.offset + var1];
      }
   }

   private static class ConcatenatedIterator<T> implements Iterator<T> {
      private Iterator<? extends T> iterator = Iterators.emptyIterator();
      @CheckForNull
      private Deque<Iterator<? extends Iterator<? extends T>>> metaIterators;
      @CheckForNull
      private Iterator<? extends T> toRemove;
      @CheckForNull
      private Iterator<? extends Iterator<? extends T>> topMetaIterator;

      ConcatenatedIterator(Iterator<? extends Iterator<? extends T>> var1) {
         this.topMetaIterator = Preconditions.checkNotNull(var1);
      }

      @CheckForNull
      private Iterator<? extends Iterator<? extends T>> getTopMetaIterator() {
         while (true) {
            Iterator var1 = this.topMetaIterator;
            if (var1 != null && var1.hasNext()) {
               return this.topMetaIterator;
            }

            Deque var2 = this.metaIterators;
            if (var2 == null || var2.isEmpty()) {
               return null;
            }

            this.topMetaIterator = this.metaIterators.removeFirst();
         }
      }

      @Override
      public boolean hasNext() {
         while (!Preconditions.checkNotNull(this.iterator).hasNext()) {
            Iterator var1 = this.getTopMetaIterator();
            this.topMetaIterator = var1;
            if (var1 == null) {
               return false;
            }

            var1 = (Iterator)var1.next();
            this.iterator = var1;
            if (var1 instanceof Iterators.ConcatenatedIterator) {
               Iterators.ConcatenatedIterator var3 = (Iterators.ConcatenatedIterator)var1;
               this.iterator = var3.iterator;
               if (this.metaIterators == null) {
                  this.metaIterators = new ArrayDeque<>();
               }

               this.metaIterators.addFirst(this.topMetaIterator);
               if (var3.metaIterators != null) {
                  while (!var3.metaIterators.isEmpty()) {
                     this.metaIterators.addFirst(var3.metaIterators.removeLast());
                  }
               }

               this.topMetaIterator = var3.topMetaIterator;
            }
         }

         return true;
      }

      @ParametricNullness
      @Override
      public T next() {
         if (this.hasNext()) {
            Iterator var1 = this.iterator;
            this.toRemove = var1;
            return (T)var1.next();
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public void remove() {
         Iterator var1 = this.toRemove;
         if (var1 != null) {
            var1.remove();
            this.toRemove = null;
         } else {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
         }
      }
   }

   private static enum EmptyModifiableIterator implements Iterator<Object> {
      INSTANCE;
      private static final Iterators.EmptyModifiableIterator[] $VALUES = $values();

      @Override
      public boolean hasNext() {
         return false;
      }

      @Override
      public Object next() {
         throw new NoSuchElementException();
      }

      @Override
      public void remove() {
         CollectPreconditions.checkRemove(false);
      }
   }

   private static class MergingIterator<T> extends UnmodifiableIterator<T> {
      final Queue<PeekingIterator<T>> queue;

      public MergingIterator(Iterable<? extends Iterator<? extends T>> var1, Comparator<? super T> var2) {
         this.queue = new PriorityQueue<>(2, new Comparator<PeekingIterator<T>>(this, var2) {
            final Comparator val$itemComparator;

            {
               this.val$itemComparator = var2;
            }

            public int compare(PeekingIterator<T> var1, PeekingIterator<T> var2) {
               return this.val$itemComparator.compare(var1.peek(), var2.peek());
            }
         });

         for (Iterator var4 : var1) {
            if (var4.hasNext()) {
               this.queue.add(Iterators.peekingIterator(var4));
            }
         }
      }

      @Override
      public boolean hasNext() {
         return this.queue.isEmpty() ^ true;
      }

      @ParametricNullness
      @Override
      public T next() {
         PeekingIterator var1 = this.queue.remove();
         Object var2 = var1.next();
         if (var1.hasNext()) {
            this.queue.add(var1);
         }

         return (T)var2;
      }
   }

   private static class PeekingImpl<E> implements PeekingIterator<E> {
      private boolean hasPeeked;
      private final Iterator<? extends E> iterator;
      @CheckForNull
      private E peekedElement;

      public PeekingImpl(Iterator<? extends E> var1) {
         this.iterator = Preconditions.checkNotNull(var1);
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (!this.hasPeeked && !this.iterator.hasNext()) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      @ParametricNullness
      @Override
      public E next() {
         if (!this.hasPeeked) {
            return (E)this.iterator.next();
         } else {
            Object var1 = NullnessCasts.uncheckedCastNullableTToT(this.peekedElement);
            this.hasPeeked = false;
            this.peekedElement = null;
            return (E)var1;
         }
      }

      @ParametricNullness
      @Override
      public E peek() {
         if (!this.hasPeeked) {
            this.peekedElement = (E)this.iterator.next();
            this.hasPeeked = true;
         }

         return NullnessCasts.uncheckedCastNullableTToT(this.peekedElement);
      }

      @Override
      public void remove() {
         Preconditions.checkState(this.hasPeeked ^ true, "Can't remove after you've peeked at next");
         this.iterator.remove();
      }
   }
}
