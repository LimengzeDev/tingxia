package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

public final class zzg extends zza {
   final BaseGmsClient zze;

   public zzg(BaseGmsClient var1, int var2, Bundle var3) {
      super(var1, var2, null);
      this.zze = var1;
   }

   @Override
   protected final void zzb(ConnectionResult var1) {
      if (this.zze.enableLocalFallback() && BaseGmsClient.zzo(this.zze)) {
         BaseGmsClient.zzk(this.zze, 16);
      } else {
         this.zze.zzc.onReportServiceBinding(var1);
         this.zze.onConnectionFailed(var1);
      }
   }

   @Override
   protected final boolean zzd() {
      this.zze.zzc.onReportServiceBinding(ConnectionResult.RESULT_SUCCESS);
      return true;
   }
}
