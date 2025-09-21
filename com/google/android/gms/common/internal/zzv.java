package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzv extends com.google.android.gms.internal.common.zza implements IAccountAccessor {
   zzv(IBinder var1) {
      super(var1, "com.google.android.gms.common.internal.IAccountAccessor");
   }

   @Override
   public final Account zzb() throws RemoteException {
      Parcel var1 = this.zzB(2, this.zza());
      Account var2 = com.google.android.gms.internal.common.zzc.zza(var1, Account.CREATOR);
      var1.recycle();
      return var2;
   }
}
