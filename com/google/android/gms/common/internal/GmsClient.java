package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

public abstract class GmsClient<T extends IInterface> extends BaseGmsClient<T> implements Api.Client, zaj {
   private static volatile Executor zaa;
   private final ClientSettings zab;
   private final Set<Scope> zac;
   private final Account zad;

   protected GmsClient(Context var1, Handler var2, int var3, ClientSettings var4) {
      super(var1, var2, GmsClientSupervisor.getInstance(var1), GoogleApiAvailability.getInstance(), var3, null, null);
      this.zab = Preconditions.checkNotNull(var4);
      this.zad = var4.getAccount();
      this.zac = this.zaa(var4.getAllRequestedScopes());
   }

   protected GmsClient(Context var1, Looper var2, int var3, ClientSettings var4) {
      this(var1, var2, GmsClientSupervisor.getInstance(var1), GoogleApiAvailability.getInstance(), var3, var4, null, null);
   }

   @Deprecated
   protected GmsClient(
      Context var1, Looper var2, int var3, ClientSettings var4, GoogleApiClient.ConnectionCallbacks var5, GoogleApiClient.OnConnectionFailedListener var6
   ) {
      this(var1, var2, var3, var4, (ConnectionCallbacks)var5, (OnConnectionFailedListener)var6);
   }

   protected GmsClient(Context var1, Looper var2, int var3, ClientSettings var4, ConnectionCallbacks var5, OnConnectionFailedListener var6) {
      this(
         var1,
         var2,
         GmsClientSupervisor.getInstance(var1),
         GoogleApiAvailability.getInstance(),
         var3,
         var4,
         Preconditions.checkNotNull(var5),
         Preconditions.checkNotNull(var6)
      );
   }

   protected GmsClient(
      Context var1,
      Looper var2,
      GmsClientSupervisor var3,
      GoogleApiAvailability var4,
      int var5,
      ClientSettings var6,
      ConnectionCallbacks var7,
      OnConnectionFailedListener var8
   ) {
      zah var9;
      if (var7 == null) {
         var9 = null;
      } else {
         var9 = new zah(var7);
      }

      zai var10;
      if (var8 == null) {
         var10 = null;
      } else {
         var10 = new zai(var8);
      }

      super(var1, var2, var3, var4, var5, var9, var10, var6.zac());
      this.zab = var6;
      this.zad = var6.getAccount();
      this.zac = this.zaa(var6.getAllRequestedScopes());
   }

   private final Set<Scope> zaa(Set<Scope> var1) {
      Set var2 = this.validateScopes(var1);
      Iterator var3 = var2.iterator();

      while (var3.hasNext()) {
         if (!var1.contains((Scope)var3.next())) {
            throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
         }
      }

      return var2;
   }

   @Override
   public final Account getAccount() {
      return this.zad;
   }

   @Override
   protected final Executor getBindServiceExecutor() {
      return null;
   }

   protected final ClientSettings getClientSettings() {
      return this.zab;
   }

   @Override
   public Feature[] getRequiredFeatures() {
      return new Feature[0];
   }

   @Override
   protected final Set<Scope> getScopes() {
      return this.zac;
   }

   @Override
   public Set<Scope> getScopesForConnectionlessNonSignIn() {
      Set var1;
      if (this.requiresSignIn()) {
         var1 = this.zac;
      } else {
         var1 = Collections.emptySet();
      }

      return var1;
   }

   protected Set<Scope> validateScopes(Set<Scope> var1) {
      return var1;
   }
}
