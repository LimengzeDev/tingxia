package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

class ad implements z {
   private static final String a = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";
   private static final int b = 1;
   private static final int c = 2;

   @Override
   public String a(Context var1) {
      ad.a var2 = new ad.a();
      Intent var3 = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
      var3.setPackage("com.huawei.hwid");
      if (var1.bindService(var3, var2, 1)) {
         try {
            ad.b var8 = new ad.b(var2.a());
            var9 = var8.a();
         } catch (Exception var6) {
            return null;
         } finally {
            var1.unbindService(var2);
         }

         return var9;
      } else {
         return null;
      }
   }

   private static final class a implements ServiceConnection {
      boolean a = false;
      private final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>();

      private a() {
      }

      public IBinder a() throws InterruptedException {
         if (!this.a) {
            this.a = true;
            return this.b.poll(5L, TimeUnit.SECONDS);
         } else {
            throw new IllegalStateException();
         }
      }

      public void onServiceConnected(ComponentName var1, IBinder var2) {
         try {
            this.b.put(var2);
         } catch (InterruptedException var3) {
         }
      }

      public void onServiceDisconnected(ComponentName var1) {
      }
   }

   private static final class b implements IInterface {
      private IBinder a;

      public b(IBinder var1) {
         this.a = var1;
      }

      public String a() throws RemoteException {
         Parcel var1 = Parcel.obtain();
         Parcel var2 = Parcel.obtain();

         String var3;
         try {
            var1.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            this.a.transact(1, var1, var2, 0);
            var2.readException();
            var3 = var2.readString();
         } finally {
            var2.recycle();
            var1.recycle();
         }

         return var3;
      }

      public IBinder asBinder() {
         return this.a;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public boolean b() throws RemoteException {
         Parcel var3 = Parcel.obtain();
         Parcel var4 = Parcel.obtain();

         int var1;
         boolean var2;
         label60: {
            Throwable var10000;
            label64: {
               IBinder var5;
               try {
                  var3.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                  var5 = this.a;
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var10001 = false;
                  break label64;
               }

               var2 = false;

               label55:
               try {
                  var5.transact(2, var3, var4, 0);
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
   }
}
