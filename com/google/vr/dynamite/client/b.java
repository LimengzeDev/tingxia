package com.google.vr.dynamite.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class b extends com.google.ar.core.dependencies.d implements INativeLibraryLoader {
   b(IBinder var1) {
      super(var1, "com.google.vr.dynamite.client.INativeLibraryLoader");
   }

   @Override
   public final int checkVersion(String var1) throws RemoteException {
      Parcel var3 = this.a();
      var3.writeString(var1);
      Parcel var4 = this.b(2, var3);
      int var2 = var4.readInt();
      var4.recycle();
      return var2;
   }

   @Override
   public final long initializeAndLoadNativeLibrary(String var1) throws RemoteException {
      Parcel var4 = this.a();
      var4.writeString(var1);
      Parcel var5 = this.b(1, var4);
      long var2 = var5.readLong();
      var5.recycle();
      return var2;
   }
}
