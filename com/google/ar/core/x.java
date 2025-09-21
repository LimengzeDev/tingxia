package com.google.ar.core;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;

final class x implements Runnable {
   final Context a;
   final h b;
   final u c;

   x(u var1, Context var2, h var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   @Override
   public final void run() {
      try {
         com.google.ar.core.dependencies.i var2 = u.f(this.c);
         String var1 = this.a.getApplicationInfo().packageName;
         Bundle var4 = u.k();
         w var3 = new w(this);
         var2.d(var1, var4, var3);
      } catch (RemoteException var5) {
         Log.e("ARCore-InstallService", "requestInfo threw", var5);
         this.b.a(ArCoreApk.Availability.UNKNOWN_ERROR);
      }
   }
}
