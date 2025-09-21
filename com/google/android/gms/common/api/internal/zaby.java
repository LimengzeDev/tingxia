package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

public final class zaby extends com.google.android.gms.internal.base.zaa implements IStatusCallback {
   zaby(IBinder var1) {
      super(var1, "com.google.android.gms.common.api.internal.IStatusCallback");
   }

   @Override
   public final void onResult(Status var1) throws RemoteException {
      throw null;
   }
}
