package com.google.ar.core;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

final class ac implements Runnable {
   final Activity a;
   final s b;
   final u c;

   ac(u var1, Activity var2, s var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   @Override
   public final void run() {
      try {
         AtomicBoolean var1 = new AtomicBoolean(false);
         com.google.ar.core.dependencies.i var4 = u.f(this.c);
         String var5 = this.a.getApplicationInfo().packageName;
         List var2 = Collections.singletonList(u.k());
         Bundle var6 = new Bundle();
         aa var3 = new aa(this, var1);
         var4.e(var5, var2, var6, var3);
         Handler var8 = new Handler();
         ab var9 = new ab(this, var1);
         var8.postDelayed(var9, 3000L);
      } catch (RemoteException var7) {
         Log.w("ARCore-InstallService", "requestInstall threw, launching fullscreen.", var7);
         u.i(this.c, this.a, this.b);
      }
   }
}
