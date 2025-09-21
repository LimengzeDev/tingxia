package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {
   static final RegularImmutableSortedSet<Comparable> NATURAL_EMPTY_SET = new RegularImmutableSortedSet<>(ImmutableList.of(), Ordering.natural());
   final transient ImmutableList<E> elements;

   RegularImmutableSortedSet(ImmutableList<E> var1, Comparator<? super E> var2) {
      super(var2);
      this.elements = var1;
   }

   private int unsafeBinarySearch(Object var1) throws ClassCastException {
      return Collections.binarySearch(this.elements, (E)var1, this.unsafeComparator());
   }

   @Override
   public ImmutableList<E> asList() {
      return this.elements;
   }

   @CheckForNull
   @Override
   public E ceiling(E var1) {
      int var2 = this.tailIndex((E)var1, true);
      if (var2 == this.size()) {
         var1 = null;
      } else {
         var1 = this.elements.get(var2);
      }

      return (E)var1;
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      boolean var4 = false;
      boolean var3 = var4;
      if (var1 != null) {
         int var2;
         try {
            var2 = this.unsafeBinarySearch(var1);
         } catch (ClassCastException var5) {
            return var4;
         }

         var3 = var4;
         if (var2 >= 0) {
            var3 = true;
         }
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public boolean containsAll(Collection<?> var1) {
      Object var3 = var1;
      if (var1 instanceof Multiset) {
         var3 = ((Multiset)var1).elementSet();
      }

      if (SortedIterables.hasSameComparator(this.comparator(), (Iterable<?>)var3) && var3.size() > 1) {
         UnmodifiableIterator var4 = this.iterator();
         Iterator var5 = var3.iterator();
         if (!var4.hasNext()) {
            return false;
         } else {
            var3 = var5.next();
            Object var11 = var4.next();

            while (true) {
               int var2;
               try {
                  var2 = this.unsafeCompare(var11, var3);
               } catch (ClassCastException | NullPointerException var8) {
                  boolean var10001 = false;
                  break;
               }

               if (var2 < 0) {
                  try {
                     if (!var4.hasNext()) {
                        return false;
                     }
                  } catch (ClassCastException | NullPointerException var9) {
                     boolean var15 = false;
                     break;
                  }

                  try {
                     var11 = var4.next();
                  } catch (ClassCastException | NullPointerException var6) {
                     boolean var16 = false;
                     break;
                  }
               } else if (var2 != 0) {
                  if (var2 <= 0) {
                     continue;
                  }
                  break;
               } else {
                  try {
                     if (!var5.hasNext()) {
                        return true;
                     }
                  } catch (ClassCastException | NullPointerException var10) {
                     boolean var13 = false;
                     break;
                  }

                  try {
                     var3 = var5.next();
                  } catch (ClassCastException | NullPointerException var7) {
                     boolean var14 = false;
                     break;
                  }
               }
            }

            return false;
         }
      } else {
         return super.containsAll((Collection<?>)var3);
      }
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      return this.elements.copyIntoArray(var1, var2);
   }

   @Override
   ImmutableSortedSet<E> createDescendingSet() {
      Comparator var1 = Collections.reverseOrder(this.comparator);
      RegularImmutableSortedSet var2;
      if (this.isEmpty()) {
         var2 = emptySet(var1);
      } else {
         var2 = new RegularImmutableSortedSet<>(this.elements.reverse(), var1);
      }

      return var2;
   }

   @Override
   public UnmodifiableIterator<E> descendingIterator() {
      return this.elements.reverse().iterator();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Set)) {
         return false;
      } else {
         var1 = (Set)var1;
         if (this.size() != var1.size()) {
            return false;
         } else if (this.isEmpty()) {
            return true;
         } else if (SortedIterables.hasSameComparator(this.comparator, var1)) {
            Iterator var5 = var1.iterator();

            UnmodifiableIterator var3;
            try {
               var3 = this.iterator();
            } catch (NoSuchElementException | ClassCastException var8) {
               boolean var10001 = false;
               return false;
            }

            while (true) {
               Object var4;
               try {
                  if (!var3.hasNext()) {
                     return true;
                  }

                  var4 = var3.next();
                  var1 = var5.next();
               } catch (NoSuchElementException | ClassCastException var7) {
                  boolean var11 = false;
                  break;
               }

               if (var1 != null) {
                  int var2;
                  try {
                     var2 = this.unsafeCompare(var4, var1);
                  } catch (NoSuchElementException | ClassCastException var6) {
                     boolean var12 = false;
                     break;
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }

               return false;
            }

            return false;
         } else {
            return this.containsAll(var1);
         }
      }
   }

   @Override
   public E first() {
      if (!this.isEmpty()) {
         return this.elements.get(0);
      } else {
         throw new NoSuchElementException();
      }
   }

   @CheckForNull
   @Override
   public E floor(E var1) {
      int var2 = this.headIndex((E)var1, true) - 1;
      if (var2 == -1) {
         var1 = null;
      } else {
         var1 = this.elements.get(var2);
      }

      return (E)var1;
   }

   RegularImmutableSortedSet<E> getSubSet(int var1, int var2) {
      if (var1 == 0 && var2 == this.size()) {
         return this;
      } else {
         return var1 < var2 ? new RegularImmutableSortedSet<>(this.elements.subList(var1, var2), this.comparator) : emptySet(this.comparator);
      }
   }

   int headIndex(E var1, boolean var2) {
      int var4 = Collections.binarySearch(this.elements, Preconditions.checkNotNull((E)var1), this.comparator());
      if (var4 >= 0) {
         int var3 = var4;
         if (var2) {
            var3 = var4 + 1;
         }

         return var3;
      } else {
         return ~var4;
      }
   }

   @Override
   ImmutableSortedSet<E> headSetImpl(E var1, boolean var2) {
      return this.getSubSet(0, this.headIndex((E)var1, var2));
   }

   @CheckForNull
   @Override
   public E higher(E var1) {
      int var2 = this.tailIndex((E)var1, false);
      if (var2 == this.size()) {
         var1 = null;
      } else {
         var1 = this.elements.get(var2);
      }

      return (E)var1;
   }

   @Override
   int indexOf(@CheckForNull Object var1) {
      int var2 = -1;
      if (var1 == null) {
         return -1;
      } else {
         int var3;
         try {
            var3 = Collections.binarySearch(this.elements, (E)var1, this.unsafeComparator());
         } catch (ClassCastException var4) {
            return var2;
         }

         if (var3 >= 0) {
            var2 = var3;
         }

         return var2;
      }
   }

   @CheckForNull
   @Override
   Object[] internalArray() {
      return this.elements.internalArray();
   }

   @Override
   int internalArrayEnd() {
      return this.elements.internalArrayEnd();
   }

   @Override
   int internalArrayStart() {
      return this.elements.internalArrayStart();
   }

   @Override
   boolean isPartialView() {
      return this.elements.isPartialView();
   }

   @Override
   public UnmodifiableIterator<E> iterator() {
      return this.elements.iterator();
   }

   @Override
   public E last() {
      if (!this.isEmpty()) {
         return this.elements.get(this.size() - 1);
      } else {
         throw new NoSuchElementException();
      }
   }

   @CheckForNull
   @Override
   public E lower(E var1) {
      int var2 = this.headIndex((E)var1, false) - 1;
      if (var2 == -1) {
         var1 = null;
      } else {
         var1 = this.elements.get(var2);
      }

      return (E)var1;
   }

   @Override
   public int size() {
      return this.elements.size();
   }

   @Override
   ImmutableSortedSet<E> subSetImpl(E var1, boolean var2, E var3, boolean var4) {
      return this.tailSetImpl((E)var1, var2).headSetImpl((E)var3, var4);
   }

   int tailIndex(E var1, boolean var2) {
      int var3 = Collections.binarySearch(this.elements, Preconditions.checkNotNull((E)var1), this.comparator());
      if (var3 >= 0) {
         if (!var2) {
            var3++;
         }

         return var3;
      } else {
         return ~var3;
      }
   }

   @Override
   ImmutableSortedSet<E> tailSetImpl(E var1, boolean var2) {
      return this.getSubSet(this.tailIndex((E)var1, var2), this.size());
   }

   Comparator<Object> unsafeComparator() {
      return this.comparator;
   }
}
