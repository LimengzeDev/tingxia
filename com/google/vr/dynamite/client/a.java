package com.google.vr.dynamite.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public final class a extends com.google.ar.core.dependencies.d implements ILoadedInstanceCreator {
   a(IBinder var1) {
      super(var1, "com.google.vr.dynamite.client.ILoadedInstanceCreator");
   }

   @Override
   public final INativeLibraryLoader newNativeLibraryLoader(IObjectWrapper var1, IObjectWrapper var2) throws RemoteException {
      Parcel var3 = this.a();
      com.google.ar.core.dependencies.f.c(var3, var1);
      com.google.ar.core.dependencies.f.c(var3, var2);
      Parcel var6 = this.b(1, var3);
      IBinder var7 = var6.readStrongBinder();
      Object var4;
      if (var7 == null) {
         var4 = null;
      } else {
         IInterface var5 = var7.queryLocalInterface("com.google.vr.dynamite.client.INativeLibraryLoader");
         if (var5 instanceof INativeLibraryLoader) {
            var4 = (INativeLibraryLoader)var5;
         } else {
            var4 = new b(var7);
         }
      }

      var6.recycle();
      return (INativeLibraryLoader)var4;
   }
}
