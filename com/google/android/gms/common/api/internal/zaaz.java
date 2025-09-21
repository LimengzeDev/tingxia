package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicReference;

final class zaaz implements GoogleApiClient.ConnectionCallbacks {
   final AtomicReference zaa;
   final StatusPendingResult zab;
   final zabe zac;

   zaaz(zabe var1, AtomicReference var2, StatusPendingResult var3) {
      this.zac = var1;
      this.zaa = var2;
      this.zab = var3;
   }

   @Override
   public final void onConnected(Bundle var1) {
      zabe.zah(this.zac, Preconditions.checkNotNull((GoogleApiClient)this.zaa.get()), this.zab, true);
   }

   @Override
   public final void onConnectionSuspended(int var1) {
   }
}
