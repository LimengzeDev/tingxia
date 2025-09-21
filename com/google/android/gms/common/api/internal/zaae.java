package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.Preconditions;

public final class zaae extends zap {
   private final ArraySet<ApiKey<?>> zad = new ArraySet();
   private final GoogleApiManager zae;

   zaae(LifecycleFragment var1, GoogleApiManager var2, GoogleApiAvailability var3) {
      super(var1, var3);
      this.zae = var2;
      this.mLifecycleFragment.addCallback("ConnectionlessLifecycleHelper", this);
   }

   public static void zad(Activity var0, GoogleApiManager var1, ApiKey<?> var2) {
      LifecycleFragment var4 = getFragment(var0);
      zaae var3 = var4.getCallbackOrNull("ConnectionlessLifecycleHelper", zaae.class);
      zaae var5 = var3;
      if (var3 == null) {
         var5 = new zaae(var4, var1, GoogleApiAvailability.getInstance());
      }

      Preconditions.checkNotNull(var2, "ApiKey cannot be null");
      var5.zad.add(var2);
      var1.zaC(var5);
   }

   private final void zae() {
      if (!this.zad.isEmpty()) {
         this.zae.zaC(this);
      }
   }

   @Override
   public final void onResume() {
      super.onResume();
      this.zae();
   }

   @Override
   public final void onStart() {
      super.onStart();
      this.zae();
   }

   @Override
   public final void onStop() {
      super.onStop();
      this.zae.zaD(this);
   }

   final ArraySet<ApiKey<?>> zaa() {
      return this.zad;
   }

   @Override
   protected final void zab(ConnectionResult var1, int var2) {
      this.zae.zaz(var1, var2);
   }

   @Override
   protected final void zac() {
      this.zae.zaA();
   }
}
