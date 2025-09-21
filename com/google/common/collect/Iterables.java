package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Iterables {
   private Iterables() {
   }

   public static <T> boolean addAll(Collection<T> var0, Iterable<? extends T> var1) {
      return var1 instanceof Collection ? var0.addAll((Collection)var1) : Iterators.addAll(var0, Preconditions.checkNotNull(var1).iterator());
   }

   public static <T> boolean all(Iterable<T> var0, Predicate<? super T> var1) {
      return Iterators.all(var0.iterator(), var1);
   }

   public static <T> boolean any(Iterable<T> var0, Predicate<? super T> var1) {
      return Iterators.any(var0.iterator(), var1);
   }

   private static <E> Collection<E> castOrCopyToCollection(Iterable<E> var0) {
      if (var0 instanceof Collection) {
         var0 = var0;
      } else {
         var0 = Lists.newArrayList(var0.iterator());
      }

      return var0;
   }

   public static <T> Iterable<T> concat(Iterable<? extends Iterable<? extends T>> var0) {
      return FluentIterable.concat(var0);
   }

   public static <T> Iterable<T> concat(Iterable<? extends T> var0, Iterable<? extends T> var1) {
      return FluentIterable.concat(var0, var1);
   }

   public static <T> Iterable<T> concat(Iterable<? extends T> var0, Iterable<? extends T> var1, Iterable<? extends T> var2) {
      return FluentIterable.concat(var0, var1, var2);
   }

   public static <T> Iterable<T> concat(Iterable<? extends T> var0, Iterable<? extends T> var1, Iterable<? extends T> var2, Iterable<? extends T> var3) {
      return FluentIterable.concat(var0, var1, var2, var3);
   }

   @SafeVarargs
   public static <T> Iterable<T> concat(Iterable<? extends T>... var0) {
      return FluentIterable.concat(var0);
   }

   public static <T> Iterable<T> consumingIterable(Iterable<T> var0) {
      Preconditions.checkNotNull(var0);
      return new FluentIterable<T>(var0) {
         final Iterable val$iterable;

         {
            this.val$iterable = var1;
         }

         @Override
         public Iterator<T> iterator() {
            Iterable var1 = this.val$iterable;
            Object var2;
            if (var1 instanceof Queue) {
               var2 = new ConsumingQueueIterator((Queue<T>)var1);
            } else {
               var2 = Iterators.consumingIterator(var1.iterator());
            }

            return (Iterator<T>)var2;
         }

         @Override
         public String toString() {
            return "Iterables.consumingIterable(...)";
         }
      };
   }

   public static boolean contains(Iterable<? extends Object> var0, @CheckForNull Object var1) {
      return var0 instanceof Collection ? Collections2.safeContains((Collection<?>)var0, var1) : Iterators.contains(var0.iterator(), var1);
   }

   public static <T> Iterable<T> cycle(Iterable<T> var0) {
      Preconditions.checkNotNull(var0);
      return new FluentIterable<T>(var0) {
         final Iterable val$iterable;

         {
            this.val$iterable = var1;
         }

         @Override
         public Iterator<T> iterator() {
            return Iterators.cycle(this.val$iterable);
         }

         @Override
         public String toString() {
            return String.valueOf(this.val$iterable.toString()).concat(" (cycled)");
         }
      };
   }

   @SafeVarargs
   public static <T> Iterable<T> cycle(T... var0) {
      return cycle(Lists.newArrayList((T[])var0));
   }

   public static boolean elementsEqual(Iterable<?> var0, Iterable<?> var1) {
      if (var0 instanceof Collection && var1 instanceof Collection) {
         Collection var3 = (Collection)var0;
         Collection var2 = (Collection)var1;
         if (var3.size() != var2.size()) {
            return false;
         }
      }

      return Iterators.elementsEqual(var0.iterator(), var1.iterator());
   }

   public static <T> Iterable<T> filter(Iterable<T> var0, Predicate<? super T> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new FluentIterable<T>(var0, var1) {
         final Predicate val$retainIfTrue;
         final Iterable val$unfiltered;

         {
            this.val$unfiltered = var1;
            this.val$retainIfTrue = var2;
         }

         @Override
         public Iterator<T> iterator() {
            return Iterators.filter(this.val$unfiltered.iterator(), this.val$retainIfTrue);
         }
      };
   }

   public static <T> Iterable<T> filter(Iterable<?> var0, Class<T> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return filter(var0, Predicates.instanceOf(var1));
   }

   @ParametricNullness
   public static <T> T find(Iterable<T> var0, Predicate<? super T> var1) {
      return Iterators.find(var0.iterator(), var1);
   }

   @CheckForNull
   public static <T> T find(Iterable<? extends T> var0, Predicate<? super T> var1, @CheckForNull T var2) {
      return Iterators.find(var0.iterator(), var1, (T)var2);
   }

   public static int frequency(Iterable<?> var0, @CheckForNull Object var1) {
      if (var0 instanceof Multiset) {
         return ((Multiset)var0).count(var1);
      } else {
         return var0 instanceof Set ? ((Set)var0).contains(var1) : Iterators.frequency(var0.iterator(), var1);
      }
   }

   @ParametricNullness
   public static <T> T get(Iterable<T> var0, int var1) {
      Preconditions.checkNotNull(var0);
      Object var2;
      if (var0 instanceof List) {
         var2 = ((List)var0).get(var1);
      } else {
         var2 = Iterators.get(var0.iterator(), var1);
      }

      return (T)var2;
   }

   @ParametricNullness
   public static <T> T get(Iterable<? extends T> var0, int var1, @ParametricNullness T var2) {
      Preconditions.checkNotNull(var0);
      Iterators.checkNonnegative(var1);
      if (var0 instanceof List) {
         List var4 = Lists.cast(var0);
         if (var1 < var4.size()) {
            var2 = var4.get(var1);
         }

         return (T)var2;
      } else {
         Iterator var3 = var0.iterator();
         Iterators.advance(var3, var1);
         return Iterators.getNext(var3, (T)var2);
      }
   }

   @ParametricNullness
   public static <T> T getFirst(Iterable<? extends T> var0, @ParametricNullness T var1) {
      return Iterators.getNext(var0.iterator(), (T)var1);
   }

   @ParametricNullness
   public static <T> T getLast(Iterable<T> var0) {
      if (var0 instanceof List) {
         List var1 = (List)var0;
         if (!var1.isEmpty()) {
            return getLastInNonemptyList(var1);
         } else {
            throw new NoSuchElementException();
         }
      } else {
         return Iterators.getLast(var0.iterator());
      }
   }

   @ParametricNullness
   public static <T> T getLast(Iterable<? extends T> var0, @ParametricNullness T var1) {
      if (var0 instanceof Collection) {
         if (((Collection)var0).isEmpty()) {
            return (T)var1;
         }

         if (var0 instanceof List) {
            return getLastInNonemptyList(Lists.cast(var0));
         }
      }

      return Iterators.getLast(var0.iterator(), (T)var1);
   }

   @ParametricNullness
   private static <T> T getLastInNonemptyList(List<T> var0) {
      return (T)var0.get(var0.size() - 1);
   }

   @ParametricNullness
   public static <T> T getOnlyElement(Iterable<T> var0) {
      return Iterators.getOnlyElement(var0.iterator());
   }

   @ParametricNullness
   public static <T> T getOnlyElement(Iterable<? extends T> var0, @ParametricNullness T var1) {
      return Iterators.getOnlyElement(var0.iterator(), (T)var1);
   }

   public static <T> int indexOf(Iterable<T> var0, Predicate<? super T> var1) {
      return Iterators.indexOf(var0.iterator(), var1);
   }

   public static boolean isEmpty(Iterable<?> var0) {
      return var0 instanceof Collection ? ((Collection)var0).isEmpty() : var0.iterator().hasNext() ^ true;
   }

   public static <T> Iterable<T> limit(Iterable<T> var0, int var1) {
      Preconditions.checkNotNull(var0);
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "limit is negative");
      return new FluentIterable<T>(var0, var1) {
         final Iterable val$iterable;
         final int val$limitSize;

         {
            this.val$iterable = var1;
            this.val$limitSize = var2;
         }

         @Override
         public Iterator<T> iterator() {
            return Iterators.limit(this.val$iterable.iterator(), this.val$limitSize);
         }
      };
   }

   public static <T> Iterable<T> mergeSorted(Iterable<? extends Iterable<? extends T>> var0, Comparator<? super T> var1) {
      Preconditions.checkNotNull(var0, "iterables");
      Preconditions.checkNotNull(var1, "comparator");
      return new Iterables.UnmodifiableIterable<>(new FluentIterable<T>(var0, var1) {
         final Comparator val$comparator;
         final Iterable val$iterables;

         {
            this.val$iterables = var1;
            this.val$comparator = var2;
         }

         @Override
         public Iterator<T> iterator() {
            return Iterators.mergeSorted(Iterables.transform(this.val$iterables, Iterables.toIterator()), this.val$comparator);
         }
      });
   }

   public static <T> Iterable<List<T>> paddedPartition(Iterable<T> var0, int var1) {
      Preconditions.checkNotNull(var0);
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2);
      return new FluentIterable<List<T>>(var0, var1) {
         final Iterable val$iterable;
         final int val$size;

         {
            this.val$iterable = var1;
            this.val$size = var2;
         }

         @Override
         public Iterator<List<T>> iterator() {
            return Iterators.paddedPartition(this.val$iterable.iterator(), this.val$size);
         }
      };
   }

   public static <T> Iterable<List<T>> partition(Iterable<T> var0, int var1) {
      Preconditions.checkNotNull(var0);
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2);
      return new FluentIterable<List<T>>(var0, var1) {
         final Iterable val$iterable;
         final int val$size;

         {
            this.val$iterable = var1;
            this.val$size = var2;
         }

         @Override
         public Iterator<List<T>> iterator() {
            return Iterators.partition(this.val$iterable.iterator(), this.val$size);
         }
      };
   }

   public static boolean removeAll(Iterable<?> var0, Collection<?> var1) {
      boolean var2;
      if (var0 instanceof Collection) {
         var2 = ((Collection)var0).removeAll(Preconditions.checkNotNull(var1));
      } else {
         var2 = Iterators.removeAll(var0.iterator(), var1);
      }

      return var2;
   }

   @CheckForNull
   static <T> T removeFirstMatching(Iterable<T> var0, Predicate<? super T> var1) {
      Preconditions.checkNotNull(var1);
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         Object var3 = var2.next();
         if (var1.apply(var3)) {
            var2.remove();
            return (T)var3;
         }
      }

      return null;
   }

   public static <T> boolean removeIf(Iterable<T> var0, Predicate<? super T> var1) {
      return var0 instanceof RandomAccess && var0 instanceof List
         ? removeIfFromRandomAccessList((List<T>)var0, Preconditions.checkNotNull(var1))
         : Iterators.removeIf(var0.iterator(), var1);
   }

   private static <T> boolean removeIfFromRandomAccessList(List<T> var0, Predicate<? super T> var1) {
      boolean var5 = false;
      int var2 = 0;
      int var4 = 0;

      while (var2 < var0.size()) {
         Object var6 = var0.get(var2);
         int var3 = var4;
         if (!var1.apply(var6)) {
            if (var2 > var4) {
               try {
                  var0.set(var4, var6);
               } catch (UnsupportedOperationException var7) {
                  slowRemoveIfForRemainingElements(var0, var1, var4, var2);
                  return true;
               } catch (IllegalArgumentException var8) {
                  slowRemoveIfForRemainingElements(var0, var1, var4, var2);
                  return true;
               }
            }

            var3 = var4 + 1;
         }

         var2++;
         var4 = var3;
      }

      var0.subList(var4, var0.size()).clear();
      if (var2 != var4) {
         var5 = true;
      }

      return var5;
   }

   public static boolean retainAll(Iterable<?> var0, Collection<?> var1) {
      boolean var2;
      if (var0 instanceof Collection) {
         var2 = ((Collection)var0).retainAll(Preconditions.checkNotNull(var1));
      } else {
         var2 = Iterators.retainAll(var0.iterator(), var1);
      }

      return var2;
   }

   public static int size(Iterable<?> var0) {
      int var1;
      if (var0 instanceof Collection) {
         var1 = ((Collection)var0).size();
      } else {
         var1 = Iterators.size(var0.iterator());
      }

      return var1;
   }

   public static <T> Iterable<T> skip(Iterable<T> var0, int var1) {
      Preconditions.checkNotNull(var0);
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "number to skip cannot be negative");
      return new FluentIterable<T>(var0, var1) {
         final Iterable val$iterable;
         final int val$numberToSkip;

         {
            this.val$iterable = var1;
            this.val$numberToSkip = var2;
         }

         @Override
         public Iterator<T> iterator() {
            Iterable var1 = this.val$iterable;
            if (var1 instanceof List) {
               List var3 = (List)var1;
               return var3.subList(Math.min(var3.size(), this.val$numberToSkip), var3.size()).iterator();
            } else {
               Iterator var2 = var1.iterator();
               Iterators.advance(var2, this.val$numberToSkip);
               return new Iterator<T>(this, var2) {
                  boolean atStart;
                  final Iterator val$iterator;

                  {
                     this.val$iterator = var2;
                     this.atStart = true;
                  }

                  @Override
                  public boolean hasNext() {
                     return this.val$iterator.hasNext();
                  }

                  @ParametricNullness
                  @Override
                  public T next() {
                     Object var1 = this.val$iterator.next();
                     this.atStart = false;
                     return (T)var1;
                  }

                  @Override
                  public void remove() {
                     CollectPreconditions.checkRemove(this.atStart ^ true);
                     this.val$iterator.remove();
                  }
               };
            }
         }
      };
   }

   private static <T> void slowRemoveIfForRemainingElements(List<T> var0, Predicate<? super T> var1, int var2, int var3) {
      for (int var4 = var0.size() - 1; var4 > var3; var4--) {
         if (var1.apply(var0.get(var4))) {
            var0.remove(var4);
         }
      }

      var3--;

      while (var3 >= var2) {
         var0.remove(var3);
         var3--;
      }
   }

   static Object[] toArray(Iterable<?> var0) {
      return castOrCopyToCollection(var0).toArray();
   }

   public static <T> T[] toArray(Iterable<? extends T> var0, Class<T> var1) {
      return (T[])toArray(var0, ObjectArrays.newArray(var1, 0));
   }

   static <T> T[] toArray(Iterable<? extends T> var0, T[] var1) {
      return (T[])castOrCopyToCollection(var0).toArray(var1);
   }

   static <T> Function<Iterable<? extends T>, Iterator<? extends T>> toIterator() {
      return new Function<Iterable<? extends T>, Iterator<? extends T>>() {
         public Iterator<? extends T> apply(Iterable<? extends T> var1) {
            return var1.iterator();
         }
      };
   }

   public static String toString(Iterable<?> var0) {
      return Iterators.toString(var0.iterator());
   }

   public static <F, T> Iterable<T> transform(Iterable<F> var0, Function<? super F, ? extends T> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new FluentIterable<T>(var0, var1) {
         final Iterable val$fromIterable;
         final Function val$function;

         {
            this.val$fromIterable = var1;
            this.val$function = var2;
         }

         @Override
         public Iterator<T> iterator() {
            return Iterators.transform(this.val$fromIterable.iterator(), this.val$function);
         }
      };
   }

   public static <T> Optional<T> tryFind(Iterable<T> var0, Predicate<? super T> var1) {
      return Iterators.tryFind(var0.iterator(), var1);
   }

   @Deprecated
   public static <E> Iterable<E> unmodifiableIterable(ImmutableCollection<E> var0) {
      return Preconditions.checkNotNull(var0);
   }

   public static <T> Iterable<T> unmodifiableIterable(Iterable<? extends T> var0) {
      Preconditions.checkNotNull(var0);
      return (Iterable<T>)(!(var0 instanceof Iterables.UnmodifiableIterable) && !(var0 instanceof ImmutableCollection)
         ? new Iterables.UnmodifiableIterable<>(var0)
         : var0);
   }

   private static final class UnmodifiableIterable<T> extends FluentIterable<T> {
      private final Iterable<? extends T> iterable;

      private UnmodifiableIterable(Iterable<? extends T> var1) {
         this.iterable = var1;
      }

      @Override
      public Iterator<T> iterator() {
         return Iterators.unmodifiableIterator(this.iterable.iterator());
      }

      @Override
      public String toString() {
         return this.iterable.toString();
      }
   }
}
