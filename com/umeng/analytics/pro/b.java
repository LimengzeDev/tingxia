package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface b extends IInterface {
   String a() throws RemoteException;

   String a(String var1) throws RemoteException;

   String b(String var1) throws RemoteException;

   public abstract static class a extends Binder implements b {
      static final int a = 1;
      static final int b = 2;
      static final int c = 3;
      private static final String d = "com.samsung.android.deviceidservice.IDeviceIdService";

      public a() {
         this.attachInterface(this, "com.samsung.android.deviceidservice.IDeviceIdService");
      }

      public static b a(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            return (b)(var1 != null && var1 instanceof b ? (b)var1 : new b.a.a(var0));
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 1598968902) {
                     return super.onTransact(var1, var2, var3, var4);
                  } else {
                     var3.writeString("com.samsung.android.deviceidservice.IDeviceIdService");
                     return true;
                  }
               } else {
                  var2.enforceInterface("com.samsung.android.deviceidservice.IDeviceIdService");
                  String var7 = this.b(var2.readString());
                  var3.writeNoException();
                  var3.writeString(var7);
                  return true;
               }
            } else {
               var2.enforceInterface("com.samsung.android.deviceidservice.IDeviceIdService");
               String var6 = this.a(var2.readString());
               var3.writeNoException();
               var3.writeString(var6);
               return true;
            }
         } else {
            var2.enforceInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            String var5 = this.a();
            var3.writeNoException();
            var3.writeString(var5);
            return true;
         }
      }

      private static class a implements b {
         private IBinder a;

         a(IBinder var1) {
            this.a = var1;
         }

         @Override
         public String a() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            String var3;
            try {
               var2.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
               this.a.transact(1, var2, var1, 0);
               var1.readException();
               var3 = var1.readString();
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         @Override
         public String a(String var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
               var3.writeString(var1);
               this.a.transact(2, var3, var2, 0);
               var2.readException();
               var1 = var2.readString();
            } finally {
               var2.recycle();
               var3.recycle();
            }

            return var1;
         }

         public IBinder asBinder() {
            return this.a;
         }

         public String b() {
            return "com.samsung.android.deviceidservice.IDeviceIdService";
         }

         @Override
         public String b(String var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
               var2.writeString(var1);
               this.a.transact(3, var2, var3, 0);
               var3.readException();
               var1 = var3.readString();
            } finally {
               var3.recycle();
               var2.recycle();
            }

            return var1;
         }
      }
   }
}
