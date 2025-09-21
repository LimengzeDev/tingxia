package com.google.common.base;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Predicates {
   private Predicates() {
   }

   public static <T> Predicate<T> alwaysFalse() {
      return Predicates.ObjectPredicate.ALWAYS_FALSE.withNarrowedType();
   }

   public static <T> Predicate<T> alwaysTrue() {
      return Predicates.ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
   }

   public static <T> Predicate<T> and(Predicate<? super T> var0, Predicate<? super T> var1) {
      return new Predicates.AndPredicate<>(asList(Preconditions.checkNotNull(var0), Preconditions.checkNotNull(var1)));
   }

   public static <T> Predicate<T> and(Iterable<? extends Predicate<? super T>> var0) {
      return new Predicates.AndPredicate<>(defensiveCopy(var0));
   }

   @SafeVarargs
   public static <T> Predicate<T> and(Predicate<? super T>... var0) {
      return new Predicates.AndPredicate<>(defensiveCopy(var0));
   }

   private static <T> List<Predicate<? super T>> asList(Predicate<? super T> var0, Predicate<? super T> var1) {
      return Arrays.asList(var0, var1);
   }

   public static <A, B> Predicate<A> compose(Predicate<B> var0, Function<A, ? extends B> var1) {
      return new Predicates.CompositionPredicate<>(var0, var1);
   }

   public static Predicate<CharSequence> contains(Pattern var0) {
      return new Predicates.ContainsPatternPredicate(new JdkPattern(var0));
   }

   public static Predicate<CharSequence> containsPattern(String var0) {
      return new Predicates.ContainsPatternFromStringPredicate(var0);
   }

   static <T> List<T> defensiveCopy(Iterable<T> var0) {
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         var1.add(Preconditions.checkNotNull(var2.next()));
      }

      return var1;
   }

   private static <T> List<T> defensiveCopy(T... var0) {
      return defensiveCopy(Arrays.asList((T[])var0));
   }

   public static <T> Predicate<T> equalTo(@ParametricNullness T var0) {
      if (var0 == null) {
         var0 = isNull();
      } else {
         var0 = new Predicates.IsEqualToPredicate(var0).withNarrowedType();
      }

      return var0;
   }

   public static <T> Predicate<T> in(Collection<? extends T> var0) {
      return new Predicates.InPredicate<>(var0);
   }

   public static <T> Predicate<T> instanceOf(Class<?> var0) {
      return new Predicates.InstanceOfPredicate<>(var0);
   }

   public static <T> Predicate<T> isNull() {
      return Predicates.ObjectPredicate.IS_NULL.withNarrowedType();
   }

   public static <T> Predicate<T> not(Predicate<T> var0) {
      return new Predicates.NotPredicate<>(var0);
   }

   public static <T> Predicate<T> notNull() {
      return Predicates.ObjectPredicate.NOT_NULL.withNarrowedType();
   }

   public static <T> Predicate<T> or(Predicate<? super T> var0, Predicate<? super T> var1) {
      return new Predicates.OrPredicate<>(asList(Preconditions.checkNotNull(var0), Preconditions.checkNotNull(var1)));
   }

   public static <T> Predicate<T> or(Iterable<? extends Predicate<? super T>> var0) {
      return new Predicates.OrPredicate<>(defensiveCopy(var0));
   }

   @SafeVarargs
   public static <T> Predicate<T> or(Predicate<? super T>... var0) {
      return new Predicates.OrPredicate<>(defensiveCopy(var0));
   }

   public static Predicate<Class<?>> subtypeOf(Class<?> var0) {
      return new Predicates.SubtypeOfPredicate(var0);
   }

   private static String toStringHelper(String var0, Iterable<?> var1) {
      StringBuilder var3 = new StringBuilder("Predicates.");
      var3.append(var0);
      var3.append('(');
      Iterator var4 = var1.iterator();

      for (boolean var2 = true; var4.hasNext(); var2 = false) {
         Object var5 = var4.next();
         if (!var2) {
            var3.append(',');
         }

         var3.append(var5);
      }

      var3.append(')');
      return var3.toString();
   }

   private static class AndPredicate<T> implements Predicate<T>, Serializable {
      private static final long serialVersionUID = 0L;
      private final List<? extends Predicate<? super T>> components;

      private AndPredicate(List<? extends Predicate<? super T>> var1) {
         this.components = var1;
      }

      @Override
      public boolean apply(@ParametricNullness T var1) {
         for (int var2 = 0; var2 < this.components.size(); var2++) {
            if (!this.components.get(var2).apply((T)var1)) {
               return false;
            }
         }

         return true;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Predicates.AndPredicate) {
            var1 = var1;
            return this.components.equals(var1.components);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.components.hashCode() + 306654252;
      }

      @Override
      public String toString() {
         return Predicates.toStringHelper("and", this.components);
      }
   }

   private static class CompositionPredicate<A, B> implements Predicate<A>, Serializable {
      private static final long serialVersionUID = 0L;
      final Function<A, ? extends B> f;
      final Predicate<B> p;

      private CompositionPredicate(Predicate<B> var1, Function<A, ? extends B> var2) {
         this.p = Preconditions.checkNotNull(var1);
         this.f = Preconditions.checkNotNull(var2);
      }

      @Override
      public boolean apply(@ParametricNullness A var1) {
         return this.p.apply((B)this.f.apply((A)var1));
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Predicates.CompositionPredicate;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.f.equals(var1.f)) {
               var2 = var3;
               if (this.p.equals(var1.p)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return this.f.hashCode() ^ this.p.hashCode();
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.p);
         String var2 = String.valueOf(this.f);
         StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 2 + String.valueOf(var2).length());
         var3.append(var1);
         var3.append("(");
         var3.append(var2);
         var3.append(")");
         return var3.toString();
      }
   }

   private static class ContainsPatternFromStringPredicate extends Predicates.ContainsPatternPredicate {
      private static final long serialVersionUID = 0L;

      ContainsPatternFromStringPredicate(String var1) {
         super(Platform.compilePattern(var1));
      }

      @Override
      public String toString() {
         String var2 = this.pattern.pattern();
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 28);
         var1.append("Predicates.containsPattern(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class ContainsPatternPredicate implements Predicate<CharSequence>, Serializable {
      private static final long serialVersionUID = 0L;
      final CommonPattern pattern;

      ContainsPatternPredicate(CommonPattern var1) {
         this.pattern = Preconditions.checkNotNull(var1);
      }

      public boolean apply(CharSequence var1) {
         return this.pattern.matcher(var1).find();
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Predicates.ContainsPatternPredicate;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (Objects.equal(this.pattern.pattern(), var1.pattern.pattern())) {
               var2 = var3;
               if (this.pattern.flags() == var1.pattern.flags()) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(this.pattern.pattern(), this.pattern.flags());
      }

      @Override
      public String toString() {
         String var2 = MoreObjects.toStringHelper(this.pattern).add("pattern", this.pattern.pattern()).add("pattern.flags", this.pattern.flags()).toString();
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 21);
         var1.append("Predicates.contains(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class InPredicate<T> implements Predicate<T>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Collection<?> target;

      private InPredicate(Collection<?> var1) {
         this.target = Preconditions.checkNotNull(var1);
      }

      @Override
      public boolean apply(@ParametricNullness T var1) {
         try {
            return this.target.contains(var1);
         } catch (ClassCastException | NullPointerException var3) {
            return false;
         }
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Predicates.InPredicate) {
            var1 = var1;
            return this.target.equals(var1.target);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.target.hashCode();
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.target);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 15);
         var1.append("Predicates.in(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class InstanceOfPredicate<T> implements Predicate<T>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Class<?> clazz;

      private InstanceOfPredicate(Class<?> var1) {
         this.clazz = Preconditions.checkNotNull(var1);
      }

      @Override
      public boolean apply(@ParametricNullness T var1) {
         return this.clazz.isInstance(var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Predicates.InstanceOfPredicate;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.clazz == var1.clazz) {
               var2 = true;
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return this.clazz.hashCode();
      }

      @Override
      public String toString() {
         String var1 = this.clazz.getName();
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 23);
         var2.append("Predicates.instanceOf(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }

   private static class IsEqualToPredicate implements Predicate<Object>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Object target;

      private IsEqualToPredicate(Object var1) {
         this.target = var1;
      }

      @Override
      public boolean apply(@CheckForNull Object var1) {
         return this.target.equals(var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Predicates.IsEqualToPredicate) {
            var1 = var1;
            return this.target.equals(var1.target);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.target.hashCode();
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.target);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 20);
         var2.append("Predicates.equalTo(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }

      <T> Predicate<T> withNarrowedType() {
         return this;
      }
   }

   private static class NotPredicate<T> implements Predicate<T>, Serializable {
      private static final long serialVersionUID = 0L;
      final Predicate<T> predicate;

      NotPredicate(Predicate<T> var1) {
         this.predicate = Preconditions.checkNotNull(var1);
      }

      @Override
      public boolean apply(@ParametricNullness T var1) {
         return this.predicate.apply((T)var1) ^ true;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Predicates.NotPredicate) {
            var1 = var1;
            return this.predicate.equals(var1.predicate);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return ~this.predicate.hashCode();
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.predicate);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 16);
         var2.append("Predicates.not(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }

   static enum ObjectPredicate implements Predicate<Object> {
      ALWAYS_FALSE {
         @Override
         public boolean apply(@CheckForNull Object var1) {
            return false;
         }

         @Override
         public String toString() {
            return "Predicates.alwaysFalse()";
         }
      },
      ALWAYS_TRUE {
         @Override
         public boolean apply(@CheckForNull Object var1) {
            return true;
         }

         @Override
         public String toString() {
            return "Predicates.alwaysTrue()";
         }
      },
      IS_NULL {
         @Override
         public boolean apply(@CheckForNull Object var1) {
            boolean var2;
            if (var1 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @Override
         public String toString() {
            return "Predicates.isNull()";
         }
      },
      NOT_NULL {
         @Override
         public boolean apply(@CheckForNull Object var1) {
            boolean var2;
            if (var1 != null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @Override
         public String toString() {
            return "Predicates.notNull()";
         }
      };
      private static final Predicates.ObjectPredicate[] $VALUES = $values();

      private ObjectPredicate() {
      }

      <T> Predicate<T> withNarrowedType() {
         return this;
      }
   }

   private static class OrPredicate<T> implements Predicate<T>, Serializable {
      private static final long serialVersionUID = 0L;
      private final List<? extends Predicate<? super T>> components;

      private OrPredicate(List<? extends Predicate<? super T>> var1) {
         this.components = var1;
      }

      @Override
      public boolean apply(@ParametricNullness T var1) {
         for (int var2 = 0; var2 < this.components.size(); var2++) {
            if (this.components.get(var2).apply((T)var1)) {
               return true;
            }
         }

         return false;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Predicates.OrPredicate) {
            var1 = var1;
            return this.components.equals(var1.components);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.components.hashCode() + 87855567;
      }

      @Override
      public String toString() {
         return Predicates.toStringHelper("or", this.components);
      }
   }

   private static class SubtypeOfPredicate implements Predicate<Class<?>>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Class<?> clazz;

      private SubtypeOfPredicate(Class<?> var1) {
         this.clazz = Preconditions.checkNotNull(var1);
      }

      public boolean apply(Class<?> var1) {
         return this.clazz.isAssignableFrom(var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Predicates.SubtypeOfPredicate;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.clazz == var1.clazz) {
               var2 = true;
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return this.clazz.hashCode();
      }

      @Override
      public String toString() {
         String var1 = this.clazz.getName();
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 22);
         var2.append("Predicates.subtypeOf(");
         var2.append(var1);
         var2.append(")");
         return var2.toString();
      }
   }
}
