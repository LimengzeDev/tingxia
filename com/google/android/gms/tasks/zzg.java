package com.google.android.gms.tasks;

final class zzg implements Runnable {
   final zzh zza;

   zzg(zzh var1) {
      this.zza = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void run() {
      Object var1 = zzh.zzb(this.zza);
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            zzh var2 = this.zza;
            if (zzh.zza(var2) != null) {
               zzh.zza(var2).onCanceled();
            }

            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }
}
