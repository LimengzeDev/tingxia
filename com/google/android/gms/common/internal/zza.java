package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

abstract class zza extends zzc<Boolean> {
   public final int zza;
   public final Bundle zzb;
   final BaseGmsClient zzc;

   protected zza(BaseGmsClient var1, int var2, Bundle var3) {
      super(var1, true);
      this.zzc = var1;
      this.zza = var2;
      this.zzb = var3;
   }

   protected abstract void zzb(ConnectionResult var1);

   @Override
   protected final void zzc() {
   }

   protected abstract boolean zzd();
}
