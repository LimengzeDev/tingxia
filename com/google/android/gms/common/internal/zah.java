package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;

final class zah implements BaseGmsClient.BaseConnectionCallbacks {
   final ConnectionCallbacks zaa;

   zah(ConnectionCallbacks var1) {
      this.zaa = var1;
   }

   @Override
   public final void onConnected(Bundle var1) {
      this.zaa.onConnected(var1);
   }

   @Override
   public final void onConnectionSuspended(int var1) {
      this.zaa.onConnectionSuspended(var1);
   }
}
