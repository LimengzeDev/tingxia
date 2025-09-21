package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;

final class zabb implements ResultCallback<Status> {
   final StatusPendingResult zaa;
   final boolean zab;
   final GoogleApiClient zac;
   final zabe zad;

   zabb(zabe var1, StatusPendingResult var2, boolean var3, GoogleApiClient var4) {
      this.zad = var1;
      this.zaa = var2;
      this.zab = var3;
      this.zac = var4;
   }
}
