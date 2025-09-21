package com.google.android.gms.tasks;

final class zze implements Runnable {
   final Task zza;
   final zzf zzb;

   zze(zzf var1, Task var2) {
      this.zzb = var1;
      this.zza = var2;
   }

   @Override
   public final void run() {
      Task var1;
      try {
         var1 = (Task)zzf.zza(this.zzb).then(this.zza);
      } catch (RuntimeExecutionException var2) {
         if (var2.getCause() instanceof Exception) {
            zzf.zzb(this.zzb).zza((Exception)var2.getCause());
            return;
         }

         zzf.zzb(this.zzb).zza(var2);
         return;
      } catch (Exception var3) {
         zzf.zzb(this.zzb).zza(var3);
         return;
      }

      if (var1 == null) {
         this.zzb.onFailure(new NullPointerException("Continuation returned null"));
      } else {
         var1.addOnSuccessListener(TaskExecutors.zza, this.zzb);
         var1.addOnFailureListener(TaskExecutors.zza, this.zzb);
         var1.addOnCanceledListener(TaskExecutors.zza, this.zzb);
      }
   }
}
