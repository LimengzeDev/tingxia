package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

public interface IGmsCallbacks extends IInterface {
   void onPostInitComplete(int var1, IBinder var2, Bundle var3) throws RemoteException;

   void zzb(int var1, Bundle var2) throws RemoteException;

   void zzc(int var1, IBinder var2, zzj var3) throws RemoteException;
}
