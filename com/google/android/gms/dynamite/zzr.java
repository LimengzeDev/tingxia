package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public final class zzr extends com.google.android.gms.internal.common.zza implements IInterface {
   zzr(IBinder var1) {
      super(var1, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
   }

   public final IObjectWrapper zze(IObjectWrapper var1, String var2, int var3, IObjectWrapper var4) throws RemoteException {
      Parcel var5 = this.zza();
      com.google.android.gms.internal.common.zzc.zze(var5, var1);
      var5.writeString(var2);
      var5.writeInt(var3);
      com.google.android.gms.internal.common.zzc.zze(var5, var4);
      Parcel var7 = this.zzB(2, var5);
      var1 = IObjectWrapper.Stub.asInterface(var7.readStrongBinder());
      var7.recycle();
      return var1;
   }

   public final IObjectWrapper zzf(IObjectWrapper var1, String var2, int var3, IObjectWrapper var4) throws RemoteException {
      Parcel var5 = this.zza();
      com.google.android.gms.internal.common.zzc.zze(var5, var1);
      var5.writeString(var2);
      var5.writeInt(var3);
      com.google.android.gms.internal.common.zzc.zze(var5, var4);
      Parcel var7 = this.zzB(3, var5);
      var1 = IObjectWrapper.Stub.asInterface(var7.readStrongBinder());
      var7.recycle();
      return var1;
   }
}
