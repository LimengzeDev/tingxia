package com.google.android.gms.common.internal.service;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.TelemetryData;

public final class zai extends com.google.android.gms.internal.base.zaa implements IInterface {
   zai(IBinder var1) {
      super(var1, "com.google.android.gms.common.internal.service.IClientTelemetryService");
   }

   public final void zae(TelemetryData var1) throws RemoteException {
      Parcel var2 = this.zaa();
      com.google.android.gms.internal.base.zac.zac(var2, var1);
      this.zad(1, var2);
   }
}
