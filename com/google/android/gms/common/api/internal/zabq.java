package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

public final class zabq<O extends Api.ApiOptions> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zau {
   final GoogleApiManager zaa;
   private final Queue<zai> zab;
   @NotOnlyInitialized
   private final Api.Client zac;
   private final ApiKey<O> zad;
   private final zaad zae;
   private final Set<zal> zaf;
   private final Map<ListenerHolder.ListenerKey<?>, zaci> zag;
   private final int zah;
   private final zact zai;
   private boolean zaj;
   private final List<zabs> zak;
   private ConnectionResult zal;
   private int zam;

   public zabq(GoogleApi<O> var1, GoogleApi var2) {
      this.zaa = var1;
      this.zab = new LinkedList<>();
      this.zaf = new HashSet<>();
      this.zag = new HashMap<>();
      this.zak = new ArrayList<>();
      this.zal = null;
      this.zam = 0;
      Api.Client var3 = var2.zab(GoogleApiManager.zaf(var1).getLooper(), this);
      this.zac = var3;
      this.zad = var2.getApiKey();
      this.zae = new zaad();
      this.zah = var2.zaa();
      if (var3.requiresSignIn()) {
         this.zai = var2.zac(GoogleApiManager.zae(var1), GoogleApiManager.zaf(var1));
      } else {
         this.zai = null;
      }
   }

   private final Feature zaB(Feature[] var1) {
      if (var1 != null && var1.length != 0) {
         Feature[] var6 = this.zac.getAvailableFeatures();
         byte var3 = 0;
         Feature[] var5 = var6;
         if (var6 == null) {
            var5 = new Feature[0];
         }

         int var4 = var5.length;
         ArrayMap var11 = new ArrayMap(var4);

         for (int var2 = 0; var2 < var4; var2++) {
            Feature var7 = var5[var2];
            var11.put(var7.getName(), var7.getVersion());
         }

         var4 = var1.length;

         for (int var8 = var3; var8 < var4; var8++) {
            Feature var10 = var1[var8];
            Long var12 = (Long)var11.get(var10.getName());
            if (var12 == null || var12 < var10.getVersion()) {
               return var10;
            }
         }
      }

      return null;
   }

   private final void zaC(ConnectionResult var1) {
      for (zal var3 : this.zaf) {
         String var2;
         if (Objects.equal(var1, ConnectionResult.RESULT_SUCCESS)) {
            var2 = this.zac.getEndpointPackageName();
         } else {
            var2 = null;
         }

         var3.zac(this.zad, var1, var2);
      }

      this.zaf.clear();
   }

   private final void zaD(Status var1) {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      this.zaE(var1, null, false);
   }

   private final void zaE(Status var1, Exception var2, boolean var3) {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      boolean var5 = false;
      boolean var4;
      if (var1 != null) {
         var4 = false;
      } else {
         var4 = true;
      }

      if (var2 == null) {
         var5 = true;
      }

      if (var4 == var5) {
         throw new IllegalArgumentException("Status XOR exception should be null");
      } else {
         Iterator var6 = this.zab.iterator();

         while (var6.hasNext()) {
            zai var7 = (zai)var6.next();
            if (!var3 || var7.zac == 2) {
               if (var1 != null) {
                  var7.zad(var1);
               } else {
                  var7.zae(var2);
               }

               var6.remove();
            }
         }
      }
   }

   private final void zaF() {
      ArrayList var4 = new ArrayList<>(this.zab);
      int var2 = var4.size();

      for (int var1 = 0; var1 < var2; var1++) {
         zai var3 = (zai)var4.get(var1);
         if (!this.zac.isConnected()) {
            break;
         }

         if (this.zaL(var3)) {
            this.zab.remove(var3);
         }
      }
   }

   private final void zaG() {
      this.zan();
      this.zaC(ConnectionResult.RESULT_SUCCESS);
      this.zaK();
      Iterator var1 = this.zag.values().iterator();

      while (var1.hasNext()) {
         zaci var2 = (zaci)var1.next();
         if (this.zaB(var2.zaa.getRequiredFeatures()) != null) {
            var1.remove();
         } else {
            try {
               RegisterListenerMethod var7 = var2.zaa;
               Api.Client var3 = this.zac;
               TaskCompletionSource var4 = new TaskCompletionSource();
               var7.registerListener(var3, var4);
            } catch (DeadObjectException var5) {
               this.onConnectionSuspended(3);
               this.zac.disconnect("DeadObjectException thrown while calling register listener method.");
               break;
            } catch (RemoteException var6) {
               var1.remove();
            }
         }
      }

      this.zaF();
      this.zaI();
   }

   private final void zaH(int var1) {
      this.zan();
      this.zaj = true;
      this.zae.zae(var1, this.zac.getLastDisconnectMessage());
      GoogleApiManager var2 = this.zaa;
      GoogleApiManager.zaf(var2).sendMessageDelayed(Message.obtain(GoogleApiManager.zaf(var2), 9, this.zad), GoogleApiManager.zab(this.zaa));
      var2 = this.zaa;
      GoogleApiManager.zaf(var2).sendMessageDelayed(Message.obtain(GoogleApiManager.zaf(var2), 11, this.zad), GoogleApiManager.zac(this.zaa));
      GoogleApiManager.zan(this.zaa).zac();
      Iterator var4 = this.zag.values().iterator();

      while (var4.hasNext()) {
         ((zaci)var4.next()).zac.run();
      }
   }

   private final void zaI() {
      GoogleApiManager.zaf(this.zaa).removeMessages(12, this.zad);
      GoogleApiManager var1 = this.zaa;
      GoogleApiManager.zaf(var1).sendMessageDelayed(GoogleApiManager.zaf(var1).obtainMessage(12, this.zad), GoogleApiManager.zad(this.zaa));
   }

   private final void zaJ(zai var1) {
      var1.zag(this.zae, this.zaz());

      try {
         var1.zaf(this);
      } catch (DeadObjectException var2) {
         this.onConnectionSuspended(1);
         this.zac.disconnect("DeadObjectException thrown while running ApiCallRunner.");
      }
   }

   private final void zaK() {
      if (this.zaj) {
         GoogleApiManager.zaf(this.zaa).removeMessages(11, this.zad);
         GoogleApiManager.zaf(this.zaa).removeMessages(9, this.zad);
         this.zaj = false;
      }
   }

   private final boolean zaL(zai var1) {
      if (!(var1 instanceof zac)) {
         this.zaJ(var1);
         return true;
      } else {
         zac var5 = (zac)var1;
         Feature var6 = this.zaB(var5.zab(this));
         if (var6 == null) {
            this.zaJ(var1);
            return true;
         } else {
            String var8 = this.zac.getClass().getName();
            String var9 = var6.getName();
            long var3 = var6.getVersion();
            StringBuilder var7 = new StringBuilder(String.valueOf(var8).length() + 77 + String.valueOf(var9).length());
            var7.append(var8);
            var7.append(" could not execute call because it requires feature (");
            var7.append(var9);
            var7.append(", ");
            var7.append(var3);
            var7.append(").");
            Log.w("GoogleApiManager", var7.toString());
            if (GoogleApiManager.zaE(this.zaa) && var5.zaa(this)) {
               zabs var10 = new zabs(this.zad, var6, null);
               int var2 = this.zak.indexOf(var10);
               if (var2 >= 0) {
                  zabs var13 = this.zak.get(var2);
                  GoogleApiManager.zaf(this.zaa).removeMessages(15, var13);
                  GoogleApiManager var11 = this.zaa;
                  GoogleApiManager.zaf(var11).sendMessageDelayed(Message.obtain(GoogleApiManager.zaf(var11), 15, var13), GoogleApiManager.zab(this.zaa));
               } else {
                  this.zak.add(var10);
                  GoogleApiManager var14 = this.zaa;
                  GoogleApiManager.zaf(var14).sendMessageDelayed(Message.obtain(GoogleApiManager.zaf(var14), 15, var10), GoogleApiManager.zab(this.zaa));
                  GoogleApiManager var15 = this.zaa;
                  GoogleApiManager.zaf(var15).sendMessageDelayed(Message.obtain(GoogleApiManager.zaf(var15), 16, var10), GoogleApiManager.zac(this.zaa));
                  ConnectionResult var12 = new ConnectionResult(2, null);
                  if (!this.zaM(var12)) {
                     this.zaa.zaG(var12, this.zah);
                  }
               }

               return false;
            } else {
               var5.zae(new UnsupportedApiCallException(var6));
               return true;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final boolean zaM(ConnectionResult var1) {
      Object var2 = GoogleApiManager.zas();
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label102: {
         try {
            GoogleApiManager var3 = this.zaa;
            if (GoogleApiManager.zaj(var3) != null && GoogleApiManager.zau(var3).contains(this.zad)) {
               GoogleApiManager.zaj(this.zaa).zah(var1, this.zah);
               // $VF: monitorexit
               return true;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label102;
         }

         label99:
         try {
            // $VF: monitorexit
            return false;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label99;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   private final boolean zaN(boolean var1) {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      if (!this.zac.isConnected() || this.zag.size() != 0) {
         return false;
      } else if (this.zae.zag()) {
         if (var1) {
            this.zaI();
         }

         return false;
      } else {
         this.zac.disconnect("Timing out service connection.");
         return true;
      }
   }

   @Override
   public final void onConnected(Bundle var1) {
      if (Looper.myLooper() == GoogleApiManager.zaf(this.zaa).getLooper()) {
         this.zaG();
      } else {
         GoogleApiManager.zaf(this.zaa).post(new zabm(this));
      }
   }

   @Override
   public final void onConnectionFailed(ConnectionResult var1) {
      this.zar(var1, null);
   }

   @Override
   public final void onConnectionSuspended(int var1) {
      if (Looper.myLooper() == GoogleApiManager.zaf(this.zaa).getLooper()) {
         this.zaH(var1);
      } else {
         GoogleApiManager.zaf(this.zaa).post(new zabn(this, var1));
      }
   }

   public final boolean zaA() {
      return this.zaN(true);
   }

   @Override
   public final void zaa(ConnectionResult var1, Api<?> var2, boolean var3) {
      throw null;
   }

   public final int zab() {
      return this.zah;
   }

   final int zac() {
      return this.zam;
   }

   public final ConnectionResult zad() {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      return this.zal;
   }

   public final Api.Client zaf() {
      return this.zac;
   }

   public final Map<ListenerHolder.ListenerKey<?>, zaci> zah() {
      return this.zag;
   }

   public final void zan() {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      this.zal = null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public final void zao() {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      if (!this.zac.isConnected() && !this.zac.isConnecting()) {
         IllegalStateException var10000;
         label39: {
            int var1;
            try {
               GoogleApiManager var3 = this.zaa;
               var1 = GoogleApiManager.zan(var3).zab(GoogleApiManager.zae(var3), this.zac);
            } catch (IllegalStateException var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label39;
            }

            if (var1 == 0) {
               GoogleApiManager var14 = this.zaa;
               Api.Client var13 = this.zac;
               zabu var15 = new zabu(var14, var13, this.zad);
               if (var13.requiresSignIn()) {
                  Preconditions.checkNotNull(this.zai).zae(var15);
               }

               try {
                  this.zac.connect(var15);
                  return;
               } catch (SecurityException var7) {
                  this.zar(new ConnectionResult(10), var7);
                  return;
               }
            }

            try {
               ConnectionResult var6 = new ConnectionResult(var1, null);
               String var12 = this.zac.getClass().getName();
               String var5 = var6.toString();
               int var2 = String.valueOf(var12).length();
               var1 = var5.length();
               StringBuilder var4 = new StringBuilder(var2 + 35 + var1);
               var4.append("The service for ");
               var4.append(var12);
               var4.append(" is not available: ");
               var4.append(var5);
               Log.w("GoogleApiManager", var4.toString());
               this.zar(var6, null);
               return;
            } catch (IllegalStateException var8) {
               var10000 = var8;
               boolean var16 = false;
            }
         }

         IllegalStateException var11 = var10000;
         this.zar(new ConnectionResult(10), var11);
      }
   }

   public final void zap(zai var1) {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      if (this.zac.isConnected()) {
         if (this.zaL(var1)) {
            this.zaI();
         } else {
            this.zab.add(var1);
         }
      } else {
         this.zab.add(var1);
         ConnectionResult var2 = this.zal;
         if (var2 != null && var2.hasResolution()) {
            this.zar(this.zal, null);
         } else {
            this.zao();
         }
      }
   }

   final void zaq() {
      this.zam++;
   }

   public final void zar(ConnectionResult var1, Exception var2) {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      zact var3 = this.zai;
      if (var3 != null) {
         var3.zaf();
      }

      this.zan();
      GoogleApiManager.zan(this.zaa).zac();
      this.zaC(var1);
      if (this.zac instanceof com.google.android.gms.common.internal.service.zap && var1.getErrorCode() != 24) {
         GoogleApiManager.zav(this.zaa, true);
         GoogleApiManager var5 = this.zaa;
         GoogleApiManager.zaf(var5).sendMessageDelayed(GoogleApiManager.zaf(var5).obtainMessage(19), 300000L);
      }

      if (var1.getErrorCode() == 4) {
         this.zaD(GoogleApiManager.zah());
      } else if (this.zab.isEmpty()) {
         this.zal = var1;
      } else if (var2 != null) {
         Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
         this.zaE(null, var2, false);
      } else if (GoogleApiManager.zaE(this.zaa)) {
         this.zaE(GoogleApiManager.zai(this.zad, var1), null, true);
         if (!this.zab.isEmpty()) {
            if (!this.zaM(var1)) {
               if (!this.zaa.zaG(var1, this.zah)) {
                  if (var1.getErrorCode() == 18) {
                     this.zaj = true;
                  }

                  if (this.zaj) {
                     GoogleApiManager var4 = this.zaa;
                     GoogleApiManager.zaf(var4).sendMessageDelayed(Message.obtain(GoogleApiManager.zaf(var4), 9, this.zad), GoogleApiManager.zab(this.zaa));
                     return;
                  }

                  this.zaD(GoogleApiManager.zai(this.zad, var1));
               }
            }
         }
      } else {
         this.zaD(GoogleApiManager.zai(this.zad, var1));
      }
   }

   public final void zas(ConnectionResult var1) {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      Api.Client var5 = this.zac;
      String var2 = var5.getClass().getName();
      String var3 = String.valueOf(var1);
      StringBuilder var4 = new StringBuilder(String.valueOf(var2).length() + 25 + String.valueOf(var3).length());
      var4.append("onSignInFailed for ");
      var4.append(var2);
      var4.append(" with ");
      var4.append(var3);
      var5.disconnect(var4.toString());
      this.zar(var1, null);
   }

   public final void zat(zal var1) {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      this.zaf.add(var1);
   }

   public final void zau() {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      if (this.zaj) {
         this.zao();
      }
   }

   public final void zav() {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      this.zaD(GoogleApiManager.zaa);
      this.zae.zaf();
      Set var3 = this.zag.keySet();
      int var1 = 0;
      ListenerHolder.ListenerKey[] var4 = var3.toArray(new ListenerHolder.ListenerKey[0]);

      for (int var2 = var4.length; var1 < var2; var1++) {
         this.zap(new zah(var4[var1], new TaskCompletionSource<>()));
      }

      this.zaC(new ConnectionResult(4));
      if (this.zac.isConnected()) {
         this.zac.onUserSignOut(new zabp(this));
      }
   }

   public final void zaw() {
      Preconditions.checkHandlerThread(GoogleApiManager.zaf(this.zaa));
      if (this.zaj) {
         this.zaK();
         GoogleApiManager var1 = this.zaa;
         Status var2;
         if (GoogleApiManager.zag(var1).isGooglePlayServicesAvailable(GoogleApiManager.zae(var1)) == 18) {
            var2 = new Status(21, "Connection timed out waiting for Google Play services update to complete.");
         } else {
            var2 = new Status(22, "API failed to connect while resuming due to an unknown error.");
         }

         this.zaD(var2);
         this.zac.disconnect("Timing out connection while resuming.");
      }
   }

   final boolean zay() {
      return this.zac.isConnected();
   }

   public final boolean zaz() {
      return this.zac.requiresSignIn();
   }
}
