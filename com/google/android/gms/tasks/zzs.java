package com.google.android.gms.tasks;

final class zzs implements OnTokenCanceledListener {
   final TaskCompletionSource zza;

   zzs(TaskCompletionSource var1) {
      this.zza = var1;
   }

   @Override
   public final void onCanceled() {
      TaskCompletionSource.zza(this.zza).zzc();
   }
}
