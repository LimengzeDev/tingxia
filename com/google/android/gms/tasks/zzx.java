package com.google.android.gms.tasks;

// $VF: synthetic class
public final class zzx implements OnCompleteListener {
   public final com.google.android.gms.internal.tasks.zza zza;
   public final TaskCompletionSource zzb;
   public final zzb zzc;

   @Override
   public final void onComplete(Task var1) {
      com.google.android.gms.internal.tasks.zza var4 = this.zza;
      TaskCompletionSource var2 = this.zzb;
      zzb var3 = this.zzc;
      var4.removeCallbacksAndMessages(null);
      if (var1.isSuccessful()) {
         var2.trySetResult(var1.getResult());
      } else if (var1.isCanceled()) {
         var3.zza();
      } else {
         Exception var5 = var1.getException();
         var5.getClass();
         var2.trySetException(var5);
      }
   }
}
