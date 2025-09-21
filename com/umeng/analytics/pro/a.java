package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface a extends IInterface {
   String a(String var1) throws RemoteException;

   boolean a() throws RemoteException;

   String b() throws RemoteException;

   String b(String var1) throws RemoteException;

   String c(String var1) throws RemoteException;

   String d(String var1) throws RemoteException;

   String e(String var1) throws RemoteException;

   public abstract static class a extends Binder implements com.umeng.analytics.pro.a {
      static final int a = 1;
      static final int b = 2;
      static final int c = 3;
      static final int d = 4;
      static final int e = 5;
      static final int f = 6;
      static final int g = 7;
      private static final String h = "com.coolpad.deviceidsupport.IDeviceIdManager";

      public a() {
         this.attachInterface(this, "com.coolpad.deviceidsupport.IDeviceIdManager");
      }

      public static com.umeng.analytics.pro.a a(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
            return (com.umeng.analytics.pro.a)(var1 != null && var1 instanceof com.umeng.analytics.pro.a
               ? (com.umeng.analytics.pro.a)var1
               : new com.umeng.analytics.pro.a.a.a(var0));
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 != 1598968902) {
            switch (var1) {
               case 1:
                  var2.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                  String var11 = this.a(var2.readString());
                  var3.writeNoException();
                  var3.writeString(var11);
                  return true;
               case 2:
                  var2.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                  String var10 = this.b(var2.readString());
                  var3.writeNoException();
                  var3.writeString(var10);
                  return true;
               case 3:
                  var2.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                  String var9 = this.c(var2.readString());
                  var3.writeNoException();
                  var3.writeString(var9);
                  return true;
               case 4:
                  var2.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                  String var8 = this.d(var2.readString());
                  var3.writeNoException();
                  var3.writeString(var8);
                  return true;
               case 5:
                  var2.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                  String var7 = this.e(var2.readString());
                  var3.writeNoException();
                  var3.writeString(var7);
                  return true;
               case 6:
                  var2.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                  byte var5 = this.a();
                  var3.writeNoException();
                  var3.writeInt(var5);
                  return true;
               case 7:
                  var2.enforceInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                  String var6 = this.b();
                  var3.writeNoException();
                  var3.writeString(var6);
                  return true;
               default:
                  return super.onTransact(var1, var2, var3, var4);
            }
         } else {
            var3.writeString("com.coolpad.deviceidsupport.IDeviceIdManager");
            return true;
         }
      }

      private static class a implements com.umeng.analytics.pro.a {
         private IBinder a;

         a(IBinder var1) {
            this.a = var1;
         }

         @Override
         public String a(String var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
               var3.writeString(var1);
               this.a.transact(1, var3, var2, 0);
               var2.readException();
               var1 = var2.readString();
            } finally {
               var2.recycle();
               var3.recycle();
            }

            return var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean a() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            int var1;
            boolean var2;
            label60: {
               Throwable var10000;
               label64: {
                  IBinder var5;
                  try {
                     var3.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                     var5 = this.a;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     boolean var10001 = false;
                     break label64;
                  }

                  var2 = false;

                  label55:
                  try {
                     var5.transact(6, var3, var4, 0);
                     var4.readException();
                     var1 = var4.readInt();
                     break label60;
                  } catch (Throwable var10) {
                     var10000 = var10;
                     boolean var13 = false;
                     break label55;
                  }
               }

               Throwable var12 = var10000;
               var4.recycle();
               var3.recycle();
               throw var12;
            }

            if (var1 != 0) {
               var2 = true;
            }

            var4.recycle();
            var3.recycle();
            return var2;
         }

         public IBinder asBinder() {
            return this.a;
         }

         @Override
         public String b() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            String var3;
            try {
               var2.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
               this.a.transact(7, var2, var1, 0);
               var1.readException();
               var3 = var1.readString();
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         @Override
         public String b(String var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
               var2.writeString(var1);
               this.a.transact(2, var2, var3, 0);
               var3.readException();
               var1 = var3.readString();
            } finally {
               var3.recycle();
               var2.recycle();
            }

            return var1;
         }

         public String c() {
            return "com.coolpad.deviceidsupport.IDeviceIdManager";
         }

         @Override
         public String c(String var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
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

         @Override
         public String d(String var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
               var3.writeString(var1);
               this.a.transact(4, var3, var2, 0);
               var2.readException();
               var1 = var2.readString();
            } finally {
               var2.recycle();
               var3.recycle();
            }

            return var1;
         }

         @Override
         public String e(String var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
               var3.writeString(var1);
               this.a.transact(5, var3, var2, 0);
               var2.readException();
               var1 = var2.readString();
            } finally {
               var2.recycle();
               var3.recycle();
            }

            return var1;
         }
      }
   }
}
