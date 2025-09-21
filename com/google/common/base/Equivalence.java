package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class Equivalence<T> {
   protected Equivalence() {
   }

   public static Equivalence<Object> equals() {
      return Equivalence.Equals.INSTANCE;
   }

   public static Equivalence<Object> identity() {
      return Equivalence.Identity.INSTANCE;
   }

   protected abstract boolean doEquivalent(T var1, T var2);

   protected abstract int doHash(T var1);

   public final boolean equivalent(@CheckForNull T var1, @CheckForNull T var2) {
      if (var1 == var2) {
         return true;
      } else {
         return var1 != null && var2 != null ? this.doEquivalent((T)var1, (T)var2) : false;
      }
   }

   public final Predicate<T> equivalentTo(@CheckForNull T var1) {
      return new Equivalence.EquivalentToPredicate<>(this, (T)var1);
   }

   public final int hash(@CheckForNull T var1) {
      return var1 == null ? 0 : this.doHash((T)var1);
   }

   public final <F> Equivalence<F> onResultOf(Function<? super F, ? extends T> var1) {
      return new FunctionalEquivalence<>(var1, this);
   }

   public final <S extends T> Equivalence<Iterable<S>> pairwise() {
      return new PairwiseEquivalence<>(this);
   }

   public final <S extends T> Equivalence.Wrapper<S> wrap(@ParametricNullness S var1) {
      return new Equivalence.Wrapper<>(this, var1);
   }

   static final class Equals extends Equivalence<Object> implements Serializable {
      static final Equivalence.Equals INSTANCE = new Equivalence.Equals();
      private static final long serialVersionUID = 1L;

      private Object readResolve() {
         return INSTANCE;
      }

      @Override
      protected boolean doEquivalent(Object var1, Object var2) {
         return var1.equals(var2);
      }

      @Override
      protected int doHash(Object var1) {
         return var1.hashCode();
      }
   }

   private static final class EquivalentToPredicate<T> implements Predicate<T>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Equivalence<T> equivalence;
      @CheckForNull
      private final T target;

      EquivalentToPredicate(Equivalence<T> var1, @CheckForNull T var2) {
         this.equivalence = Preconditions.checkNotNull(var1);
         this.target = (T)var2;
      }

      @Override
      public boolean apply(@CheckForNull T var1) {
         return this.equivalence.equivalent((T)var1, this.target);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Equivalence.EquivalentToPredicate)) {
            return false;
         } else {
            var1 = var1;
            if (!this.equivalence.equals(var1.equivalence) || !Objects.equal(this.target, var1.target)) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(this.equivalence, this.target);
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.equivalence);
         String var1 = String.valueOf(this.target);
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 15 + String.valueOf(var1).length());
         var3.append(var2);
         var3.append(".equivalentTo(");
         var3.append(var1);
         var3.append(")");
         return var3.toString();
      }
   }

   static final class Identity extends Equivalence<Object> implements Serializable {
      static final Equivalence.Identity INSTANCE = new Equivalence.Identity();
      private static final long serialVersionUID = 1L;

      private Object readResolve() {
         return INSTANCE;
      }

      @Override
      protected boolean doEquivalent(Object var1, Object var2) {
         return false;
      }

      @Override
      protected int doHash(Object var1) {
         return System.identityHashCode(var1);
      }
   }

   public static final class Wrapper<T> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final Equivalence<? super T> equivalence;
      @ParametricNullness
      private final T reference;

      private Wrapper(Equivalence<? super T> var1, @ParametricNullness T var2) {
         this.equivalence = Preconditions.checkNotNull(var1);
         this.reference = (T)var2;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 == this) {
            return true;
         } else {
            if (var1 instanceof Equivalence.Wrapper) {
               var1 = var1;
               if (this.equivalence.equals(var1.equivalence)) {
                  return this.equivalence.equivalent(this.reference, var1.reference);
               }
            }

            return false;
         }
      }

      @ParametricNullness
      public T get() {
         return this.reference;
      }

      @Override
      public int hashCode() {
         return this.equivalence.hash(this.reference);
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.equivalence);
         String var3 = String.valueOf(this.reference);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 7 + String.valueOf(var3).length());
         var2.append(var1);
         var2.append(".wrap(");
         var2.append(var3);
         var2.append(")");
         return var2.toString();
      }
   }
}
