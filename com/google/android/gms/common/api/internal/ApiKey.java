package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

public final class ApiKey<O extends Api.ApiOptions> {
   private final int zaa;
   private final Api<O> zab;
   private final O zac;
   private final String zad;

   private ApiKey(Api<O> var1, O var2, String var3) {
      this.zab = var1;
      this.zac = (O)var2;
      this.zad = var3;
      this.zaa = Objects.hashCode(var1, var2, var3);
   }

   public static <O extends Api.ApiOptions> ApiKey<O> zaa(Api<O> var0, O var1, String var2) {
      return new ApiKey<>(var0, (O)var1, var2);
   }

   @Override
   public final boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ApiKey)) {
         return false;
      } else {
         var1 = var1;
         return Objects.equal(this.zab, var1.zab) && Objects.equal(this.zac, var1.zac) && Objects.equal(this.zad, var1.zad);
      }
   }

   @Override
   public final int hashCode() {
      return this.zaa;
   }

   public final String zab() {
      return this.zab.zad();
   }
}
