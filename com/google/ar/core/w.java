package com.google.ar.core;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;

final class w extends com.google.ar.core.dependencies.j {
   final x a;

   w(x var1) {
      this.a = var1;
   }

   @Override
   public final void b(Bundle var1) throws RemoteException {
      int var2 = var1.getInt("error.code", -100);
      if (var2 != -5) {
         if (var2 != -3) {
            if (var2 != 0) {
               StringBuilder var3 = new StringBuilder(33);
               var3.append("requestInfo returned: ");
               var3.append(var2);
               Log.e("ARCore-InstallService", var3.toString());
               this.a.b.a(ArCoreApk.Availability.UNKNOWN_ERROR);
            } else {
               this.a.b.a(ArCoreApk.Availability.SUPPORTED_NOT_INSTALLED);
            }
         } else {
            Log.e("ARCore-InstallService", "The Google Play application must be updated.");
            this.a.b.a(ArCoreApk.Availability.UNKNOWN_ERROR);
         }
      } else {
         Log.e("ARCore-InstallService", "The device is not supported.");
         this.a.b.a(ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE);
      }
   }

   @Override
   public final void c(Bundle var1) throws RemoteException {
   }
}
