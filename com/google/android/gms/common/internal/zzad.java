package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public final class zzad extends com.google.android.gms.internal.common.zza implements zzaf {
   zzad(IBinder var1) {
      super(var1, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
   }

   @Override
   public final com.google.android.gms.common.zzq zze(com.google.android.gms.common.zzn var1) throws RemoteException {
      Parcel var2 = this.zza();
      com.google.android.gms.internal.common.zzc.zzc(var2, var1);
      var2 = this.zzB(6, var2);
      com.google.android.gms.common.zzq var3 = com.google.android.gms.internal.common.zzc.zza(var2, com.google.android.gms.common.zzq.CREATOR);
      var2.recycle();
      return var3;
   }

   @Override
   public final boolean zzf(com.google.android.gms.common.zzs var1, IObjectWrapper var2) throws RemoteException {
      Parcel var4 = this.zza();
      com.google.android.gms.internal.common.zzc.zzc(var4, var1);
      com.google.android.gms.internal.common.zzc.zze(var4, var2);
      Parcel var5 = this.zzB(5, var4);
      boolean var3 = com.google.android.gms.internal.common.zzc.zzf(var5);
      var5.recycle();
      return var3;
   }

   @Override
   public final boolean zzg() throws RemoteException {
      Parcel var2 = this.zzB(7, this.zza());
      boolean var1 = com.google.android.gms.internal.common.zzc.zzf(var2);
      var2.recycle();
      return var1;
   }
}
