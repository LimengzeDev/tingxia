package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

final class zaan extends zabg {
   final BaseGmsClient.ConnectionProgressReportCallbacks zaa;

   zaan(zaao var1, zabf var2, BaseGmsClient.ConnectionProgressReportCallbacks var3) {
      super(var2);
      this.zaa = var3;
   }

   @Override
   public final void zaa() {
      this.zaa.onReportServiceBinding(new ConnectionResult(16, null));
   }
}
