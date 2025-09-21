package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class PairwiseEquivalence<E, T extends E> extends Equivalence<Iterable<T>> implements Serializable {
   private static final long serialVersionUID = 1L;
   final Equivalence<E> elementEquivalence;

   PairwiseEquivalence(Equivalence<E> var1) {
      this.elementEquivalence = Preconditions.checkNotNull(var1);
   }

   protected boolean doEquivalent(Iterable<T> var1, Iterable<T> var2) {
      Iterator var5 = var1.iterator();
      Iterator var6 = var2.iterator();

      do {
         boolean var3 = var5.hasNext();
         boolean var4 = false;
         if (!var3 || !var6.hasNext()) {
            var3 = var4;
            if (!var5.hasNext()) {
               var3 = var4;
               if (!var6.hasNext()) {
                  var3 = true;
               }
            }

            return var3;
         }
      } while (this.elementEquivalence.equivalent((E)var5.next(), (E)var6.next()));

      return false;
   }

   protected int doHash(Iterable<T> var1) {
      Iterator var3 = var1.iterator();
      int var2 = 78721;

      while (var3.hasNext()) {
         Object var4 = var3.next();
         var2 = var2 * 24943 + this.elementEquivalence.hash((E)var4);
      }

      return var2;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 instanceof PairwiseEquivalence) {
         var1 = var1;
         return this.elementEquivalence.equals(var1.elementEquivalence);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.elementEquivalence.hashCode() ^ 1185147655;
   }

   @Override
   public String toString() {
      String var1 = String.valueOf(this.elementEquivalence);
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 11);
      var2.append(var1);
      var2.append(".pairwise()");
      return var2.toString();
   }
}
