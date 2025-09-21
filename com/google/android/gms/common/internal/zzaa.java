package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzaa extends com.google.android.gms.internal.common.zza implements IGmsCallbacks {
   zzaa(IBinder var1) {
      super(var1, "com.google.android.gms.common.internal.IGmsCallbacks");
   }

   @Override
   public final void onPostInitComplete(int var1, IBinder var2, Bundle var3) throws RemoteException {
      Parcel var4 = this.zza();
      var4.writeInt(var1);
      var4.writeStrongBinder(var2);
      com.google.android.gms.internal.common.zzc.zzc(var4, var3);
      this.zzC(1, var4);
   }

   @Override
   public final void zzb(int var1, Bundle var2) throws RemoteException {
      throw null;
   }

   @Override
   public final void zzc(int var1, IBinder var2, zzj var3) throws RemoteException {
      throw null;
   }
}
