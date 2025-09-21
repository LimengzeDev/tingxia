package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
   private static final int CUTOFF = 751619276;
   private static final double DESIRED_LOAD_FACTOR = 0.7;
   static final int MAX_TABLE_SIZE = 1073741824;
   @LazyInit
   @CheckForNull
   private transient ImmutableList<E> asList;

   ImmutableSet() {
   }

   public static <E> ImmutableSet.Builder<E> builder() {
      return new ImmutableSet.Builder<>();
   }

   public static <E> ImmutableSet.Builder<E> builderWithExpectedSize(int var0) {
      CollectPreconditions.checkNonnegative(var0, "expectedSize");
      return new ImmutableSet.Builder<>(var0);
   }

   static int chooseTableSize(int var0) {
      int var1 = Math.max(var0, 2);
      boolean var2 = true;
      if (var1 >= 751619276) {
         if (var1 >= 1073741824) {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "collection too large");
         return 1073741824;
      } else {
         var0 = Integer.highestOneBit(var1 - 1) << 1;

         while ((double)var0 * 0.7 < (double)var1) {
            var0 <<= 1;
         }

         return var0;
      }
   }

   private static <E> ImmutableSet<E> construct(int var0, Object... var1) {
      if (var0 == 0) {
         return of();
      } else if (var0 == 1) {
         var1 = ((Object[])var1)[0];
         Objects.requireNonNull(var1);
         return of((E)var1);
      } else {
         int var6 = chooseTableSize(var0);
         Object[] var11 = new Object[var6];
         int var7 = var6 - 1;
         int var2 = 0;
         int var4 = 0;

         int var3;
         for (var3 = 0; var2 < var0; var2++) {
            Object var10 = ObjectArrays.checkElementNotNull(((Object[])var1)[var2], var2);
            int var8 = var10.hashCode();
            int var5 = Hashing.smear(var8);

            while (true) {
               int var9 = var5 & var7;
               Object var12 = var11[var9];
               if (var12 == null) {
                  ((Object[])var1)[var3] = var10;
                  var11[var9] = var10;
                  var4 += var8;
                  var3++;
                  break;
               }

               if (var12.equals(var10)) {
                  break;
               }

               var5++;
            }
         }

         Arrays.fill((Object[])var1, var3, var0, null);
         if (var3 == 1) {
            var1 = ((Object[])var1)[0];
            Objects.requireNonNull(var1);
            return new SingletonImmutableSet<>((E)var1);
         } else if (chooseTableSize(var3) < var6 / 2) {
            return construct(var3, (Object[])var1);
         } else {
            Object[] var15 = (Object[])var1;
            if (shouldTrim(var3, ((Object[])var1).length)) {
               var15 = Arrays.copyOf((Object[])var1, var3);
            }

            return new RegularImmutableSet<>(var15, var4, var11, var7, var3);
         }
      }
   }

   public static <E> ImmutableSet<E> copyOf(Iterable<? extends E> var0) {
      ImmutableSet var1;
      if (var0 instanceof Collection) {
         var1 = copyOf((Collection<? extends E>)var0);
      } else {
         var1 = copyOf(var0.iterator());
      }

      return var1;
   }

   public static <E> ImmutableSet<E> copyOf(Collection<? extends E> var0) {
      if (var0 instanceof ImmutableSet && !(var0 instanceof SortedSet)) {
         ImmutableSet var1 = (ImmutableSet)var0;
         if (!var1.isPartialView()) {
            return var1;
         }
      }

      Object[] var2 = var0.toArray();
      return construct(var2.length, var2);
   }

   public static <E> ImmutableSet<E> copyOf(Iterator<? extends E> var0) {
      if (!var0.hasNext()) {
         return of();
      } else {
         Object var1 = var0.next();
         return !var0.hasNext() ? of((E)var1) : new ImmutableSet.Builder<E>().add((E)var1).addAll(var0).build();
      }
   }

   public static <E> ImmutableSet<E> copyOf(E[] var0) {
      int var1 = var0.length;
      if (var1 != 0) {
         return var1 != 1 ? construct(var0.length, (Object[])var0.clone()) : of((E)var0[0]);
      } else {
         return of();
      }
   }

   public static <E> ImmutableSet<E> of() {
      return (ImmutableSet<E>)RegularImmutableSet.EMPTY;
   }

   public static <E> ImmutableSet<E> of(E var0) {
      return new SingletonImmutableSet<>((E)var0);
   }

   public static <E> ImmutableSet<E> of(E var0, E var1) {
      return construct(2, var0, var1);
   }

   public static <E> ImmutableSet<E> of(E var0, E var1, E var2) {
      return construct(3, var0, var1, var2);
   }

   public static <E> ImmutableSet<E> of(E var0, E var1, E var2, E var3) {
      return construct(4, var0, var1, var2, var3);
   }

   public static <E> ImmutableSet<E> of(E var0, E var1, E var2, E var3, E var4) {
      return construct(5, var0, var1, var2, var3, var4);
   }

   @SafeVarargs
   public static <E> ImmutableSet<E> of(E var0, E var1, E var2, E var3, E var4, E var5, E... var6) {
      boolean var8;
      if (var6.length <= 2147483641) {
         var8 = true;
      } else {
         var8 = false;
      }

      Preconditions.checkArgument(var8, "the total number of elements must fit in an int");
      int var7 = var6.length + 6;
      Object[] var9 = new Object[var7];
      var9[0] = var0;
      var9[1] = var1;
      var9[2] = var2;
      var9[3] = var3;
      var9[4] = var4;
      var9[5] = var5;
      System.arraycopy(var6, 0, var9, 6, var6.length);
      return construct(var7, var9);
   }

   private static boolean shouldTrim(int var0, int var1) {
      boolean var2;
      if (var0 < (var1 >> 1) + (var1 >> 2)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public ImmutableList<E> asList() {
      ImmutableList var2 = this.asList;
      ImmutableList var1 = var2;
      if (var2 == null) {
         var1 = this.createAsList();
         this.asList = var1;
      }

      return var1;
   }

   ImmutableList<E> createAsList() {
      return ImmutableList.asImmutableList(this.toArray());
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 == this) {
         return true;
      } else {
         return var1 instanceof ImmutableSet && this.isHashCodeFast() && ((ImmutableSet)var1).isHashCodeFast() && this.hashCode() != var1.hashCode()
            ? false
            : Sets.equalsImpl(this, var1);
      }
   }

   @Override
   public int hashCode() {
      return Sets.hashCodeImpl(this);
   }

   boolean isHashCodeFast() {
      return false;
   }

   @Override
   public abstract UnmodifiableIterator<E> iterator();

   @Override
   Object writeReplace() {
      return new ImmutableSet.SerializedForm(this.toArray());
   }

   public static class Builder<E> extends ImmutableCollection.ArrayBasedBuilder<E> {
      private int hashCode;
      @CheckForNull
      Object[] hashTable;

      public Builder() {
         super(4);
      }

      Builder(int var1) {
         super(var1);
         this.hashTable = new Object[ImmutableSet.chooseTableSize(var1)];
      }

      private void addDeduping(E var1) {
         Objects.requireNonNull(this.hashTable);
         int var4 = this.hashTable.length;
         int var3 = var1.hashCode();
         int var7 = Hashing.smear(var3);

         while (true) {
            var7 &= var4 - 1;
            Object[] var6 = this.hashTable;
            Object var5 = var6[var7];
            if (var5 == null) {
               var6[var7] = var1;
               this.hashCode += var3;
               super.add((E)var1);
               return;
            }

            if (var5.equals(var1)) {
               return;
            }

            var7++;
         }
      }

      public ImmutableSet.Builder<E> add(E var1) {
         Preconditions.checkNotNull(var1);
         if (this.hashTable != null && ImmutableSet.chooseTableSize(this.size) <= this.hashTable.length) {
            this.addDeduping((E)var1);
            return this;
         } else {
            this.hashTable = null;
            super.add((E)var1);
            return this;
         }
      }

      public ImmutableSet.Builder<E> add(E... var1) {
         if (this.hashTable != null) {
            int var3 = var1.length;

            for (int var2 = 0; var2 < var3; var2++) {
               this.add((E)var1[var2]);
            }
         } else {
            super.add((E[])var1);
         }

         return this;
      }

      public ImmutableSet.Builder<E> addAll(Iterable<? extends E> var1) {
         Preconditions.checkNotNull(var1);
         if (this.hashTable != null) {
            Iterator var2 = var1.iterator();

            while (var2.hasNext()) {
               this.add((E)var2.next());
            }
         } else {
            super.addAll(var1);
         }

         return this;
      }

      public ImmutableSet.Builder<E> addAll(Iterator<? extends E> var1) {
         Preconditions.checkNotNull(var1);

         while (var1.hasNext()) {
            this.add((E)var1.next());
         }

         return this;
      }

      public ImmutableSet<E> build() {
         int var1 = this.size;
         if (var1 != 0) {
            if (var1 == 1) {
               Object var6 = this.contents[0];
               Objects.requireNonNull(var6);
               return ImmutableSet.of((E)var6);
            } else {
               Object var2;
               if (this.hashTable != null && ImmutableSet.chooseTableSize(this.size) == this.hashTable.length) {
                  Object[] var5;
                  if (ImmutableSet.shouldTrim(this.size, this.contents.length)) {
                     var5 = Arrays.copyOf(this.contents, this.size);
                  } else {
                     var5 = this.contents;
                  }

                  var1 = this.hashCode;
                  Object[] var3 = this.hashTable;
                  var2 = new RegularImmutableSet(var5, var1, var3, var3.length - 1, this.size);
               } else {
                  var2 = ImmutableSet.construct(this.size, this.contents);
                  this.size = ((ImmutableSet)var2).size();
               }

               this.forceCopy = true;
               this.hashTable = null;
               return (ImmutableSet<E>)var2;
            }
         } else {
            return ImmutableSet.of();
         }
      }

      ImmutableSet.Builder<E> combine(ImmutableSet.Builder<E> var1) {
         if (this.hashTable != null) {
            for (int var2 = 0; var2 < var1.size; var2++) {
               Object var3 = var1.contents[var2];
               Objects.requireNonNull(var3);
               this.add((E)var3);
            }
         } else {
            this.addAll(var1.contents, var1.size);
         }

         return this;
      }
   }

   private static class SerializedForm implements Serializable {
      private static final long serialVersionUID = 0L;
      final Object[] elements;

      SerializedForm(Object[] var1) {
         this.elements = var1;
      }

      Object readResolve() {
         return ImmutableSet.copyOf(this.elements);
      }
   }
}
