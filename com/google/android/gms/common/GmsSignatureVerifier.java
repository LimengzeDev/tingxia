package com.google.android.gms.common;

import com.google.android.gms.internal.common.zzag;

public class GmsSignatureVerifier {
   private static final zzz zza;
   private static final zzz zzb;

   static {
      zzx var0 = new zzx();
      var0.zzd("com.google.android.gms");
      var0.zza(204200000L);
      var0.zzc(zzag.zzn(zzm.zzd.zzf(), zzm.zzb.zzf()));
      var0.zzb(zzag.zzn(zzm.zzc.zzf(), zzm.zza.zzf()));
      zza = var0.zze();
      var0 = new zzx();
      var0.zzd("com.android.vending");
      var0.zza(82240000L);
      var0.zzc(zzag.zzm(zzm.zzd.zzf()));
      var0.zzb(zzag.zzm(zzm.zzc.zzf()));
      zzb = var0.zze();
   }
}
