package com.google.android.gms.common.wrappers;

import android.content.Context;

public class Wrappers {
   private static Wrappers zza = new Wrappers();
   private PackageManagerWrapper zzb = null;

   public static PackageManagerWrapper packageManager(Context var0) {
      return zza.zza(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final PackageManagerWrapper zza(Context var1) {
      synchronized (this){} // $VF: monitorenter 

      label139: {
         Throwable var10000;
         label138: {
            label143: {
               try {
                  if (this.zzb != null) {
                     break label143;
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var10001 = false;
                  break label138;
               }

               Context var2 = var1;

               try {
                  if (var1.getApplicationContext() != null) {
                     var2 = var1.getApplicationContext();
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var26 = false;
                  break label138;
               }

               try {
                  PackageManagerWrapper var23 = new PackageManagerWrapper(var2);
                  this.zzb = var23;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var27 = false;
                  break label138;
               }
            }

            label124:
            try {
               var25 = this.zzb;
               break label139;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var28 = false;
               break label124;
            }
         }

         Throwable var24 = var10000;
         // $VF: monitorexit
         throw var24;
      }

      // $VF: monitorexit
      return var25;
   }
}
