package com.google.android.gms.common.api.internal;

import android.os.Bundle;

final class zzc implements Runnable {
   final LifecycleCallback zza;
   final String zzb;
   final zzd zzc;

   zzc(zzd var1, LifecycleCallback var2, String var3) {
      this.zzc = var1;
      this.zza = var2;
      this.zzb = var3;
   }

   @Override
   public final void run() {
      zzd var1 = this.zzc;
      if (zzd.zza(var1) > 0) {
         LifecycleCallback var2 = this.zza;
         Bundle var3;
         if (zzd.zzb(var1) != null) {
            var3 = zzd.zzb(var1).getBundle(this.zzb);
         } else {
            var3 = null;
         }

         var2.onCreate(var3);
      }

      if (zzd.zza(this.zzc) >= 2) {
         this.zza.onStart();
      }

      if (zzd.zza(this.zzc) >= 3) {
         this.zza.onResume();
      }

      if (zzd.zza(this.zzc) >= 4) {
         this.zza.onStop();
      }

      if (zzd.zza(this.zzc) >= 5) {
         this.zza.onDestroy();
      }
   }
}
