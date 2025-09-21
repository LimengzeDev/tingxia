package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

final class zabu implements BaseGmsClient.ConnectionProgressReportCallbacks, zacs {
   final GoogleApiManager zaa;
   private final Api.Client zab;
   private final ApiKey<?> zac;
   private IAccountAccessor zad;
   private Set<Scope> zae;
   private boolean zaf;

   public zabu(Api.Client var1, ApiKey<?> var2, ApiKey var3) {
      this.zaa = var1;
      this.zad = null;
      this.zae = null;
      this.zaf = false;
      this.zab = var2;
      this.zac = var3;
   }

   private final void zag() {
      if (this.zaf) {
         IAccountAccessor var1 = this.zad;
         if (var1 != null) {
            this.zab.getRemoteService(var1, this.zae);
         }
      }
   }

   @Override
   public final void onReportServiceBinding(ConnectionResult var1) {
      GoogleApiManager.zaf(this.zaa).post(new zabt(this, var1));
   }

   @Override
   public final void zae(ConnectionResult var1) {
      zabq var2 = (zabq)GoogleApiManager.zat(this.zaa).get(this.zac);
      if (var2 != null) {
         var2.zas(var1);
      }
   }

   @Override
   public final void zaf(IAccountAccessor var1, Set<Scope> var2) {
      if (var1 != null && var2 != null) {
         this.zad = var1;
         this.zae = var2;
         this.zag();
      } else {
         Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
         this.zae(new ConnectionResult(4));
      }
   }
}
