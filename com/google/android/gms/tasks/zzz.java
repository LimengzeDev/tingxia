package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

final class zzz implements Runnable {
   final zzw zza;
   final Callable zzb;

   zzz(zzw var1, Callable var2) {
      this.zza = var1;
      this.zzb = var2;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void run() {
      Exception var1;
      try {
         try {
            this.zza.zzb(this.zzb.call());
            return;
         } catch (Exception var4) {
            var1 = var4;
         }
      } catch (Throwable var5) {
         this.zza.zza(new RuntimeException(var5));
         return;
      }

      this.zza.zza(var1);
   }
}
