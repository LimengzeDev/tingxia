package com.google.android.gms.common;

public class GooglePlayServicesManifestException extends IllegalStateException {
   private final int zza;

   public GooglePlayServicesManifestException(int var1, String var2) {
      super(var2);
      this.zza = var1;
   }

   public int getActualVersion() {
      return this.zza;
   }

   public int getExpectedVersion() {
      return GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
   }
}
