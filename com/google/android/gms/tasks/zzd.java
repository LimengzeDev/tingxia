package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzd<TResult, TContinuationResult> implements zzq<TResult> {
   private final Executor zza;
   private final Continuation<TResult, TContinuationResult> zzb;
   private final zzw<TContinuationResult> zzc;

   public zzd(Executor var1, Continuation<TResult, TContinuationResult> var2, zzw<TContinuationResult> var3) {
      this.zza = var1;
      this.zzb = var2;
      this.zzc = var3;
   }

   @Override
   public final void zzc() {
      throw new UnsupportedOperationException();
   }

   @Override
   public final void zzd(Task<TResult> var1) {
      this.zza.execute(new zzc(this, var1));
   }
}
