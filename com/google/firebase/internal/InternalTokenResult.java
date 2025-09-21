package com.google.firebase.internal;

import com.google.android.gms.common.internal.Objects;

public class InternalTokenResult {
   private String zza;

   public InternalTokenResult(String var1) {
      this.zza = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof InternalTokenResult)) {
         return false;
      } else {
         var1 = var1;
         return Objects.equal(this.zza, var1.zza);
      }
   }

   public String getToken() {
      return this.zza;
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.zza);
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("token", this.zza).toString();
   }
}
