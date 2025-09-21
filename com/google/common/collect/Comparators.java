package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.Iterator;

@ElementTypesAreNonnullByDefault
public final class Comparators {
   private Comparators() {
   }

   public static <T> boolean isInOrder(Iterable<? extends T> var0, Comparator<T> var1) {
      Preconditions.checkNotNull(var1);
      Iterator var3 = var0.iterator();
      if (var3.hasNext()) {
         Object var4 = var3.next();

         while (var3.hasNext()) {
            Object var2 = var3.next();
            if (var1.compare(var4, var2) > 0) {
               return false;
            }

            var4 = var2;
         }
      }

      return true;
   }

   public static <T> boolean isInStrictOrder(Iterable<? extends T> var0, Comparator<T> var1) {
      Preconditions.checkNotNull(var1);
      Iterator var3 = var0.iterator();
      if (var3.hasNext()) {
         Object var4 = var3.next();

         while (var3.hasNext()) {
            Object var2 = var3.next();
            if (var1.compare(var4, var2) >= 0) {
               return false;
            }

            var4 = var2;
         }
      }

      return true;
   }

   public static <T, S extends T> Comparator<Iterable<S>> lexicographical(Comparator<T> var0) {
      return new LexicographicalOrdering<>(Preconditions.checkNotNull(var0));
   }

   public static <T extends Comparable<? super T>> T max(T var0, T var1) {
      if (var0.compareTo(var1) < 0) {
         var0 = var1;
      }

      return (T)var0;
   }

   @ParametricNullness
   public static <T> T max(@ParametricNullness T var0, @ParametricNullness T var1, Comparator<T> var2) {
      if (var2.compare(var0, var1) < 0) {
         var0 = var1;
      }

      return (T)var0;
   }

   public static <T extends Comparable<? super T>> T min(T var0, T var1) {
      if (var0.compareTo(var1) > 0) {
         var0 = var1;
      }

      return (T)var0;
   }

   @ParametricNullness
   public static <T> T min(@ParametricNullness T var0, @ParametricNullness T var1, Comparator<T> var2) {
      if (var2.compare(var0, var1) > 0) {
         var0 = var1;
      }

      return (T)var0;
   }
}
