package com.google.ar.core;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

final class ab implements Runnable {
   final AtomicBoolean a;
   final ac b;

   ab(ac var1, AtomicBoolean var2) {
      this.b = var1;
      this.a = var2;
   }

   @Override
   public final void run() {
      if (!this.a.getAndSet(true)) {
         Log.w("ARCore-InstallService", "requestInstall timed out, launching fullscreen.");
         ac var1 = this.b;
         u.i(var1.c, var1.a, var1.b);
      }
   }
}
