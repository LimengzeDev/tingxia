package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

public final class zzd extends zzab {
   private BaseGmsClient zza;
   private final int zzb;

   public zzd(BaseGmsClient var1, int var2) {
      this.zza = var1;
      this.zzb = var2;
   }

   @Override
   public final void onPostInitComplete(int var1, IBinder var2, Bundle var3) {
      Preconditions.checkNotNull(this.zza, "onPostInitComplete can be called only once per call to getRemoteService");
      this.zza.onPostInitHandler(var1, var2, var3, this.zzb);
      this.zza = null;
   }

   @Override
   public final void zzb(int var1, Bundle var2) {
      Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
   }

   @Override
   public final void zzc(int var1, IBinder var2, zzj var3) {
      BaseGmsClient var4 = this.zza;
      Preconditions.checkNotNull(var4, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
      Preconditions.checkNotNull(var3);
      BaseGmsClient.zzj(var4, var3);
      this.onPostInitComplete(var1, var2, var3.zza);
   }
}
