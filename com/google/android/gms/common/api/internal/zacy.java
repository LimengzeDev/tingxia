package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.Preconditions;

final class zacy implements Runnable {
   final Result zaa;
   final zada zab;

   zacy(zada var1, Result var2) {
      this.zab = var1;
      this.zaa = var2;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void run() {
      boolean var5 = false /* VF: Semaphore variable */;

      GoogleApiClient var9;
      label64: {
         label65: {
            try {
               var5 = true;
               BasePendingResult.zaa.set(true);
               PendingResult var2 = Preconditions.checkNotNull(zada.zaa(this.zab)).onSuccess(this.zaa);
               zada var10 = this.zab;
               zada.zab(var10).sendMessage(zada.zab(var10).obtainMessage(0, var2));
               var5 = false;
               break label65;
            } catch (RuntimeException var6) {
               zada var8 = this.zab;
               zada.zab(var8).sendMessage(zada.zab(var8).obtainMessage(1, var6));
               var5 = false;
            } finally {
               if (var5) {
                  BasePendingResult.zaa.set(false);
                  zada.zaf(this.zab, this.zaa);
                  var9 = (GoogleApiClient)zada.zae(this.zab).get();
                  if (var9 != null) {
                     var9.zap(this.zab);
                  }
               }
            }

            BasePendingResult.zaa.set(false);
            zada.zaf(this.zab, this.zaa);
            var9 = (GoogleApiClient)zada.zae(this.zab).get();
            if (var9 != null) {
               break label64;
            }

            return;
         }

         BasePendingResult.zaa.set(false);
         zada.zaf(this.zab, this.zaa);
         var9 = (GoogleApiClient)zada.zae(this.zab).get();
         if (var9 == null) {
            return;
         }
      }

      var9.zap(this.zab);
   }
}
