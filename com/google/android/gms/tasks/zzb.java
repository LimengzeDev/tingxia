package com.google.android.gms.tasks;

final class zzb extends CancellationToken {
   private final zzw<Void> zza = new zzw<>();

   @Override
   public final boolean isCancellationRequested() {
      return this.zza.isComplete();
   }

   @Override
   public final CancellationToken onCanceledRequested(OnTokenCanceledListener var1) {
      zzw var2 = this.zza;
      zza var3 = new zza(this, var1);
      var2.addOnSuccessListener(TaskExecutors.MAIN_THREAD, var3);
      return this;
   }

   public final void zza() {
      this.zza.zze(null);
   }
}
