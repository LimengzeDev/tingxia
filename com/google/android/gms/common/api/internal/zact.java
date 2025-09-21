package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import java.util.Set;

public final class zact
   extends com.google.android.gms.signin.internal.zac
   implements GoogleApiClient.ConnectionCallbacks,
   GoogleApiClient.OnConnectionFailedListener {
   private static final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> zaa = com.google.android.gms.signin.zad.zac;
   private final Context zab;
   private final Handler zac;
   private final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> zad;
   private final Set<Scope> zae;
   private final ClientSettings zaf;
   private com.google.android.gms.signin.zae zag;
   private zacs zah;

   public zact(Context var1, Handler var2, ClientSettings var3) {
      Api.AbstractClientBuilder var4 = zaa;
      super();
      this.zab = var1;
      this.zac = var2;
      this.zaf = Preconditions.checkNotNull(var3, "ClientSettings must not be null");
      this.zae = var3.getRequiredScopes();
      this.zad = var4;
   }

   @Override
   public final void onConnected(Bundle var1) {
      this.zag.zad(this);
   }

   @Override
   public final void onConnectionFailed(ConnectionResult var1) {
      this.zah.zae(var1);
   }

   @Override
   public final void onConnectionSuspended(int var1) {
      this.zag.disconnect();
   }

   @Override
   public final void zab(com.google.android.gms.signin.internal.zak var1) {
      this.zac.post(new zacr(this, var1));
   }

   public final void zae(zacs var1) {
      com.google.android.gms.signin.zae var2 = this.zag;
      if (var2 != null) {
         var2.disconnect();
      }

      this.zaf.zae(System.identityHashCode(this));
      Api.AbstractClientBuilder var5 = this.zad;
      Context var7 = this.zab;
      Looper var3 = this.zac.getLooper();
      ClientSettings var4 = this.zaf;
      this.zag = var5.buildClient(var7, var3, var4, var4.zaa(), this, this);
      this.zah = var1;
      Set var6 = this.zae;
      if (var6 != null && !var6.isEmpty()) {
         this.zag.zab();
      } else {
         this.zac.post(new zacq(this));
      }
   }

   public final void zaf() {
      com.google.android.gms.signin.zae var1 = this.zag;
      if (var1 != null) {
         var1.disconnect();
      }
   }
}
