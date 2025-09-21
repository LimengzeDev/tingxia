package com.google.android.gms.auth.api.signin.internal;

public class HashAccumulator {
   static int zaa;
   private int zab = 1;

   public HashAccumulator addObject(Object var1) {
      int var3 = zaa;
      int var4 = this.zab;
      int var2;
      if (var1 == null) {
         var2 = 0;
      } else {
         var2 = var1.hashCode();
      }

      this.zab = var3 * var4 + var2;
      return this;
   }

   public int hash() {
      return this.zab;
   }

   public final HashAccumulator zaa(boolean var1) {
      this.zab = zaa * this.zab + var1;
      return this;
   }
}
