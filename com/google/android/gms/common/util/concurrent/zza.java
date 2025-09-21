package com.google.android.gms.common.util.concurrent;

import android.os.Process;

final class zza implements Runnable {
   private final Runnable zza;

   public zza(Runnable var1, int var2) {
      this.zza = var1;
   }

   @Override
   public final void run() {
      Process.setThreadPriority(0);
      this.zza.run();
   }
}
