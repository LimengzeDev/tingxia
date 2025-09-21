package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

final class zaba implements GoogleApiClient.OnConnectionFailedListener {
   final StatusPendingResult zaa;

   zaba(zabe var1, StatusPendingResult var2) {
      this.zaa = var2;
   }

   @Override
   public final void onConnectionFailed(ConnectionResult var1) {
      this.zaa.setResult(new Status(8));
   }
}
