package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Sets {
   private Sets() {
   }

   public static <B> Set<List<B>> cartesianProduct(List<? extends Set<? extends B>> var0) {
      return Sets.CartesianSet.create(var0);
   }

   @SafeVarargs
   public static <B> Set<List<B>> cartesianProduct(Set<? extends B>... var0) {
      return cartesianProduct(Arrays.asList(var0));
   }

   public static <E> Set<Set<E>> combinations(Set<E> var0, int var1) {
      ImmutableMap var3 = Maps.indexMap(var0);
      CollectPreconditions.checkNonnegative(var1, "size");
      boolean var2;
      if (var1 <= var3.size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "size (%s) must be <= set.size() (%s)", var1, var3.size());
      if (var1 == 0) {
         return ImmutableSet.of(ImmutableSet.of());
      } else {
         return (Set<Set<E>>)(var1 == var3.size() ? ImmutableSet.of(var3.keySet()) : new AbstractSet<Set<E>>(var1, var3) {
            final ImmutableMap val$index;
            final int val$size;

            {
               this.val$size = var1;
               this.val$index = var2;
            }

            @Override
            public boolean contains(@CheckForNull Object var1) {
               boolean var4 = var1 instanceof Set;
               boolean var3 = false;
               boolean var2 = var3;
               if (var4) {
                  var1 = var1;
                  var2 = var3;
                  if (var1.size() == this.val$size) {
                     var2 = var3;
                     if (this.val$index.keySet().containsAll(var1)) {
                        var2 = true;
                     }
                  }
               }

               return var2;
            }

            @Override
            public Iterator<Set<E>> iterator() {
               return new AbstractIterator<Set<E>>(this) {
                  final BitSet bits;
                  final <unrepresentable> this$0;

                  {
                     this.this$0 = var1;
                     this.bits = new BitSet(var1.val$index.size());
                  }

                  @CheckForNull
                  protected Set<E> computeNext() {
                     if (this.bits.isEmpty()) {
                        this.bits.set(0, this.this$0.val$size);
                     } else {
                        int var2 = this.bits.nextSetBit(0);
                        int var1 = this.bits.nextClearBit(var2);
                        if (var1 == this.this$0.val$index.size()) {
                           return this.endOfData();
                        }

                        BitSet var3 = this.bits;
                        var2 = var1 - var2 - 1;
                        var3.set(0, var2);
                        this.bits.clear(var2, var1);
                        this.bits.set(var1);
                     }

                     return new AbstractSet<E>(this, (BitSet)this.bits.clone()) {
                        final <unrepresentable> this$1;
                        final BitSet val$copy;

                        {
                           this.this$1 = var1;
                           this.val$copy = var2;
                        }

                        @Override
                        public boolean contains(@CheckForNull Object var1) {
                           var1 = (Integer)this.this$1.this$0.val$index.get(var1);
                           boolean var2;
                           if (var1 != null && this.val$copy.get(var1)) {
                              var2 = true;
                           } else {
                              var2 = false;
                           }

                           return var2;
                        }

                        @Override
                        public Iterator<E> iterator() {
                           return new AbstractIterator<E>(this) {
                              int i;
                              final <unrepresentable> this$2;

                              {
                                 this.this$2 = var1;
                                 this.i = -1;
                              }

                              @CheckForNull
                              @Override
                              protected E computeNext() {
                                 int var1 = this.this$2.val$copy.nextSetBit(this.i + 1);
                                 this.i = var1;
                                 return (E)(var1 == -1 ? this.endOfData() : this.this$2.this$1.this$0.val$index.keySet().asList().get(this.i));
                              }
                           };
                        }

                        @Override
                        public int size() {
                           return this.this$1.this$0.val$size;
                        }
                     };
                  }
               };
            }

            @Override
            public int size() {
               return IntMath.binomial(this.val$index.size(), this.val$size);
            }

            @Override
            public String toString() {
               String var3 = String.valueOf(this.val$index.keySet());
               int var1 = this.val$size;
               StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 32);
               var2.append("Sets.combinations(");
               var2.append(var3);
               var2.append(", ");
               var2.append(var1);
               var2.append(")");
               return var2.toString();
            }
         });
      }
   }

   public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> var0) {
      if (var0 instanceof EnumSet) {
         return EnumSet.complementOf((EnumSet<E>)var0);
      } else {
         Preconditions.checkArgument(var0.isEmpty() ^ true, "collection is empty; use the other version of this method");
         return makeComplementByHand(var0, ((Enum)var0.iterator().next()).getDeclaringClass());
      }
   }

   public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> var0, Class<E> var1) {
      Preconditions.checkNotNull(var0);
      EnumSet var2;
      if (var0 instanceof EnumSet) {
         var2 = EnumSet.complementOf((EnumSet<E>)var0);
      } else {
         var2 = makeComplementByHand(var0, var1);
      }

      return var2;
   }

   public static <E> Sets.SetView<E> difference(Set<E> var0, Set<?> var1) {
      Preconditions.checkNotNull(var0, "set1");
      Preconditions.checkNotNull(var1, "set2");
      return new Sets.SetView<E>(var0, var1) {
         final Set val$set1;
         final Set val$set2;

         {
            this.val$set1 = var1;
            this.val$set2 = var2;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            boolean var2;
            if (this.val$set1.contains(var1) && !this.val$set2.contains(var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @Override
         public boolean isEmpty() {
            return this.val$set2.containsAll(this.val$set1);
         }

         @Override
         public UnmodifiableIterator<E> iterator() {
            return new AbstractIterator<E>(this) {
               final Iterator<E> itr;
               final <unrepresentable> this$0;

               {
                  this.this$0 = var1;
                  this.itr = var1.val$set1.iterator();
               }

               @CheckForNull
               @Override
               protected E computeNext() {
                  while (this.itr.hasNext()) {
                     Object var1 = this.itr.next();
                     if (!this.this$0.val$set2.contains(var1)) {
                        return (E)var1;
                     }
                  }

                  return (E)this.endOfData();
               }
            };
         }

         @Override
         public int size() {
            Iterator var2 = this.val$set1.iterator();
            int var1 = 0;

            while (var2.hasNext()) {
               Object var3 = var2.next();
               if (!this.val$set2.contains(var3)) {
                  var1++;
               }
            }

            return var1;
         }
      };
   }

   static boolean equalsImpl(Set<?> var0, @CheckForNull Object var1) {
      boolean var2 = true;
      if (var0 == var1) {
         return true;
      } else if (var1 instanceof Set) {
         var1 = var1;

         boolean var3;
         try {
            if (var0.size() != var1.size()) {
               return false;
            }

            var3 = var0.containsAll(var1);
         } catch (ClassCastException | NullPointerException var4) {
            return false;
         }

         return var3 ? var2 : false;
      } else {
         return false;
      }
   }

   public static <E> NavigableSet<E> filter(NavigableSet<E> var0, Predicate<? super E> var1) {
      if (var0 instanceof Sets.FilteredSet) {
         Sets.FilteredSet var2 = (Sets.FilteredSet)var0;
         var1 = Predicates.and(var2.predicate, var1);
         return new Sets.FilteredNavigableSet<>((NavigableSet<E>)var2.unfiltered, var1);
      } else {
         return new Sets.FilteredNavigableSet<>(Preconditions.checkNotNull(var0), Preconditions.checkNotNull(var1));
      }
   }

   public static <E> Set<E> filter(Set<E> var0, Predicate<? super E> var1) {
      if (var0 instanceof SortedSet) {
         return filter((SortedSet<E>)var0, var1);
      } else if (var0 instanceof Sets.FilteredSet) {
         Sets.FilteredSet var2 = (Sets.FilteredSet)var0;
         var1 = Predicates.and(var2.predicate, var1);
         return new Sets.FilteredSet<>((Set<E>)var2.unfiltered, var1);
      } else {
         return new Sets.FilteredSet<>(Preconditions.checkNotNull(var0), Preconditions.checkNotNull(var1));
      }
   }

   public static <E> SortedSet<E> filter(SortedSet<E> var0, Predicate<? super E> var1) {
      if (var0 instanceof Sets.FilteredSet) {
         Sets.FilteredSet var2 = (Sets.FilteredSet)var0;
         var1 = Predicates.and(var2.predicate, var1);
         return new Sets.FilteredSortedSet<>((SortedSet<E>)var2.unfiltered, var1);
      } else {
         return new Sets.FilteredSortedSet<>(Preconditions.checkNotNull(var0), Preconditions.checkNotNull(var1));
      }
   }

   static int hashCodeImpl(Set<?> var0) {
      Iterator var4 = var0.iterator();
      int var1 = 0;

      while (var4.hasNext()) {
         Object var3 = var4.next();
         int var2;
         if (var3 != null) {
            var2 = var3.hashCode();
         } else {
            var2 = 0;
         }

         var1 = ~(~(var1 + var2));
      }

      return var1;
   }

   public static <E extends Enum<E>> ImmutableSet<E> immutableEnumSet(E var0, E... var1) {
      return ImmutableEnumSet.asImmutable(EnumSet.of((E)var0, (E[])var1));
   }

   public static <E extends Enum<E>> ImmutableSet<E> immutableEnumSet(Iterable<E> var0) {
      if (var0 instanceof ImmutableEnumSet) {
         return (ImmutableEnumSet)var0;
      } else if (var0 instanceof Collection) {
         Collection var3 = (Collection)var0;
         return var3.isEmpty() ? ImmutableSet.of() : ImmutableEnumSet.asImmutable(EnumSet.copyOf(var3));
      } else {
         Iterator var1 = var0.iterator();
         if (var1.hasNext()) {
            EnumSet var2 = EnumSet.of((E)var1.next());
            Iterators.addAll(var2, var1);
            return ImmutableEnumSet.asImmutable(var2);
         } else {
            return ImmutableSet.of();
         }
      }
   }

   public static <E> Sets.SetView<E> intersection(Set<E> var0, Set<?> var1) {
      Preconditions.checkNotNull(var0, "set1");
      Preconditions.checkNotNull(var1, "set2");
      return new Sets.SetView<E>(var0, var1) {
         final Set val$set1;
         final Set val$set2;

         {
            this.val$set1 = var1;
            this.val$set2 = var2;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            boolean var2;
            if (this.val$set1.contains(var1) && this.val$set2.contains(var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @Override
         public boolean containsAll(Collection<?> var1) {
            boolean var2;
            if (this.val$set1.containsAll(var1) && this.val$set2.containsAll(var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @Override
         public boolean isEmpty() {
            return Collections.disjoint(this.val$set2, this.val$set1);
         }

         @Override
         public UnmodifiableIterator<E> iterator() {
            return new AbstractIterator<E>(this) {
               final Iterator<E> itr;
               final <unrepresentable> this$0;

               {
                  this.this$0 = var1;
                  this.itr = var1.val$set1.iterator();
               }

               @CheckForNull
               @Override
               protected E computeNext() {
                  while (this.itr.hasNext()) {
                     Object var1 = this.itr.next();
                     if (this.this$0.val$set2.contains(var1)) {
                        return (E)var1;
                     }
                  }

                  return (E)this.endOfData();
               }
            };
         }

         @Override
         public int size() {
            Iterator var2 = this.val$set1.iterator();
            int var1 = 0;

            while (var2.hasNext()) {
               Object var3 = var2.next();
               if (this.val$set2.contains(var3)) {
                  var1++;
               }
            }

            return var1;
         }
      };
   }

   private static <E extends Enum<E>> EnumSet<E> makeComplementByHand(Collection<E> var0, Class<E> var1) {
      EnumSet var2 = EnumSet.allOf(var1);
      var2.removeAll(var0);
      return var2;
   }

   public static <E> Set<E> newConcurrentHashSet() {
      return Collections.newSetFromMap(new ConcurrentHashMap<>());
   }

   public static <E> Set<E> newConcurrentHashSet(Iterable<? extends E> var0) {
      Set var1 = newConcurrentHashSet();
      Iterables.addAll(var1, var0);
      return var1;
   }

   public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet() {
      return new CopyOnWriteArraySet<>();
   }

   public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet(Iterable<? extends E> var0) {
      Object var1;
      if (var0 instanceof Collection) {
         var1 = (Collection)var0;
      } else {
         var1 = Lists.newArrayList(var0);
      }

      return new CopyOnWriteArraySet<>((Collection<? extends E>)var1);
   }

   public static <E extends Enum<E>> EnumSet<E> newEnumSet(Iterable<E> var0, Class<E> var1) {
      EnumSet var2 = EnumSet.noneOf(var1);
      Iterables.addAll(var2, var0);
      return var2;
   }

   public static <E> HashSet<E> newHashSet() {
      return new HashSet<>();
   }

   public static <E> HashSet<E> newHashSet(Iterable<? extends E> var0) {
      HashSet var1;
      if (var0 instanceof Collection) {
         var1 = new HashSet((Collection<? extends E>)var0);
      } else {
         var1 = newHashSet(var0.iterator());
      }

      return var1;
   }

   public static <E> HashSet<E> newHashSet(Iterator<? extends E> var0) {
      HashSet var1 = newHashSet();
      Iterators.addAll(var1, var0);
      return var1;
   }

   public static <E> HashSet<E> newHashSet(E... var0) {
      HashSet var1 = newHashSetWithExpectedSize(var0.length);
      Collections.addAll(var1, (E[])var0);
      return var1;
   }

   public static <E> HashSet<E> newHashSetWithExpectedSize(int var0) {
      return new HashSet<>(Maps.capacity(var0));
   }

   public static <E> Set<E> newIdentityHashSet() {
      return Collections.newSetFromMap(Maps.newIdentityHashMap());
   }

   public static <E> LinkedHashSet<E> newLinkedHashSet() {
      return new LinkedHashSet<>();
   }

   public static <E> LinkedHashSet<E> newLinkedHashSet(Iterable<? extends E> var0) {
      if (var0 instanceof Collection) {
         return new LinkedHashSet<>((Collection<? extends E>)var0);
      } else {
         LinkedHashSet var1 = newLinkedHashSet();
         Iterables.addAll(var1, var0);
         return var1;
      }
   }

   public static <E> LinkedHashSet<E> newLinkedHashSetWithExpectedSize(int var0) {
      return new LinkedHashSet<>(Maps.capacity(var0));
   }

   @Deprecated
   public static <E> Set<E> newSetFromMap(Map<E, Boolean> var0) {
      return Collections.newSetFromMap(var0);
   }

   public static <E extends Comparable> TreeSet<E> newTreeSet() {
      return new TreeSet<>();
   }

   public static <E extends Comparable> TreeSet<E> newTreeSet(Iterable<? extends E> var0) {
      TreeSet var1 = newTreeSet();
      Iterables.addAll(var1, var0);
      return var1;
   }

   public static <E> TreeSet<E> newTreeSet(Comparator<? super E> var0) {
      return new TreeSet<>(Preconditions.checkNotNull(var0));
   }

   public static <E> Set<Set<E>> powerSet(Set<E> var0) {
      return new Sets.PowerSet<>(var0);
   }

   static boolean removeAllImpl(Set<?> var0, Collection<?> var1) {
      Preconditions.checkNotNull(var1);
      Object var2 = var1;
      if (var1 instanceof Multiset) {
         var2 = ((Multiset)var1).elementSet();
      }

      return var2 instanceof Set && var2.size() > var0.size()
         ? Iterators.removeAll(var0.iterator(), (Collection<?>)var2)
         : removeAllImpl(var0, var2.iterator());
   }

   static boolean removeAllImpl(Set<?> var0, Iterator<?> var1) {
      boolean var2 = false;

      while (var1.hasNext()) {
         var2 |= var0.remove(var1.next());
      }

      return var2;
   }

   public static <K extends Comparable<? super K>> NavigableSet<K> subSet(NavigableSet<K> var0, Range<K> var1) {
      Comparator var6 = var0.comparator();
      boolean var4 = true;
      boolean var5 = true;
      boolean var3 = true;
      if (var6 != null && var0.comparator() != Ordering.natural() && var1.hasLowerBound() && var1.hasUpperBound()) {
         boolean var2;
         if (var0.comparator().compare(var1.lowerEndpoint(), var1.upperEndpoint()) <= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "set is using a custom comparator which is inconsistent with the natural ordering.");
      }

      if (var1.hasLowerBound() && var1.hasUpperBound()) {
         Comparable var13 = var1.lowerEndpoint();
         boolean var10;
         if (var1.lowerBoundType() == BoundType.CLOSED) {
            var10 = true;
         } else {
            var10 = false;
         }

         Comparable var7 = var1.upperEndpoint();
         if (var1.upperBoundType() != BoundType.CLOSED) {
            var3 = false;
         }

         return (NavigableSet<K>)var0.subSet(var13, var10, var7, var3);
      } else if (var1.hasLowerBound()) {
         Comparable var12 = var1.lowerEndpoint();
         boolean var9;
         if (var1.lowerBoundType() == BoundType.CLOSED) {
            var9 = var4;
         } else {
            var9 = false;
         }

         return (NavigableSet<K>)var0.tailSet(var12, var9);
      } else if (var1.hasUpperBound()) {
         Comparable var11 = var1.upperEndpoint();
         boolean var8;
         if (var1.upperBoundType() == BoundType.CLOSED) {
            var8 = var5;
         } else {
            var8 = false;
         }

         return (NavigableSet<K>)var0.headSet(var11, var8);
      } else {
         return Preconditions.checkNotNull(var0);
      }
   }

   public static <E> Sets.SetView<E> symmetricDifference(Set<? extends E> var0, Set<? extends E> var1) {
      Preconditions.checkNotNull(var0, "set1");
      Preconditions.checkNotNull(var1, "set2");
      return new Sets.SetView<E>(var0, var1) {
         final Set val$set1;
         final Set val$set2;

         {
            this.val$set1 = var1;
            this.val$set2 = var2;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            boolean var2 = this.val$set1.contains(var1);
            return this.val$set2.contains(var1) ^ var2;
         }

         @Override
         public boolean isEmpty() {
            return this.val$set1.equals(this.val$set2);
         }

         @Override
         public UnmodifiableIterator<E> iterator() {
            return new AbstractIterator<E>(this, this.val$set1.iterator(), this.val$set2.iterator()) {
               final <unrepresentable> this$0;
               final Iterator val$itr1;
               final Iterator val$itr2;

               {
                  this.this$0 = var1;
                  this.val$itr1 = var2;
                  this.val$itr2 = var3;
               }

               @CheckForNull
               @Override
               public E computeNext() {
                  while (this.val$itr1.hasNext()) {
                     Object var2 = this.val$itr1.next();
                     if (!this.this$0.val$set2.contains(var2)) {
                        return (E)var2;
                     }
                  }

                  while (this.val$itr2.hasNext()) {
                     Object var1 = this.val$itr2.next();
                     if (!this.this$0.val$set1.contains(var1)) {
                        return (E)var1;
                     }
                  }

                  return (E)this.endOfData();
               }
            };
         }

         @Override
         public int size() {
            Iterator var2 = this.val$set1.iterator();
            int var1 = 0;

            while (var2.hasNext()) {
               Object var3 = var2.next();
               if (!this.val$set2.contains(var3)) {
                  var1++;
               }
            }

            for (Object var4 : this.val$set2) {
               if (!this.val$set1.contains(var4)) {
                  var1++;
               }
            }

            return var1;
         }
      };
   }

   public static <E> NavigableSet<E> synchronizedNavigableSet(NavigableSet<E> var0) {
      return Synchronized.navigableSet(var0);
   }

   public static <E> Sets.SetView<E> union(Set<? extends E> var0, Set<? extends E> var1) {
      Preconditions.checkNotNull(var0, "set1");
      Preconditions.checkNotNull(var1, "set2");
      return new Sets.SetView<E>(var0, var1) {
         final Set val$set1;
         final Set val$set2;

         {
            this.val$set1 = var1;
            this.val$set2 = var2;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            boolean var2;
            if (!this.val$set1.contains(var1) && !this.val$set2.contains(var1)) {
               var2 = false;
            } else {
               var2 = true;
            }

            return var2;
         }

         @Override
         public <S extends Set<E>> S copyInto(S var1) {
            var1.addAll(this.val$set1);
            var1.addAll(this.val$set2);
            return (S)var1;
         }

         @Override
         public ImmutableSet<E> immutableCopy() {
            return new ImmutableSet.Builder<E>().addAll(this.val$set1).addAll(this.val$set2).build();
         }

         @Override
         public boolean isEmpty() {
            boolean var1;
            if (this.val$set1.isEmpty() && this.val$set2.isEmpty()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public UnmodifiableIterator<E> iterator() {
            return new AbstractIterator<E>(this) {
               final Iterator<? extends E> itr1;
               final Iterator<? extends E> itr2;
               final <unrepresentable> this$0;

               {
                  this.this$0 = var1;
                  this.itr1 = var1.val$set1.iterator();
                  this.itr2 = var1.val$set2.iterator();
               }

               @CheckForNull
               @Override
               protected E computeNext() {
                  if (this.itr1.hasNext()) {
                     return (E)this.itr1.next();
                  } else {
                     while (this.itr2.hasNext()) {
                        Object var1 = this.itr2.next();
                        if (!this.this$0.val$set1.contains(var1)) {
                           return (E)var1;
                        }
                     }

                     return (E)this.endOfData();
                  }
               }
            };
         }

         @Override
         public int size() {
            int var1 = this.val$set1.size();

            for (Object var2 : this.val$set2) {
               if (!this.val$set1.contains(var2)) {
                  var1++;
               }
            }

            return var1;
         }
      };
   }

   public static <E> NavigableSet<E> unmodifiableNavigableSet(NavigableSet<E> var0) {
      return (NavigableSet<E>)(!(var0 instanceof ImmutableCollection) && !(var0 instanceof Sets.UnmodifiableNavigableSet)
         ? new Sets.UnmodifiableNavigableSet<>(var0)
         : var0);
   }

   private static final class CartesianSet<E> extends ForwardingCollection<List<E>> implements Set<List<E>> {
      private final transient ImmutableList<ImmutableSet<E>> axes;
      private final transient CartesianList<E> delegate;

      private CartesianSet(ImmutableList<ImmutableSet<E>> var1, CartesianList<E> var2) {
         this.axes = var1;
         this.delegate = var2;
      }

      static <E> Set<List<E>> create(List<? extends Set<? extends E>> var0) {
         ImmutableList.Builder var1 = new ImmutableList.Builder(var0.size());
         Iterator var2 = var0.iterator();

         while (var2.hasNext()) {
            ImmutableSet var3 = ImmutableSet.copyOf((Set)var2.next());
            if (var3.isEmpty()) {
               return ImmutableSet.of();
            }

            var1.add(var3);
         }

         ImmutableList var4 = var1.build();
         return new Sets.CartesianSet<>(var4, new CartesianList<>(new ImmutableList<List<E>>(var4) {
            final ImmutableList val$axes;

            {
               this.val$axes = var1;
            }

            public List<E> get(int var1) {
               return ((ImmutableSet)this.val$axes.get(var1)).asList();
            }

            @Override
            boolean isPartialView() {
               return true;
            }

            @Override
            public int size() {
               return this.val$axes.size();
            }
         }));
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         if (!(var1 instanceof List)) {
            return false;
         } else {
            var1 = (List)var1;
            if (var1.size() != this.axes.size()) {
               return false;
            } else {
               Iterator var3 = var1.iterator();

               for (int var2 = 0; var3.hasNext(); var2++) {
                  var1 = var3.next();
                  if (!this.axes.get(var2).contains(var1)) {
                     return false;
                  }
               }

               return true;
            }
         }
      }

      @Override
      protected Collection<List<E>> delegate() {
         return this.delegate;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Sets.CartesianSet) {
            var1 = var1;
            return this.axes.equals(var1.axes);
         } else {
            return super.equals(var1);
         }
      }

      @Override
      public int hashCode() {
         int var1 = this.size();
         byte var3 = 1;
         var1--;

         for (int var2 = 0; var2 < this.axes.size(); var2++) {
            var1 = ~(~(var1 * 31));
         }

         UnmodifiableIterator var5 = this.axes.iterator();
         int var7 = var3;

         while (var5.hasNext()) {
            Set var4 = (Set)var5.next();
            var7 = ~(~(var7 * 31 + this.size() / var4.size() * var4.hashCode()));
         }

         return ~(~(var7 + var1));
      }
   }

   static class DescendingSet<E> extends ForwardingNavigableSet<E> {
      private final NavigableSet<E> forward;

      DescendingSet(NavigableSet<E> var1) {
         this.forward = var1;
      }

      private static <T> Ordering<T> reverse(Comparator<T> var0) {
         return Ordering.from(var0).reverse();
      }

      @CheckForNull
      @Override
      public E ceiling(@ParametricNullness E var1) {
         return this.forward.floor((E)var1);
      }

      @Override
      public Comparator<? super E> comparator() {
         Comparator var1 = this.forward.comparator();
         return var1 == null ? Ordering.natural().reverse() : reverse(var1);
      }

      @Override
      protected NavigableSet<E> delegate() {
         return this.forward;
      }

      @Override
      public Iterator<E> descendingIterator() {
         return this.forward.iterator();
      }

      @Override
      public NavigableSet<E> descendingSet() {
         return this.forward;
      }

      @ParametricNullness
      @Override
      public E first() {
         return this.forward.last();
      }

      @CheckForNull
      @Override
      public E floor(@ParametricNullness E var1) {
         return this.forward.ceiling((E)var1);
      }

      @Override
      public NavigableSet<E> headSet(@ParametricNullness E var1, boolean var2) {
         return this.forward.tailSet((E)var1, var2).descendingSet();
      }

      @Override
      public SortedSet<E> headSet(@ParametricNullness E var1) {
         return this.standardHeadSet((E)var1);
      }

      @CheckForNull
      @Override
      public E higher(@ParametricNullness E var1) {
         return this.forward.lower((E)var1);
      }

      @Override
      public Iterator<E> iterator() {
         return this.forward.descendingIterator();
      }

      @ParametricNullness
      @Override
      public E last() {
         return this.forward.first();
      }

      @CheckForNull
      @Override
      public E lower(@ParametricNullness E var1) {
         return this.forward.higher((E)var1);
      }

      @CheckForNull
      @Override
      public E pollFirst() {
         return this.forward.pollLast();
      }

      @CheckForNull
      @Override
      public E pollLast() {
         return this.forward.pollFirst();
      }

      @Override
      public NavigableSet<E> subSet(@ParametricNullness E var1, boolean var2, @ParametricNullness E var3, boolean var4) {
         return this.forward.subSet((E)var3, var4, (E)var1, var2).descendingSet();
      }

      @Override
      public SortedSet<E> subSet(@ParametricNullness E var1, @ParametricNullness E var2) {
         return this.standardSubSet((E)var1, (E)var2);
      }

      @Override
      public NavigableSet<E> tailSet(@ParametricNullness E var1, boolean var2) {
         return this.forward.headSet((E)var1, var2).descendingSet();
      }

      @Override
      public SortedSet<E> tailSet(@ParametricNullness E var1) {
         return this.standardTailSet((E)var1);
      }

      @Override
      public Object[] toArray() {
         return this.standardToArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.standardToArray(var1);
      }

      @Override
      public String toString() {
         return this.standardToString();
      }
   }

   private static class FilteredNavigableSet<E> extends Sets.FilteredSortedSet<E> implements NavigableSet<E> {
      FilteredNavigableSet(NavigableSet<E> var1, Predicate<? super E> var2) {
         super(var1, var2);
      }

      @CheckForNull
      @Override
      public E ceiling(@ParametricNullness E var1) {
         return Iterables.find(this.unfiltered().tailSet((E)var1, true), this.predicate, null);
      }

      @Override
      public Iterator<E> descendingIterator() {
         return Iterators.filter(this.unfiltered().descendingIterator(), this.predicate);
      }

      @Override
      public NavigableSet<E> descendingSet() {
         return Sets.filter(this.unfiltered().descendingSet(), this.predicate);
      }

      @CheckForNull
      @Override
      public E floor(@ParametricNullness E var1) {
         return Iterators.find(this.unfiltered().headSet((E)var1, true).descendingIterator(), this.predicate, null);
      }

      @Override
      public NavigableSet<E> headSet(@ParametricNullness E var1, boolean var2) {
         return Sets.filter(this.unfiltered().headSet((E)var1, var2), this.predicate);
      }

      @CheckForNull
      @Override
      public E higher(@ParametricNullness E var1) {
         return Iterables.find(this.unfiltered().tailSet((E)var1, false), this.predicate, null);
      }

      @ParametricNullness
      @Override
      public E last() {
         return Iterators.find(this.unfiltered().descendingIterator(), this.predicate);
      }

      @CheckForNull
      @Override
      public E lower(@ParametricNullness E var1) {
         return Iterators.find(this.unfiltered().headSet((E)var1, false).descendingIterator(), this.predicate, null);
      }

      @CheckForNull
      @Override
      public E pollFirst() {
         return Iterables.removeFirstMatching(this.unfiltered(), this.predicate);
      }

      @CheckForNull
      @Override
      public E pollLast() {
         return Iterables.removeFirstMatching(this.unfiltered().descendingSet(), this.predicate);
      }

      @Override
      public NavigableSet<E> subSet(@ParametricNullness E var1, boolean var2, @ParametricNullness E var3, boolean var4) {
         return Sets.filter(this.unfiltered().subSet((E)var1, var2, (E)var3, var4), this.predicate);
      }

      @Override
      public NavigableSet<E> tailSet(@ParametricNullness E var1, boolean var2) {
         return Sets.filter(this.unfiltered().tailSet((E)var1, var2), this.predicate);
      }

      NavigableSet<E> unfiltered() {
         return (NavigableSet<E>)this.unfiltered;
      }
   }

   private static class FilteredSet<E> extends Collections2.FilteredCollection<E> implements Set<E> {
      FilteredSet(Set<E> var1, Predicate<? super E> var2) {
         super(var1, var2);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         return Sets.equalsImpl(this, var1);
      }

      @Override
      public int hashCode() {
         return Sets.hashCodeImpl(this);
      }
   }

   private static class FilteredSortedSet<E> extends Sets.FilteredSet<E> implements SortedSet<E> {
      FilteredSortedSet(SortedSet<E> var1, Predicate<? super E> var2) {
         super(var1, var2);
      }

      @CheckForNull
      @Override
      public Comparator<? super E> comparator() {
         return ((SortedSet)this.unfiltered).comparator();
      }

      @ParametricNullness
      @Override
      public E first() {
         return Iterators.find(this.unfiltered.iterator(), this.predicate);
      }

      @Override
      public SortedSet<E> headSet(@ParametricNullness E var1) {
         return new Sets.FilteredSortedSet<>(((SortedSet)this.unfiltered).headSet((E)var1), this.predicate);
      }

      @ParametricNullness
      @Override
      public E last() {
         SortedSet var1 = (SortedSet)this.unfiltered;

         while (true) {
            Object var2 = var1.last();
            if (this.predicate.apply((E)var2)) {
               return (E)var2;
            }

            var1 = var1.headSet(var2);
         }
      }

      @Override
      public SortedSet<E> subSet(@ParametricNullness E var1, @ParametricNullness E var2) {
         return new Sets.FilteredSortedSet<>(((SortedSet)this.unfiltered).subSet((E)var1, (E)var2), this.predicate);
      }

      @Override
      public SortedSet<E> tailSet(@ParametricNullness E var1) {
         return new Sets.FilteredSortedSet<>(((SortedSet)this.unfiltered).tailSet((E)var1), this.predicate);
      }
   }

   abstract static class ImprovedAbstractSet<E> extends AbstractSet<E> {
      @Override
      public boolean removeAll(Collection<?> var1) {
         return Sets.removeAllImpl(this, var1);
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         return super.retainAll(Preconditions.checkNotNull(var1));
      }
   }

   private static final class PowerSet<E> extends AbstractSet<Set<E>> {
      final ImmutableMap<E, Integer> inputSet;

      PowerSet(Set<E> var1) {
         boolean var2;
         if (var1.size() <= 30) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "Too many elements to create power set: %s > 30", var1.size());
         this.inputSet = Maps.indexMap(var1);
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         if (var1 instanceof Set) {
            var1 = var1;
            return this.inputSet.keySet().containsAll(var1);
         } else {
            return false;
         }
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Sets.PowerSet) {
            var1 = var1;
            return this.inputSet.keySet().equals(var1.inputSet.keySet());
         } else {
            return super.equals(var1);
         }
      }

      @Override
      public int hashCode() {
         return this.inputSet.keySet().hashCode() << this.inputSet.size() - 1;
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      @Override
      public Iterator<Set<E>> iterator() {
         return new AbstractIndexedListIterator<Set<E>>(this, this.size()) {
            final Sets.PowerSet this$0;

            {
               this.this$0 = var1;
            }

            protected Set<E> get(int var1) {
               return new Sets.SubSet<>(this.this$0.inputSet, var1);
            }
         };
      }

      @Override
      public int size() {
         return 1 << this.inputSet.size();
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.inputSet);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 10);
         var1.append("powerSet(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   public abstract static class SetView<E> extends AbstractSet<E> {
      private SetView() {
      }

      @Deprecated
      @Override
      public final boolean add(@ParametricNullness E var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @Override
      public final boolean addAll(Collection<? extends E> var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @Override
      public final void clear() {
         throw new UnsupportedOperationException();
      }

      public <S extends Set<E>> S copyInto(S var1) {
         var1.addAll(this);
         return (S)var1;
      }

      public ImmutableSet<E> immutableCopy() {
         return ImmutableSet.copyOf(this);
      }

      public abstract UnmodifiableIterator<E> iterator();

      @Deprecated
      @Override
      public final boolean remove(@CheckForNull Object var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @Override
      public final boolean removeAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      @Override
      public final boolean retainAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }
   }

   private static final class SubSet<E> extends AbstractSet<E> {
      private final ImmutableMap<E, Integer> inputSet;
      private final int mask;

      SubSet(ImmutableMap<E, Integer> var1, int var2) {
         this.inputSet = var1;
         this.mask = var2;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         var1 = this.inputSet.get(var1);
         boolean var3 = true;
         if (var1 != null) {
            int var2 = this.mask;
            if ((1 << var1 & var2) != 0) {
               return var3;
            }
         }

         return false;
      }

      @Override
      public Iterator<E> iterator() {
         return new UnmodifiableIterator<E>(this) {
            final ImmutableList<E> elements;
            int remainingSetBits;
            final Sets.SubSet this$0;

            {
               this.this$0 = var1;
               this.elements = var1.inputSet.keySet().asList();
               this.remainingSetBits = var1.mask;
            }

            @Override
            public boolean hasNext() {
               boolean var1;
               if (this.remainingSetBits != 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            @Override
            public E next() {
               int var1 = Integer.numberOfTrailingZeros(this.remainingSetBits);
               if (var1 != 32) {
                  this.remainingSetBits &= ~(1 << var1);
                  return this.elements.get(var1);
               } else {
                  throw new NoSuchElementException();
               }
            }
         };
      }

      @Override
      public int size() {
         return Integer.bitCount(this.mask);
      }
   }

   static final class UnmodifiableNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E>, Serializable {
      private static final long serialVersionUID = 0L;
      private final NavigableSet<E> delegate;
      @CheckForNull
      private transient Sets.UnmodifiableNavigableSet<E> descendingSet;
      private final SortedSet<E> unmodifiableDelegate;

      UnmodifiableNavigableSet(NavigableSet<E> var1) {
         this.delegate = Preconditions.checkNotNull(var1);
         this.unmodifiableDelegate = Collections.unmodifiableSortedSet(var1);
      }

      @CheckForNull
      @Override
      public E ceiling(@ParametricNullness E var1) {
         return this.delegate.ceiling((E)var1);
      }

      @Override
      protected SortedSet<E> delegate() {
         return this.unmodifiableDelegate;
      }

      @Override
      public Iterator<E> descendingIterator() {
         return Iterators.unmodifiableIterator(this.delegate.descendingIterator());
      }

      @Override
      public NavigableSet<E> descendingSet() {
         Sets.UnmodifiableNavigableSet var2 = this.descendingSet;
         Sets.UnmodifiableNavigableSet var1 = var2;
         if (var2 == null) {
            var1 = new Sets.UnmodifiableNavigableSet<>(this.delegate.descendingSet());
            this.descendingSet = var1;
            var1.descendingSet = this;
         }

         return var1;
      }

      @CheckForNull
      @Override
      public E floor(@ParametricNullness E var1) {
         return this.delegate.floor((E)var1);
      }

      @Override
      public NavigableSet<E> headSet(@ParametricNullness E var1, boolean var2) {
         return Sets.unmodifiableNavigableSet(this.delegate.headSet((E)var1, var2));
      }

      @CheckForNull
      @Override
      public E higher(@ParametricNullness E var1) {
         return this.delegate.higher((E)var1);
      }

      @CheckForNull
      @Override
      public E lower(@ParametricNullness E var1) {
         return this.delegate.lower((E)var1);
      }

      @CheckForNull
      @Override
      public E pollFirst() {
         throw new UnsupportedOperationException();
      }

      @CheckForNull
      @Override
      public E pollLast() {
         throw new UnsupportedOperationException();
      }

      @Override
      public NavigableSet<E> subSet(@ParametricNullness E var1, boolean var2, @ParametricNullness E var3, boolean var4) {
         return Sets.unmodifiableNavigableSet(this.delegate.subSet((E)var1, var2, (E)var3, var4));
      }

      @Override
      public NavigableSet<E> tailSet(@ParametricNullness E var1, boolean var2) {
         return Sets.unmodifiableNavigableSet(this.delegate.tailSet((E)var1, var2));
      }
   }
}
