package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class ByFunctionOrdering<F, T> extends Ordering<F> implements Serializable {
   private static final long serialVersionUID = 0L;
   final Function<F, ? extends T> function;
   final Ordering<T> ordering;

   ByFunctionOrdering(Function<F, ? extends T> var1, Ordering<T> var2) {
      this.function = Preconditions.checkNotNull(var1);
      this.ordering = Preconditions.checkNotNull(var2);
   }

   @Override
   public int compare(@ParametricNullness F var1, @ParametricNullness F var2) {
      return this.ordering.compare((T)this.function.apply((F)var1), (T)this.function.apply((F)var2));
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ByFunctionOrdering)) {
         return false;
      } else {
         var1 = var1;
         if (!this.function.equals(var1.function) || !this.ordering.equals(var1.ordering)) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.function, this.ordering);
   }

   @Override
   public String toString() {
      String var3 = String.valueOf(this.ordering);
      String var2 = String.valueOf(this.function);
      StringBuilder var1 = new StringBuilder(String.valueOf(var3).length() + 13 + String.valueOf(var2).length());
      var1.append(var3);
      var1.append(".onResultOf(");
      var1.append(var2);
      var1.append(")");
      return var1.toString();
   }
}
