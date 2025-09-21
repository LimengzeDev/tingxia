package com.google.vr.dynamite.client;

final class g {
   private final String a;
   private final String b;

   public g(String var1, String var2) {
      this.a = var1;
      this.b = var2;
   }

   public final String a() {
      return this.a;
   }

   @Override
   public final boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else {
         if (var1 instanceof g) {
            var1 = var1;
            if (f.a(this.a, var1.a) && f.a(this.b, var1.b)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public final int hashCode() {
      return f.b(this.a) * 37 + f.b(this.b);
   }

   @Override
   public final String toString() {
      StringBuilder var1 = new StringBuilder("[packageName=");
      var1.append(this.a);
      var1.append(",libraryName=");
      var1.append(this.b);
      var1.append("]");
      return var1.toString();
   }
}
