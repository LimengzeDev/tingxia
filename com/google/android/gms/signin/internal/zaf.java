package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.IAccountAccessor;

public final class zaf extends com.google.android.gms.internal.base.zaa implements IInterface {
   zaf(IBinder var1) {
      super(var1, "com.google.android.gms.signin.internal.ISignInService");
   }

   public final void zae(int var1) throws RemoteException {
      Parcel var2 = this.zaa();
      var2.writeInt(var1);
      this.zac(7, var2);
   }

   public final void zaf(IAccountAccessor var1, int var2, boolean var3) throws RemoteException {
      Parcel var4 = this.zaa();
      com.google.android.gms.internal.base.zac.zad(var4, var1);
      var4.writeInt(var2);
      com.google.android.gms.internal.base.zac.zab(var4, var3);
      this.zac(9, var4);
   }

   public final void zag(zai var1, zae var2) throws RemoteException {
      Parcel var3 = this.zaa();
      com.google.android.gms.internal.base.zac.zac(var3, var1);
      com.google.android.gms.internal.base.zac.zad(var3, var2);
      this.zac(12, var3);
   }
}
