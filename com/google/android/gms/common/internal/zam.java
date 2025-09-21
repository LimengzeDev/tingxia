package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public final class zam extends com.google.android.gms.internal.base.zaa implements IInterface {
   zam(IBinder var1) {
      super(var1, "com.google.android.gms.common.internal.ISignInButtonCreator");
   }

   public final IObjectWrapper zae(IObjectWrapper var1, zax var2) throws RemoteException {
      Parcel var3 = this.zaa();
      com.google.android.gms.internal.base.zac.zad(var3, var1);
      com.google.android.gms.internal.base.zac.zac(var3, var2);
      Parcel var5 = this.zab(2, var3);
      var1 = IObjectWrapper.Stub.asInterface(var5.readStrongBinder());
      var5.recycle();
      return var1;
   }
}
