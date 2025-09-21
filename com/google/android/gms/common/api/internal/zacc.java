package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

public final class zacc extends zap {
   private TaskCompletionSource<Void> zad = new TaskCompletionSource<>();

   private zacc(LifecycleFragment var1) {
      super(var1, GoogleApiAvailability.getInstance());
      this.mLifecycleFragment.addCallback("GmsAvailabilityHelper", this);
   }

   public static zacc zaa(Activity var0) {
      LifecycleFragment var1 = getFragment(var0);
      zacc var2 = var1.getCallbackOrNull("GmsAvailabilityHelper", zacc.class);
      if (var2 != null) {
         if (var2.zad.getTask().isComplete()) {
            var2.zad = new TaskCompletionSource<>();
         }

         return var2;
      } else {
         return new zacc(var1);
      }
   }

   @Override
   public final void onDestroy() {
      super.onDestroy();
      this.zad.trySetException(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
   }

   @Override
   protected final void zab(ConnectionResult var1, int var2) {
      String var4 = var1.getErrorMessage();
      String var3 = var4;
      if (var4 == null) {
         var3 = "Error connecting to Google Play services";
      }

      this.zad.setException(new ApiException(new Status(var1, var3, var1.getErrorCode())));
   }

   @Override
   protected final void zac() {
      Activity var2 = this.mLifecycleFragment.getLifecycleActivity();
      if (var2 == null) {
         this.zad.trySetException(new ApiException(new Status(8)));
      } else {
         int var1 = this.zac.isGooglePlayServicesAvailable(var2);
         if (var1 == 0) {
            this.zad.trySetResult(null);
         } else {
            if (!this.zad.getTask().isComplete()) {
               this.zah(new ConnectionResult(var1, null), 0);
            }
         }
      }
   }

   public final Task<Void> zad() {
      return this.zad.getTask();
   }
}
