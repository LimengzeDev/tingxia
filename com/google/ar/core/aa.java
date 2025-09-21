package com.google.ar.core;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.google.ar.core.exceptions.FatalException;
import java.util.concurrent.atomic.AtomicBoolean;

final class aa extends com.google.ar.core.dependencies.j {
   final AtomicBoolean a;
   final ac b;

   aa(ac var1, AtomicBoolean var2) {
      this.b = var1;
      this.a = var2;
   }

   @Override
   public final void b(Bundle var1) throws RemoteException {
   }

   @Override
   public final void c(Bundle var1) throws RemoteException {
      if (!this.a.getAndSet(true)) {
         int var3 = var1.getInt("error.code", -100);
         int var2 = var1.getInt("install.status", 0);
         if (var2 == 4) {
            this.b.b.a(t.c);
         } else if (var3 != 0) {
            StringBuilder var6 = new StringBuilder(51);
            var6.append("requestInstall = ");
            var6.append(var3);
            var6.append(", launching fullscreen.");
            Log.w("ARCore-InstallService", var6.toString());
            ac var7 = this.b;
            u.i(var7.c, var7.a, var7.b);
         } else if (var1.containsKey("resolution.intent")) {
            ac var8 = this.b;
            u.j(var8.c, var8.a, var1, var8.b);
         } else if (var2 != 10) {
            switch (var2) {
               case 1:
               case 2:
               case 3:
                  this.b.b.a(t.a);
                  return;
               case 4:
                  this.b.b.a(t.c);
                  return;
               case 5:
                  this.b.b.b(new FatalException("Unexpected FAILED install status without error."));
                  return;
               case 6:
                  this.b.b.a(t.b);
                  return;
               default:
                  s var5 = this.b.b;
                  StringBuilder var4 = new StringBuilder(38);
                  var4.append("Unexpected install status: ");
                  var4.append(var2);
                  var5.b(new FatalException(var4.toString()));
            }
         } else {
            this.b.b.b(new FatalException("Unexpected REQUIRES_UI_INTENT install status without an intent."));
         }
      }
   }
}
