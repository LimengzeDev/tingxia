package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public abstract class zzy extends com.google.android.gms.internal.common.zzb implements zzz {
   public zzy() {
      super("com.google.android.gms.common.internal.ICertData");
   }

   public static zzz zzg(IBinder var0) {
      IInterface var1 = var0.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
      return (zzz)(var1 instanceof zzz ? (zzz)var1 : new zzx(var0));
   }

   @Override
   protected final boolean zza(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
      if (var1 != 1) {
         if (var1 != 2) {
            return false;
         }

         var1 = this.zzc();
         var3.writeNoException();
         var3.writeInt(var1);
      } else {
         IObjectWrapper var6 = this.zzd();
         var3.writeNoException();
         com.google.android.gms.internal.common.zzc.zze(var3, var6);
      }

      return true;
   }
}
