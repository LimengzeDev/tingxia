package com.google.ar.core.dependencies;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class j extends e implements k {
   public j() {
      super("com.google.android.play.core.install.protocol.IInstallServiceCallback");
   }

   @Override
   protected final boolean a(int var1, Parcel var2) throws RemoteException {
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               return false;
            }

            Bundle var3 = (Bundle)f.a(var2, Bundle.CREATOR);
         } else {
            this.b((Bundle)f.a(var2, Bundle.CREATOR));
         }
      } else {
         this.c((Bundle)f.a(var2, Bundle.CREATOR));
      }

      return true;
   }
}
