package com.google.android.gms.common.api;

import com.google.android.gms.common.Feature;

public final class UnsupportedApiCallException extends UnsupportedOperationException {
   private final Feature zza;

   public UnsupportedApiCallException(Feature var1) {
      this.zza = var1;
   }

   @Override
   public String getMessage() {
      String var1 = String.valueOf(this.zza);
      String.valueOf(var1).length();
      return "Missing ".concat(String.valueOf(var1));
   }
}
