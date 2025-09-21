package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

final class zaaa implements zaca {
   private final Context zaa;
   private final zabe zab;
   private final Looper zac;
   private final zabi zad;
   private final zabi zae;
   private final Map<Api.AnyClientKey<?>, zabi> zaf;
   private final Set<SignInConnectionListener> zag = Collections.newSetFromMap(new WeakHashMap<>());
   private final Api.Client zah;
   private Bundle zai;
   private ConnectionResult zaj = null;
   private ConnectionResult zak = null;
   private boolean zal = false;
   private final Lock zam;
   private int zan = 0;

   private zaaa(
      Context var1,
      zabe var2,
      Lock var3,
      Looper var4,
      GoogleApiAvailabilityLight var5,
      Map<Api.AnyClientKey<?>, Api.Client> var6,
      Map<Api.AnyClientKey<?>, Api.Client> var7,
      ClientSettings var8,
      Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> var9,
      Api.Client var10,
      ArrayList<zat> var11,
      ArrayList<zat> var12,
      Map<Api<?>, Boolean> var13,
      Map<Api<?>, Boolean> var14
   ) {
      this.zaa = var1;
      this.zab = var2;
      this.zam = var3;
      this.zac = var4;
      this.zah = var10;
      this.zad = new zabi(var1, var2, var3, var4, var5, var7, null, var14, null, var12, new zax(this, null));
      this.zae = new zabi(var1, var2, var3, var4, var5, var6, var8, var13, var9, var11, new zaz(this, null));
      ArrayMap var15 = new ArrayMap();
      Iterator var16 = var7.keySet().iterator();

      while (var16.hasNext()) {
         var15.put((Api.AnyClientKey)var16.next(), this.zad);
      }

      Iterator var17 = var6.keySet().iterator();

      while (var17.hasNext()) {
         var15.put((Api.AnyClientKey)var17.next(), this.zae);
      }

      this.zaf = Collections.unmodifiableMap(var15);
   }

   private final void zaA(ConnectionResult var1) {
      label14: {
         int var2 = this.zan;
         if (var2 != 1) {
            if (var2 != 2) {
               Log.wtf(
                  "CompositeGAC",
                  "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor",
                  new Exception()
               );
               break label14;
            }

            this.zab.zaa(var1);
         }

         this.zaB();
      }

      this.zan = 0;
   }

   private final void zaB() {
      Iterator var1 = this.zag.iterator();

      while (var1.hasNext()) {
         ((SignInConnectionListener)var1.next()).onComplete();
      }

      this.zag.clear();
   }

   private final boolean zaC() {
      ConnectionResult var1 = this.zak;
      return var1 != null && var1.getErrorCode() == 4;
   }

   private final boolean zaD(BaseImplementation.ApiMethodImpl<? extends Result, ? extends Api.AnyClient> var1) {
      Api.AnyClientKey var2 = var1.getClientKey();
      zabi var3 = this.zaf.get(var2);
      Preconditions.checkNotNull(var3, "GoogleApiClient is not configured to use the API required for this call.");
      return var3.equals(this.zae);
   }

   private static boolean zaE(ConnectionResult var0) {
      return var0 != null && var0.isSuccess();
   }

   public static zaaa zag(
      Context var0,
      zabe var1,
      Lock var2,
      Looper var3,
      GoogleApiAvailabilityLight var4,
      Map<Api.AnyClientKey<?>, Api.Client> var5,
      ClientSettings var6,
      Map<Api<?>, Boolean> var7,
      Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> var8,
      ArrayList<zat> var9
   ) {
      ArrayMap var13 = new ArrayMap();
      ArrayMap var14 = new ArrayMap();
      Iterator var15 = var5.entrySet().iterator();
      Api.Client var19 = null;

      while (var15.hasNext()) {
         Entry var16 = (Entry)var15.next();
         Api.Client var12 = (Api.Client)var16.getValue();
         if (var12.providesSignIn()) {
            var19 = var12;
         }

         if (var12.requiresSignIn()) {
            var13.put((Api.AnyClientKey)var16.getKey(), var12);
         } else {
            var14.put((Api.AnyClientKey)var16.getKey(), var12);
         }
      }

      Preconditions.checkState(var13.isEmpty() ^ true, "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
      ArrayMap var21 = new ArrayMap();
      ArrayMap var22 = new ArrayMap();

      for (Api var17 : var7.keySet()) {
         Api.AnyClientKey var18 = var17.zab();
         if (var13.containsKey(var18)) {
            var21.put(var17, (Boolean)var7.get(var17));
         } else {
            if (!var14.containsKey(var18)) {
               throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
            }

            var22.put(var17, (Boolean)var7.get(var17));
         }
      }

      ArrayList var20 = new ArrayList();
      ArrayList var25 = new ArrayList();
      int var11 = var9.size();

      for (int var10 = 0; var10 < var11; var10++) {
         zat var24 = (zat)var9.get(var10);
         if (var21.containsKey(var24.zaa)) {
            var20.add(var24);
         } else {
            if (!var22.containsKey(var24.zaa)) {
               throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
            }

            var25.add(var24);
         }
      }

      return new zaaa(var0, var1, var2, var3, var4, var13, var14, var6, var8, var19, var20, var25, var21, var22);
   }

   private final PendingIntent zaz() {
      return this.zah == null
         ? null
         : com.google.android.gms.internal.base.zal.zaa(
            this.zaa, System.identityHashCode(this.zab), this.zah.getSignInIntent(), com.google.android.gms.internal.base.zal.zaa | 134217728
         );
   }

   @Override
   public final ConnectionResult zab() {
      throw new UnsupportedOperationException();
   }

   @Override
   public final ConnectionResult zac(long var1, TimeUnit var3) {
      throw new UnsupportedOperationException();
   }

   @Override
   public final ConnectionResult zad(Api<?> var1) {
      if (Objects.equal(this.zaf.get(var1.zab()), this.zae)) {
         return this.zaC() ? new ConnectionResult(4, this.zaz()) : this.zae.zad(var1);
      } else {
         return this.zad.zad(var1);
      }
   }

   @Override
   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T zae(T var1) {
      if (this.zaD(var1)) {
         if (this.zaC()) {
            var1.setFailedResult(new Status(4, null, this.zaz()));
            return (T)var1;
         } else {
            this.zae.zae((T)var1);
            return (T)var1;
         }
      } else {
         this.zad.zae((T)var1);
         return (T)var1;
      }
   }

   @Override
   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zaf(T var1) {
      if (this.zaD(var1)) {
         if (this.zaC()) {
            var1.setFailedResult(new Status(4, null, this.zaz()));
            return (T)var1;
         } else {
            return this.zae.zaf((T)var1);
         }
      } else {
         return this.zad.zaf((T)var1);
      }
   }

   @Override
   public final void zaq() {
      this.zan = 2;
      this.zal = false;
      this.zak = null;
      this.zaj = null;
      this.zad.zaq();
      this.zae.zaq();
   }

   @Override
   public final void zar() {
      this.zak = null;
      this.zaj = null;
      this.zan = 0;
      this.zad.zar();
      this.zae.zar();
      this.zaB();
   }

   @Override
   public final void zas(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      var3.append(var1).append("authClient").println(":");
      this.zae.zas(String.valueOf(var1).concat("  "), var2, var3, var4);
      var3.append(var1).append("anonClient").println(":");
      this.zad.zas(String.valueOf(var1).concat("  "), var2, var3, var4);
   }

   @Override
   public final void zat() {
      this.zad.zat();
      this.zae.zat();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void zau() {
      this.zam.lock();

      label76: {
         Throwable var10000;
         label75: {
            boolean var1;
            try {
               var1 = this.zax();
               this.zae.zar();
               ConnectionResult var2 = new ConnectionResult(4);
               this.zak = var2;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label75;
            }

            if (var1) {
               label69:
               try {
                  com.google.android.gms.internal.base.zaq var16 = new com.google.android.gms.internal.base.zaq(this.zac);
                  zav var3 = new zav(this);
                  var16.post(var3);
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var18 = false;
                  break label69;
               }
            } else {
               label71:
               try {
                  this.zaB();
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var19 = false;
                  break label71;
               }
            }
            break label76;
         }

         Throwable var17 = var10000;
         this.zam.unlock();
         throw var17;
      }

      this.zam.unlock();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final boolean zaw() {
      this.zam.lock();

      boolean var2;
      label85: {
         label84: {
            Throwable var10000;
            label89: {
               boolean var4;
               try {
                  var4 = this.zad.zaw();
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var10001 = false;
                  break label89;
               }

               boolean var3 = false;
               var2 = var3;
               if (!var4) {
                  break label85;
               }

               int var1;
               try {
                  if (this.zae.zaw() || this.zaC()) {
                     break label84;
                  }

                  var1 = this.zan;
               } catch (Throwable var10) {
                  var10000 = var10;
                  boolean var12 = false;
                  break label89;
               }

               var2 = var3;
               if (var1 != 1) {
                  break label85;
               }
               break label84;
            }

            Throwable var5 = var10000;
            this.zam.unlock();
            throw var5;
         }

         var2 = true;
      }

      this.zam.unlock();
      return var2;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final boolean zax() {
      this.zam.lock();
      boolean var5 = false /* VF: Semaphore variable */;

      int var1;
      try {
         var5 = true;
         var1 = this.zan;
         var5 = false;
      } finally {
         if (var5) {
            this.zam.unlock();
         }
      }

      boolean var2;
      if (var1 == 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.zam.unlock();
      return var2;
   }

   @Override
   public final boolean zay(SignInConnectionListener var1) {
      this.zam.lock();

      try {
         if (!this.zax() && !this.zaw() || this.zae.zaw()) {
            return false;
         }

         this.zag.add(var1);
         if (this.zan == 0) {
            this.zan = 1;
         }

         this.zak = null;
         this.zae.zaq();
      } finally {
         this.zam.unlock();
      }

      return true;
   }
}
