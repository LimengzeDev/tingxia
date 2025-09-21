package com.google.android.gms.internal.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public class zza implements IInterface {
   private final IBinder zza;
   private final String zzb;

   protected zza(IBinder var1, String var2) {
      this.zza = var1;
      this.zzb = var2;
   }

   public final IBinder asBinder() {
      return this.zza;
   }

   protected final Parcel zzB(int var1, Parcel var2) throws RemoteException {
      Parcel var4 = Parcel.obtain();

      try {
         this.zza.transact(var1, var2, var4, 0);
         var4.readException();
      } catch (RuntimeException var7) {
         var4.recycle();
         throw var7;
      } finally {
         var2.recycle();
      }

      return var4;
   }

   protected final void zzC(int var1, Parcel var2) throws RemoteException {
      Parcel var4 = Parcel.obtain();

      try {
         this.zza.transact(1, var2, var4, 0);
         var4.readException();
      } finally {
         var2.recycle();
         var4.recycle();
      }
   }

   protected final void zzD(int var1, Parcel var2) throws RemoteException {
      try {
         this.zza.transact(2, var2, null, 1);
      } finally {
         var2.recycle();
      }
   }

   protected final Parcel zza() {
      Parcel var1 = Parcel.obtain();
      var1.writeInterfaceToken(this.zzb);
      return var1;
   }
}
