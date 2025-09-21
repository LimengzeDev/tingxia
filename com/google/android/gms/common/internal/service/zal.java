package com.google.android.gms.common.internal.service;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public final class zal extends com.google.android.gms.internal.base.zaa implements IInterface {
   zal(IBinder var1) {
      super(var1, "com.google.android.gms.common.internal.service.ICommonService");
   }

   public final void zae(zak var1) throws RemoteException {
      Parcel var2 = this.zaa();
      com.google.android.gms.internal.base.zac.zad(var2, var1);
      this.zad(1, var2);
   }
}
