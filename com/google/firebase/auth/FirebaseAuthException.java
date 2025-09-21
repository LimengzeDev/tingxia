package com.google.firebase.auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseException;

public class FirebaseAuthException extends FirebaseException {
   private final String zza;

   public FirebaseAuthException(String var1, String var2) {
      super(var2);
      this.zza = Preconditions.checkNotEmpty(var1);
   }

   public String getErrorCode() {
      return this.zza;
   }
}
