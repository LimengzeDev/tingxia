package com.google.android.gms.common.api.internal;

abstract class zabg {
   private final zabf zaa;

   protected zabg(zabf var1) {
      this.zaa = var1;
   }

   protected abstract void zaa();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zab(zabi var1) {
      zabi.zah(var1).lock();

      label60: {
         Throwable var10000;
         label64: {
            zabf var2;
            zabf var3;
            try {
               var3 = zabi.zag(var1);
               var2 = this.zaa;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label64;
            }

            if (var3 != var2) {
               var10 = zabi.zah(var1);
               break label60;
            }

            try {
               this.zaa();
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var12 = false;
               break label64;
            }

            var10 = zabi.zah(var1);
            break label60;
         }

         Throwable var11 = var10000;
         zabi.zah(var1).unlock();
         throw var11;
      }

      var10.unlock();
   }
}
