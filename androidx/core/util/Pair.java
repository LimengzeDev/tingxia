package androidx.core.util;

public class Pair<F, S> {
   public final F first;
   public final S second;

   public Pair(F var1, S var2) {
      this.first = (F)var1;
      this.second = (S)var2;
   }

   public static <A, B> Pair<A, B> create(A var0, B var1) {
      return (Pair<A, B>)(new Pair<>(var0, var1));
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Pair;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (ObjectsCompat.equals(var1.first, this.first)) {
            var2 = var3;
            if (ObjectsCompat.equals(var1.second, this.second)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      Object var3 = this.first;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      var3 = this.second;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 ^ var2;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Pair{");
      var1.append(this.first);
      var1.append(" ");
      var1.append(this.second);
      var1.append("}");
      return var1.toString();
   }
}
