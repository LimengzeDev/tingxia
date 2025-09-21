package com.google.android.gms.common;

import android.util.Log;
import javax.annotation.Nullable;

class zzw {
   private static final zzw zzd = new zzw(true, null, null);
   final boolean zza;
   @Nullable
   final String zzb;
   @Nullable
   final Throwable zzc;

   zzw(boolean var1, @Nullable String var2, @Nullable Throwable var3) {
      this.zza = var1;
      this.zzb = var2;
      this.zzc = var3;
   }

   static zzw zzb() {
      return zzd;
   }

   static zzw zzc(String var0) {
      return new zzw(false, var0, null);
   }

   static zzw zzd(String var0, Throwable var1) {
      return new zzw(false, var0, var1);
   }

   @Nullable
   String zza() {
      return this.zzb;
   }

   final void zze() {
      if (!this.zza && Log.isLoggable("GoogleCertificatesRslt", 3)) {
         if (this.zzc != null) {
            Log.d("GoogleCertificatesRslt", this.zza(), this.zzc);
            return;
         }

         Log.d("GoogleCertificatesRslt", this.zza());
      }
   }
}
