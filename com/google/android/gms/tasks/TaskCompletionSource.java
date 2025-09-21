package com.google.android.gms.tasks;

public class TaskCompletionSource<TResult> {
   private final zzw<TResult> zza = new zzw<>();

   public TaskCompletionSource() {
   }

   public TaskCompletionSource(CancellationToken var1) {
      var1.onCanceledRequested(new zzs(this));
   }

   public Task<TResult> getTask() {
      return this.zza;
   }

   public void setException(Exception var1) {
      this.zza.zza(var1);
   }

   public void setResult(TResult var1) {
      this.zza.zzb((TResult)var1);
   }

   public boolean trySetException(Exception var1) {
      return this.zza.zzd(var1);
   }

   public boolean trySetResult(TResult var1) {
      return this.zza.zze((TResult)var1);
   }
}
