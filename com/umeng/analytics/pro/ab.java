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

public class ab implements z {
   private static final String a = "Coolpad";
   private static final String b = "com.coolpad.deviceidsupport";
   private static final String c = "com.coolpad.deviceidsupport.DeviceIdService";
   private static a d;
   private String e = "";
   private CountDownLatch f;
   private Context g;
   private final ServiceConnection h = new ServiceConnection(this) {
      final ab a;

      {
         this.a = var1;
      }

      public void onServiceConnected(ComponentName var1, IBinder var2) {
         label15: {
            try {
               ab.d = a.a.a(var2);
               this.a.e = ab.d.b(this.a.g.getPackageName());
               StringBuilder var6 = new StringBuilder();
               var6.append("onServiceConnected: oaid = ");
               var6.append(this.a.e);
               Log.d("Coolpad", var6.toString());
               break label15;
            } catch (RemoteException var3) {
               var5 = var3;
            } catch (NullPointerException var4) {
               var5 = var4;
            }

            StringBuilder var7 = new StringBuilder();
            var7.append("onServiceConnected failed e=");
            var7.append(var5.getMessage());
            Log.e("Coolpad", var7.toString());
         }

         this.a.f.countDown();
      }

      public void onServiceDisconnected(ComponentName var1) {
         Log.d("Coolpad", "onServiceDisconnected");
         ab.d = null;
      }
   };

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b(Context var1) {
      try {
         Intent var2 = new Intent();
         ComponentName var3 = new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService");
         var2.setComponent(var3);
         if (!var1.bindService(var2, this.h, 1)) {
            Log.e("Coolpad", "bindService return false");
         }
      } catch (Throwable var5) {
         StringBuilder var6 = new StringBuilder();
         var6.append("bindService failed. e=");
         var6.append(var5.getMessage());
         Log.e("Coolpad", var6.toString());
         this.f.countDown();
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void c(Context var1) {
      try {
         Log.d("Coolpad", "call unbindService.");
         var1.unbindService(this.h);
      } catch (Throwable var4) {
         StringBuilder var5 = new StringBuilder();
         var5.append("unbindService failed. e=");
         var5.append(var4.getMessage());
         Log.e("Coolpad", var5.toString());
         return;
      }
   }

   @Override
   public String a(Context var1) {
      if (var1 == null) {
         return null;
      } else {
         this.g = var1.getApplicationContext();
         this.f = new CountDownLatch(1);

         try {
            this.b(var1);
            if (!this.f.await(500L, TimeUnit.MILLISECONDS)) {
               Log.e("Coolpad", "getOAID time-out");
            }

            return this.e;
         } catch (InterruptedException var6) {
            StringBuilder var3 = new StringBuilder();
            var3.append("getOAID interrupted. e=");
            var3.append(var6.getMessage());
            Log.e("Coolpad", var3.toString());
         } finally {
            this.c(var1);
         }

         return null;
      }
   }
}
