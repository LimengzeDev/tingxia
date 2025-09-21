package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

public final class zaaw implements zabf {
   private final zabi zaa;
   private final Lock zab;
   private final Context zac;
   private final GoogleApiAvailabilityLight zad;
   private ConnectionResult zae;
   private int zaf;
   private int zag = 0;
   private int zah;
   private final Bundle zai = new Bundle();
   private final Set<Api.AnyClientKey> zaj = new HashSet<>();
   private com.google.android.gms.signin.zae zak;
   private boolean zal;
   private boolean zam;
   private boolean zan;
   private IAccountAccessor zao;
   private boolean zap;
   private boolean zaq;
   private final ClientSettings zar;
   private final Map<Api<?>, Boolean> zas;
   private final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> zat;
   private final ArrayList<Future<?>> zau = new ArrayList<>();

   public zaaw(
      zabi var1,
      ClientSettings var2,
      Map<Api<?>, Boolean> var3,
      GoogleApiAvailabilityLight var4,
      Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> var5,
      Lock var6,
      Context var7
   ) {
      this.zaa = var1;
      this.zar = var2;
      this.zas = var3;
      this.zad = var4;
      this.zat = var5;
      this.zab = var6;
      this.zac = var7;
   }

   private final void zaA() {
      this.zam = false;
      this.zaa.zag.zad = Collections.emptySet();

      for (Api.AnyClientKey var1 : this.zaj) {
         if (!this.zaa.zab.containsKey(var1)) {
            this.zaa.zab.put(var1, new ConnectionResult(17, null));
         }
      }
   }

   private final void zaB(boolean var1) {
      com.google.android.gms.signin.zae var2 = this.zak;
      if (var2 != null) {
         if (var2.isConnected() && var1) {
            var2.zaa();
         }

         var2.disconnect();
         ClientSettings var3 = Preconditions.checkNotNull(this.zar);
         this.zao = null;
      }
   }

   private final void zaC() {
      this.zaa.zai();
      zabj.zaa().execute(new zaak(this));
      com.google.android.gms.signin.zae var1 = this.zak;
      if (var1 != null) {
         if (this.zap) {
            var1.zac(Preconditions.checkNotNull(this.zao), this.zaq);
         }

         this.zaB(false);
      }

      for (Api.AnyClientKey var3 : this.zaa.zab.keySet()) {
         Preconditions.checkNotNull(this.zaa.zaa.get(var3)).disconnect();
      }

      Bundle var4;
      if (this.zai.isEmpty()) {
         var4 = null;
      } else {
         var4 = this.zai;
      }

      this.zaa.zah.zab(var4);
   }

   private final void zaD(ConnectionResult var1) {
      this.zaz();
      this.zaB(var1.hasResolution() ^ true);
      this.zaa.zak(var1);
      this.zaa.zah.zaa(var1);
   }

   private final void zaE(ConnectionResult var1, Api<?> var2, boolean var3) {
      int var4 = var2.zac().getPriority();
      if ((!var3 || var1.hasResolution() || this.zad.getErrorResolutionIntent(var1.getErrorCode()) != null) && (this.zae == null || var4 < this.zaf)) {
         this.zae = var1;
         this.zaf = var4;
      }

      this.zaa.zab.put(var2.zab(), var1);
   }

   private final void zaF() {
      if (this.zah == 0) {
         if (!this.zam || this.zan) {
            ArrayList var1 = new ArrayList();
            this.zag = 1;
            this.zah = this.zaa.zaa.size();

            for (Api.AnyClientKey var3 : this.zaa.zaa.keySet()) {
               if (this.zaa.zab.containsKey(var3)) {
                  if (this.zaH()) {
                     this.zaC();
                  }
               } else {
                  var1.add(this.zaa.zaa.get(var3));
               }
            }

            if (!var1.isEmpty()) {
               this.zau.add(zabj.zaa().submit(new zaap(this, var1)));
            }
         }
      }
   }

   private final boolean zaG(int var1) {
      if (this.zag != var1) {
         Log.w("GACConnecting", this.zaa.zag.zaf());
         Log.w("GACConnecting", "Unexpected callback in ".concat(this.toString()));
         int var2 = this.zah;
         StringBuilder var3 = new StringBuilder(33);
         var3.append("mRemainingConnections=");
         var3.append(var2);
         Log.w("GACConnecting", var3.toString());
         String var4 = zaJ(this.zag);
         String var5 = zaJ(var1);
         var3 = new StringBuilder(var4.length() + 70 + var5.length());
         var3.append("GoogleApiClient connecting is in step ");
         var3.append(var4);
         var3.append(" but received callback for step ");
         var3.append(var5);
         Exception var7 = new Exception();
         Log.e("GACConnecting", var3.toString(), var7);
         this.zaD(new ConnectionResult(8, null));
         return false;
      } else {
         return true;
      }
   }

   private final boolean zaH() {
      int var1 = this.zah - 1;
      this.zah = var1;
      if (var1 > 0) {
         return false;
      } else if (var1 < 0) {
         Log.w("GACConnecting", this.zaa.zag.zaf());
         Log.wtf(
            "GACConnecting",
            "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.",
            new Exception()
         );
         this.zaD(new ConnectionResult(8, null));
         return false;
      } else {
         ConnectionResult var2 = this.zae;
         if (var2 != null) {
            this.zaa.zaf = this.zaf;
            this.zaD(var2);
            return false;
         } else {
            return true;
         }
      }
   }

   private final boolean zaI(ConnectionResult var1) {
      return this.zal && !var1.hasResolution();
   }

   private static final String zaJ(int var0) {
      return var0 != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
   }

   private final void zaz() {
      ArrayList var3 = this.zau;
      int var2 = var3.size();

      for (int var1 = 0; var1 < var2; var1++) {
         ((Future)var3.get(var1)).cancel(true);
      }

      this.zau.clear();
   }

   @Override
   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T zaa(T var1) {
      this.zaa.zag.zaa.add(var1);
      return (T)var1;
   }

   @Override
   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zab(T var1) {
      throw new IllegalStateException("GoogleApiClient is not connected yet.");
   }

   @Override
   public final void zad() {
      this.zaa.zab.clear();
      this.zam = false;
      this.zae = null;
      this.zag = 0;
      this.zal = true;
      this.zan = false;
      this.zap = false;
      HashMap var4 = new HashMap();
      Iterator var6 = this.zas.keySet().iterator();
      boolean var1 = false;

      while (var6.hasNext()) {
         Api var7 = (Api)var6.next();
         Api.Client var5 = Preconditions.checkNotNull(this.zaa.zaa.get(var7.zab()));
         boolean var2;
         if (var7.zac().getPriority() == 1) {
            var2 = true;
         } else {
            var2 = false;
         }

         var1 |= var2;
         boolean var3 = this.zas.get(var7);
         if (var5.requiresSignIn()) {
            this.zam = true;
            if (var3) {
               this.zaj.add(var7.zab());
            } else {
               this.zal = false;
            }
         }

         var4.put(var5, new zaal(this, var7, var3));
      }

      if (var1) {
         this.zam = false;
      }

      if (this.zam) {
         Preconditions.checkNotNull(this.zar);
         Preconditions.checkNotNull(this.zat);
         this.zar.zae(System.identityHashCode(this.zaa.zag));
         zaat var11 = new zaat(this, null);
         Api.AbstractClientBuilder var8 = this.zat;
         Context var12 = this.zac;
         Looper var9 = this.zaa.zag.getLooper();
         ClientSettings var10 = this.zar;
         this.zak = var8.buildClient(var12, var9, var10, var10.zaa(), var11, var11);
      }

      this.zah = this.zaa.zaa.size();
      this.zau.add(zabj.zaa().submit(new zaao(this, var4)));
   }

   @Override
   public final void zae() {
   }

   @Override
   public final void zag(Bundle var1) {
      if (this.zaG(1)) {
         if (var1 != null) {
            this.zai.putAll(var1);
         }

         if (this.zaH()) {
            this.zaC();
         }
      }
   }

   @Override
   public final void zah(ConnectionResult var1, Api<?> var2, boolean var3) {
      if (this.zaG(1)) {
         this.zaE(var1, var2, var3);
         if (this.zaH()) {
            this.zaC();
         }
      }
   }

   @Override
   public final void zai(int var1) {
      this.zaD(new ConnectionResult(8, null));
   }

   @Override
   public final boolean zaj() {
      this.zaz();
      this.zaB(true);
      this.zaa.zak(null);
      return true;
   }
}
