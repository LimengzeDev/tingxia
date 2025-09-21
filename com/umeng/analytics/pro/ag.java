package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class ag implements z {
   private static final String a = "DeviceIdService";
   private static final String b = "com.samsung.android.deviceidservice";
   private static final String c = "com.samsung.android.deviceidservice.DeviceIdService";
   private String d = "";
   private CountDownLatch e;
   private final ServiceConnection f = new ServiceConnection(this) {
      final ag a;

      {
         this.a = var1;
      }

      public void onServiceConnected(ComponentName var1, IBinder var2) {
         label15: {
            try {
               b var6 = b.a.a(var2);
               this.a.d = var6.a();
               Log.d("DeviceIdService", "onServiceConnected");
               break label15;
            } catch (RemoteException var3) {
               var5 = var3;
            } catch (NullPointerException var4) {
               var5 = var4;
            }

            StringBuilder var7 = new StringBuilder();
            var7.append("onServiceConnected failed e=");
            var7.append(var5.getMessage());
            Log.e("DeviceIdService", var7.toString());
         }

         this.a.e.countDown();
      }

      public void onServiceDisconnected(ComponentName var1) {
         Log.d("DeviceIdService", "onServiceDisconnected");
      }
   };

   private void b(Context var1) {
      try {
         Intent var7 = new Intent();
         var7.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
         if (!var1.bindService(var7, this.f, 1)) {
            UnsupportedOperationException var6 = new UnsupportedOperationException("not supported service");
            throw var6;
         }

         return;
      } catch (Exception var3) {
         var5 = var3;
      } catch (Error var4) {
         var5 = var4;
      }

      StringBuilder var2 = new StringBuilder();
      var2.append("bindService failed. e=");
      var2.append(var5.getMessage());
      Log.e("DeviceIdService", var2.toString());
      this.e.countDown();
   }

   private void c(Context var1) {
      try {
         var1.unbindService(this.f);
         return;
      } catch (Exception var3) {
         var5 = var3;
      } catch (Error var4) {
         var5 = var4;
      }

      StringBuilder var2 = new StringBuilder();
      var2.append("unbindService failed. e=");
      var2.append(var5.getMessage());
      Log.e("DeviceIdService", var2.toString());
   }

   @Override
   public String a(Context var1) {
      this.e = new CountDownLatch(1);

      try {
         this.b(var1);
         if (!this.e.await(500L, TimeUnit.MILLISECONDS)) {
            Log.e("DeviceIdService", "getOAID time-out");
         }

         return this.d;
      } catch (InterruptedException var6) {
         StringBuilder var3 = new StringBuilder();
         var3.append("getOAID interrupted. e=");
         var3.append(var6.getMessage());
         Log.e("DeviceIdService", var3.toString());
      } finally {
         this.c(var1);
      }

      return null;
   }
}
