package com.google.android.gms.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

final class zzr<TResult> {
   private final Object zza = new Object();
   private Queue<zzq<TResult>> zzb;
   private boolean zzc;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zza(zzq<TResult> var1) {
      Object var2 = this.zza;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.zzb == null) {
               ArrayDeque var3 = new ArrayDeque();
               this.zzb = var3;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            this.zzb.add(var1);
            // $VF: monitorexit
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zzb(Task<TResult> var1) {
      Object var2 = this.zza;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label556: {
         label559: {
            try {
               if (this.zzb != null && !this.zzc) {
                  break label559;
               }
            } catch (Throwable var93) {
               var10000 = var93;
               boolean var10001 = false;
               break label556;
            }

            try {
               // $VF: monitorexit
            } catch (Throwable var92) {
               var10000 = var92;
               boolean var98 = false;
               break label556;
            }

            try {
               return;
            } catch (Throwable var91) {
               var10000 = var91;
               boolean var99 = false;
               break label556;
            }
         }

         try {
            this.zzc = true;
            // $VF: monitorexit
         } catch (Throwable var90) {
            var10000 = var90;
            boolean var100 = false;
            break label556;
         }

         while (true) {
            var2 = this.zza;
            synchronized (var2){} // $VF: monitorenter 

            label530: {
               zzq var3;
               try {
                  var3 = this.zzb.poll();
               } catch (Throwable var89) {
                  var10000 = var89;
                  boolean var102 = false;
                  break label530;
               }

               if (var3 == null) {
                  label523:
                  try {
                     this.zzc = false;
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var87) {
                     var10000 = var87;
                     boolean var103 = false;
                     break label523;
                  }
               } else {
                  label526: {
                     try {
                        // $VF: monitorexit
                     } catch (Throwable var88) {
                        var10000 = var88;
                        boolean var104 = false;
                        break label526;
                     }

                     var3.zzd(var1);
                     continue;
                  }
               }
            }

            while (true) {
               Throwable var95 = var10000;

               try {
                  // $VF: monitorexit
                  throw var95;
               } catch (Throwable var86) {
                  var10000 = var86;
                  boolean var105 = false;
                  continue;
               }
            }
         }
      }

      while (true) {
         Throwable var94 = var10000;

         try {
            // $VF: monitorexit
            throw var94;
         } catch (Throwable var85) {
            var10000 = var85;
            boolean var101 = false;
            continue;
         }
      }
   }
}
