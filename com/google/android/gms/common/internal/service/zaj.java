package com.google.android.gms.common.internal.service;

import android.os.Parcel;
import android.os.RemoteException;

public abstract class zaj extends com.google.android.gms.internal.base.zab implements zak {
   public zaj() {
      super("com.google.android.gms.common.internal.service.ICommonCallbacks");
   }

   @Override
   protected final boolean zaa(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
      if (var1 == 1) {
         this.zab(var2.readInt());
         return true;
      } else {
         return false;
      }
   }
}
