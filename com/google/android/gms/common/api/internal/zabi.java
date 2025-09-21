package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

public final class zabi implements zaca, zau {
   final Map<Api.AnyClientKey<?>, Api.Client> zaa;
   final Map<Api.AnyClientKey<?>, ConnectionResult> zab = new HashMap<>();
   final ClientSettings zac;
   final Map<Api<?>, Boolean> zad;
   final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> zae;
   int zaf;
   final zabe zag;
   final zabz zah;
   private final Lock zai;
   private final Condition zaj;
   private final Context zak;
   private final GoogleApiAvailabilityLight zal;
   private final zabh zam;
   @NotOnlyInitialized
   private volatile zabf zan;
   private ConnectionResult zao = null;

   public zabi(
      Context var1,
      zabe var2,
      Lock var3,
      Looper var4,
      GoogleApiAvailabilityLight var5,
      Map<Api.AnyClientKey<?>, Api.Client> var6,
      ClientSettings var7,
      Map<Api<?>, Boolean> var8,
      Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> var9,
      ArrayList<zat> var10,
      zabz var11
   ) {
      this.zak = var1;
      this.zai = var3;
      this.zal = var5;
      this.zaa = var6;
      this.zac = var7;
      this.zad = var8;
      this.zae = var9;
      this.zag = var2;
      this.zah = var11;
      int var13 = var10.size();

      for (int var12 = 0; var12 < var13; var12++) {
         ((zat)var10.get(var12)).zaa(this);
      }

      this.zam = new zabh(this, var4);
      this.zaj = var3.newCondition();
      this.zan = new zaax(this);
   }

   @Override
   public final void onConnected(Bundle var1) {
      this.zai.lock();

      try {
         this.zan.zag(var1);
      } finally {
         this.zai.unlock();
      }
   }

   @Override
   public final void onConnectionSuspended(int var1) {
      this.zai.lock();

      try {
         this.zan.zai(var1);
      } finally {
         this.zai.unlock();
      }
   }

   @Override
   public final void zaa(ConnectionResult var1, Api<?> var2, boolean var3) {
      this.zai.lock();

      try {
         this.zan.zah(var1, var2, var3);
      } finally {
         this.zai.unlock();
      }
   }

   @Override
   public final ConnectionResult zab() {
      this.zaq();

      while (this.zan instanceof zaaw) {
         try {
            this.zaj.await();
         } catch (InterruptedException var2) {
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
         }
      }

      if (this.zan instanceof zaaj) {
         return ConnectionResult.RESULT_SUCCESS;
      } else {
         ConnectionResult var1 = this.zao;
         return var1 != null ? var1 : new ConnectionResult(13, null);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final ConnectionResult zac(long var1, TimeUnit var3) {
      this.zaq();
      var1 = var3.toNanos(var1);

      while (this.zan instanceof zaaw) {
         if (var1 <= 0L) {
            try {
               this.zar();
               return new ConnectionResult(14, null);
            } catch (InterruptedException var4) {
               boolean var10001 = false;
            }
         } else {
            try {
               var1 = this.zaj.awaitNanos(var1);
               continue;
            } catch (InterruptedException var5) {
               boolean var8 = false;
            }
         }

         Thread.currentThread().interrupt();
         return new ConnectionResult(15, null);
      }

      if (this.zan instanceof zaaj) {
         return ConnectionResult.RESULT_SUCCESS;
      } else {
         ConnectionResult var7 = this.zao;
         return var7 != null ? var7 : new ConnectionResult(13, null);
      }
   }

   @Override
   public final ConnectionResult zad(Api<?> var1) {
      Api.AnyClientKey var2 = var1.zab();
      if (this.zaa.containsKey(var2)) {
         if (this.zaa.get(var2).isConnected()) {
            return ConnectionResult.RESULT_SUCCESS;
         }

         if (this.zab.containsKey(var2)) {
            return this.zab.get(var2);
         }
      }

      return null;
   }

   @Override
   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T zae(T var1) {
      var1.zak();
      this.zan.zaa((T)var1);
      return (T)var1;
   }

   @Override
   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zaf(T var1) {
      var1.zak();
      return this.zan.zab((T)var1);
   }

   final void zai() {
      this.zai.lock();

      try {
         this.zag.zak();
         zaaj var1 = new zaaj(this);
         this.zan = var1;
         this.zan.zad();
         this.zaj.signalAll();
      } finally {
         this.zai.unlock();
      }
   }

   final void zaj() {
      this.zai.lock();

      try {
         zaaw var1 = new zaaw(this, this.zac, this.zad, this.zal, this.zae, this.zai, this.zak);
         this.zan = var1;
         this.zan.zad();
         this.zaj.signalAll();
      } finally {
         this.zai.unlock();
      }
   }

   final void zak(ConnectionResult var1) {
      this.zai.lock();

      try {
         this.zao = var1;
         zaax var4 = new zaax(this);
         this.zan = var4;
         this.zan.zad();
         this.zaj.signalAll();
      } finally {
         this.zai.unlock();
      }
   }

   final void zal(zabg var1) {
      Message var2 = this.zam.obtainMessage(1, var1);
      this.zam.sendMessage(var2);
   }

   final void zam(RuntimeException var1) {
      Message var2 = this.zam.obtainMessage(2, var1);
      this.zam.sendMessage(var2);
   }

   @Override
   public final void zaq() {
      this.zan.zae();
   }

   @Override
   public final void zar() {
      if (this.zan.zaj()) {
         this.zab.clear();
      }
   }

   @Override
   public final void zas(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      String var6 = String.valueOf(var1).concat("  ");
      var3.append(var1).append("mState=").println(this.zan);

      for (Api var5 : this.zad.keySet()) {
         var3.append(var1).append(var5.zad()).println(":");
         Preconditions.checkNotNull(this.zaa.get(var5.zab())).dump(var6, var2, var3, var4);
      }
   }

   @Override
   public final void zat() {
      if (this.zan instanceof zaaj) {
         ((zaaj)this.zan).zaf();
      }
   }

   @Override
   public final void zau() {
   }

   @Override
   public final boolean zaw() {
      return this.zan instanceof zaaj;
   }

   @Override
   public final boolean zax() {
      return this.zan instanceof zaaw;
   }

   @Override
   public final boolean zay(SignInConnectionListener var1) {
      return false;
   }
}
