package com.google.android.gms.tasks;

import java.util.concurrent.TimeoutException;

// $VF: synthetic class
public final class zzy implements Runnable {
   public final TaskCompletionSource zza;

   @Override
   public final void run() {
      this.zza.trySetException(new TimeoutException());
   }
}
