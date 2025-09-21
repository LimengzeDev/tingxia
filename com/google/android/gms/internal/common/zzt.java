package com.google.android.gms.internal.common;

final class zzt extends zzw {
   final zzu zza;

   zzt(zzu var1, zzx var2, CharSequence var3) {
      super(var2, var3);
      this.zza = var1;
   }

   @Override
   final int zzc(int var1) {
      return var1 + 1;
   }

   @Override
   final int zzd(int var1) {
      zzo var5 = this.zza.zza;
      CharSequence var4 = this.zzb;
      int var3 = var4.length();
      zzs.zzb(var1, var3, "index");

      int var2;
      while (true) {
         if (var1 >= var3) {
            var2 = -1;
            break;
         }

         var2 = var1;
         if (var5.zza(var4.charAt(var1))) {
            break;
         }

         var1++;
      }

      return var2;
   }
}
