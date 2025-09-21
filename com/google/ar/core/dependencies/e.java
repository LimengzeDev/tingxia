package com.google.ar.core.dependencies;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public class e extends Binder implements IInterface {
   protected e(String var1) {
      this.attachInterface(this, var1);
   }

   protected boolean a(int var1, Parcel var2) throws RemoteException {
      return false;
   }

   public final IBinder asBinder() {
      return this;
   }

   public final boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
      if (var1 > 16777215) {
         if (super.onTransact(var1, var2, var3, var4)) {
            return true;
         }
      } else {
         var2.enforceInterface(this.getInterfaceDescriptor());
      }

      return this.a(var1, var2);
   }
}
