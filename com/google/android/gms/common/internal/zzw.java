package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.RemoteException;

public final class zzw extends com.google.android.gms.internal.common.zza implements ICancelToken {
   zzw(IBinder var1) {
      super(var1, "com.google.android.gms.common.internal.ICancelToken");
   }

   @Override
   public final void cancel() throws RemoteException {
      this.zzD(2, this.zza());
   }
}
