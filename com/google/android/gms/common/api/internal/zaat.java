package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;

final class zaat implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
   final zaaw zaa;

   @Override
   public final void onConnected(Bundle var1) {
      ClientSettings var2 = Preconditions.checkNotNull(zaaw.zal(this.zaa));
      Preconditions.checkNotNull(zaaw.zan(this.zaa)).zad(new zaar(this.zaa));
   }

   @Override
   public final void onConnectionFailed(ConnectionResult var1) {
      zaaw.zap(this.zaa).lock();

      try {
         if (zaaw.zay(this.zaa, var1)) {
            zaaw.zaq(this.zaa);
            zaaw.zau(this.zaa);
         } else {
            zaaw.zas(this.zaa, var1);
         }
      } finally {
         zaaw.zap(this.zaa).unlock();
      }
   }

   @Override
   public final void onConnectionSuspended(int var1) {
   }
}
