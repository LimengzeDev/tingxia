package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicReference;

public abstract class zap extends LifecycleCallback implements OnCancelListener {
   protected volatile boolean zaa;
   protected final AtomicReference<zam> zab = new AtomicReference<>(null);
   protected final GoogleApiAvailability zac;
   private final Handler zad = new com.google.android.gms.internal.base.zaq(Looper.getMainLooper());

   zap(LifecycleFragment var1, GoogleApiAvailability var2) {
      super(var1);
      this.zac = var2;
   }

   private final void zaa(ConnectionResult var1, int var2) {
      this.zab.set(null);
      this.zab(var1, var2);
   }

   private final void zad() {
      this.zab.set(null);
      this.zac();
   }

   private static final int zae(zam var0) {
      return var0 == null ? -1 : var0.zaa();
   }

   @Override
   public final void onActivityResult(int var1, int var2, Intent var3) {
      zam var4 = this.zab.get();
      if (var1 != 1) {
         if (var1 == 2) {
            var1 = this.zac.isGooglePlayServicesAvailable(this.getActivity());
            if (var1 == 0) {
               this.zad();
               return;
            }

            if (var4 == null) {
               return;
            }

            if (var4.zab().getErrorCode() == 18 && var1 == 18) {
               return;
            }
         }
      } else {
         if (var2 == -1) {
            this.zad();
            return;
         }

         if (var2 == 0) {
            if (var4 == null) {
               return;
            }

            var1 = 13;
            if (var3 != null) {
               var1 = var3.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
            }

            this.zaa(new ConnectionResult(var1, null, var4.zab().toString()), zae(var4));
            return;
         }
      }

      if (var4 != null) {
         this.zaa(var4.zab(), var4.zaa());
      }
   }

   public final void onCancel(DialogInterface var1) {
      this.zaa(new ConnectionResult(13, null), zae(this.zab.get()));
   }

   @Override
   public final void onCreate(Bundle var1) {
      super.onCreate(var1);
      if (var1 != null) {
         AtomicReference var2 = this.zab;
         zam var3;
         if (var1.getBoolean("resolving_error", false)) {
            var3 = new zam(
               new ConnectionResult(var1.getInt("failed_status"), (PendingIntent)var1.getParcelable("failed_resolution")), var1.getInt("failed_client_id", -1)
            );
         } else {
            var3 = null;
         }

         var2.set(var3);
      }
   }

   @Override
   public final void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      zam var2 = this.zab.get();
      if (var2 != null) {
         var1.putBoolean("resolving_error", true);
         var1.putInt("failed_client_id", var2.zaa());
         var1.putInt("failed_status", var2.zab().getErrorCode());
         var1.putParcelable("failed_resolution", var2.zab().getResolution());
      }
   }

   @Override
   public void onStart() {
      super.onStart();
      this.zaa = true;
   }

   @Override
   public void onStop() {
      super.onStop();
      this.zaa = false;
   }

   protected abstract void zab(ConnectionResult var1, int var2);

   protected abstract void zac();

   public final void zah(ConnectionResult var1, int var2) {
      zam var3 = new zam(var1, var2);
      if (this.zab.compareAndSet(null, var3)) {
         this.zad.post(new zao(this, var3));
      }
   }
}
