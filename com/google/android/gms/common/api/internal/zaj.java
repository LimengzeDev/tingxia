package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

final class zaj implements GoogleApiClient.OnConnectionFailedListener {
   public final int zaa;
   public final GoogleApiClient zab;
   public final GoogleApiClient.OnConnectionFailedListener zac;
   final zak zad;

   public zaj(zak var1, int var2, GoogleApiClient var3, GoogleApiClient.OnConnectionFailedListener var4) {
      this.zad = var1;
      this.zaa = var2;
      this.zab = var3;
      this.zac = var4;
   }

   @Override
   public final void onConnectionFailed(ConnectionResult var1) {
      String var2 = String.valueOf(var1);
      String.valueOf(var2).length();
      Log.d("AutoManageHelper", "beginFailureResolution for ".concat(String.valueOf(var2)));
      this.zad.zah(var1, this.zaa);
   }
}
