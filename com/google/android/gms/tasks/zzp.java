package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzp<TResult, TContinuationResult> implements OnSuccessListener<TContinuationResult>, OnFailureListener, OnCanceledListener, zzq {
   private final Executor zza;
   private final SuccessContinuation<TResult, TContinuationResult> zzb;
   private final zzw<TContinuationResult> zzc;

   public zzp(Executor var1, SuccessContinuation<TResult, TContinuationResult> var2, zzw<TContinuationResult> var3) {
      this.zza = var1;
      this.zzb = var2;
      this.zzc = var3;
   }

   @Override
   public final void onCanceled() {
      this.zzc.zzc();
   }

   @Override
   public final void onFailure(Exception var1) {
      this.zzc.zza(var1);
   }

   @Override
   public final void onSuccess(TContinuationResult var1) {
      this.zzc.zzb((TContinuationResult)var1);
   }

   @Override
   public final void zzc() {
      throw new UnsupportedOperationException();
   }

   @Override
   public final void zzd(Task<TResult> var1) {
      this.zza.execute(new zzo(this, var1));
   }
}
