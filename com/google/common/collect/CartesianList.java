package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class CartesianList<E> extends AbstractList<List<E>> implements RandomAccess {
   private final transient ImmutableList<List<E>> axes;
   private final transient int[] axesSizeProduct;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   CartesianList(ImmutableList<List<E>> var1) {
      this.axes = var1;
      int[] var3 = new int[var1.size() + 1];
      var3[var1.size()] = 1;

      int var2;
      try {
         var2 = var1.size() - 1;
      } catch (ArithmeticException var5) {
         boolean var10001 = false;
         throw new IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
      }

      for (; var2 >= 0; var2--) {
         try {
            var3[var2] = IntMath.checkedMultiply(var3[var2 + 1], ((List)var1.get(var2)).size());
         } catch (ArithmeticException var4) {
            boolean var6 = false;
            throw new IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
         }
      }

      this.axesSizeProduct = var3;
   }

   static <E> List<List<E>> create(List<? extends List<? extends E>> var0) {
      ImmutableList.Builder var1 = new ImmutableList.Builder(var0.size());
      Iterator var3 = var0.iterator();

      while (var3.hasNext()) {
         ImmutableList var2 = ImmutableList.copyOf((List)var3.next());
         if (var2.isEmpty()) {
            return ImmutableList.of();
         }

         var1.add(var2);
      }

      return new CartesianList<>(var1.build());
   }

   private int getAxisIndexForProductIndex(int var1, int var2) {
      return var1 / this.axesSizeProduct[var2 + 1] % this.axes.get(var2).size();
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      if (!(var1 instanceof List)) {
         return false;
      } else {
         var1 = var1;
         if (var1.size() != this.axes.size()) {
            return false;
         } else {
            Iterator var5 = var1.iterator();

            for (int var2 = 0; var5.hasNext(); var2++) {
               Object var3 = var5.next();
               if (!this.axes.get(var2).contains(var3)) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public ImmutableList<E> get(int var1) {
      Preconditions.checkElementIndex(var1, this.size());
      return new ImmutableList<E>(this, var1) {
         final CartesianList this$0;
         final int val$index;

         {
            this.this$0 = var1;
            this.val$index = var2;
         }

         @Override
         public E get(int var1) {
            Preconditions.checkElementIndex(var1, this.size());
            int var2 = this.this$0.getAxisIndexForProductIndex(this.val$index, var1);
            return this.this$0.axes.get(var1).get(var2);
         }

         @Override
         boolean isPartialView() {
            return true;
         }

         @Override
         public int size() {
            return this.this$0.axes.size();
         }
      };
   }

   @Override
   public int indexOf(@CheckForNull Object var1) {
      if (!(var1 instanceof List)) {
         return -1;
      } else {
         var1 = var1;
         if (var1.size() != this.axes.size()) {
            return -1;
         } else {
            ListIterator var6 = var1.listIterator();
            int var2 = 0;

            while (var6.hasNext()) {
               int var3 = var6.nextIndex();
               int var4 = this.axes.get(var3).indexOf(var6.next());
               if (var4 == -1) {
                  return -1;
               }

               var2 += var4 * this.axesSizeProduct[var3 + 1];
            }

            return var2;
         }
      }
   }

   @Override
   public int lastIndexOf(@CheckForNull Object var1) {
      if (!(var1 instanceof List)) {
         return -1;
      } else {
         var1 = var1;
         if (var1.size() != this.axes.size()) {
            return -1;
         } else {
            ListIterator var6 = var1.listIterator();
            int var2 = 0;

            while (var6.hasNext()) {
               int var3 = var6.nextIndex();
               int var4 = this.axes.get(var3).lastIndexOf(var6.next());
               if (var4 == -1) {
                  return -1;
               }

               var2 += var4 * this.axesSizeProduct[var3 + 1];
            }

            return var2;
         }
      }
   }

   @Override
   public int size() {
      return this.axesSizeProduct[0];
   }
}
