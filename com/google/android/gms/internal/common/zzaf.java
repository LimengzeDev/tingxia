package com.google.android.gms.internal.common;

import javax.annotation.CheckForNull;

final class zzaf extends zzag {
   final transient int zza;
   final transient int zzb;
   final zzag zzc;

   zzaf(zzag var1, int var2, int var3) {
      this.zzc = var1;
      this.zza = var2;
      this.zzb = var3;
   }

   @Override
   public final Object get(int var1) {
      zzs.zza(var1, this.zzb, "index");
      return this.zzc.get(var1 + this.zza);
   }

   @Override
   public final int size() {
      return this.zzb;
   }

   @Override
   final int zzb() {
      return this.zzc.zzc() + this.zza + this.zzb;
   }

   @Override
   final int zzc() {
      return this.zzc.zzc() + this.zza;
   }

   @Override
   final boolean zzf() {
      return true;
   }

   @CheckForNull
   @Override
   final Object[] zzg() {
      return this.zzc.zzg();
   }

   @Override
   public final zzag zzh(int var1, int var2) {
      zzs.zzc(var1, var2, this.zzb);
      zzag var4 = this.zzc;
      int var3 = this.zza;
      return var4.zzh(var1 + var3, var2 + var3);
   }
}
