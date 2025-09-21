package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

final class zabt implements Runnable {
   final ConnectionResult zaa;
   final zabu zab;

   zabt(zabu var1, ConnectionResult var2) {
      this.zab = var1;
      this.zaa = var2;
   }

   @Override
   public final void run() {
      zabu var1 = this.zab;
      zabq var4 = (zabq)GoogleApiManager.zat(var1.zaa).get(zabu.zab(var1));
      if (var4 != null) {
         if (this.zaa.isSuccess()) {
            zabu.zac(this.zab, true);
            if (zabu.zaa(this.zab).requiresSignIn()) {
               zabu.zad(this.zab);
            } else {
               try {
                  zabu var2 = this.zab;
                  zabu.zaa(var2).getRemoteService(null, zabu.zaa(var2).getScopesForConnectionlessNonSignIn());
               } catch (SecurityException var3) {
                  Log.e("GoogleApiManager", "Failed to get service from broker. ", var3);
                  zabu.zaa(this.zab).disconnect("Failed to get service from broker.");
                  var4.zar(new ConnectionResult(10), null);
               }
            }
         } else {
            var4.zar(this.zaa, null);
         }
      }
   }
}
