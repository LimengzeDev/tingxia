package com.google.android.gms.internal.common;

abstract class zzw extends zzj<String> {
   final CharSequence zzb;
   final zzo zzc;
   final boolean zzd;
   int zze = 0;
   int zzf;

   protected zzw(zzx var1, CharSequence var2) {
      this.zzc = zzx.zza(var1);
      this.zzd = zzx.zzg(var1);
      this.zzf = Integer.MAX_VALUE;
      this.zzb = var2;
   }

   abstract int zzc(int var1);

   abstract int zzd(int var1);
}
