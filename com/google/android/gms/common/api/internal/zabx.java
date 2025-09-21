package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public final class zabx extends BroadcastReceiver {
   Context zaa;
   private final zabw zab;

   public zabx(zabw var1) {
      this.zab = var1;
   }

   public final void onReceive(Context var1, Intent var2) {
      Uri var3 = var2.getData();
      String var4;
      if (var3 != null) {
         var4 = var3.getSchemeSpecificPart();
      } else {
         var4 = null;
      }

      if ("com.google.android.gms".equals(var4)) {
         this.zab.zaa();
         this.zab();
      }
   }

   public final void zaa(Context var1) {
      this.zaa = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zab() {
      synchronized (this){} // $VF: monitorenter 

      label82: {
         Throwable var10000;
         label86: {
            Context var1;
            try {
               var1 = this.zaa;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label86;
            }

            if (var1 != null) {
               try {
                  var1.unregisterReceiver(this);
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var15 = false;
                  break label86;
               }
            }

            label74:
            try {
               this.zaa = null;
               break label82;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               break label74;
            }
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
   }
}
