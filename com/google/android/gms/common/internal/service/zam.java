package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.TelemetryData;

// $VF: synthetic class
public final class zam implements RemoteCall {
   public final TelemetryData zaa;

   @Override
   public final void accept(Object var1, Object var2) {
      TelemetryData var4 = this.zaa;
      var1 = var1;
      var2 = var2;
      int var3 = zao.zab;
      var1.getService().zae(var4);
      var2.setResult(null);
   }
}
