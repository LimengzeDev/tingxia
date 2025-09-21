package com.google.android.gms.common.internal;

public final class RootTelemetryConfigManager {
   private static RootTelemetryConfigManager zza;
   private static final RootTelemetryConfiguration zzb = new RootTelemetryConfiguration(0, false, false, 0, 0);
   private RootTelemetryConfiguration zzc;

   private RootTelemetryConfigManager() {
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static RootTelemetryConfigManager getInstance() {
      Class<RootTelemetryConfigManager> var0 = RootTelemetryConfigManager.class;
      synchronized (var0){} // $VF: monitorenter 

      RootTelemetryConfigManager var4;
      try {
         if (zza == null) {
            var4 = new RootTelemetryConfigManager();
            zza = var4;
         }

         var4 = zza;
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   public RootTelemetryConfiguration getConfig() {
      return this.zzc;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zza(RootTelemetryConfiguration var1) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label124:
      if (var1 == null) {
         try {
            this.zzc = zzb;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label124;
         }

         // $VF: monitorexit
         return;
      } else {
         label126: {
            RootTelemetryConfiguration var4;
            try {
               var4 = this.zzc;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var26 = false;
               break label126;
            }

            if (var4 != null) {
               int var2;
               int var3;
               try {
                  var2 = var4.getVersion();
                  var3 = var1.getVersion();
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var27 = false;
                  break label126;
               }

               if (var2 >= var3) {
                  // $VF: monitorexit
                  return;
               }
            }

            try {
               this.zzc = var1;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var28 = false;
               break label126;
            }

            // $VF: monitorexit
            return;
         }
      }

      Throwable var25 = var10000;
      // $VF: monitorexit
      throw var25;
   }
}
