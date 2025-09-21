package com.google.android.gms.signin;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

public final class SignInOptions implements Api.ApiOptions.Optional {
   public static final SignInOptions zaa = new SignInOptions(false, false, null, false, null, null, false, null, null, null);
   private final boolean zab = false;
   private final boolean zac = false;
   private final String zad = null;
   private final boolean zae = false;
   private final String zaf;
   private final String zag;
   private final boolean zah = false;
   private final Long zai;
   private final Long zaj;

   @Override
   public final boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof SignInOptions)) {
         return false;
      } else {
         var1 = var1;
         boolean var2 = var1.zab;
         var2 = var1.zac;
         String var3 = var1.zad;
         if (Objects.equal(null, null)) {
            var2 = var1.zae;
            var2 = var1.zah;
            var3 = var1.zaf;
            if (Objects.equal(null, null)) {
               var3 = var1.zag;
               if (Objects.equal(null, null)) {
                  Long var11 = var1.zai;
                  if (Objects.equal(null, null)) {
                     Long var5 = var1.zaj;
                     if (Objects.equal(null, null)) {
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      }
   }

   @Override
   public final int hashCode() {
      Boolean var1 = false;
      return Objects.hashCode(var1, var1, null, var1, var1, null, null, null, null);
   }
}
