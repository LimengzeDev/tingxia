package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface ICancelToken extends IInterface {
   void cancel() throws RemoteException;

   public abstract static class Stub extends com.google.android.gms.internal.common.zzb implements ICancelToken {
      public Stub() {
         super("com.google.android.gms.common.internal.ICancelToken");
      }

      public static ICancelToken asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
            return (ICancelToken)(var1 instanceof ICancelToken ? (ICancelToken)var1 : new zzw(var0));
         }
      }

      @Override
      protected final boolean zza(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 == 2) {
            this.cancel();
            return true;
         } else {
            return false;
         }
      }
   }
}
