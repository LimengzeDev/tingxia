package com.google.firebase.database.core.utilities;

public final class Pair<T, U> {
   private final T first;
   private final U second;

   public Pair(T var1, U var2) {
      this.first = (T)var1;
      this.second = (U)var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = (Pair)var1;
         Object var2 = this.first;
         if (var2 != null ? var2.equals(var1.first) : var1.first == null) {
            var2 = this.second;
            var1 = var1.second;
            return var2 != null ? var2.equals(var1) : var1 == null;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public T getFirst() {
      return this.first;
   }

   public U getSecond() {
      return this.second;
   }

   @Override
   public int hashCode() {
      Object var3 = this.first;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      var3 = this.second;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Pair(");
      var1.append(this.first);
      var1.append(",");
      var1.append(this.second);
      var1.append(")");
      return var1.toString();
   }
}
