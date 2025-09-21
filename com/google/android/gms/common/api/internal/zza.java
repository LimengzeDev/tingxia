package com.google.android.gms.common.api.internal;

import android.os.Bundle;

final class zza implements Runnable {
   final LifecycleCallback zza;
   final String zzb;
   final zzb zzc;

   zza(zzb var1, LifecycleCallback var2, String var3) {
      this.zzc = var1;
      this.zza = var2;
      this.zzb = var3;
   }

   @Override
   public final void run() {
      zzb var1 = this.zzc;
      if (com.google.android.gms.common.api.internal.zzb.zza(var1) > 0) {
         LifecycleCallback var2 = this.zza;
         Bundle var3;
         if (com.google.android.gms.common.api.internal.zzb.zzb(var1) != null) {
            var3 = com.google.android.gms.common.api.internal.zzb.zzb(var1).getBundle(this.zzb);
         } else {
            var3 = null;
         }

         var2.onCreate(var3);
      }

      if (com.google.android.gms.common.api.internal.zzb.zza(this.zzc) >= 2) {
         this.zza.onStart();
      }

      if (com.google.android.gms.common.api.internal.zzb.zza(this.zzc) >= 3) {
         this.zza.onResume();
      }

      if (com.google.android.gms.common.api.internal.zzb.zza(this.zzc) >= 4) {
         this.zza.onStop();
      }

      if (com.google.android.gms.common.api.internal.zzb.zza(this.zzc) >= 5) {
         this.zza.onDestroy();
      }
   }
}
