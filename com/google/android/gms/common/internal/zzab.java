package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class zzab extends com.google.android.gms.internal.common.zzb implements IGmsCallbacks {
   public zzab() {
      super("com.google.android.gms.common.internal.IGmsCallbacks");
   }

   @Override
   protected final boolean zza(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               return false;
            }

            this.zzc(var2.readInt(), var2.readStrongBinder(), com.google.android.gms.internal.common.zzc.zza(var2, zzj.CREATOR));
         } else {
            this.zzb(var2.readInt(), com.google.android.gms.internal.common.zzc.zza(var2, Bundle.CREATOR));
         }
      } else {
         this.onPostInitComplete(var2.readInt(), var2.readStrongBinder(), com.google.android.gms.internal.common.zzc.zza(var2, Bundle.CREATOR));
      }

      var3.writeNoException();
      return true;
   }
}
