package com.google.android.gms.common.providers;

import java.util.concurrent.ScheduledExecutorService;

@Deprecated
public class PooledExecutorsProvider {
   private static PooledExecutorsProvider.PooledExecutorFactory zza;

   private PooledExecutorsProvider() {
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Deprecated
   public static PooledExecutorsProvider.PooledExecutorFactory getInstance() {
      Class<PooledExecutorsProvider> var0 = PooledExecutorsProvider.class;
      synchronized (var0){} // $VF: monitorenter 

      PooledExecutorsProvider.PooledExecutorFactory var4;
      try {
         if (zza == null) {
            zza var1 = new zza();
            zza = var1;
         }

         var4 = zza;
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   public interface PooledExecutorFactory {
      @Deprecated
      ScheduledExecutorService newSingleThreadScheduledExecutor();
   }
}
