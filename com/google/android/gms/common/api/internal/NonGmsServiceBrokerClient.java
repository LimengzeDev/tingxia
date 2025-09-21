package com.google.android.gms.common.api.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Set;

public final class NonGmsServiceBrokerClient implements Api.Client, ServiceConnection {
   private static final String zaa = "NonGmsServiceBrokerClient";
   private final String zab;
   private final String zac;
   private final ComponentName zad;
   private final Context zae;
   private final ConnectionCallbacks zaf;
   private final Handler zag;
   private final OnConnectionFailedListener zah;
   private IBinder zai;
   private boolean zaj;
   private String zak;
   private String zal;

   public NonGmsServiceBrokerClient(Context var1, Looper var2, ComponentName var3, ConnectionCallbacks var4, OnConnectionFailedListener var5) {
      this(var1, var2, null, null, var3, var4, var5);
   }

   private NonGmsServiceBrokerClient(
      Context var1, Looper var2, String var3, String var4, ComponentName var5, ConnectionCallbacks var6, OnConnectionFailedListener var7
   ) {
      label20: {
         super();
         this.zaj = false;
         this.zak = null;
         this.zae = var1;
         this.zag = new com.google.android.gms.internal.base.zaq(var2);
         this.zaf = var6;
         this.zah = var7;
         if (var3 != null && var4 != null) {
            if (var5 == null) {
               var5 = null;
               break label20;
            }
         } else if (var5 != null) {
            break label20;
         }

         throw new AssertionError("Must specify either package or component, but not both");
      }

      this.zab = var3;
      this.zac = var4;
      this.zad = var5;
   }

   public NonGmsServiceBrokerClient(Context var1, Looper var2, String var3, String var4, ConnectionCallbacks var5, OnConnectionFailedListener var6) {
      this(var1, var2, var3, var4, null, var5, var6);
   }

   private final void zad() {
      if (Thread.currentThread() != this.zag.getLooper().getThread()) {
         throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
      }
   }

   private final void zae(String var1) {
      String.valueOf(String.valueOf(this.zai)).length();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final void connect(BaseGmsClient.ConnectionProgressReportCallbacks var1) {
      this.zad();
      this.zae("Connect started.");
      if (this.isConnected()) {
         try {
            this.disconnect("connect() called when already connected");
         } catch (Exception var4) {
         }
      }

      boolean var2;
      label42: {
         SecurityException var10000;
         label47: {
            ComponentName var3;
            try {
               var9 = new Intent();
               var3 = this.zad;
            } catch (SecurityException var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label47;
            }

            if (var3 != null) {
               try {
                  var9.setComponent(var3);
               } catch (SecurityException var7) {
                  var10000 = var7;
                  boolean var11 = false;
                  break label47;
               }
            } else {
               try {
                  var9.setPackage(this.zab).setAction(this.zac);
               } catch (SecurityException var6) {
                  var10000 = var6;
                  boolean var12 = false;
                  break label47;
               }
            }

            try {
               var2 = this.zae.bindService(var9, this, GmsClientSupervisor.getDefaultBindFlags());
               this.zaj = var2;
               break label42;
            } catch (SecurityException var5) {
               var10000 = var5;
               boolean var13 = false;
            }
         }

         SecurityException var10 = var10000;
         this.zaj = false;
         this.zai = null;
         throw var10;
      }

      if (!var2) {
         this.zai = null;
         this.zah.onConnectionFailed(new ConnectionResult(16));
      }

      this.zae("Finished connect.");
   }

   @Override
   public final void disconnect() {
      this.zad();
      this.zae("Disconnect called.");

      try {
         this.zae.unbindService(this);
      } catch (IllegalArgumentException var2) {
      }

      this.zaj = false;
      this.zai = null;
   }

   @Override
   public final void disconnect(String var1) {
      this.zad();
      this.zak = var1;
      this.disconnect();
   }

   @Override
   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
   }

   @Override
   public final Feature[] getAvailableFeatures() {
      return new Feature[0];
   }

   public IBinder getBinder() {
      this.zad();
      return this.zai;
   }

   @Override
   public final String getEndpointPackageName() {
      String var1 = this.zab;
      if (var1 != null) {
         return var1;
      } else {
         Preconditions.checkNotNull(this.zad);
         return this.zad.getPackageName();
      }
   }

   @Override
   public final String getLastDisconnectMessage() {
      return this.zak;
   }

   @Override
   public final int getMinApkVersion() {
      return 0;
   }

   @Override
   public final void getRemoteService(IAccountAccessor var1, Set<Scope> var2) {
   }

   @Override
   public final Feature[] getRequiredFeatures() {
      return new Feature[0];
   }

   @Override
   public final Set<Scope> getScopesForConnectionlessNonSignIn() {
      return Collections.emptySet();
   }

   @Override
   public final IBinder getServiceBrokerBinder() {
      return null;
   }

   @Override
   public final Intent getSignInIntent() {
      return new Intent();
   }

   @Override
   public final boolean isConnected() {
      this.zad();
      return this.zai != null;
   }

   @Override
   public final boolean isConnecting() {
      this.zad();
      return this.zaj;
   }

   public final void onServiceConnected(ComponentName var1, IBinder var2) {
      this.zag.post(new zacg(this, var2));
   }

   public final void onServiceDisconnected(ComponentName var1) {
      this.zag.post(new zacf(this));
   }

   @Override
   public final void onUserSignOut(BaseGmsClient.SignOutCallbacks var1) {
   }

   @Override
   public final boolean providesSignIn() {
      return false;
   }

   @Override
   public final boolean requiresAccount() {
      return false;
   }

   @Override
   public final boolean requiresGooglePlayServices() {
      return false;
   }

   @Override
   public final boolean requiresSignIn() {
      return false;
   }

   public final void zac(String var1) {
      this.zal = var1;
   }
}
