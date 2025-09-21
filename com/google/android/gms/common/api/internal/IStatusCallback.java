package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

public interface IStatusCallback extends IInterface {
   void onResult(Status var1) throws RemoteException;

   public abstract static class Stub extends com.google.android.gms.internal.base.zab implements IStatusCallback {
      public Stub() {
         super("com.google.android.gms.common.api.internal.IStatusCallback");
      }

      public static IStatusCallback asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.google.android.gms.common.api.internal.IStatusCallback");
            return (IStatusCallback)(var1 instanceof IStatusCallback ? (IStatusCallback)var1 : new zaby(var0));
         }
      }

      @Override
      protected final boolean zaa(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 == 1) {
            this.onResult(com.google.android.gms.internal.base.zac.zaa(var2, Status.CREATOR));
            return true;
         } else {
            return false;
         }
      }
   }
}
