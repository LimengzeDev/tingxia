package com.google.android.gms.common;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.internal.base.zaq;

final class zac extends zaq {
   final GoogleApiAvailability zaa;
   private final Context zab;

   public zac(GoogleApiAvailability var1, Context var2) {
      this.zaa = var1;
      Looper var3;
      if (Looper.myLooper() == null) {
         var3 = Looper.getMainLooper();
      } else {
         var3 = Looper.myLooper();
      }

      super(var3);
      this.zab = var2.getApplicationContext();
   }

   public final void handleMessage(Message var1) {
      if (var1.what != 1) {
         int var4 = var1.what;
         StringBuilder var3 = new StringBuilder(50);
         var3.append("Don't know how to handle this message: ");
         var3.append(var4);
         Log.w("GoogleApiAvailability", var3.toString());
      } else {
         int var2 = this.zaa.isGooglePlayServicesAvailable(this.zab);
         if (this.zaa.isUserResolvableError(var2)) {
            this.zaa.showErrorNotification(this.zab, var2);
         }
      }
   }
}
