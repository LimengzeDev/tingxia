package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zat;

public class SignInClientImpl extends GmsClient<zaf> implements com.google.android.gms.signin.zae {
   public static final int zaa = 0;
   private final boolean zab = true;
   private final ClientSettings zac;
   private final Bundle zad;
   private final Integer zae;

   public SignInClientImpl(
      Context var1,
      Looper var2,
      boolean var3,
      ClientSettings var4,
      Bundle var5,
      GoogleApiClient.ConnectionCallbacks var6,
      GoogleApiClient.OnConnectionFailedListener var7
   ) {
      super(var1, var2, 44, var4, var6, var7);
      this.zac = var4;
      this.zad = var5;
      this.zae = var4.zab();
   }

   public static Bundle createBundleFromClientSettings(ClientSettings var0) {
      var0.zaa();
      Integer var1 = var0.zab();
      Bundle var2 = new Bundle();
      var2.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", var0.getAccount());
      if (var1 != null) {
         var2.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", var1);
      }

      var2.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
      var2.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
      var2.putString("com.google.android.gms.signin.internal.serverClientId", null);
      var2.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
      var2.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
      var2.putString("com.google.android.gms.signin.internal.hostedDomain", null);
      var2.putString("com.google.android.gms.signin.internal.logSessionId", null);
      var2.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
      return var2;
   }

   @Override
   protected final Bundle getGetServiceRequestExtraArgs() {
      String var1 = this.zac.getRealClientPackageName();
      if (!this.getContext().getPackageName().equals(var1)) {
         this.zad.putString("com.google.android.gms.signin.internal.realClientPackageName", this.zac.getRealClientPackageName());
      }

      return this.zad;
   }

   @Override
   public final int getMinApkVersion() {
      return 12451000;
   }

   @Override
   protected final String getServiceDescriptor() {
      return "com.google.android.gms.signin.internal.ISignInService";
   }

   @Override
   protected final String getStartServiceAction() {
      return "com.google.android.gms.signin.service.START";
   }

   @Override
   public final boolean requiresSignIn() {
      return this.zab;
   }

   @Override
   public final void zaa() {
      try {
         this.getService().zae(Preconditions.checkNotNull(this.zae));
      } catch (RemoteException var2) {
         Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
      }
   }

   @Override
   public final void zab() {
      this.connect(new BaseGmsClient.LegacyClientCallbackAdapter(this));
   }

   @Override
   public final void zac(IAccountAccessor var1, boolean var2) {
      try {
         this.getService().zaf(var1, Preconditions.checkNotNull(this.zae), var2);
      } catch (RemoteException var3) {
         Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final void zad(zae var1) {
      Preconditions.checkNotNull(var1, "Expecting a valid ISignInCallbacks");

      RemoteException var10000;
      label39: {
         GoogleSignInAccount var2;
         Account var4;
         label33: {
            try {
               var4 = this.zac.getAccountOrDefault();
               if ("<<default account>>".equals(var4.name)) {
                  var2 = Storage.getInstance(this.getContext()).getSavedDefaultGoogleSignInAccount();
                  break label33;
               }
            } catch (RemoteException var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label39;
            }

            var2 = null;
         }

         try {
            zat var10 = new zat(var4, Preconditions.checkNotNull(this.zae), var2);
            zaf var9 = this.getService();
            zai var12 = new zai(1, var10);
            var9.zag(var12, var1);
            return;
         } catch (RemoteException var6) {
            var10000 = var6;
            boolean var13 = false;
         }
      }

      RemoteException var8 = var10000;
      Log.w("SignInClientImpl", "Remote service probably died when signIn is called");

      try {
         ConnectionResult var3 = new ConnectionResult(8, null);
         zak var11 = new zak(1, var3, null);
         var1.zab(var11);
      } catch (RemoteException var5) {
         Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", var8);
      }
   }
}
