package com.google.android.gms.tasks;

final class zzc implements Runnable {
   final Task zza;
   final zzd zzb;

   zzc(zzd var1, Task var2) {
      this.zzb = var1;
      this.zza = var2;
   }

   @Override
   public final void run() {
      if (this.zza.isCanceled()) {
         zzd.zzb(this.zzb).zzc();
      } else {
         Object var1;
         try {
            var1 = zzd.zza(this.zzb).then(this.zza);
         } catch (RuntimeExecutionException var2) {
            if (var2.getCause() instanceof Exception) {
               zzd.zzb(this.zzb).zza((Exception)var2.getCause());
               return;
            }

            zzd.zzb(this.zzb).zza(var2);
            return;
         } catch (Exception var3) {
            zzd.zzb(this.zzb).zza(var3);
            return;
         }

         zzd.zzb(this.zzb).zzb(var1);
      }
   }
}
