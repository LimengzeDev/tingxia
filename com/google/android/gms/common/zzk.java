package com.google.android.gms.common;

import java.lang.ref.WeakReference;

abstract class zzk extends zzi {
   private static final WeakReference<byte[]> zza = new WeakReference<>(null);
   private WeakReference<byte[]> zzb = zza;

   zzk(byte[] var1) {
      super(var1);
   }

   protected abstract byte[] zzb();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   final byte[] zzf() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         byte[] var2;
         try {
            var2 = this.zzb.get();
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label128;
         }

         byte[] var1 = var2;
         if (var2 == null) {
            try {
               var1 = this.zzb();
               WeakReference var24 = new WeakReference<>(var1);
               this.zzb = var24;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var25 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var26 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var27 = false;
            continue;
         }
      }
   }
}
