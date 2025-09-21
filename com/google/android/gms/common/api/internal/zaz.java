package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

final class zaz implements zabz {
   final zaaa zaa;

   @Override
   public final void zaa(ConnectionResult var1) {
      zaaa.zaj(this.zaa).lock();

      try {
         zaaa.zal(this.zaa, var1);
         zaaa.zap(this.zaa);
      } finally {
         zaaa.zaj(this.zaa).unlock();
      }
   }

   @Override
   public final void zab(Bundle var1) {
      zaaa.zaj(this.zaa).lock();

      try {
         zaaa.zal(this.zaa, ConnectionResult.RESULT_SUCCESS);
         zaaa.zap(this.zaa);
      } finally {
         zaaa.zaj(this.zaa).unlock();
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void zac(int var1, boolean var2) {
      zaaa.zaj(this.zaa).lock();
      boolean var5 = false /* VF: Semaphore variable */;

      Lock var7;
      label38: {
         label37: {
            try {
               var5 = true;
               zaaa var3 = this.zaa;
               if (zaaa.zav(var3)) {
                  zaaa.zam(var3, false);
                  zaaa.zan(this.zaa, var1, var2);
                  var5 = false;
                  break label37;
               }

               zaaa.zam(var3, true);
               zaaa.zah(this.zaa).onConnectionSuspended(var1);
               var5 = false;
            } finally {
               if (var5) {
                  zaaa.zaj(this.zaa).unlock();
               }
            }

            var7 = zaaa.zaj(this.zaa);
            break label38;
         }

         var7 = zaaa.zaj(this.zaa);
      }

      var7.unlock();
   }
}
