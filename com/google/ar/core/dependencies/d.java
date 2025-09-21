package com.google.ar.core.dependencies;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public class d implements IInterface {
   private final IBinder a;
   private final String b;

   protected d(IBinder var1, String var2) {
      this.a = var1;
      this.b = var2;
   }

   protected final Parcel a() {
      Parcel var1 = Parcel.obtain();
      var1.writeInterfaceToken(this.b);
      return var1;
   }

   public final IBinder asBinder() {
      return this.a;
   }

   protected final Parcel b(int var1, Parcel var2) throws RemoteException {
      Parcel var4 = Parcel.obtain();

      try {
         this.a.transact(var1, var2, var4, 0);
         var4.readException();
      } catch (RuntimeException var7) {
         var4.recycle();
         throw var7;
      } finally {
         var2.recycle();
      }

      return var4;
   }

   protected final void c(int var1, Parcel var2) throws RemoteException {
      try {
         this.a.transact(var1, var2, null, 1);
      } finally {
         var2.recycle();
      }
   }
}
