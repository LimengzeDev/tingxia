package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class FunctionalEquivalence<F, T> extends Equivalence<F> implements Serializable {
   private static final long serialVersionUID = 0L;
   private final Function<? super F, ? extends T> function;
   private final Equivalence<T> resultEquivalence;

   FunctionalEquivalence(Function<? super F, ? extends T> var1, Equivalence<T> var2) {
      this.function = Preconditions.checkNotNull(var1);
      this.resultEquivalence = Preconditions.checkNotNull(var2);
   }

   @Override
   protected boolean doEquivalent(F var1, F var2) {
      return this.resultEquivalence.equivalent((T)this.function.apply((F)var1), (T)this.function.apply((F)var2));
   }

   @Override
   protected int doHash(F var1) {
      return this.resultEquivalence.hash((T)this.function.apply((F)var1));
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof FunctionalEquivalence)) {
         return false;
      } else {
         var1 = var1;
         if (!this.function.equals(var1.function) || !this.resultEquivalence.equals(var1.resultEquivalence)) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.function, this.resultEquivalence);
   }

   @Override
   public String toString() {
      String var2 = String.valueOf(this.resultEquivalence);
      String var1 = String.valueOf(this.function);
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 13 + String.valueOf(var1).length());
      var3.append(var2);
      var3.append(".onResultOf(");
      var3.append(var1);
      var3.append(")");
      return var3.toString();
   }
}
