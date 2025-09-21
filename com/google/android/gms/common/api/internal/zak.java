package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public final class zak extends zap {
   private final SparseArray<zaj> zad = new SparseArray();

   private zak(LifecycleFragment var1) {
      super(var1, GoogleApiAvailability.getInstance());
      this.mLifecycleFragment.addCallback("AutoManageHelper", this);
   }

   public static zak zaa(LifecycleActivity var0) {
      LifecycleFragment var2 = getFragment(var0);
      zak var1 = var2.getCallbackOrNull("AutoManageHelper", zak.class);
      return var1 != null ? var1 : new zak(var2);
   }

   private final zaj zai(int var1) {
      if (this.zad.size() <= var1) {
         return null;
      } else {
         SparseArray var2 = this.zad;
         return (zaj)var2.get(var2.keyAt(var1));
      }
   }

   @Override
   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      for (int var5 = 0; var5 < this.zad.size(); var5++) {
         zaj var6 = this.zai(var5);
         if (var6 != null) {
            var3.append(var1).append("GoogleApiClient #").print(var6.zaa);
            var3.println(":");
            var6.zab.dump(String.valueOf(var1).concat("  "), var2, var3, var4);
         }
      }
   }

   @Override
   public final void onStart() {
      super.onStart();
      boolean var2 = this.zaa;
      String var3 = String.valueOf(this.zad);
      StringBuilder var4 = new StringBuilder(String.valueOf(var3).length() + 14);
      var4.append("onStart ");
      var4.append(var2);
      var4.append(" ");
      var4.append(var3);
      Log.d("AutoManageHelper", var4.toString());
      if (this.zab.get() == null) {
         for (int var1 = 0; var1 < this.zad.size(); var1++) {
            zaj var5 = this.zai(var1);
            if (var5 != null) {
               var5.zab.connect();
            }
         }
      }
   }

   @Override
   public final void onStop() {
      super.onStop();

      for (int var1 = 0; var1 < this.zad.size(); var1++) {
         zaj var2 = this.zai(var1);
         if (var2 != null) {
            var2.zab.disconnect();
         }
      }
   }

   @Override
   protected final void zab(ConnectionResult var1, int var2) {
      Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
      if (var2 < 0) {
         Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
      } else {
         zaj var3 = (zaj)this.zad.get(var2);
         if (var3 != null) {
            this.zae(var2);
            GoogleApiClient.OnConnectionFailedListener var4 = var3.zac;
            if (var4 != null) {
               var4.onConnectionFailed(var1);
            }
         }
      }
   }

   @Override
   protected final void zac() {
      for (int var1 = 0; var1 < this.zad.size(); var1++) {
         zaj var2 = this.zai(var1);
         if (var2 != null) {
            var2.zab.connect();
         }
      }
   }

   public final void zad(int var1, GoogleApiClient var2, GoogleApiClient.OnConnectionFailedListener var3) {
      Preconditions.checkNotNull(var2, "GoogleApiClient instance cannot be null");
      boolean var4;
      if (this.zad.indexOfKey(var1) < 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      StringBuilder var5 = new StringBuilder(54);
      var5.append("Already managing a GoogleApiClient with id ");
      var5.append(var1);
      Preconditions.checkState(var4, var5.toString());
      zam var10 = this.zab.get();
      var4 = this.zaa;
      String var6 = String.valueOf(var10);
      StringBuilder var7 = new StringBuilder(String.valueOf(var6).length() + 49);
      var7.append("starting AutoManage for client ");
      var7.append(var1);
      var7.append(" ");
      var7.append(var4);
      var7.append(" ");
      var7.append(var6);
      Log.d("AutoManageHelper", var7.toString());
      zaj var8 = new zaj(this, var1, var2, var3);
      var2.registerConnectionFailedListener(var8);
      this.zad.put(var1, var8);
      if (this.zaa && var10 == null) {
         Log.d("AutoManageHelper", "connecting ".concat(var2.toString()));
         var2.connect();
      }
   }

   public final void zae(int var1) {
      zaj var2 = (zaj)this.zad.get(var1);
      this.zad.remove(var1);
      if (var2 != null) {
         var2.zab.unregisterConnectionFailedListener(var2);
         var2.zab.disconnect();
      }
   }
}
