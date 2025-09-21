package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Functions {
   private Functions() {
   }

   public static <A, B, C> Function<A, C> compose(Function<B, C> var0, Function<A, ? extends B> var1) {
      return new Functions.FunctionComposition<>(var0, var1);
   }

   public static <E> Function<Object, E> constant(@ParametricNullness E var0) {
      return new Functions.ConstantFunction<>((E)var0);
   }

   public static <K, V> Function<K, V> forMap(Map<K, V> var0) {
      return new Functions.FunctionForMapNoDefault<>(var0);
   }

   public static <K, V> Function<K, V> forMap(Map<K, ? extends V> var0, @ParametricNullness V var1) {
      return new Functions.ForMapWithDefault<>(var0, (V)var1);
   }

   public static <T> Function<T, Boolean> forPredicate(Predicate<T> var0) {
      return new Functions.PredicateFunction<>(var0);
   }

   public static <F, T> Function<F, T> forSupplier(Supplier<T> var0) {
      return new Functions.SupplierFunction<>(var0);
   }

   public static <E> Function<E, E> identity() {
      return Functions.IdentityFunction.INSTANCE;
   }

   public static Function<Object, String> toStringFunction() {
      return Functions.ToStringFunction.INSTANCE;
   }

   private static class ConstantFunction<E> implements Function<Object, E>, Serializable {
      private static final long serialVersionUID = 0L;
      @ParametricNullness
      private final E value;

      public ConstantFunction(@ParametricNullness E var1) {
         this.value = (E)var1;
      }

      @ParametricNullness
      @Override
      public E apply(@CheckForNull Object var1) {
         return this.value;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Functions.ConstantFunction) {
            var1 = var1;
            return Objects.equal(this.value, var1.value);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         Object var2 = this.value;
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.hashCode();
         }

         return var1;
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.value);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 20);
         var1.append("Functions.constant(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class ForMapWithDefault<K, V> implements Function<K, V>, Serializable {
      private static final long serialVersionUID = 0L;
      @ParametricNullness
      final V defaultValue;
      final Map<K, ? extends V> map;

      ForMapWithDefault(Map<K, ? extends V> var1, @ParametricNullness V var2) {
         this.map = Preconditions.checkNotNull(var1);
         this.defaultValue = (V)var2;
      }

      @ParametricNullness
      @Override
      public V apply(@ParametricNullness K var1) {
         Object var2 = this.map.get(var1);
         if (var2 == null && !this.map.containsKey(var1)) {
            var1 = this.defaultValue;
         } else {
            var1 = NullnessCasts.uncheckedCastNullableTToT(var2);
         }

         return (V)var1;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Functions.ForMapWithDefault;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.map.equals(var1.map)) {
               var2 = var3;
               if (Objects.equal(this.defaultValue, var1.defaultValue)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(this.map, this.defaultValue);
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.map);
         String var3 = String.valueOf(this.defaultValue);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 33 + String.valueOf(var3).length());
         var2.append("Functions.forMap(");
         var2.append(var1);
         var2.append(", defaultValue=");
         var2.append(var3);
         var2.append(")");
         return var2.toString();
      }
   }

   private static class FunctionComposition<A, B, C> implements Function<A, C>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Function<A, ? extends B> f;
      private final Function<B, C> g;

      public FunctionComposition(Function<B, C> var1, Function<A, ? extends B> var2) {
         this.g = Preconditions.checkNotNull(var1);
         this.f = Preconditions.checkNotNull(var2);
      }

      @ParametricNullness
      @Override
      public C apply(@ParametricNullness A var1) {
         return this.g.apply((B)this.f.apply((A)var1));
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Functions.FunctionComposition;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.f.equals(var1.f)) {
               var2 = var3;
               if (this.g.equals(var1.g)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return this.f.hashCode() ^ this.g.hashCode();
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.g);
         String var3 = String.valueOf(this.f);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 2 + String.valueOf(var3).length());
         var1.append(var2);
         var1.append("(");
         var1.append(var3);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class FunctionForMapNoDefault<K, V> implements Function<K, V>, Serializable {
      private static final long serialVersionUID = 0L;
      final Map<K, V> map;

      FunctionForMapNoDefault(Map<K, V> var1) {
         this.map = Preconditions.checkNotNull(var1);
      }

      @ParametricNullness
      @Override
      public V apply(@ParametricNullness K var1) {
         Object var3 = this.map.get(var1);
         boolean var2;
         if (var3 == null && !this.map.containsKey(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         Preconditions.checkArgument(var2, "Key '%s' not present in map", var1);
         return NullnessCasts.uncheckedCastNullableTToT((V)var3);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Functions.FunctionForMapNoDefault) {
            var1 = var1;
            return this.map.equals(var1.map);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.map.hashCode();
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.map);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 18);
         var1.append("Functions.forMap(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static enum IdentityFunction implements Function<Object, Object> {
      INSTANCE;
      private static final Functions.IdentityFunction[] $VALUES = $values();

      @CheckForNull
      @Override
      public Object apply(@CheckForNull Object var1) {
         return var1;
      }

      @Override
      public String toString() {
         return "Functions.identity()";
      }
   }

   private static class PredicateFunction<T> implements Function<T, Boolean>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Predicate<T> predicate;

      private PredicateFunction(Predicate<T> var1) {
         this.predicate = Preconditions.checkNotNull(var1);
      }

      public Boolean apply(@ParametricNullness T var1) {
         return this.predicate.apply((T)var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Functions.PredicateFunction) {
            var1 = var1;
            return this.predicate.equals(var1.predicate);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.predicate.hashCode();
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.predicate);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 24);
         var1.append("Functions.forPredicate(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class SupplierFunction<F, T> implements Function<F, T>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Supplier<T> supplier;

      private SupplierFunction(Supplier<T> var1) {
         this.supplier = Preconditions.checkNotNull(var1);
      }

      @ParametricNullness
      @Override
      public T apply(@ParametricNullness F var1) {
         return this.supplier.get();
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof Functions.SupplierFunction) {
            var1 = var1;
            return this.supplier.equals(var1.supplier);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.supplier.hashCode();
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.supplier);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 23);
         var1.append("Functions.forSupplier(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }

   private static enum ToStringFunction implements Function<Object, String> {
      INSTANCE;
      private static final Functions.ToStringFunction[] $VALUES = $values();

      public String apply(Object var1) {
         Preconditions.checkNotNull(var1);
         return var1.toString();
      }

      @Override
      public String toString() {
         return "Functions.toStringFunction()";
      }
   }
}
