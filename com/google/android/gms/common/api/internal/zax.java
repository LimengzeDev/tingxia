package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

final class zax implements zabz {
   final zaaa zaa;

   @Override
   public final void zaa(ConnectionResult var1) {
      zaaa.zaj(this.zaa).lock();

      try {
         zaaa.zak(this.zaa, var1);
         zaaa.zap(this.zaa);
      } finally {
         zaaa.zaj(this.zaa).unlock();
      }
   }

   @Override
   public final void zab(Bundle var1) {
      zaaa.zaj(this.zaa).lock();

      try {
         zaaa.zao(this.zaa, var1);
         zaaa.zak(this.zaa, ConnectionResult.RESULT_SUCCESS);
         zaaa.zap(this.zaa);
      } finally {
         zaaa.zaj(this.zaa).unlock();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void zac(int var1, boolean var2) {
      zaaa.zaj(this.zaa).lock();

      Lock var16;
      label128: {
         Throwable var10000;
         label132: {
            label135: {
               try {
                  zaaa var3 = this.zaa;
                  if (!zaaa.zav(var3) && zaaa.zaa(var3) != null && zaaa.zaa(var3).isSuccess()) {
                     break label135;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label132;
               }

               try {
                  zaaa.zam(this.zaa, false);
                  zaaa.zan(this.zaa, var1, var2);
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var18 = false;
                  break label132;
               }

               var16 = zaaa.zaj(this.zaa);
               break label128;
            }

            try {
               zaaa.zam(this.zaa, true);
               zaaa.zai(this.zaa).onConnectionSuspended(var1);
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var19 = false;
               break label132;
            }

            var16 = zaaa.zaj(this.zaa);
            break label128;
         }

         Throwable var17 = var10000;
         zaaa.zaj(this.zaa).unlock();
         throw var17;
      }

      var16.unlock();
   }
}
