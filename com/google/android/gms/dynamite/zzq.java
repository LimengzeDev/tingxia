package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public final class zzq extends com.google.android.gms.internal.common.zza implements IInterface {
   zzq(IBinder var1) {
      super(var1, "com.google.android.gms.dynamite.IDynamiteLoader");
   }

   public final int zze() throws RemoteException {
      Parcel var2 = this.zzB(6, this.zza());
      int var1 = var2.readInt();
      var2.recycle();
      return var1;
   }

   public final int zzf(IObjectWrapper var1, String var2, boolean var3) throws RemoteException {
      Parcel var5 = this.zza();
      com.google.android.gms.internal.common.zzc.zze(var5, var1);
      var5.writeString(var2);
      com.google.android.gms.internal.common.zzc.zzb(var5, var3);
      Parcel var6 = this.zzB(3, var5);
      int var4 = var6.readInt();
      var6.recycle();
      return var4;
   }

   public final int zzg(IObjectWrapper var1, String var2, boolean var3) throws RemoteException {
      Parcel var5 = this.zza();
      com.google.android.gms.internal.common.zzc.zze(var5, var1);
      var5.writeString(var2);
      com.google.android.gms.internal.common.zzc.zzb(var5, var3);
      Parcel var6 = this.zzB(5, var5);
      int var4 = var6.readInt();
      var6.recycle();
      return var4;
   }

   public final IObjectWrapper zzh(IObjectWrapper var1, String var2, int var3) throws RemoteException {
      Parcel var4 = this.zza();
      com.google.android.gms.internal.common.zzc.zze(var4, var1);
      var4.writeString(var2);
      var4.writeInt(var3);
      Parcel var6 = this.zzB(2, var4);
      var1 = IObjectWrapper.Stub.asInterface(var6.readStrongBinder());
      var6.recycle();
      return var1;
   }

   public final IObjectWrapper zzi(IObjectWrapper var1, String var2, int var3, IObjectWrapper var4) throws RemoteException {
      Parcel var5 = this.zza();
      com.google.android.gms.internal.common.zzc.zze(var5, var1);
      var5.writeString(var2);
      var5.writeInt(var3);
      com.google.android.gms.internal.common.zzc.zze(var5, var4);
      Parcel var6 = this.zzB(8, var5);
      IObjectWrapper var7 = IObjectWrapper.Stub.asInterface(var6.readStrongBinder());
      var6.recycle();
      return var7;
   }

   public final IObjectWrapper zzj(IObjectWrapper var1, String var2, int var3) throws RemoteException {
      Parcel var4 = this.zza();
      com.google.android.gms.internal.common.zzc.zze(var4, var1);
      var4.writeString(var2);
      var4.writeInt(var3);
      Parcel var5 = this.zzB(4, var4);
      IObjectWrapper var6 = IObjectWrapper.Stub.asInterface(var5.readStrongBinder());
      var5.recycle();
      return var6;
   }

   public final IObjectWrapper zzk(IObjectWrapper var1, String var2, boolean var3, long var4) throws RemoteException {
      Parcel var6 = this.zza();
      com.google.android.gms.internal.common.zzc.zze(var6, var1);
      var6.writeString(var2);
      com.google.android.gms.internal.common.zzc.zzb(var6, var3);
      var6.writeLong(var4);
      Parcel var7 = this.zzB(7, var6);
      IObjectWrapper var8 = IObjectWrapper.Stub.asInterface(var7.readStrongBinder());
      var7.recycle();
      return var8;
   }
}
